package com.example.todolist.ui.admin;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.example.todolist.R;
import com.example.todolist.adapter.ReportAdapter;
import com.example.todolist.api.ApiClient;
import com.example.todolist.model.ApiResponse;
import com.example.todolist.model.TodoReport;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdminReportActivity extends AppCompatActivity {
    private SwipeRefreshLayout swipeRefresh;
    private ReportAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_report);

        swipeRefresh = findViewById(R.id.swipeRefresh);
        RecyclerView rvReports = findViewById(R.id.rvReports);

        adapter = new ReportAdapter(new ReportAdapter.ReportListener() {
            @Override
            public void onApprove(TodoReport report) {
                reviewReport(report.getId(), "approved", "");
            }

            @Override
            public void onRevision(TodoReport report) {
                showRevisionDialog(report);
            }
        });

        rvReports.setLayoutManager(new LinearLayoutManager(this));
        rvReports.setAdapter(adapter);
        swipeRefresh.setOnRefreshListener(this::loadReports);
        loadReports();
    }

    private void loadReports() {
        swipeRefresh.setRefreshing(true);
        ApiClient.getService(this).getReports(null, null).enqueue(new Callback<ApiResponse<List<TodoReport>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<TodoReport>>> call, Response<ApiResponse<List<TodoReport>>> response) {
                swipeRefresh.setRefreshing(false);
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    adapter.setItems(response.body().getData());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<TodoReport>>> call, Throwable t) {
                swipeRefresh.setRefreshing(false);
                Toast.makeText(AdminReportActivity.this, "Gagal memuat report", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showRevisionDialog(TodoReport report) {
        EditText etNote = new EditText(this);
        etNote.setHint("Tulis alasan revisi untuk karyawan...");
        int pad = (int) (16 * getResources().getDisplayMetrics().density);
        etNote.setPadding(pad, pad, pad, pad);

        new AlertDialog.Builder(this)
                .setTitle("Minta Revisi: " + report.getTodoJudul())
                .setView(etNote)
                .setPositiveButton("Kirim Revisi", (d, w) -> {
                    String note = etNote.getText().toString().trim();
                    if (note.isEmpty()) {
                        Toast.makeText(this, "Catatan revisi wajib diisi", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    reviewReport(report.getId(), "revision", note);
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    private void reviewReport(int reportId, String statusReview, String catatanAdmin) {
        Map<String, Object> body = new HashMap<>();
        body.put("report_id", reportId);
        body.put("status_review", statusReview);
        body.put("catatan_admin", catatanAdmin);

        ApiClient.getService(this).reviewReport(body).enqueue(new Callback<ApiResponse<Object>>() {
            @Override
            public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    Toast.makeText(AdminReportActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    loadReports();
                } else {
                    Toast.makeText(AdminReportActivity.this, "Gagal memproses review", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {
                Toast.makeText(AdminReportActivity.this, "Error koneksi", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
