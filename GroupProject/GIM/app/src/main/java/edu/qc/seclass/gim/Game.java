package edu.qc.seclass.gim;

public class Game extends Product {
    private String genre;
    private String age_rating;
    private String multiplayer;
    private String difficulty;
    private String average_play_length;

    public Game(int id, String sku, String name, String brand, Double price, String description, String image, int stock, String genre, String age_rating, String multiplayer, String difficulty, String average_play_length) {
        super(id, sku, name, brand, price, description, image, stock);
        this.genre = genre;
        this.age_rating = age_rating;
        this.multiplayer = multiplayer;
        this.difficulty = difficulty;
        this.average_play_length = average_play_length;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getAge_rating() {
        return age_rating;
    }

    public void setAge_rating(String age_rating) {
        this.age_rating = age_rating;
    }

    public String getMultiplayer() {
        return multiplayer;
    }

    public void setMultiplayer(String multiplayer) {
        this.multiplayer = multiplayer;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getAverage_play_length() {
        return average_play_length;
    }

    public void setAverage_play_length(String average_play_length) {
        this.average_play_length = average_play_length;
    }
}
