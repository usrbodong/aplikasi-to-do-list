package com.example.todolist.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.todolist.R;
import com.example.todolist.model.TodoReport;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ReportAdapter extends RecyclerView.Adapter<ReportAdapter.ReportViewHolder> {

    public interface ReportListener {
        void onApprove(TodoReport report);
        void onRevision(TodoReport report);
    }

    private final List<TodoReport> items = new ArrayList<>();
    private final ReportListener listener;

    public ReportAdapter(ReportListener listener) {
        this.listener = listener;
    }

    public void setItems(List<TodoReport> list) {
        items.clear();
        if (list != null) items.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ReportViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_report, parent, false);
        return new ReportViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ReportViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class ReportViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvUser, tvStatus, tvTitle, tvMeta, tvNote;
        private final LinearLayout layoutActions;
        private final Button btnApprove, btnRevision;

        ReportViewHolder(@NonNull View itemView) {
            super(itemView);
            tvUser = itemView.findViewById(R.id.tvReportUser);
            tvStatus = itemView.findViewById(R.id.tvReportStatus);
            tvTitle = itemView.findViewById(R.id.tvReportTodoTitle);
            tvMeta = itemView.findViewById(R.id.tvReportMeta);
            tvNote = itemView.findViewById(R.id.tvReportNote);
            layoutActions = itemView.findViewById(R.id.layoutReviewActions);
            btnApprove = itemView.findViewById(R.id.btnApprove);
            btnRevision = itemView.findViewById(R.id.btnRevision);
        }

        void bind(TodoReport r) {
            tvUser.setText("Karyawan: " + r.getUserNama());
            tvTitle.setText(r.getTodoJudul());
            String lateTag = r.isLate() ? " (TERLAMBAT)" : "";
            tvMeta.setText(r.getTodoKategori().toUpperCase(Locale.ROOT) + " | Dilaporkan: " + r.getReportedAt() + lateTag);
            tvNote.setText("Laporan: " + r.getCatatanLaporan());

            String status = r.getStatusReview();
            tvStatus.setText(status.toUpperCase(Locale.ROOT));
            if ("approved".equals(status)) {
                tvStatus.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.status_approved));
                layoutActions.setVisibility(View.GONE);
            } else if ("revision".equals(status)) {
                tvStatus.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.status_revision));
                layoutActions.setVisibility(View.GONE);
            } else {
                tvStatus.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.status_reported));
                layoutActions.setVisibility(View.VISIBLE);
            }

            btnApprove.setOnClickListener(v -> listener.onApprove(r));
            btnRevision.setOnClickListener(v -> listener.onRevision(r));
        }
    }
}
