package com.example.todolist.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.todolist.model.User;

public class SessionManager {
    private static final String PREF_NAME = "todolist_session";
    private static final String KEY_TOKEN = "api_token";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_NAMA = "nama";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_ROLE = "role";
    private static final String KEY_ADMIN_REQ = "admin_request_status";

    private final SharedPreferences prefs;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveSession(User user) {
        prefs.edit()
                .putString(KEY_TOKEN, user.getApiToken())
                .putInt(KEY_USER_ID, user.getId())
                .putString(KEY_NAMA, user.getNama())
                .putString(KEY_EMAIL, user.getEmail())
                .putString(KEY_ROLE, user.getRole())
                .putString(KEY_ADMIN_REQ, user.getAdminRequestStatus())
                .apply();
    }

    public boolean isLoggedIn() {
        String token = getToken();
        return token != null && !token.isEmpty();
    }

    public String getToken() { return prefs.getString(KEY_TOKEN, null); }
    public int getUserId() { return prefs.getInt(KEY_USER_ID, 0); }
    public String getNama() { return prefs.getString(KEY_NAMA, ""); }
    public String getEmail() { return prefs.getString(KEY_EMAIL, ""); }
    public String getRole() { return prefs.getString(KEY_ROLE, "user"); }
    public String getAdminRequestStatus() { return prefs.getString(KEY_ADMIN_REQ, "none"); }

    public void setAdminRequestStatus(String status) {
        prefs.edit().putString(KEY_ADMIN_REQ, status).apply();
    }

    public void logout() {
        prefs.edit().clear().apply();
    }
}
