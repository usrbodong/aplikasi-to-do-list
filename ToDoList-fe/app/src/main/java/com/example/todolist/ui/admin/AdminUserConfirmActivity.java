package com.example.todolist.ui.admin;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.example.todolist.R;
import com.example.todolist.adapter.UserAdminAdapter;
import com.example.todolist.api.ApiClient;
import com.example.todolist.model.ApiResponse;
import com.example.todolist.model.User;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdminUserConfirmActivity extends AppCompatActivity {
    private SwipeRefreshLayout swipeRefresh;
    private UserAdminAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_user_confirm);

        swipeRefresh = findViewById(R.id.swipeRefresh);
        RecyclerView rvUsers = findViewById(R.id.rvUsers);

        adapter = new UserAdminAdapter((user, action) -> {
            String title = "approve".equals(action) ? "Konfirmasi Jadi Admin" : "Tolak Pengajuan Admin";
            new AlertDialog.Builder(this)
                    .setTitle(title)
                    .setMessage("Proses untuk " + user.getNama() + " (" + user.getEmail() + ")?")
                    .setPositiveButton("Ya", (d, w) -> processConfirm(user.getId(), action))
                    .setNegativeButton("Batal", null)
                    .show();
        });

        rvUsers.setLayoutManager(new LinearLayoutManager(this));
        rvUsers.setAdapter(adapter);
        swipeRefresh.setOnRefreshListener(this::loadUsers);
        loadUsers();
    }

    private void loadUsers() {
        swipeRefresh.setRefreshing(true);
        ApiClient.getService(this).getUsers(null).enqueue(new Callback<ApiResponse<List<User>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<User>>> call, Response<ApiResponse<List<User>>> response) {
                swipeRefresh.setRefreshing(false);
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    adapter.setItems(response.body().getData());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<User>>> call, Throwable t) {
                swipeRefresh.setRefreshing(false);
                Toast.makeText(AdminUserConfirmActivity.this, "Gagal memuat user", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void processConfirm(int userId, String action) {
        Map<String, Object> body = new HashMap<>();
        body.put("user_id", userId);
        body.put("action", action);

        ApiClient.getService(this).confirmAdmin(body).enqueue(new Callback<ApiResponse<Object>>() {
            @Override
            public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    Toast.makeText(AdminUserConfirmActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    loadUsers();
                } else {
                    Toast.makeText(AdminUserConfirmActivity.this, "Gagal memproses", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {
                Toast.makeText(AdminUserConfirmActivity.this, "Error koneksi", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
