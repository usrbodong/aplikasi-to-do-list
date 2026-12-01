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
        $conditions[] = 'r.user_id = ?';
        $params[] = $actor['id'];
    } elseif (!empty($_GET['user_id'])) {
        $conditions[] = 'r.user_id = ?';
        $params[] = (int) $_GET['user_id'];
    }

    if (!empty($_GET['status_review']) && in_array($_GET['status_review'], ['menunggu', 'approved', 'revision'], true)) {
        $conditions[] = 'r.status_review = ?';
        $params[] = $_GET['status_review'];
    }

    if (!empty($_GET['kategori']) && in_array($_GET['kategori'], ['harian', 'mingguan', 'bulanan'], true)) {
        $conditions[] = 't.kategori = ?';
        $params[] = $_GET['kategori'];
    }

    $sql = "
        SELECT
            r.id,
            r.todo_id,
            r.user_id,
            u.nama AS user_nama,
            t.judul AS todo_judul,
            t.kategori AS todo_kategori,
            t.deadline_at,
            r.catatan_laporan,
            r.status_review,
            r.catatan_admin,
            r.reviewed_by,
            adm.nama AS reviewer_nama,
            r.reported_at,
            r.reviewed_at,
            (t.deadline_at IS NOT NULL AND r.reported_at > t.deadline_at) AS is_late
        FROM todo_reports r
        INNER JOIN todos t ON t.id = r.todo_id
        INNER JOIN users u ON u.id = r.user_id
        LEFT JOIN users adm ON adm.id = r.reviewed_by
    ";

    if ($conditions) {
        $sql .= ' WHERE ' . implode(' AND ', $conditions);
    }

    $sql .= " ORDER BY CASE WHEN r.status_review = 'menunggu' THEN 0 ELSE 1 END, r.id DESC";

    $stmt = $pdo->prepare($sql);
    $stmt->execute($params);
    $rows = $stmt->fetchAll();

    foreach ($rows as &$row) {
        $row['id'] = (int) $row['id'];
        $row['todo_id'] = (int) $row['todo_id'];
        $row['user_id'] = (int) $row['user_id'];
        $row['reviewed_by'] = $row['reviewed_by'] !== null ? (int) $row['reviewed_by'] : null;
        $row['is_late'] = (bool) $row['is_late'];
    }

    jsonResponse(200, true, 'Daftar report berhasil diambil.', $rows);
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
