package com.example.todolist.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.todolist.R;
import com.example.todolist.model.User;
import java.util.ArrayList;
import java.util.List;

public class UserAdminAdapter extends RecyclerView.Adapter<UserAdminAdapter.UserViewHolder> {

    public interface UserConfirmListener {
        void onConfirm(User user, String action);
    }

    private final List<User> items = new ArrayList<>();
    private final UserConfirmListener listener;

    public UserAdminAdapter(UserConfirmListener listener) {
        this.listener = listener;
    }

    public void setItems(List<User> list) {
        items.clear();
        if (list != null) items.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_user_confirm, parent, false);
        return new UserViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class UserViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvName, tvEmail, tvRoleStatus;
        private final LinearLayout layoutActions;
        private final Button btnReject, btnApprove;

        UserViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvUserName);
            tvEmail = itemView.findViewById(R.id.tvUserEmail);
            tvRoleStatus = itemView.findViewById(R.id.tvUserRoleStatus);
            layoutActions = itemView.findViewById(R.id.layoutConfirmActions);
            btnReject = itemView.findViewById(R.id.btnReject);
            btnApprove = itemView.findViewById(R.id.btnApproveAdmin);
        }

        void bind(User u) {
            tvName.setText(u.getNama());
            tvEmail.setText(u.getEmail());
            tvRoleStatus.setText("Role: " + u.getRole().toUpperCase() + " | Pengajuan Admin: " + u.getAdminRequestStatus());

            boolean canConfirm = "user".equals(u.getRole());
            layoutActions.setVisibility(canConfirm ? View.VISIBLE : View.GONE);
            btnReject.setVisibility("pending".equals(u.getAdminRequestStatus()) ? View.VISIBLE : View.GONE);

            btnApprove.setOnClickListener(v -> listener.onConfirm(u, "approve"));
            btnReject.setOnClickListener(v -> listener.onConfirm(u, "reject"));
        }
    }
}
