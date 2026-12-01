<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/auth.php';

sendCorsHeaders();
requireMethod('POST');

$input = getJsonInput();
$todoId = (int) ($input['todo_id'] ?? 0);
$pesan = trim($input['pesan'] ?? '');

if ($todoId <= 0 || $pesan === '') {
    jsonResponse(400, false, 'todo_id dan pesan pengingat wajib diisi.');
}

try {
    $pdo = getDbConnection();
    $admin = requireAuth($pdo, 'admin');

    $stmt = $pdo->prepare('SELECT id, user_id, judul FROM todos WHERE id = ? LIMIT 1');
    $stmt->execute([$todoId]);
    $todo = $stmt->fetch();

    if (!$todo) {
        jsonResponse(404, false, 'Tugas tidak ditemukan.');
    }

    $insert = $pdo->prepare(
        'INSERT INTO reminders (todo_id, admin_id, user_id, pesan, is_read)
         VALUES (?, ?, ?, ?, 0)'
    );
    $insert->execute([
        $todoId,
        (int) $admin['id'],
        (int) $todo['user_id'],
        $pesan,
    ]);

    jsonResponse(201, true, 'Reminder berhasil dikirim ke karyawan.', [
        'id' => (int) $pdo->lastInsertId(),
        'todo_id' => $todoId,
        'user_id' => (int) $todo['user_id'],
        'pesan' => $pesan,
    ]);
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
