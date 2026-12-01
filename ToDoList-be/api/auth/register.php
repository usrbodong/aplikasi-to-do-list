<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/response.php';

sendCorsHeaders();
requireMethod('POST');

$input = getJsonInput();
$nama = trim($input['nama'] ?? '');
$email = strtolower(trim($input['email'] ?? ''));
$password = $input['password'] ?? '';

if ($nama === '' || $email === '' || $password === '') {
    jsonResponse(400, false, 'Nama, email, dan password wajib diisi.');
}

if (!filter_var($email, FILTER_VALIDATE_EMAIL)) {
    jsonResponse(400, false, 'Format email tidak valid.');
}

if (strlen($password) < 6) {
    jsonResponse(400, false, 'Password minimal 6 karakter.');
}

try {
    $pdo = getDbConnection();
    $check = $pdo->prepare('SELECT id FROM users WHERE email = ? LIMIT 1');
    $check->execute([$email]);
    if ($check->fetch()) {
        jsonResponse(409, false, 'Email sudah terdaftar.');
    }

    $hash = password_hash($password, PASSWORD_BCRYPT);
    $stmt = $pdo->prepare(
        "INSERT INTO users (nama, email, password, role, admin_request_status)
         VALUES (?, ?, ?, 'user', 'none')"
    );
    $stmt->execute([$nama, $email, $hash]);

    jsonResponse(201, true, 'Registrasi berhasil! Silakan login sebagai User.', [
        'id' => (int) $pdo->lastInsertId(),
        'nama' => $nama,
        'email' => $email,
        'role' => 'user',
        'admin_request_status' => 'none',
    ]);
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
