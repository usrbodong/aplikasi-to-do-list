package com.example.todolist.ui.admin;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.todolist.R;
import com.example.todolist.api.ApiClient;
import com.example.todolist.model.ApiResponse;
import com.example.todolist.model.Todo;
import com.example.todolist.model.User;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdminAssignTodoActivity extends AppCompatActivity {
    private Spinner spKaryawan;
    private TextInputEditText etJudul, etDeskripsi;
    private RadioGroup rgKategori;
    private TextView tvDeadline;
    private Button btnSimpan;

    private final List<User> karyawanList = new ArrayList<>();
    private String selectedDeadlineAt = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_assign_todo);

        spKaryawan = findViewById(R.id.spKaryawan);
        etJudul = findViewById(R.id.etJudul);
        etDeskripsi = findViewById(R.id.etDeskripsi);
        rgKategori = findViewById(R.id.rgKategori);
        tvDeadline = findViewById(R.id.tvSelectedDeadline);
        Button btnPick = findViewById(R.id.btnPickDateTime);
        btnSimpan = findViewById(R.id.btnSimpanAssign);

        loadKaryawan();
        btnPick.setOnClickListener(v -> showDateTimePicker());
        btnSimpan.setOnClickListener(v -> submitAssign());
    }

    private void loadKaryawan() {
        ApiClient.getService(this).getUsers("user").enqueue(new Callback<ApiResponse<List<User>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<User>>> call, Response<ApiResponse<List<User>>> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    karyawanList.clear();
                    List<String> names = new ArrayList<>();
                    for (User u : response.body().getData()) {
                        karyawanList.add(u);
                        names.add(u.getNama() + " (" + u.getEmail() + ")");
                    }
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(AdminAssignTodoActivity.this,
                            android.R.layout.simple_spinner_dropdown_item, names);
                    spKaryawan.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<User>>> call, Throwable t) {
                Toast.makeText(AdminAssignTodoActivity.this, "Gagal memuat daftar karyawan", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showDateTimePicker() {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, day) ->
                new TimePickerDialog(this, (timeView, hour, minute) -> {
                    selectedDeadlineAt = String.format(Locale.US, "%04d-%02d-%02d %02d:%02d:00",
                            year, month + 1, day, hour, minute);
                    tvDeadline.setText("Deadline: " + selectedDeadlineAt);
                }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show(),
                cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
    }

    private String getSelectedKategori() {
        int id = rgKategori.getCheckedRadioButtonId();
        if (id == R.id.rbMingguan) return "mingguan";
        if (id == R.id.rbBulanan) return "bulanan";
        return "harian";
    }

    private void submitAssign() {
        if (karyawanList.isEmpty()) {
            Toast.makeText(this, "Belum ada karyawan yang bisa dipilih", Toast.LENGTH_SHORT).show();
            return;
        }
        String judul = etJudul.getText() != null ? etJudul.getText().toString().trim() : "";
        String deskripsi = etDeskripsi.getText() != null ? etDeskripsi.getText().toString().trim() : "";
        if (judul.isEmpty()) {
            Toast.makeText(this, "Judul tugas wajib diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        User target = karyawanList.get(spKaryawan.getSelectedItemPosition());
        Map<String, Object> body = new HashMap<>();
        body.put("user_id", target.getId());
        body.put("judul", judul);
        body.put("deskripsi", deskripsi);
        body.put("kategori", getSelectedKategori());
        if (selectedDeadlineAt != null) {
            body.put("deadline_at", selectedDeadlineAt);
        }

        btnSimpan.setEnabled(false);
        ApiClient.getService(this).createTodo(body).enqueue(new Callback<ApiResponse<Todo>>() {
            @Override
            public void onResponse(Call<ApiResponse<Todo>> call, Response<ApiResponse<Todo>> response) {
                btnSimpan.setEnabled(true);
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    Toast.makeText(AdminAssignTodoActivity.this, "Tugas berhasil di-assign!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(AdminAssignTodoActivity.this, "Gagal assign tugas", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Todo>> call, Throwable t) {
                btnSimpan.setEnabled(true);
                Toast.makeText(AdminAssignTodoActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
