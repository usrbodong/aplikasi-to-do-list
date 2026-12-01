<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/auth.php';

sendCorsHeaders();
requireMethod('GET');

try {
    $pdo = getDbConnection();
    requireAuth($pdo, 'admin');

    $conditions = [];
    $params = [];

    if (!empty($_GET['role']) && in_array($_GET['role'], ['user', 'admin'], true)) {
        $conditions[] = 'role = ?';
        $params[] = $_GET['role'];
    }

    if (!empty($_GET['request_status']) && in_array($_GET['request_status'], ['none', 'pending', 'approved', 'rejected'], true)) {
        $conditions[] = 'admin_request_status = ?';
        $params[] = $_GET['request_status'];
    }

    $sql = 'SELECT id, nama, email, role, admin_request_status, created_at FROM users';
    if ($conditions) {
        $sql .= ' WHERE ' . implode(' AND ', $conditions);
    }
    $sql .= " ORDER BY CASE WHEN admin_request_status = 'pending' THEN 0 ELSE 1 END, nama ASC";

    $stmt = $pdo->prepare($sql);
    $stmt->execute($params);
    $users = $stmt->fetchAll();

    foreach ($users as &$u) {
        $u['id'] = (int) $u['id'];
    }

    jsonResponse(200, true, 'Daftar user berhasil diambil.', $users);
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
