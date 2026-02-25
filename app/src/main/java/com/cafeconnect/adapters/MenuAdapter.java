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

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.MenuViewHolder> {

    public interface OnAddToCartListener {
        void onAddToCart(MenuItem item);
    }

    private final Context context;
    private List<MenuItem> menuItems;
    private final OnAddToCartListener listener;

    public MenuAdapter(Context context, List<MenuItem> menuItems, OnAddToCartListener listener) {
        this.context = context;
        this.menuItems = menuItems;
        this.listener = listener;
    }

    public void updateItems(List<MenuItem> newItems) {
        this.menuItems = newItems;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MenuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_menu, parent, false);
        return new MenuViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuViewHolder holder, int position) {
        MenuItem item = menuItems.get(position);
        holder.tvEmoji.setText(item.getEmoji());
        holder.tvName.setText(item.getName());
        holder.tvDesc.setText(item.getDescription());
        holder.tvPrice.setText("KSh " + item.getPrice());
        holder.btnAdd.setOnClickListener(v -> listener.onAddToCart(item));
        holder.itemView.setOnClickListener(v -> listener.onAddToCart(item));
    }

    @Override
    public int getItemCount() { return menuItems.size(); }

    static class MenuViewHolder extends RecyclerView.ViewHolder {
        TextView tvEmoji, tvName, tvDesc, tvPrice;
        Button btnAdd;

        MenuViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEmoji = itemView.findViewById(R.id.tvEmoji);
            tvName  = itemView.findViewById(R.id.tvName);
            tvDesc  = itemView.findViewById(R.id.tvDesc);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            btnAdd  = itemView.findViewById(R.id.btnAdd);
        }
    }
}
