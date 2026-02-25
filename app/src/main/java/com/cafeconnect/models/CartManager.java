package com.cafeconnect.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Singleton that holds the active shopping cart across activities.
 */
public class CartManager {
    private static CartManager instance;
    private final List<CartItem> items = new ArrayList<>();

    private CartManager() {}

    public static CartManager getInstance() {
        if (instance == null) instance = new CartManager();
        return instance;
    }

    public List<CartItem> getItems() { return items; }

    public void addItem(MenuItem menuItem) {
        for (CartItem ci : items) {
            if (ci.getMenuItem().getId() == menuItem.getId()) {
                ci.setQuantity(ci.getQuantity() + 1);
                return;
            }
        }
        items.add(new CartItem(menuItem, 1));
    }

    public void increaseQty(int menuItemId) {
        for (CartItem ci : items) {
            if (ci.getMenuItem().getId() == menuItemId) {
                ci.setQuantity(ci.getQuantity() + 1);
                return;
            }
        }
    }

    public void decreaseQty(int menuItemId) {
        for (int i = 0; i < items.size(); i++) {
            CartItem ci = items.get(i);
            if (ci.getMenuItem().getId() == menuItemId) {
                if (ci.getQuantity() <= 1) {
                    items.remove(i);
                } else {
                    ci.setQuantity(ci.getQuantity() - 1);
                }
                return;
            }
        }
    }

    public int getTotal() {
        int total = 0;
        for (CartItem ci : items) total += ci.getLineTotal();
        return total;
    }

    public int getItemCount() {
        int count = 0;
        for (CartItem ci : items) count += ci.getQuantity();
        return count;
    }

    public void clear() { items.clear(); }
}
