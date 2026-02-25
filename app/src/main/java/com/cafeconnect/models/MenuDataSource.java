package com.cafeconnect.models;

import java.util.ArrayList;
import java.util.List;

/** Static mock data source for menu items and cafes. */
public class MenuDataSource {

    public static List<MenuItem> getAllMenuItems() {
        List<MenuItem> list = new ArrayList<>();
        list.add(new MenuItem(1,  "Fluffy Pancakes",    "With maple syrup & butter",    380, "🥞", "breakfast"));
        list.add(new MenuItem(2,  "Avocado Toast",      "Sourdough, cherry tomatoes",   320, "🥑", "breakfast"));
        list.add(new MenuItem(3,  "Full English",       "Eggs, bacon, toast, beans",    480, "🍳", "breakfast"));
        list.add(new MenuItem(4,  "Chicken Pilau",      "Aromatic spiced rice",         550, "🍗", "lunch"));
        list.add(new MenuItem(5,  "Veggie Burger",      "Grilled patty, fresh veg",     420, "🍔", "lunch"));
        list.add(new MenuItem(6,  "Beef Stew & Rice",   "Slow-cooked tender beef",      590, "🥩", "lunch"));
        list.add(new MenuItem(7,  "Fresh Mango Juice",  "100% natural mango",           180, "🥭", "drinks"));
        list.add(new MenuItem(8,  "Masala Chai",        "Spiced milk tea",              120, "☕", "drinks"));
        list.add(new MenuItem(9,  "Passion Smoothie",   "Passion, banana & yoghurt",    220, "🥤", "drinks"));
        list.add(new MenuItem(10, "Mandazi",            "Fried, golden, fluffy",         80, "🍩", "snacks"));
        list.add(new MenuItem(11, "Samosa (3 pcs)",     "Crispy beef filling",          150, "🥟", "snacks"));
        list.add(new MenuItem(12, "Bhajia",             "Potato fritters, chili sauce", 130, "🫓", "snacks"));
        return list;
    }

    public static List<Cafe> getCafes() {
        List<Cafe> list = new ArrayList<>();
        list.add(new Cafe("Morning Spot",   "🏡", "0.3 km", "15–25 min", 4.8f));
        list.add(new Cafe("Savanna Bites",  "🌿", "0.6 km", "20–30 min", 4.6f));
        list.add(new Cafe("Mama's Kitchen", "🍲", "1.1 km", "25–35 min", 4.9f));
        list.add(new Cafe("Roast & Go",     "☕", "0.8 km", "15–20 min", 4.7f));
        return list;
    }
}
