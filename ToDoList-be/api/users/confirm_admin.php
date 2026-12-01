<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/auth.php';

sendCorsHeaders();
requireMethod('PATCH', 'POST');

$input = getJsonInput();
$targetUserId = (int) ($input['user_id'] ?? 0);
$action = trim($input['action'] ?? ''); // 'approve' | 'reject'

if ($targetUserId <= 0 || !in_array($action, ['approve', 'reject'], true)) {
    jsonResponse(400, false, 'user_id dan action (approve/reject) wajib diisi.');
}

try {
    $pdo = getDbConnection();
    $admin = requireAuth($pdo, 'admin');

    if ($targetUserId === (int) $admin['id']) {
        jsonResponse(400, false, 'Tidak dapat mengubah role akun sendiri.');
    }

    $check = $pdo->prepare('SELECT id, nama, role FROM users WHERE id = ? LIMIT 1');
    $check->execute([$targetUserId]);
    $target = $check->fetch();

    if (!$target) {
        jsonResponse(404, false, 'User tidak ditemukan.');
    }

    if ($action === 'approve') {
        $stmt = $pdo->prepare("UPDATE users SET role = 'admin', admin_request_status = 'approved' WHERE id = ?");
        $stmt->execute([$targetUserId]);
        $msg = $target['nama'] . ' sekarang resmi menjadi Admin.';
    } else {
        $stmt = $pdo->prepare("UPDATE users SET admin_request_status = 'rejected' WHERE id = ?");
        $stmt->execute([$targetUserId]);
        $msg = 'Pengajuan Admin untuk ' . $target['nama'] . ' ditolak.';
    }

    jsonResponse(200, true, $msg);
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
