<?php
require_once __DIR__ . '/../../config/database.php';
require_once __DIR__ . '/../../helpers/auth.php';

sendCorsHeaders();
requireMethod('PATCH', 'POST');

$input = getJsonInput();
$reminderId = (int) ($input['id'] ?? 0);
$markAll = !empty($input['all']);

if ($reminderId <= 0 && !$markAll) {
    jsonResponse(400, false, 'Isi id reminder atau all=true.');
}

try {
    $pdo = getDbConnection();
    $user = requireAuth($pdo);

    if ($markAll) {
        $stmt = $pdo->prepare('UPDATE reminders SET is_read = 1 WHERE user_id = ?');
        $stmt->execute([(int) $user['id']]);
    } else {
        $stmt = $pdo->prepare('UPDATE reminders SET is_read = 1 WHERE id = ? AND user_id = ?');
        $stmt->execute([$reminderId, (int) $user['id']]);
    }

    jsonResponse(200, true, 'Reminder ditandai sudah dibaca.');
} catch (Throwable $e) {
    jsonResponse(500, false, 'Terjadi kesalahan server: ' . $e->getMessage());
}
