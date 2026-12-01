<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/auth.php';

sendCorsHeaders();
requireMethod('PUT', 'PATCH', 'POST');

$input = getJsonInput();
$todoId = (int) ($input['id'] ?? 0);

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

    if ($actor['role'] === 'user' && (int) $todo['user_id'] !== (int) $actor['id']) {
        jsonResponse(403, false, 'Anda tidak memiliki akses ke tugas ini.');
    }

    if ($todo['status'] === 'approved' && $actor['role'] === 'user') {
        jsonResponse(400, false, 'Tugas yang sudah di-approve Admin tidak dapat diubah.');
    }

    $judul = isset($input['judul']) ? trim($input['judul']) : $todo['judul'];
    $deskripsi = array_key_exists('deskripsi', $input) ? trim((string) $input['deskripsi']) : $todo['deskripsi'];
    $kategori = isset($input['kategori']) ? trim($input['kategori']) : $todo['kategori'];
    $status = isset($input['status']) ? trim($input['status']) : $todo['status'];

    if ($judul === '') {
        jsonResponse(400, false, 'Judul tugas tidak boleh kosong.');
    }
    if (!in_array($kategori, ['harian', 'mingguan', 'bulanan'], true)) {
        jsonResponse(400, false, 'Kategori tidak valid.');
    }
    if (!in_array($status, ['pending', 'in_progress', 'reported', 'approved', 'revision'], true)) {
        jsonResponse(400, false, 'Status tidak valid.');
    }

    // Jika tugas dibuat oleh Admin, User hanya boleh mengubah status ke in_progress
    if ($actor['role'] === 'user' && (int) $todo['created_by'] !== (int) $todo['user_id']) {
        $judul = $todo['judul'];
        $deskripsi = $todo['deskripsi'];
        $kategori = $todo['kategori'];
    }

    $update = $pdo->prepare(
        'UPDATE todos SET judul = ?, deskripsi = ?, kategori = ?, status = ? WHERE id = ?'
    );
    $update->execute([
        $judul,
        $deskripsi !== '' ? $deskripsi : null,
        $kategori,
        $status,
        $todoId,
    ]);

    jsonResponse(200, true, 'Tugas berhasil diperbarui.');
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
