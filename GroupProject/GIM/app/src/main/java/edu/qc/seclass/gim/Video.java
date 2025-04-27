package edu.qc.seclass.gim;

public class Video extends Game {
    private String format;
    private String platform;
    private String multiplayer_type;
    private String esrb_rating;
    private String publisher;
    private String developer;
    private String condition;
    private String edition;

    public Video(int id, String sku, String name, String brand, Double price, String description, String image, int stock, String genre, String age_rating, String multiplayer, String difficulty, String average_play_length, String format, String platform, String multiplayer_type, String esrb_rating, String publisher, String developer, String condition, String edition) {
        super(id, sku, name, brand, price, description, image, stock, genre, age_rating, multiplayer, difficulty, average_play_length);
        this.format = format;
        this.platform = platform;
        this.multiplayer_type = multiplayer_type;
        this.esrb_rating = esrb_rating;
        this.publisher = publisher;
        this.developer = developer;
        this.condition = condition;
        this.edition = edition;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getMultiplayer_type() {
        return multiplayer_type;
    }

    public void setMultiplayer_type(String multiplayer_type) {
        this.multiplayer_type = multiplayer_type;
    }

    public String getEsrb_rating() {
        return esrb_rating;
    }

    public void setEsrb_rating(String esrb_rating) {
        this.esrb_rating = esrb_rating;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getDeveloper() {
        return developer;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getEdition() {
        return edition;
    }

    public void setEdition(String edition) {
        this.edition = edition;
    }
}
