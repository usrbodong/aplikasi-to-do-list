package com.example.todolist.ui.user;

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
import com.example.todolist.model.Reminder;
import com.example.todolist.model.Todo;
import com.example.todolist.ui.LoginActivity;
import com.example.todolist.utils.SessionManager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserDashboardActivity extends AppCompatActivity {
    private SessionManager session;
    private TodoAdapter adapter;
    private SwipeRefreshLayout swipeRefresh;
    private TextView tvSummary;
    private Button btnRequestAdmin;
    private String selectedKategori = null;
    private boolean reminderDialogShowing = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);

        session = new SessionManager(this);
        TextView tvWelcome = findViewById(R.id.tvWelcome);
        tvSummary = findViewById(R.id.tvSummary);
        btnRequestAdmin = findViewById(R.id.btnRequestAdmin);
        Button btnLogout = findViewById(R.id.btnLogout);
        TabLayout tabKategori = findViewById(R.id.tabKategori);
        swipeRefresh = findViewById(R.id.swipeRefresh);
        RecyclerView rvTodos = findViewById(R.id.rvTodos);
        FloatingActionButton fabAdd = findViewById(R.id.fabAddTodo);

        tvWelcome.setText("Halo, " + session.getNama());
        updateRequestAdminButton();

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

        adapter = new TodoAdapter(false, new TodoAdapter.TodoActionListener() {
            @Override
            public void onActionLeft(Todo todo) {
                Intent i = new Intent(UserDashboardActivity.this, TodoFormActivity.class);
                i.putExtra(TodoFormActivity.EXTRA_TODO, todo);
                startActivity(i);
            }

            @Override
            public void onActionMid(Todo todo) {
                confirmDeleteTodo(todo);
            }

            @Override
            public void onActionRight(Todo todo) {
                showSubmitReportDialog(todo);
            }
        });

        rvTodos.setLayoutManager(new LinearLayoutManager(this));
        rvTodos.setAdapter(adapter);

        swipeRefresh.setOnRefreshListener(() -> {
            loadTodos();
            checkUnreadReminders();
        });

        fabAdd.setOnClickListener(v -> startActivity(new Intent(this, TodoFormActivity.class)));
        btnRequestAdmin.setOnClickListener(v -> confirmRequestAdmin());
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
        checkUnreadReminders();
    }

    private void updateRequestAdminButton() {
        if ("pending".equals(session.getAdminRequestStatus())) {
            btnRequestAdmin.setText("Menunggu Admin");
            btnRequestAdmin.setEnabled(false);
        } else {
            btnRequestAdmin.setText("Jadi Admin");
            btnRequestAdmin.setEnabled(true);
        }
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
                        Toast.makeText(UserDashboardActivity.this, "Gagal memuat tugas", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void updateSummary(List<Todo> list) {
        if (list == null) return;
        int total = list.size();
        int approved = 0;
        int reported = 0;
        int overdue = 0;
        for (Todo t : list) {
            if ("approved".equals(t.getStatus())) approved++;
            else if ("reported".equals(t.getStatus())) reported++;
            if (t.isOverdue()) overdue++;
        }
        tvSummary.setText("Total: " + total + " | Selesai: " + approved + " | Report: " + reported + " | Telat: " + overdue);
    }

    private void checkUnreadReminders() {
        if (reminderDialogShowing) return;
        ApiClient.getService(this).getReminders(1).enqueue(new Callback<ApiResponse<List<Reminder>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<Reminder>>> call, Response<ApiResponse<List<Reminder>>> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    List<Reminder> list = response.body().getData();
                    if (list != null && !list.isEmpty()) {
                        showInAppReminderAlert(list);
                    }
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<Reminder>>> call, Throwable t) {}
        });
    }

    private void showInAppReminderAlert(List<Reminder> reminders) {
        reminderDialogShowing = true;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < reminders.size(); i++) {
            Reminder r = reminders.get(i);
            sb.append("• Tugas: ").append(r.getTodoJudul()).append("\n")
                    .append("  Dari Admin (").append(r.getAdminNama()).append("):\n")
                    .append("  \"").append(r.getPesan()).append("\"\n");
            if (i < reminders.size() - 1) sb.append("\n");
        }

        new AlertDialog.Builder(this)
                .setTitle("Pengingat Tugas dari Admin (" + reminders.size() + ")")
                .setMessage(sb.toString())
                .setCancelable(false)
                .setPositiveButton("Mengerti (Tandai Dibaca)", (d, w) -> {
                    reminderDialogShowing = false;
                    markAllRemindersRead();
                })
                .setNegativeButton("Tutup", (d, w) -> reminderDialogShowing = false)
                .show();
    }

    private void markAllRemindersRead() {
        Map<String, Object> body = new HashMap<>();
        body.put("all", true);
        ApiClient.getService(this).markReminderRead(body).enqueue(new Callback<ApiResponse<Object>>() {
            @Override
            public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {}
            @Override
            public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {}
        });
    }

    private void confirmDeleteTodo(Todo todo) {
        new AlertDialog.Builder(this)
                .setTitle("Hapus Tugas")
                .setMessage("Yakin ingin menghapus \"" + todo.getJudul() + "\"?")
                .setPositiveButton("Hapus", (d, w) -> {
                    Map<String, Object> body = new HashMap<>();
                    body.put("id", todo.getId());
                    ApiClient.getService(this).deleteTodo(body).enqueue(new Callback<ApiResponse<Object>>() {
                        @Override
                        public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {
                            Toast.makeText(UserDashboardActivity.this, "Tugas dihapus", Toast.LENGTH_SHORT).show();
                            loadTodos();
                        }

                        @Override
                        public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {
                            Toast.makeText(UserDashboardActivity.this, "Gagal menghapus", Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    private void showSubmitReportDialog(Todo todo) {
        EditText etNote = new EditText(this);
        etNote.setHint("Tulis catatan/hasil pengerjaan tugas...");
        etNote.setMinLines(3);
        int pad = (int) (16 * getResources().getDisplayMetrics().density);
        etNote.setPadding(pad, pad, pad, pad);

        new AlertDialog.Builder(this)
                .setTitle("Kirim Report: " + todo.getJudul())
                .setView(etNote)
                .setPositiveButton("Kirim Report", (d, w) -> {
                    String note = etNote.getText().toString().trim();
                    if (note.isEmpty()) {
                        Toast.makeText(this, "Catatan laporan wajib diisi", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    Map<String, Object> body = new HashMap<>();
                    body.put("todo_id", todo.getId());
                    body.put("catatan_laporan", note);
                    ApiClient.getService(this).submitReport(body).enqueue(new Callback<ApiResponse<Object>>() {
                        @Override
                        public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {
                            if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                                Toast.makeText(UserDashboardActivity.this, "Report terkirim ke Admin!", Toast.LENGTH_SHORT).show();
                                loadTodos();
                            } else {
                                Toast.makeText(UserDashboardActivity.this, "Gagal kirim report", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {
                            Toast.makeText(UserDashboardActivity.this, "Error koneksi", Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    private void confirmRequestAdmin() {
        new AlertDialog.Builder(this)
                .setTitle("Ajukan Jadi Admin")
                .setMessage("Permintaan akan dikirim ke Admin untuk dikonfirmasi. Lanjutkan?")
                .setPositiveButton("Ajukan", (d, w) ->
                        ApiClient.getService(this).requestAdmin().enqueue(new Callback<ApiResponse<Map<String, String>>>() {
                            @Override
                            public void onResponse(Call<ApiResponse<Map<String, String>>> call, Response<ApiResponse<Map<String, String>>> response) {
                                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                                    session.setAdminRequestStatus("pending");
                                    updateRequestAdminButton();
                                    Toast.makeText(UserDashboardActivity.this, response.body().getMessage(), Toast.LENGTH_LONG).show();
                                } else {
                                    Toast.makeText(UserDashboardActivity.this, "Gagal mengajukan", Toast.LENGTH_SHORT).show();
                                }
                            }

                            @Override
                            public void onFailure(Call<ApiResponse<Map<String, String>>> call, Throwable t) {
                                Toast.makeText(UserDashboardActivity.this, "Error koneksi", Toast.LENGTH_SHORT).show();
                            }
                        }))
                .setNegativeButton("Batal", null)
                .show();
    }
}
