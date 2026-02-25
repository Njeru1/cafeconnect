package com.cafeconnect.models;

public class Cafe {
    private String name;
    private String emoji;
    private String distance;
    private String time;
    private float rating;

    public Cafe(String name, String emoji, String distance, String time, float rating) {
        this.name = name;
        this.emoji = emoji;
        this.distance = distance;
        this.time = time;
        this.rating = rating;
    }

    public String getName()     { return name; }
    public String getEmoji()    { return emoji; }
    public String getDistance() { return distance; }
    public String getTime()     { return time; }
    public float getRating()    { return rating; }
}
