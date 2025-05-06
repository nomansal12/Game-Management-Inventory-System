package edu.qc.seclass.gim;

import static androidx.room.ForeignKey.CASCADE;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "Customer")
public class Customer extends User {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "customer_id") // Explicitly name the column
    private int customerId;

    @ColumnInfo(name = "balance") // Explicitly name the column
    private Double balance;

    @Ignore
    private Game[] cart;

    public Customer(String username, String hashedPassword, String salt, Double balance) {
        super(username, hashedPassword, salt);
        this.balance = balance;
    }

    public int getCustomerId() { return this.customerId; }

    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public Double getBalance() { return this.balance; }

    public void setBalance(Double balance) { this.balance = balance; }

    public Game[] getCart() { return this.cart; }

    public void setCart(Game[] cart) { this.cart = cart; }
}
