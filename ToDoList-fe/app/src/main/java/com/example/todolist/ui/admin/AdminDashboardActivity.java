package com.example.todolist.ui.admin;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.example.todolist.R;
import com.example.todolist.adapter.TodoAdapter;
import com.example.todolist.api.ApiClient;
import com.example.todolist.model.ApiResponse;
import com.example.todolist.model.Todo;
import com.example.todolist.ui.LoginActivity;
import com.example.todolist.utils.SessionManager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdminDashboardActivity extends AppCompatActivity {
    private SessionManager session;
    private TodoAdapter adapter;
    private SwipeRefreshLayout swipeRefresh;
    private TextView tvSummary;
    private String selectedKategori = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        session = new SessionManager(this);
        TextView tvWelcome = findViewById(R.id.tvAdminWelcome);
        tvSummary = findViewById(R.id.tvAdminSummary);
        Button btnControlReport = findViewById(R.id.btnControlReport);
        Button btnUserConfirm = findViewById(R.id.btnUserConfirm);
        Button btnLogout = findViewById(R.id.btnLogout);
        TabLayout tabKategori = findViewById(R.id.tabKategori);
        swipeRefresh = findViewById(R.id.swipeRefresh);
        RecyclerView rvTodos = findViewById(R.id.rvAdminTodos);
        FloatingActionButton fabAssign = findViewById(R.id.fabAssignTodo);

        tvWelcome.setText("Admin: " + session.getNama());

        String[] tabs = {"Semua", "Harian", "Mingguan", "Bulanan"};
        for (String t : tabs) {
            tabKategori.addTab(tabKategori.newTab().setText(t));
        }
        tabKategori.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int pos = tab.getPosition();
                selectedKategori = pos == 0 ? null : tabs[pos].toLowerCase();
                loadTodos();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        adapter = new TodoAdapter(true, new TodoAdapter.TodoActionListener() {
            @Override
            public void onActionLeft(Todo todo) {
                showSetTimerDialog(todo);
            }

            @Override
            public void onActionMid(Todo todo) {
                confirmDeleteTodo(todo);
            }

            @Override
            public void onActionRight(Todo todo) {
                showSendReminderDialog(todo);
            }
        });

        rvTodos.setLayoutManager(new LinearLayoutManager(this));
        rvTodos.setAdapter(adapter);

        swipeRefresh.setOnRefreshListener(this::loadTodos);
        fabAssign.setOnClickListener(v -> startActivity(new Intent(this, AdminAssignTodoActivity.class)));
        btnControlReport.setOnClickListener(v -> startActivity(new Intent(this, AdminReportActivity.class)));
        btnUserConfirm.setOnClickListener(v -> startActivity(new Intent(this, AdminUserConfirmActivity.class)));
        btnLogout.setOnClickListener(v -> {
            session.logout();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTodos();
    }

    private void loadTodos() {
        swipeRefresh.setRefreshing(true);
        ApiClient.getService(this).getTodos(selectedKategori, null, null)
                .enqueue(new Callback<ApiResponse<List<Todo>>>() {
                    @Override
                    public void onResponse(Call<ApiResponse<List<Todo>>> call, Response<ApiResponse<List<Todo>>> response) {
                        swipeRefresh.setRefreshing(false);
                        if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                            List<Todo> list = response.body().getData();
                            adapter.setItems(list);
                            updateSummary(list);
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse<List<Todo>>> call, Throwable t) {
                        swipeRefresh.setRefreshing(false);
                        Toast.makeText(AdminDashboardActivity.this, "Gagal memuat data", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void updateSummary(List<Todo> list) {
        if (list == null) return;
        int total = list.size();
        int reported = 0;
        int approved = 0;
        int overdue = 0;
        for (Todo t : list) {
            if ("reported".equals(t.getStatus())) reported++;
            else if ("approved".equals(t.getStatus())) approved++;
            if (t.isOverdue()) overdue++;
        }
        tvSummary.setText("Total: " + total + " | Perlu Review: " + reported + " | Selesai: " + approved + " | Telat: " + overdue);
    }

    private void showSetTimerDialog(Todo todo) {
        String[] options = {
                "Pilih Tanggal & Jam Manual",
                "Timer +1 Jam",
                "Timer +3 Jam",
                "Timer +1 Hari (24 Jam)",
                "Timer +7 Hari (Mingguan)"
        };

        new AlertDialog.Builder(this)
                .setTitle("Atur Waktu & Timer: " + todo.getJudul())
                .setItems(options, (d, which) -> {
                    if (which == 0) {
                        pickManualDateTime(todo.getId());
                    } else {
                        int minutes = 60;
                        if (which == 2) minutes = 180;
                        else if (which == 3) minutes = 1440;
                        else if (which == 4) minutes = 10080;
                        sendTimerRequest(todo.getId(), null, minutes);
                    }
                })
                .show();
    }

    private void pickManualDateTime(int todoId) {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, day) ->
                new TimePickerDialog(this, (timeView, hour, minute) -> {
                    String deadlineAt = String.format(Locale.US, "%04d-%02d-%02d %02d:%02d:00",
                            year, month + 1, day, hour, minute);
                    sendTimerRequest(todoId, deadlineAt, null);
                }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show(),
                cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void sendTimerRequest(int todoId, String deadlineAt, Integer minutes) {
        Map<String, Object> body = new HashMap<>();
        body.put("todo_id", todoId);
        if (deadlineAt != null) body.put("deadline_at", deadlineAt);
        if (minutes != null) body.put("timer_duration_minutes", minutes);

        ApiClient.getService(this).setTodoTimer(body).enqueue(new Callback<ApiResponse<Object>>() {
            @Override
            public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    Toast.makeText(AdminDashboardActivity.this, "Timer berhasil diatur!", Toast.LENGTH_SHORT).show();
                    loadTodos();
                } else {
                    Toast.makeText(AdminDashboardActivity.this, "Gagal mengatur timer", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {
                Toast.makeText(AdminDashboardActivity.this, "Error koneksi", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showSendReminderDialog(Todo todo) {
        EditText etPesan = new EditText(this);
        etPesan.setText("Segera selesaikan tugas \"" + todo.getJudul() + "\" sebelum batas waktu!");
        int pad = (int) (16 * getResources().getDisplayMetrics().density);
        etPesan.setPadding(pad, pad, pad, pad);

        new AlertDialog.Builder(this)
                .setTitle("Kirim Reminder ke " + todo.getAssigneeNama())
                .setView(etPesan)
                .setPositiveButton("Kirim", (d, w) -> {
                    String pesan = etPesan.getText().toString().trim();
                    if (pesan.isEmpty()) return;
                    Map<String, Object> body = new HashMap<>();
                    body.put("todo_id", todo.getId());
                    body.put("pesan", pesan);
                    ApiClient.getService(this).sendReminder(body).enqueue(new Callback<ApiResponse<Object>>() {
                        @Override
                        public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {
                            if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                                Toast.makeText(AdminDashboardActivity.this, "Reminder terkirim!", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(AdminDashboardActivity.this, "Gagal mengirim reminder", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {
                            Toast.makeText(AdminDashboardActivity.this, "Error koneksi", Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    private void confirmDeleteTodo(Todo todo) {
        new AlertDialog.Builder(this)
                .setTitle("Hapus Tugas")
                .setMessage("Hapus tugas \"" + todo.getJudul() + "\" milik " + todo.getAssigneeNama() + "?")
                .setPositiveButton("Hapus", (d, w) -> {
                    Map<String, Object> body = new HashMap<>();
                    body.put("id", todo.getId());
                    ApiClient.getService(this).deleteTodo(body).enqueue(new Callback<ApiResponse<Object>>() {
                        @Override
                        public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {
                            Toast.makeText(AdminDashboardActivity.this, "Tugas dihapus", Toast.LENGTH_SHORT).show();
                            loadTodos();
                        }

                        @Override
                        public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {
                            Toast.makeText(AdminDashboardActivity.this, "Gagal menghapus", Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}
