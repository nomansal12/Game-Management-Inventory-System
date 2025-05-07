package edu.qc.seclass.gim;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "cart_items") // Changed tableName to "cart_items"
public class CartItem {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "cartItemId")
    public int cartItemId;

    @ColumnInfo(name = "user_id") // Changed columnName to "user_id"
    public int userId;

    @ColumnInfo(name = "product_id")  // Changed columnName to "product_id"
    public int productId;

    @ColumnInfo(name = "quantity")
    public int quantity;
}