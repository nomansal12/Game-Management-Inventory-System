package edu.qc.seclass.gim;

import androidx.room.ColumnInfo;

public abstract class Game {

    @ColumnInfo(name = "sku")
    private String sku;

    @ColumnInfo(name = "name")
    private String name;

    @ColumnInfo(name = "brand")
    private String brand;

    @ColumnInfo(name = "price")
    private double price;

    @ColumnInfo(name = "description")
    private String description;

    @ColumnInfo(name = "image")
    private String image;

    @ColumnInfo(name = "stock")
    private int stock;

    @ColumnInfo(name = "genre")
    private String genre;

    @ColumnInfo(name = "age_rating")
    private String ageRating;

    @ColumnInfo(name = "multiplayer")
    private String multiplayer;

    @ColumnInfo(name = "difficulty")
    private String difficulty;

    @ColumnInfo(name = "average_play_length")
    private String averagePlayLength;

    public Game(String sku, String name, String brand, double price, String description, String image, int stock, String genre, String ageRating, String multiplayer, String difficulty, String averagePlayLength) {
        this.sku = sku;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.description = description;
        this.image = image;
        this.stock = stock;
        this.genre = genre;
        this.ageRating = ageRating;
        this.multiplayer = multiplayer;
        this.difficulty = difficulty;
        this.averagePlayLength = averagePlayLength;
    }

    public void setSku(String sku) { 
        this.sku = sku; 
    }

    public String getSku() { 
        return this.sku; 
    }

    public String getName() { 
        return this.name; 
    }

    public void setName(String name) { 
        this.name = name; 
    }

    public String getBrand() { 
        return this.brand; 
    }

    public void setBrand(String brand) { 
        this.brand = brand; 
    }

    public int getStock() { 
        return this.stock; 
    }

    public void setStock(int stock) { 
        this.stock = stock; 
    }

    public double getPrice() { 
        return this.price; 
    }

    public void setPrice(double price) { 
        this.price = price; 
    }

    public String getDescription() { 
        return this.description; 
    }

    public void setDescription(String description) { 
        this.description = description; 
    }

    public String getImage() { 
        return this. image; 
    }

    public void setImage(String image) { 
        this.image = image; 
    }

    public String getGenre() { 
        return this.genre; 
    }

    public void setGenre(String genre) { 
        this.genre = genre; 
    }

    public String getAgeRating() { 
        return this.ageRating; 
    }

    public void setAgeRating(String ageRating) { 
        this.ageRating = ageRating; 
    }

    public String getMultiplayer() { 
        return this.multiplayer; 
    }

    public void setMultiplayer(String multiplayer) { 
        this.multiplayer = multiplayer; 
    }

    public String getDifficulty() { 
        return this.difficulty; 
    }

    public void setDifficulty(String difficulty) { 
        this.difficulty = difficulty; 
    }

    public String getAveragePlayLength() { 
        return this.averagePlayLength; 
    }

    public void setAveragePlayLength(String averagePlayLength) { 
        this.averagePlayLength = averagePlayLength; 
    }

}