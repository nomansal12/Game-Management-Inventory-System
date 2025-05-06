package edu.qc.seclass.gim;

import androidx.room.ColumnInfo;
import androidx.room.Entity;

@Entity(tableName = "customers")
public class Customer extends User {
    @ColumnInfo(name = "wallet")
    private Double wallet;
    private Product[] cart;

    public Customer(String username, String password) {
        super(username, password);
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
}
