package com.cafeconnect.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cafeconnect.R;
import com.cafeconnect.adapters.MenuAdapter;
import com.cafeconnect.models.*;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private MenuAdapter menuAdapter;
    private List<MenuItem> allMenuItems;
    private TextView tvCartBadge;
    private String currentCategory = "all";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        allMenuItems = MenuDataSource.getAllMenuItems();
        tvCartBadge  = findViewById(R.id.tvCartBadge);

        setupGreeting();
        setupCafes();
        setupCategoryChips();
        setupMenuRecycler();
        setupNavigation();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartBadge();
    }

    private void setupGreeting() {
        TextView tvGreeting = findViewById(R.id.tvGreeting);
        String name = getIntent().getStringExtra("USER_NAME");
        if (name != null && !name.isEmpty()) {
            tvGreeting.setText("Good morning, " + name.split(" ")[0] + " 👋");
        }
    }

    private void setupCafes() {
        LinearLayout llCafes = findViewById(R.id.llCafes);
        List<Cafe> cafes = MenuDataSource.getCafes();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < cafes.size(); i++) {
            Cafe cafe = cafes.get(i);
            View v = inflater.inflate(R.layout.item_cafe, llCafes, false);
            ((TextView) v.findViewById(R.id.tvCafeEmoji)).setText(cafe.getEmoji());
            ((TextView) v.findViewById(R.id.tvCafeName)).setText(cafe.getName());
            ((TextView) v.findViewById(R.id.tvCafeMeta)).setText(cafe.getDistance() + " · " + cafe.getTime());
            ((TextView) v.findViewById(R.id.tvCafeRating)).setText("★ " + cafe.getRating());
            if (i == 0) v.setSelected(true);

            final View cafeView = v;
            v.setOnClickListener(click -> {
                for (int j = 0; j < llCafes.getChildCount(); j++) {
                    llCafes.getChildAt(j).setSelected(false);
                }
                cafeView.setSelected(true);
                Toast.makeText(this, "📍 " + cafe.getName() + " selected", Toast.LENGTH_SHORT).show();
            });

            llCafes.addView(v);
        }
    }

    private void setupCategoryChips() {
        LinearLayout llCats = findViewById(R.id.llCategories);
        LayoutInflater inflater = LayoutInflater.from(this);

        String[] categories = {"All", "🌅 Breakfast", "🍽 Lunch", "🥤 Drinks", "🍪 Snacks"};
        String[] keys       = {"all", "breakfast", "lunch", "drinks", "snacks"};

        for (int i = 0; i < categories.length; i++) {
            View chip = inflater.inflate(android.R.layout.simple_list_item_1, llCats, false);
            TextView tv = (TextView) chip;
            tv.setText(categories[i]);
            tv.setTextSize(13);
            tv.setTypeface(null, android.graphics.Typeface.BOLD);
            tv.setPadding(dpToPx(18), dpToPx(8), dpToPx(18), dpToPx(8));
            tv.setBackground(getDrawable(R.drawable.bg_chip));
            tv.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            ((LinearLayout.LayoutParams) tv.getLayoutParams()).setMarginEnd(dpToPx(10));

            if (i == 0) {
                tv.setSelected(true);
                tv.setTextColor(getColor(R.color.cream));
            } else {
                tv.setTextColor(getColor(R.color.text_muted));
            }

            final String catKey = keys[i];
            final int chipIdx = i;
            tv.setOnClickListener(v -> {
                currentCategory = catKey;
                filterMenu(catKey);
                // Update chip appearances
                for (int j = 0; j < llCats.getChildCount(); j++) {
                    TextView other = (TextView) llCats.getChildAt(j);
                    other.setSelected(j == chipIdx);
                    other.setTextColor(getColor(j == chipIdx ? R.color.cream : R.color.text_muted));
                }
            });

            llCats.addView(tv);
        }
    }

    private void setupMenuRecycler() {
        RecyclerView rvMenu = findViewById(R.id.rvMenu);
        rvMenu.setLayoutManager(new GridLayoutManager(this, 2));

        menuAdapter = new MenuAdapter(this, new ArrayList<>(allMenuItems), item -> {
            CartManager.getInstance().addItem(item);
            updateCartBadge();
            Toast.makeText(this, "🛒 " + item.getName() + " added!", Toast.LENGTH_SHORT).show();
        });
        rvMenu.setAdapter(menuAdapter);
    }

    private void filterMenu(String category) {
        List<MenuItem> filtered = new ArrayList<>();
        for (MenuItem item : allMenuItems) {
            if (category.equals("all") || item.getCategory().equals(category)) {
                filtered.add(item);
            }
        }
        menuAdapter.updateItems(filtered);
    }

    private void setupNavigation() {
        findViewById(R.id.navCart).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        findViewById(R.id.btnCart).setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        // navHome does nothing (already here)
        // navOrders and navProfile are stubs for extension
    }

    private void updateCartBadge() {
        int count = CartManager.getInstance().getItemCount();
        if (count > 0) {
            tvCartBadge.setVisibility(View.VISIBLE);
            tvCartBadge.setText(String.valueOf(count));
        } else {
            tvCartBadge.setVisibility(View.GONE);
        }
    }

    private int dpToPx(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}
