package com.example.todolist.model;

import com.google.gson.annotations.SerializedName;

public class Reminder {
    private int id;
    @SerializedName("todo_id")
    private int todoId;
    @SerializedName("todo_judul")
    private String todoJudul;
    @SerializedName("todo_kategori")
    private String todoKategori;
    @SerializedName("deadline_at")
    private String deadlineAt;
    @SerializedName("admin_nama")
    private String adminNama;
    @SerializedName("user_nama")
    private String userNama;
    private String pesan;
    @SerializedName("is_read")
    private boolean isRead;
    @SerializedName("created_at")
    private String createdAt;

    public int getId() { return id; }
    public int getTodoId() { return todoId; }
    public String getTodoJudul() { return todoJudul; }
    public String getTodoKategori() { return todoKategori; }
    public String getDeadlineAt() { return deadlineAt; }
    public String getAdminNama() { return adminNama; }
    public String getUserNama() { return userNama; }
    public String getPesan() { return pesan; }
    public boolean isRead() { return isRead; }
    public String getCreatedAt() { return createdAt; }
}
