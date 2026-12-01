<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/auth.php';

sendCorsHeaders();
requireMethod('POST');

$input = getJsonInput();
$judul = trim($input['judul'] ?? '');
$deskripsi = trim($input['deskripsi'] ?? '');
$kategori = trim($input['kategori'] ?? 'harian');

if ($judul === '') {
    jsonResponse(400, false, 'Judul tugas wajib diisi.');
}

if (!in_array($kategori, ['harian', 'mingguan', 'bulanan'], true)) {
    jsonResponse(400, false, 'Kategori harus harian, mingguan, atau bulanan.');
}

try {
    $pdo = getDbConnection();
    $actor = requireAuth($pdo);

    $targetUserId = (int) $actor['id'];
    $deadlineAt = null;
    $timerDuration = null;
    $timerSetBy = null;

    if ($actor['role'] === 'admin') {
        $requestedUserId = (int) ($input['user_id'] ?? 0);
        if ($requestedUserId <= 0) {
            jsonResponse(400, false, 'Admin wajib memilih karyawan (user_id) penerima tugas.');
        }

        $checkUser = $pdo->prepare('SELECT id FROM users WHERE id = ? LIMIT 1');
        $checkUser->execute([$requestedUserId]);
        if (!$checkUser->fetch()) {
            jsonResponse(404, false, 'Karyawan tujuan tidak ditemukan.');
        }
        $targetUserId = $requestedUserId;

        if (!empty($input['timer_duration_minutes'])) {
            $minutes = (int) $input['timer_duration_minutes'];
            if ($minutes <= 0) {
                jsonResponse(400, false, 'Durasi timer harus lebih dari 0 menit.');
            }
            $timerDuration = $minutes;
            $deadlineAt = date('Y-m-d H:i:s', time() + ($minutes * 60));
            $timerSetBy = (int) $actor['id'];
        } elseif (!empty($input['deadline_at'])) {
            $ts = strtotime($input['deadline_at']);
            if ($ts === false) {
                jsonResponse(400, false, 'Format deadline_at tidak valid (gunakan YYYY-MM-DD HH:MM:SS).');
            }
            $deadlineAt = date('Y-m-d H:i:s', $ts);
            $timerSetBy = (int) $actor['id'];
        }
    }

    $stmt = $pdo->prepare(
        "INSERT INTO todos (user_id, created_by, judul, deskripsi, kategori, status, deadline_at, timer_duration_minutes, timer_set_by)
         VALUES (?, ?, ?, ?, ?, 'pending', ?, ?, ?)"
    );
    $stmt->execute([
        $targetUserId,
        (int) $actor['id'],
        $judul,
        $deskripsi !== '' ? $deskripsi : null,
        $kategori,
        $deadlineAt,
        $timerDuration,
        $timerSetBy,
    ]);

    jsonResponse(201, true, 'Tugas berhasil ditambahkan.', [
        'id' => (int) $pdo->lastInsertId(),
        'user_id' => $targetUserId,
        'created_by' => (int) $actor['id'],
        'judul' => $judul,
        'kategori' => $kategori,
        'status' => 'pending',
        'deadline_at' => $deadlineAt,
    ]);
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
