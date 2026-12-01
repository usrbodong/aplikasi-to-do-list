package com.example.todolist.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TimerHelper {
    private static final SimpleDateFormat API_FORMAT =
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    private static final SimpleDateFormat DISPLAY_FORMAT =
            new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault());

    public static long getMillisUntilDeadline(String deadlineAt) {
        if (deadlineAt == null || deadlineAt.isEmpty()) {
            return Long.MIN_VALUE;
        }
        try {
            Date deadline = API_FORMAT.parse(deadlineAt);
            if (deadline == null) return Long.MIN_VALUE;
            return deadline.getTime() - System.currentTimeMillis();
        } catch (ParseException e) {
            return Long.MIN_VALUE;
        }
    }

    public static String formatRemaining(long millis) {
        if (millis <= 0) {
            long overdueSec = Math.abs(millis) / 1000;
            long hours = overdueSec / 3600;
            long mins = (overdueSec % 3600) / 60;
            if (hours > 0) {
                return String.format(Locale.getDefault(), "Terlambat %dj %dm", hours, mins);
            }
            return String.format(Locale.getDefault(), "Terlambat %dm", Math.max(1, mins));
        }

        long totalSec = millis / 1000;
        long days = totalSec / 86400;
        long hours = (totalSec % 86400) / 3600;
        long mins = (totalSec % 3600) / 60;
        long secs = totalSec % 60;

        if (days > 0) {
            return String.format(Locale.getDefault(), "Sisa %dh %dj %dm", days, hours, mins);
        }
        return String.format(Locale.getDefault(), "Sisa %02dj %02dm %02dd", hours, mins, secs);
    }

    public static String formatDeadlineDisplay(String deadlineAt) {
        if (deadlineAt == null || deadlineAt.isEmpty()) return "-";
        try {
            Date date = API_FORMAT.parse(deadlineAt);
            return date != null ? DISPLAY_FORMAT.format(date) : deadlineAt;
        } catch (ParseException e) {
            return deadlineAt;
        }
    }
}
