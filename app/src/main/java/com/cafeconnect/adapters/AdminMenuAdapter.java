package com.cafeconnect.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.cafeconnect.R;
import com.cafeconnect.models.MenuItem;

import java.util.List;

public class AdminMenuAdapter extends RecyclerView.Adapter<AdminMenuAdapter.AdminMenuViewHolder> {

    public interface OnAdminActionListener {
        void onEdit(MenuItem item);
        void onDelete(MenuItem item);
    }

    private final Context context;
    private List<MenuItem> items;
    private final OnAdminActionListener listener;

    public AdminMenuAdapter(Context context, List<MenuItem> items, OnAdminActionListener listener) {
        this.context = context;
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AdminMenuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_admin_menu, parent, false);
        return new AdminMenuViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull AdminMenuViewHolder holder, int position) {
        MenuItem item = items.get(position);
        holder.tvEmoji.setText(item.getEmoji());
        holder.tvName.setText(item.getName());
        holder.tvMeta.setText(capitalize(item.getCategory()) + " · KSh " + item.getPrice() + " · ✅ In Stock");
        holder.btnEdit.setOnClickListener(v -> listener.onEdit(item));
        holder.btnDelete.setOnClickListener(v -> {
            items.remove(position);
            notifyItemRemoved(position);
            listener.onDelete(item);
        });
    }

    @Override
    public int getItemCount() { return items.size(); }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    static class AdminMenuViewHolder extends RecyclerView.ViewHolder {
        TextView tvEmoji, tvName, tvMeta;
        Button btnEdit, btnDelete;

        AdminMenuViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEmoji   = itemView.findViewById(R.id.tvEmoji);
            tvName    = itemView.findViewById(R.id.tvName);
            tvMeta    = itemView.findViewById(R.id.tvMeta);
            btnEdit   = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
