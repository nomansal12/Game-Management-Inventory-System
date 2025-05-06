package edu.qc.seclass.gim;

public class Board extends Game {
    private String mechanics;
    private String subdomain;
    private String skillset;

    public Board(int id, String sku, String name, String brand, Double price, String description, String image, int stock, String genre, String age_rating, String multiplayer, String difficulty, String average_play_length, String mechanics, String subdomain, String skillset) {
        //super(id, sku, name, brand, price, description, image, stock, genre, age_rating, multiplayer, difficulty, average_play_length);
        this.mechanics = mechanics;
        this.subdomain = subdomain;
        this.skillset = skillset;
    }

    public String getMechanics() {
        return mechanics;
    }

    public void setMechanics(String mechanics) {
        this.mechanics = mechanics;
    }

    public String getSubdomain() {
        return subdomain;
    }

    public void setSubdomain(String subdomain) {
        this.subdomain = subdomain;
    }

    public String getSkillset() {
        return skillset;
    }

    public void setSkillset(String skillset) {
        this.skillset = skillset;
    }
}
