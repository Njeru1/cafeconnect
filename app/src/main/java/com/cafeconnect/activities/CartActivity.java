package com.cafeconnect.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.cafeconnect.R;
import com.cafeconnect.adapters.CartAdapter;
import com.cafeconnect.models.CartManager;

public class CartActivity extends AppCompatActivity {

    private CartAdapter cartAdapter;
    private TextView tvSubtotal, tvTotal, tvEmptyCart;
    private CardView cvSummary;
    private MaterialButton btnCheckout;
    private static final int DELIVERY_FEE = 50;
    private static final int SERVICE_FEE  = 20;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        tvSubtotal  = findViewById(R.id.tvSubtotal);
        tvTotal     = findViewById(R.id.tvTotal);
        tvEmptyCart = findViewById(R.id.tvEmptyCart);
        cvSummary   = findViewById(R.id.cvSummary);
        btnCheckout = findViewById(R.id.btnCheckout);

        // Back
        TextView tvBack = findViewById(R.id.tvBack);
        tvBack.setOnClickListener(v -> finish());

        // RecyclerView
        RecyclerView rvCart = findViewById(R.id.rvCartItems);
        rvCart.setLayoutManager(new LinearLayoutManager(this));

        cartAdapter = new CartAdapter(this, CartManager.getInstance().getItems(),
                new CartAdapter.OnQtyChangeListener() {
                    @Override
                    public void onIncrease(int menuItemId) {
                        CartManager.getInstance().increaseQty(menuItemId);
                        cartAdapter.notifyDataSetChanged();
                        updateSummary();
                    }

                    @Override
                    public void onDecrease(int menuItemId) {
                        CartManager.getInstance().decreaseQty(menuItemId);
                        cartAdapter.notifyDataSetChanged();
                        updateSummary();
                    }
                });
        rvCart.setAdapter(cartAdapter);

        // Checkout button
        btnCheckout.setOnClickListener(v ->
                startActivity(new Intent(this, CheckoutActivity.class)));

        updateSummary();
    }

    private void updateSummary() {
        int subtotal = CartManager.getInstance().getTotal();
        int total    = subtotal + DELIVERY_FEE + SERVICE_FEE;
        boolean hasItems = !CartManager.getInstance().getItems().isEmpty();

        tvEmptyCart.setVisibility(hasItems ? View.GONE  : View.VISIBLE);
        cvSummary  .setVisibility(hasItems ? View.VISIBLE : View.GONE);
        btnCheckout.setVisibility(hasItems ? View.VISIBLE : View.GONE);

        tvSubtotal.setText("KSh " + subtotal);
        tvTotal.setText("KSh " + total);
    }
}
