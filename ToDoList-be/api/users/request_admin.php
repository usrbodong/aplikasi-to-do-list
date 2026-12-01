<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/auth.php';

sendCorsHeaders();
requireMethod('POST');

try {
    $pdo = getDbConnection();
    $user = requireAuth($pdo);

    if ($user['role'] === 'admin') {
        jsonResponse(400, false, 'Akun Anda sudah memiliki role Admin.');
    }

    if ($user['admin_request_status'] === 'pending') {
        jsonResponse(400, false, 'Pengajuan Admin Anda sudah dikirim dan sedang menunggu konfirmasi.');
    }

    $stmt = $pdo->prepare("UPDATE users SET admin_request_status = 'pending' WHERE id = ?");
    $stmt->execute([$user['id']]);

    jsonResponse(200, true, 'Pengajuan menjadi Admin berhasil dikirim. Menunggu konfirmasi Admin.', [
        'admin_request_status' => 'pending',
    ]);
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
