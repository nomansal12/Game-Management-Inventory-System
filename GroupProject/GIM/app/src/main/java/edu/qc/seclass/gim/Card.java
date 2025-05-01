package edu.qc.seclass.gim;

public class Card extends Game {
    private String card_type;
    private String size;

    public Card(int id, String sku, String name, String brand, Double price, String description, String image, int stock, String genre, String age_rating, String multiplayer, String difficulty, String average_play_length, String card_type, String size) {
        //super(id, sku, name, brand, price, description, image, stock, genre, age_rating, multiplayer, difficulty, average_play_length);
        this.card_type = card_type;
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getCard_type() {
        return card_type;
    }

    public void setCard_type(String card_type) {
        this.card_type = card_type;
    }
}
