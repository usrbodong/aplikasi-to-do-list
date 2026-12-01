<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/auth.php';

sendCorsHeaders();
requireMethod('DELETE', 'POST');

$input = getJsonInput();
$todoId = (int) ($input['id'] ?? $_GET['id'] ?? 0);

if ($todoId <= 0) {
    jsonResponse(400, false, 'ID tugas wajib diisi.');
}

try {
    $pdo = getDbConnection();
    $actor = requireAuth($pdo);

    $stmt = $pdo->prepare('SELECT * FROM todos WHERE id = ? LIMIT 1');
    $stmt->execute([$todoId]);
    $todo = $stmt->fetch();

    if (!$todo) {
        jsonResponse(404, false, 'Tugas tidak ditemukan.');
    }

    if ($actor['role'] === 'user') {
        if ((int) $todo['user_id'] !== (int) $actor['id']) {
            jsonResponse(403, false, 'Anda tidak memiliki akses untuk menghapus tugas ini.');
        }
        if ((int) $todo['created_by'] !== (int) $actor['id']) {
            jsonResponse(403, false, 'Tugas yang ditugaskan oleh Admin tidak dapat dihapus.');
        }
        if ($todo['status'] === 'approved') {
            jsonResponse(400, false, 'Tugas yang sudah di-approve tidak dapat dihapus.');
        }
    }

    $del = $pdo->prepare('DELETE FROM todos WHERE id = ?');
    $del->execute([$todoId]);

    jsonResponse(200, true, 'Tugas berhasil dihapus.');
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
