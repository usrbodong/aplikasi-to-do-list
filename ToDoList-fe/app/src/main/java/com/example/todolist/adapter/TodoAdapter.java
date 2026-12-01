package com.example.todolist.adapter;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.todolist.R;
import com.example.todolist.model.Todo;
import com.example.todolist.utils.TimerHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TodoAdapter extends RecyclerView.Adapter<TodoAdapter.TodoViewHolder> {

    public interface TodoActionListener {
        void onActionLeft(Todo todo);
        void onActionMid(Todo todo);
        void onActionRight(Todo todo);
    }

    private final List<Todo> items = new ArrayList<>();
    private final boolean isAdminMode;
    private final TodoActionListener listener;

    public TodoAdapter(boolean isAdminMode, TodoActionListener listener) {
        this.isAdminMode = isAdminMode;
        this.listener = listener;
    }

    public void setItems(List<Todo> newItems) {
        items.clear();
        if (newItems != null) items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TodoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_todo, parent, false);
        return new TodoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TodoViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public void onViewRecycled(@NonNull TodoViewHolder holder) {
        super.onViewRecycled(holder);
        holder.cancelTimer();
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class TodoViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvKategori, tvAssignedBadge, tvStatus, tvJudul, tvAssignee, tvDeskripsi, tvTimer, tvAdminNote;
        private final Button btnLeft, btnMid, btnRight;
        private CountDownTimer countDownTimer;

        TodoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvKategori = itemView.findViewById(R.id.tvKategori);
            tvAssignedBadge = itemView.findViewById(R.id.tvAssignedBadge);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvJudul = itemView.findViewById(R.id.tvJudul);
            tvAssignee = itemView.findViewById(R.id.tvAssignee);
            tvDeskripsi = itemView.findViewById(R.id.tvDeskripsi);
            tvTimer = itemView.findViewById(R.id.tvTimer);
            tvAdminNote = itemView.findViewById(R.id.tvAdminNote);
            btnLeft = itemView.findViewById(R.id.btnActionLeft);
            btnMid = itemView.findViewById(R.id.btnActionMid);
            btnRight = itemView.findViewById(R.id.btnActionRight);
        }

        void cancelTimer() {
            if (countDownTimer != null) {
                countDownTimer.cancel();
                countDownTimer = null;
            }
        }

        void bind(Todo todo) {
            cancelTimer();
            Context ctx = itemView.getContext();

            tvKategori.setText(todo.getKategori() != null ? todo.getKategori().toUpperCase(Locale.ROOT) : "HARIAN");
            tvJudul.setText(todo.getJudul());
            tvDeskripsi.setText(todo.getDeskripsi() != null && !todo.getDeskripsi().isEmpty()
                    ? todo.getDeskripsi() : "Tidak ada deskripsi");

            tvAssignedBadge.setVisibility(todo.isAssignedByAdmin() ? View.VISIBLE : View.GONE);

            if (isAdminMode) {
                tvAssignee.setVisibility(View.VISIBLE);
                tvAssignee.setText("Karyawan: " + todo.getAssigneeNama());
            } else {
                tvAssignee.setVisibility(View.GONE);
            }

            bindStatus(ctx, todo.getStatus());
            bindAdminNote(todo);
            bindTimer(ctx, todo);
            bindButtons(todo);
        }

        private void bindStatus(Context ctx, String status) {
            String label = status != null ? status.toUpperCase(Locale.ROOT).replace("_", " ") : "PENDING";
            tvStatus.setText(label);
            int colorRes = R.color.status_pending;
            if ("in_progress".equals(status)) colorRes = R.color.status_progress;
            else if ("reported".equals(status)) colorRes = R.color.status_reported;
            else if ("approved".equals(status)) colorRes = R.color.status_approved;
            else if ("revision".equals(status)) colorRes = R.color.status_revision;
            tvStatus.setTextColor(ContextCompat.getColor(ctx, colorRes));
        }

        private void bindAdminNote(Todo todo) {
            if ("revision".equals(todo.getStatus()) && todo.getLatestAdminNote() != null && !todo.getLatestAdminNote().isEmpty()) {
                tvAdminNote.setVisibility(View.VISIBLE);
                tvAdminNote.setText("Catatan Revisi Admin: " + todo.getLatestAdminNote());
            } else {
                tvAdminNote.setVisibility(View.GONE);
            }
        }

        private void bindTimer(Context ctx, Todo todo) {
            if (todo.getDeadlineAt() == null || todo.getDeadlineAt().isEmpty()) {
                tvTimer.setText("Deadline: Belum diatur Admin");
                tvTimer.setTextColor(ContextCompat.getColor(ctx, R.color.text_secondary));
                return;
            }

            String deadlineDisp = TimerHelper.formatDeadlineDisplay(todo.getDeadlineAt());
            if ("approved".equals(todo.getStatus()) || "reported".equals(todo.getStatus())) {
                tvTimer.setText("Deadline: " + deadlineDisp);
                tvTimer.setTextColor(ContextCompat.getColor(ctx, R.color.status_approved));
                return;
            }

            long millis = TimerHelper.getMillisUntilDeadline(todo.getDeadlineAt());
            if (millis <= 0) {
                tvTimer.setText(TimerHelper.formatRemaining(millis) + " (" + deadlineDisp + ")");
                tvTimer.setTextColor(ContextCompat.getColor(ctx, R.color.status_overdue));
                return;
            }

            tvTimer.setTextColor(ContextCompat.getColor(ctx, R.color.status_progress));
            countDownTimer = new CountDownTimer(millis, 1000) {
                @Override
                public void onTick(long millisUntilFinished) {
                    tvTimer.setText(TimerHelper.formatRemaining(millisUntilFinished) + " | " + deadlineDisp);
                }

                @Override
                public void onFinish() {
                    tvTimer.setText("Waktu Habis / Overdue (" + deadlineDisp + ")");
                    tvTimer.setTextColor(ContextCompat.getColor(ctx, R.color.status_overdue));
                }
            }.start();
        }

        private void bindButtons(Todo todo) {
            if (isAdminMode) {
                btnLeft.setVisibility(View.VISIBLE);
                btnLeft.setText("Set Timer");
                btnMid.setVisibility(View.VISIBLE);
                btnMid.setText("Hapus");
                btnRight.setVisibility(View.VISIBLE);
                btnRight.setText("Reminder");
            } else {
                boolean isDone = "approved".equals(todo.getStatus());
                boolean isReported = "reported".equals(todo.getStatus());
                btnLeft.setVisibility(!isDone && !todo.isAssignedByAdmin() ? View.VISIBLE : View.GONE);
                btnLeft.setText("Edit");
                btnMid.setVisibility(!isDone && !todo.isAssignedByAdmin() ? View.VISIBLE : View.GONE);
                btnMid.setText("Hapus");
                btnRight.setVisibility(!isDone && !isReported ? View.VISIBLE : View.GONE);
                btnRight.setText("Kirim Report");
            }

            btnLeft.setOnClickListener(v -> listener.onActionLeft(todo));
            btnMid.setOnClickListener(v -> listener.onActionMid(todo));
            btnRight.setOnClickListener(v -> listener.onActionRight(todo));
        }
    }
}
