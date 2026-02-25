package com.cafeconnect.models;

public class MenuItem {
    private int id;
    private String name;
    private String description;
    private int price;       // KSh
    private String emoji;
    private String category; // breakfast, lunch, drinks, snacks

    public MenuItem(int id, String name, String description, int price, String emoji, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.emoji = emoji;
        this.category = category;
    }

    public int getId()          { return id; }
    public String getName()     { return name; }
    public String getDescription() { return description; }
    public int getPrice()       { return price; }
    public String getEmoji()    { return emoji; }
    public String getCategory() { return category; }

    public void setName(String name)               { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(int price)                { this.price = price; }
}
