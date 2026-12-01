<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/auth.php';

sendCorsHeaders();
requireMethod('PATCH', 'POST');

$input = getJsonInput();
$todoId = (int) ($input['todo_id'] ?? 0);
$deadlineInput = trim($input['deadline_at'] ?? '');
$timerMinutes = isset($input['timer_duration_minutes']) ? (int) $input['timer_duration_minutes'] : 0;

if ($todoId <= 0) {
    jsonResponse(400, false, 'todo_id wajib diisi.');
}

if ($deadlineInput === '' && $timerMinutes <= 0) {
    jsonResponse(400, false, 'Isi deadline_at atau timer_duration_minutes (> 0).');
}

try {
    $pdo = getDbConnection();
    $admin = requireAuth($pdo, 'admin');

    $check = $pdo->prepare('SELECT id FROM todos WHERE id = ? LIMIT 1');
    $check->execute([$todoId]);
    if (!$check->fetch()) {
        jsonResponse(404, false, 'Tugas tidak ditemukan.');
    }

    if ($timerMinutes > 0) {
        $deadlineAt = date('Y-m-d H:i:s', time() + ($timerMinutes * 60));
        $durationToSave = $timerMinutes;
    } else {
        $ts = strtotime($deadlineInput);
        if ($ts === false) {
            jsonResponse(400, false, 'Format deadline_at tidak valid (gunakan YYYY-MM-DD HH:MM:SS).');
        }
        $deadlineAt = date('Y-m-d H:i:s', $ts);
        $diffMinutes = (int) ceil(($ts - time()) / 60);
        $durationToSave = $diffMinutes > 0 ? $diffMinutes : null;
    }

    $stmt = $pdo->prepare(
        'UPDATE todos SET deadline_at = ?, timer_duration_minutes = ?, timer_set_by = ? WHERE id = ?'
    );
    $stmt->execute([$deadlineAt, $durationToSave, (int) $admin['id'], $todoId]);

    jsonResponse(200, true, 'Waktu & timer tugas berhasil diatur.', [
        'todo_id' => $todoId,
        'deadline_at' => $deadlineAt,
        'timer_duration_minutes' => $durationToSave,
    ]);
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
