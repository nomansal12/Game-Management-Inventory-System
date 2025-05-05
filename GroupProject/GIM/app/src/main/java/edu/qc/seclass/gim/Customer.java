package edu.qc.seclass.gim;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "customers")
public class Customer extends User {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "customer_id") // Explicitly name the column
    private int id; // Inherited from User
    @ColumnInfo(name = "wallet_balance") // Explicitly name the column
    private Double wallet;

    @ColumnInfo(name = "shopping_cart")
    private Product[] cart;

    private String hashedPassword; // Added hashedPassword
    private String salt; // Added salt

    public Customer(int id, String username, String password, Double wallet, Product[] cart,String hashedPassword, String salt) {
        super( username,hashedPassword,salt);
        this.wallet = wallet;
        this.cart = cart;

    }

    public Double getWallet() {
        return wallet;
    }

    public void setWallet(Double wallet) {
        this.wallet = wallet;
    }

    public Product[] getCart() {
        return cart;
    }

    public void setCart(Product[] cart) {
        this.cart = cart;
    }

    public int getId() { // Override to ensure Room uses the correct getter for the primary key
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
