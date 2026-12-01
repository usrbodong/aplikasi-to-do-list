package com.example.todolist.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Todo implements Serializable {
    private int id;
    @SerializedName("user_id")
    private int userId;
    @SerializedName("created_by")
    private int createdBy;
    @SerializedName("assignee_nama")
    private String assigneeNama;
    @SerializedName("creator_nama")
    private String creatorNama;
    @SerializedName("assigned_by_admin")
    private boolean assignedByAdmin;
    private String judul;
    private String deskripsi;
    private String kategori;
    private String status;
    @SerializedName("deadline_at")
    private String deadlineAt;
    @SerializedName("timer_duration_minutes")
    private Integer timerDurationMinutes;
    @SerializedName("is_overdue")
    private boolean isOverdue;
    @SerializedName("remaining_seconds")
    private Long remainingSeconds;
    @SerializedName("latest_report_id")
    private Integer latestReportId;
    @SerializedName("latest_report_note")
    private String latestReportNote;
    @SerializedName("latest_report_status")
    private String latestReportStatus;
    @SerializedName("latest_admin_note")
    private String latestAdminNote;
    @SerializedName("created_at")
    private String createdAt;

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getCreatedBy() { return createdBy; }
    public String getAssigneeNama() { return assigneeNama; }
    public String getCreatorNama() { return creatorNama; }
    public boolean isAssignedByAdmin() { return assignedByAdmin; }
    public String getJudul() { return judul; }
    public String getDeskripsi() { return deskripsi; }
    public String getKategori() { return kategori; }
    public String getStatus() { return status; }
    public String getDeadlineAt() { return deadlineAt; }
    public Integer getTimerDurationMinutes() { return timerDurationMinutes; }
    public boolean isOverdue() { return isOverdue; }
    public Long getRemainingSeconds() { return remainingSeconds; }
    public Integer getLatestReportId() { return latestReportId; }
    public String getLatestReportNote() { return latestReportNote; }
    public String getLatestReportStatus() { return latestReportStatus; }
    public String getLatestAdminNote() { return latestAdminNote; }
    public String getCreatedAt() { return createdAt; }
}
