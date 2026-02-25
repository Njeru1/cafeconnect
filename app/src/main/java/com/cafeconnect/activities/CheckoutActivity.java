package com.cafeconnect.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.cafeconnect.R;
import com.cafeconnect.models.CartManager;

public class CheckoutActivity extends AppCompatActivity {

    private static final int DELIVERY_FEE = 50;
    private static final int SERVICE_FEE  = 20;

    private EditText etAddress, etCardNumber, etExpiry, etCvv;
    private LinearLayout optDelivery, optPickup;
    private boolean isDelivery = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        etAddress    = findViewById(R.id.etAddress);
        etCardNumber = findViewById(R.id.etCardNumber);
        etExpiry     = findViewById(R.id.etExpiry);
        etCvv        = findViewById(R.id.etCvv);
        optDelivery  = findViewById(R.id.optDelivery);
        optPickup    = findViewById(R.id.optPickup);

        // Back button
        TextView tvBack = findViewById(R.id.tvBack);
        tvBack.setOnClickListener(v -> finish());

        // Delivery option toggle
        optDelivery.setOnClickListener(v -> {
            isDelivery = true;
            optDelivery.setSelected(true);
            optPickup.setSelected(false);
        });
        optPickup.setOnClickListener(v -> {
            isDelivery = false;
            optPickup.setSelected(true);
            optDelivery.setSelected(false);
            etAddress.setEnabled(false);
            etAddress.setHint("Pickup at the café");
        });

        // Populate totals
        int subtotal = CartManager.getInstance().getTotal();
        int total    = subtotal + DELIVERY_FEE + SERVICE_FEE;
        ((TextView) findViewById(R.id.tvCoSubtotal)).setText("KSh " + subtotal);
        ((TextView) findViewById(R.id.tvCoTotal)).setText("KSh " + total);

        // Place order
        MaterialButton btnPlaceOrder = findViewById(R.id.btnPlaceOrder);
        btnPlaceOrder.setOnClickListener(v -> attemptPlaceOrder());
    }

    private void attemptPlaceOrder() {
        // Validate
        if (isDelivery && TextUtils.isEmpty(etAddress.getText().toString().trim())) {
            Toast.makeText(this, "Please enter a delivery address", Toast.LENGTH_SHORT).show();
            return;
        }
        String card = etCardNumber.getText().toString().replaceAll("\\s", "");
        if (card.length() < 12) {
            Toast.makeText(this, "Please enter a valid card number", Toast.LENGTH_SHORT).show();
            return;
        }
        if (TextUtils.isEmpty(etExpiry.getText().toString().trim())) {
            Toast.makeText(this, "Please enter card expiry date", Toast.LENGTH_SHORT).show();
            return;
        }
        if (TextUtils.isEmpty(etCvv.getText().toString().trim())) {
            Toast.makeText(this, "Please enter CVV", Toast.LENGTH_SHORT).show();
            return;
        }

        // Clear cart and go to success screen
        CartManager.getInstance().clear();
        startActivity(new Intent(this, OrderSuccessActivity.class));
        // Clear the back stack so user can't go back to checkout
        finishAffinity();
        startActivity(new Intent(this, HomeActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP));
        startActivity(new Intent(this, OrderSuccessActivity.class));
    }
}
