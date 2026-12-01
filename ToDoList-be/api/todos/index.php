<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/auth.php';

sendCorsHeaders();
requireMethod('GET');

try {
    $pdo = getDbConnection();
    $user = requireAuth($pdo);

    $conditions = [];
    $params = [];

    if ($user['role'] === 'user') {
        $conditions[] = 't.user_id = ?';
        $params[] = $user['id'];
    } elseif (!empty($_GET['user_id'])) {
        $conditions[] = 't.user_id = ?';
        $params[] = (int) $_GET['user_id'];
    }

    if (!empty($_GET['kategori']) && in_array($_GET['kategori'], ['harian', 'mingguan', 'bulanan'], true)) {
        $conditions[] = 't.kategori = ?';
        $params[] = $_GET['kategori'];
    }

    if (!empty($_GET['status'])) {
        $status = $_GET['status'];
        if ($status === 'overdue') {
            $conditions[] = "t.deadline_at IS NOT NULL AND t.deadline_at < NOW() AND t.status NOT IN ('reported', 'approved')";
        } elseif (in_array($status, ['pending', 'in_progress', 'reported', 'approved', 'revision'], true)) {
            $conditions[] = 't.status = ?';
            $params[] = $status;
        }
    }

    $sql = "
        SELECT
            t.id,
            t.user_id,
            t.created_by,
            u.nama AS assignee_nama,
            c.nama AS creator_nama,
            (t.created_by <> t.user_id) AS assigned_by_admin,
            t.judul,
            t.deskripsi,
            t.kategori,
            t.status,
            t.deadline_at,
            t.timer_duration_minutes,
            t.timer_set_by,
            t.created_at,
            t.updated_at,
            (t.deadline_at IS NOT NULL AND t.deadline_at < NOW() AND t.status NOT IN ('reported', 'approved')) AS is_overdue,
            CASE
                WHEN t.deadline_at IS NULL THEN NULL
                ELSE TIMESTAMPDIFF(SECOND, NOW(), t.deadline_at)
            END AS remaining_seconds,
            r.id AS latest_report_id,
            r.catatan_laporan AS latest_report_note,
            r.status_review AS latest_report_status,
            r.catatan_admin AS latest_admin_note,
            r.reported_at AS latest_reported_at
        FROM todos t
        INNER JOIN users u ON u.id = t.user_id
        INNER JOIN users c ON c.id = t.created_by
        LEFT JOIN todo_reports r ON r.id = (
            SELECT r2.id FROM todo_reports r2
            WHERE r2.todo_id = t.id
            ORDER BY r2.id DESC LIMIT 1
        )
    ";

    if ($conditions) {
        $sql .= ' WHERE ' . implode(' AND ', $conditions);
    }

    $sql .= ' ORDER BY t.id DESC';

    $stmt = $pdo->prepare($sql);
    $stmt->execute($params);
    $rows = $stmt->fetchAll();

    foreach ($rows as &$row) {
        $row['id'] = (int) $row['id'];
        $row['user_id'] = (int) $row['user_id'];
        $row['created_by'] = (int) $row['created_by'];
        $row['assigned_by_admin'] = (bool) $row['assigned_by_admin'];
        $row['is_overdue'] = (bool) $row['is_overdue'];
        $row['timer_duration_minutes'] = $row['timer_duration_minutes'] !== null ? (int) $row['timer_duration_minutes'] : null;
        $row['timer_set_by'] = $row['timer_set_by'] !== null ? (int) $row['timer_set_by'] : null;
        $row['remaining_seconds'] = $row['remaining_seconds'] !== null ? (int) $row['remaining_seconds'] : null;
        $row['latest_report_id'] = $row['latest_report_id'] !== null ? (int) $row['latest_report_id'] : null;
    }

    jsonResponse(200, true, 'Daftar tugas berhasil diambil.', $rows);
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
