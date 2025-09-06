package com.interview.challenge;

import jakarta.persistence.Id;
import org.json.JSONObject;

import java.time.LocalDate;

public class Item {

    @Id
    String id;
    String title;
    String description;
    Category category;
    String image;
    LocalDate date;
    JSONObject json;

    @Override
    public String toString() {
        return "Item{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", category=" + category +
                ", image='" + image + '\'' +
                ", date=" + date +
                ", json=" + json +
                '}';
    }

    public Item(String id, String title, String description, Category category, String image, LocalDate date, JSONObject json) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.image = image;
        this.date = date;
        this.json = json;
    }
}
