package edu.qc.seclass.gim;

import androidx.room.Embedded;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Game{

    private int gameId;

    @Embedded
    private Product product;

    private String genre;
    private String ageRating;
    private String multiplayer;
    private String difficulty;
    private String averagePlayLength;

    // Default constructor
    public Game() {
        this.product = new Product(); // Initialize the embedded Product
    }

    public Game(String sku, String name, String brand, Double price, String description, String image, int stock, String genre, String age_rating, String multiplayer, String difficulty, String average_play_length) {
        this.product = new Product(); // Initialize the embedded Product
    }


    // Constructor with all fields
    public Game(String sku, String name, String brand, double price, String description, String image, int stock, String genre, String ageRating, String multiplayer, String difficulty, String averagePlayLength) {
        this.product = new Product(sku, name, brand, price, description, image, stock);

        this.genre = genre;
        this.ageRating = ageRating;
        this.multiplayer = multiplayer;
        this.difficulty = difficulty;
        this.averagePlayLength = averagePlayLength;
    }

    // Getter for the embedded Product
    public Product getProduct() {
        return product;
    }

    public void setGameId(int gameId)
    {
        this.gameId = gameId;
    }
    public int getGameId() {
        return gameId;
    }
    public String getSku()
    {
        return product.getSku();
    }
    public void setSku(String sku)
    {

        this.product.setSku(sku);
    }

    public String getName()
    {
        return product.getName();
    }

    public void setName(String name)
    {
        this.product.setName(name);

    }

    public String getBrand()
    {
        return product.getBrand();
    }

    public void setBrand(String brand){
        this.product.setBrand(brand);

    }

    public double getPrice()
    {
        return product.getPrice();
    }

    public void setPrice(double price){
        this.product.setPrice(price);
    }

    public String getDescription()
    {
        return product.getDescription();
    }

    public void setDescription(String description){
        product.setDescription(description);
    }

    // Setters for the embedded Product (if needed)
    public void setProduct(Product product) {
        this.product = product;
    }

   public String getImage()
   {
       return product.getImage();

   }

   public void setImage(String image){
        product.setImage(image);
   }

   public int getStock()
   {
       return product.getStock();
   }

   public void setStock(int stock)
   {
       product.setStock(stock);
   }




    // Getters and setters for the additional game-specific properties
    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getAgeRating() {
        return ageRating;
    }

    public void setAgeRating(String ageRating) {
        this.ageRating = ageRating;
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


    public String getAveragePlayLength() {
        return averagePlayLength;
    }

    public void setAveragePlayLength(String averagePlayLength) {
        this.averagePlayLength = averagePlayLength;
    }

}