<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/auth.php';

sendCorsHeaders();
requireMethod('PATCH', 'POST');

$input = getJsonInput();
$reportId = (int) ($input['report_id'] ?? 0);
$action = trim($input['status_review'] ?? ''); // 'approved' | 'revision'
$catatanAdmin = trim($input['catatan_admin'] ?? '');

if ($reportId <= 0 || !in_array($action, ['approved', 'revision'], true)) {
    jsonResponse(400, false, 'report_id dan status_review (approved/revision) wajib diisi.');
}

if ($action === 'revision' && $catatanAdmin === '') {
    jsonResponse(400, false, 'Catatan revisi wajib diisi jika meminta revisi.');
}

try {
    $pdo = getDbConnection();
    $admin = requireAuth($pdo, 'admin');

    $stmt = $pdo->prepare('SELECT id, todo_id FROM todo_reports WHERE id = ? LIMIT 1');
    $stmt->execute([$reportId]);
    $report = $stmt->fetch();

    if (!$report) {
        jsonResponse(404, false, 'Report tidak ditemukan.');
    }

    $pdo->beginTransaction();

    $updReport = $pdo->prepare(
        'UPDATE todo_reports
         SET status_review = ?, catatan_admin = ?, reviewed_by = ?, reviewed_at = NOW()
         WHERE id = ?'
    );
    $updReport->execute([
        $action,
        $catatanAdmin !== '' ? $catatanAdmin : null,
        (int) $admin['id'],
        $reportId,
    ]);

    $updTodo = $pdo->prepare('UPDATE todos SET status = ? WHERE id = ?');
    $updTodo->execute([$action, (int) $report['todo_id']]);

    $pdo->commit();

    $msg = $action === 'approved'
        ? 'Report berhasil di-approve. Tugas selesai!'
        : 'Report dikembalikan untuk revisi.';
    jsonResponse(200, true, $msg);
} catch (Throwable $e) {
    if (isset($pdo) && $pdo->inTransaction()) {
        $pdo->rollBack();
    }
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
