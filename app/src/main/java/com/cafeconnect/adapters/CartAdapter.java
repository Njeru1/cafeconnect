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
import com.cafeconnect.models.CartItem;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    public interface OnQtyChangeListener {
        void onIncrease(int menuItemId);
        void onDecrease(int menuItemId);
    }

    private final Context context;
    private final List<CartItem> cartItems;
    private final OnQtyChangeListener listener;

    public CartAdapter(Context context, List<CartItem> cartItems, OnQtyChangeListener listener) {
        this.context = context;
        this.cartItems = cartItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItem ci = cartItems.get(position);
        holder.tvEmoji.setText(ci.getMenuItem().getEmoji());
        holder.tvName.setText(ci.getMenuItem().getName());
        holder.tvPrice.setText("KSh " + ci.getMenuItem().getPrice() + " each");
        holder.tvQty.setText(String.valueOf(ci.getQuantity()));

        holder.btnMinus.setOnClickListener(v -> {
            listener.onDecrease(ci.getMenuItem().getId());
        });
        holder.btnPlus.setOnClickListener(v -> {
            listener.onIncrease(ci.getMenuItem().getId());
        });
    }

    @Override
    public int getItemCount() { return cartItems.size(); }

    static class CartViewHolder extends RecyclerView.ViewHolder {
        TextView tvEmoji, tvName, tvPrice, tvQty;
        Button btnMinus, btnPlus;

        CartViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEmoji  = itemView.findViewById(R.id.tvEmoji);
            tvName   = itemView.findViewById(R.id.tvName);
            tvPrice  = itemView.findViewById(R.id.tvPrice);
            tvQty    = itemView.findViewById(R.id.tvQty);
            btnMinus = itemView.findViewById(R.id.btnMinus);
            btnPlus  = itemView.findViewById(R.id.btnPlus);
        }
    }
}
