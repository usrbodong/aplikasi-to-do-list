<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/auth.php';

sendCorsHeaders();
requireMethod('POST');

$input = getJsonInput();
$todoId = (int) ($input['todo_id'] ?? 0);
$catatan = trim($input['catatan_laporan'] ?? '');

if ($todoId <= 0 || $catatan === '') {
    jsonResponse(400, false, 'todo_id dan catatan_laporan wajib diisi.');
}

try {
    $pdo = getDbConnection();
    $user = requireAuth($pdo);

    $stmt = $pdo->prepare('SELECT id, user_id, status FROM todos WHERE id = ? LIMIT 1');
    $stmt->execute([$todoId]);
    $todo = $stmt->fetch();

    if (!$todo) {
        jsonResponse(404, false, 'Tugas tidak ditemukan.');
    }

    if ((int) $todo['user_id'] !== (int) $user['id']) {
        jsonResponse(403, false, 'Anda hanya dapat mengirim report untuk tugas milik Anda sendiri.');
    }

    if ($todo['status'] === 'approved') {
        jsonResponse(400, false, 'Tugas ini sudah di-approve oleh Admin.');
    }

    $pdo->beginTransaction();

    $insert = $pdo->prepare(
        "INSERT INTO todo_reports (todo_id, user_id, catatan_laporan, status_review)
         VALUES (?, ?, ?, 'menunggu')"
    );
    $insert->execute([$todoId, (int) $user['id'], $catatan]);
    $reportId = (int) $pdo->lastInsertId();

    $updateTodo = $pdo->prepare("UPDATE todos SET status = 'reported' WHERE id = ?");
    $updateTodo->execute([$todoId]);

    $pdo->commit();

    jsonResponse(201, true, 'Report penyelesaian tugas berhasil dikirim ke Admin.', [
        'report_id' => $reportId,
        'todo_id' => $todoId,
        'status' => 'reported',
    ]);
} catch (Throwable $e) {
    if (isset($pdo) && $pdo->inTransaction()) {
        $pdo->rollBack();
    }
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
