<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/auth.php';

sendCorsHeaders();
requireMethod('GET');

try {
    $pdo = getDbConnection();
    $actor = requireAuth($pdo);

    $conditions = [];
    $params = [];

    if ($actor['role'] === 'user') {
        $conditions[] = 'rm.user_id = ?';
        $params[] = $actor['id'];
    } else {
        $conditions[] = 'rm.admin_id = ?';
        $params[] = $actor['id'];
    }

    if (isset($_GET['unread']) && $_GET['unread'] === '1') {
        $conditions[] = 'rm.is_read = 0';
    }

    $sql = "
        SELECT
            rm.id,
            rm.todo_id,
            t.judul AS todo_judul,
            t.kategori AS todo_kategori,
            t.deadline_at,
            rm.admin_id,
            adm.nama AS admin_nama,
            rm.user_id,
            usr.nama AS user_nama,
            rm.pesan,
            rm.is_read,
            rm.created_at
        FROM reminders rm
        INNER JOIN todos t ON t.id = rm.todo_id
        INNER JOIN users adm ON adm.id = rm.admin_id
        INNER JOIN users usr ON usr.id = rm.user_id
        WHERE " . implode(' AND ', $conditions) . "
        ORDER BY rm.is_read ASC, rm.id DESC
    ";

    $stmt = $pdo->prepare($sql);
    $stmt->execute($params);
    $rows = $stmt->fetchAll();

    foreach ($rows as &$row) {
        $row['id'] = (int) $row['id'];
        $row['todo_id'] = (int) $row['todo_id'];
        $row['admin_id'] = (int) $row['admin_id'];
        $row['user_id'] = (int) $row['user_id'];
        $row['is_read'] = (bool) $row['is_read'];
    }

    jsonResponse(200, true, 'Daftar reminder berhasil diambil.', $rows);
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
