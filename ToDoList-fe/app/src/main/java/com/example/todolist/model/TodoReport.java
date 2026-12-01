package com.example.todolist.model;

import com.google.gson.annotations.SerializedName;

public class TodoReport {
    private int id;
    @SerializedName("todo_id")
    private int todoId;
    @SerializedName("user_id")
    private int userId;
    @SerializedName("user_nama")
    private String userNama;
    @SerializedName("todo_judul")
    private String todoJudul;
    @SerializedName("todo_kategori")
    private String todoKategori;
    @SerializedName("deadline_at")
    private String deadlineAt;
    @SerializedName("catatan_laporan")
    private String catatanLaporan;
    @SerializedName("status_review")
    private String statusReview;
    @SerializedName("catatan_admin")
    private String catatanAdmin;
    @SerializedName("reviewer_nama")
    private String reviewerNama;
    @SerializedName("reported_at")
    private String reportedAt;
    @SerializedName("reviewed_at")
    private String reviewedAt;
    @SerializedName("is_late")
    private boolean isLate;

    public int getId() { return id; }
    public int getTodoId() { return todoId; }
    public int getUserId() { return userId; }
    public String getUserNama() { return userNama; }
    public String getTodoJudul() { return todoJudul; }
    public String getTodoKategori() { return todoKategori; }
    public String getDeadlineAt() { return deadlineAt; }
    public String getCatatanLaporan() { return catatanLaporan; }
    public String getStatusReview() { return statusReview; }
    public String getCatatanAdmin() { return catatanAdmin; }
    public String getReviewerNama() { return reviewerNama; }
    public String getReportedAt() { return reportedAt; }
    public String getReviewedAt() { return reviewedAt; }
    public boolean isLate() { return isLate; }
}
