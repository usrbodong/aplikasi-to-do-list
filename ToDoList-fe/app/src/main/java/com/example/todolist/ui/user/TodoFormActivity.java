package com.example.todolist.ui.user;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.todolist.R;
import com.example.todolist.api.ApiClient;
import com.example.todolist.model.ApiResponse;
import com.example.todolist.model.Todo;
import com.google.android.material.textfield.TextInputEditText;
import java.util.HashMap;
import java.util.Map;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TodoFormActivity extends AppCompatActivity {
    public static final String EXTRA_TODO = "extra_todo";

    private TextInputEditText etJudul, etDeskripsi;
    private RadioGroup rgKategori;
    private Button btnSimpan;
    private Todo editTodo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_todo_form);

        TextView tvTitle = findViewById(R.id.tvFormTitle);
        etJudul = findViewById(R.id.etJudul);
        etDeskripsi = findViewById(R.id.etDeskripsi);
        rgKategori = findViewById(R.id.rgKategori);
        btnSimpan = findViewById(R.id.btnSimpan);

        editTodo = (Todo) getIntent().getSerializableExtra(EXTRA_TODO);
        if (editTodo != null) {
            tvTitle.setText("Edit To-Do");
            etJudul.setText(editTodo.getJudul());
            etDeskripsi.setText(editTodo.getDeskripsi());
            if ("mingguan".equals(editTodo.getKategori())) {
                ((RadioButton) findViewById(R.id.rbMingguan)).setChecked(true);
            } else if ("bulanan".equals(editTodo.getKategori())) {
                ((RadioButton) findViewById(R.id.rbBulanan)).setChecked(true);
            } else {
                ((RadioButton) findViewById(R.id.rbHarian)).setChecked(true);
            }
        }

        btnSimpan.setOnClickListener(v -> saveTodo());
    }

    private String getSelectedKategori() {
        int id = rgKategori.getCheckedRadioButtonId();
        if (id == R.id.rbMingguan) return "mingguan";
        if (id == R.id.rbBulanan) return "bulanan";
        return "harian";
    }

    private void saveTodo() {
        String judul = etJudul.getText() != null ? etJudul.getText().toString().trim() : "";
        String deskripsi = etDeskripsi.getText() != null ? etDeskripsi.getText().toString().trim() : "";

        if (judul.isEmpty()) {
            Toast.makeText(this, "Judul tugas wajib diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        btnSimpan.setEnabled(false);
        Map<String, Object> body = new HashMap<>();
        body.put("judul", judul);
        body.put("deskripsi", deskripsi);
        body.put("kategori", getSelectedKategori());

        if (editTodo != null) {
            body.put("id", editTodo.getId());
            ApiClient.getService(this).updateTodo(body).enqueue(new Callback<ApiResponse<Object>>() {
                @Override
                public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {
                    btnSimpan.setEnabled(true);
                    if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                        Toast.makeText(TodoFormActivity.this, "Tugas diperbarui", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(TodoFormActivity.this, "Gagal memperbarui tugas", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {
                    btnSimpan.setEnabled(true);
                    Toast.makeText(TodoFormActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        } else {
            ApiClient.getService(this).createTodo(body).enqueue(new Callback<ApiResponse<Todo>>() {
                @Override
                public void onResponse(Call<ApiResponse<Todo>> call, Response<ApiResponse<Todo>> response) {
                    btnSimpan.setEnabled(true);
                    if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                        Toast.makeText(TodoFormActivity.this, "Tugas ditambahkan", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(TodoFormActivity.this, "Gagal menambah tugas", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<ApiResponse<Todo>> call, Throwable t) {
                    btnSimpan.setEnabled(true);
                    Toast.makeText(TodoFormActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}
