package edu.qc.seclass.gim;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "products")
public class Product {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private long id;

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
    private String image; // Could store the image URL or a path to a local resource

    @ColumnInfo(name = "stock")
    private int stock;

    // Default constructor (required by Room)
    @Ignore
    public Product() {
    }

    // Constructor with all fields (except id, which is auto-generated)
    public Product(String sku, String name, String brand, double price, String description, String image, int stock) {
        this.sku = sku;
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.description = description;
        this.image = image;
        this.stock = stock;
    }

    public void setSku(String sku)
    {
        this.sku = sku;
    }
    // Getters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }


    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {

        this.brand = brand;
    }


    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }



}