<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/response.php';

sendCorsHeaders();
requireMethod('POST');

$input = getJsonInput();
$email = strtolower(trim($input['email'] ?? ''));
$password = $input['password'] ?? '';

if ($email === '' || $password === '') {
    jsonResponse(400, false, 'Email dan password wajib diisi.');
}

try {
    $pdo = getDbConnection();
    $stmt = $pdo->prepare(
        'SELECT id, nama, email, password, role, admin_request_status, created_at
         FROM users WHERE email = ? LIMIT 1'
    );
    $stmt->execute([$email]);
    $user = $stmt->fetch();

    if (!$user || !password_verify($password, $user['password'])) {
        jsonResponse(401, false, 'Email atau password salah.');
    }

    $token = bin2hex(random_bytes(32));
    $update = $pdo->prepare('UPDATE users SET api_token = ? WHERE id = ?');
    $update->execute([$token, $user['id']]);

    unset($user['password']);
    $user['id'] = (int) $user['id'];
    $user['api_token'] = $token;

    jsonResponse(200, true, 'Login berhasil.', $user);
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
