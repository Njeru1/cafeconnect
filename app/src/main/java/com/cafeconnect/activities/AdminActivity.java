package com.cafeconnect.activities;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.cafeconnect.R;
import com.cafeconnect.adapters.AdminMenuAdapter;
import com.cafeconnect.models.MenuItem;
import com.cafeconnect.models.MenuDataSource;

import java.util.List;

public class AdminActivity extends AppCompatActivity {

    private AdminMenuAdapter adminAdapter;
    private List<MenuItem> menuItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        menuItems = MenuDataSource.getAllMenuItems();

        // Logout
        TextView tvLogout = findViewById(R.id.tvLogout);
        tvLogout.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        // Admin menu RecyclerView
        RecyclerView rvAdminMenu = findViewById(R.id.rvAdminMenu);
        rvAdminMenu.setLayoutManager(new LinearLayoutManager(this));

        adminAdapter = new AdminMenuAdapter(this, menuItems, new AdminMenuAdapter.OnAdminActionListener() {
            @Override
            public void onEdit(MenuItem item) {
                showEditDialog(item);
            }

            @Override
            public void onDelete(MenuItem item) {
                Toast.makeText(AdminActivity.this,
                    "🗑 " + item.getName() + " removed from menu", Toast.LENGTH_SHORT).show();
            }
        });
        rvAdminMenu.setAdapter(adminAdapter);

        // Add item button
        MaterialButton btnAddItem = findViewById(R.id.btnAddItem);
        btnAddItem.setOnClickListener(v -> showAddItemDialog());
    }

    private void showEditDialog(MenuItem item) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit: " + item.getName());

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(60, 20, 60, 20);

        EditText etName = new EditText(this);
        etName.setText(item.getName());
        etName.setHint("Item name");
        layout.addView(etName);

        EditText etPrice = new EditText(this);
        etPrice.setText(String.valueOf(item.getPrice()));
        etPrice.setHint("Price (KSh)");
        etPrice.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        layout.addView(etPrice);

        builder.setView(layout);
        builder.setPositiveButton("Save", (dialog, which) -> {
            String newName = etName.getText().toString().trim();
            String newPriceStr = etPrice.getText().toString().trim();
            if (!newName.isEmpty()) item.setName(newName);
            if (!newPriceStr.isEmpty()) {
                try { item.setPrice(Integer.parseInt(newPriceStr)); } catch (NumberFormatException ignored) {}
            }
            adminAdapter.notifyDataSetChanged();
            Toast.makeText(this, "✅ " + item.getName() + " updated", Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showAddItemDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add New Menu Item");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(60, 20, 60, 20);

        EditText etName = new EditText(this);
        etName.setHint("Item name");
        layout.addView(etName);

        EditText etDesc = new EditText(this);
        etDesc.setHint("Description");
        layout.addView(etDesc);

        EditText etPrice = new EditText(this);
        etPrice.setHint("Price (KSh)");
        etPrice.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        layout.addView(etPrice);

        EditText etEmoji = new EditText(this);
        etEmoji.setHint("Emoji icon (e.g. 🍕)");
        layout.addView(etEmoji);

        builder.setView(layout);
        builder.setPositiveButton("Add", (dialog, which) -> {
            String name = etName.getText().toString().trim();
            String desc = etDesc.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();
            String emoji = etEmoji.getText().toString().trim();

            if (name.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Name and price are required", Toast.LENGTH_SHORT).show();
                return;
            }
            int price = 0;
            try { price = Integer.parseInt(priceStr); } catch (NumberFormatException ignored) {}

            int newId = menuItems.size() + 100;
            MenuItem newItem = new MenuItem(newId, name, desc, price,
                    emoji.isEmpty() ? "🍽" : emoji, "lunch");
            menuItems.add(newItem);
            adminAdapter.notifyItemInserted(menuItems.size() - 1);
            Toast.makeText(this, "✅ " + name + " added to menu", Toast.LENGTH_SHORT).show();
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}
