<?php
require_once __DIR__ . '/response.php';

function getBearerToken(): ?string {
    $headers = [
        $_SERVER['HTTP_AUTHORIZATION'] ?? null,
        $_SERVER['REDIRECT_HTTP_AUTHORIZATION'] ?? null,
    ];

    if (function_exists('apache_request_headers')) {
        $apacheHeaders = apache_request_headers();
        if (isset($apacheHeaders['Authorization'])) {
            $headers[] = $apacheHeaders['Authorization'];
        } elseif (isset($apacheHeaders['authorization'])) {
            $headers[] = $apacheHeaders['authorization'];
        }
    }

    foreach ($headers as $header) {
        if ($header && preg_match('/Bearer\s+(\S+)/i', $header, $matches)) {
            return $matches[1];
        }
    }
    return null;
}

function requireAuth(PDO $pdo, ?string $requiredRole = null): array {
    $token = getBearerToken();
    if (!$token) {
        jsonResponse(401, false, 'Token autentikasi tidak ditemukan.');
    }

    $stmt = $pdo->prepare(
        'SELECT id, nama, email, role, admin_request_status, created_at
         FROM users WHERE api_token = ? LIMIT 1'
    );
    $stmt->execute([$token]);
    $user = $stmt->fetch();

    if (!$user) {
        jsonResponse(401, false, 'Sesi tidak valid atau sudah kedaluwarsa. Silakan login ulang.');
    }

    if ($requiredRole !== null && $user['role'] !== $requiredRole) {
        jsonResponse(403, false, 'Akses ditolak. Fitur ini khusus untuk ' . $requiredRole . '.');
    }

    return $user;
}
