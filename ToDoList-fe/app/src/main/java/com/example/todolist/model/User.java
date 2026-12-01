package com.example.todolist.model;

import com.google.gson.annotations.SerializedName;

public class User {
    private int id;
    private String nama;
    private String email;
    private String role;
    @SerializedName("admin_request_status")
    private String adminRequestStatus;
    @SerializedName("api_token")
    private String apiToken;
    @SerializedName("created_at")
    private String createdAt;

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getAdminRequestStatus() { return adminRequestStatus; }
    public String getApiToken() { return apiToken; }
    public String getCreatedAt() { return createdAt; }
}
