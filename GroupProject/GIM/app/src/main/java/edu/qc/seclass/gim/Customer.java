package edu.qc.seclass.gim;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Customer extends User {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "customer_id")
    private int customerId;

    public Customer(String username, String hashedPassword, String salt){
        super(username, hashedPassword, salt);
    }

    public int getCustomerId() { 
        return this.customerId; 
    }

    public void setCustomerId(int customerId) { 
        this.customerId = customerId; 
    }
}
