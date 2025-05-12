package edu.qc.seclass.gim; // Your package name

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

// You need to tell Room that CartItem is an entity
@Entity(tableName = "cart_items",
        // foreignKeys is a parameter of the @Entity annotation
        foreignKeys = {
                @ForeignKey(
                        entity = Video.class, // This Video.class must be an @Entity
                        parentColumns = "video_id", // The primary key column name in Video.class is videoId
                        childColumns = "gameId", // The column name in THIS (CartItem) class
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = Customer.class, // This Video.class must be an @Entity
                        parentColumns = "customer_id", // The primary key column name in Video.class is videoId
                        childColumns = "customer_id", // The column name in THIS (CartItem) class
                        onDelete = ForeignKey.CASCADE
                )
        }
)
public class CartItem {

    @PrimaryKey(autoGenerate = true) // Unique ID for each cart item entry
    @ColumnInfo(name = "cartItemId")
    private long cartItemId;

    @ColumnInfo(name = "gameId") // Foreign key to Video, changed to gameId
    private long gameId; // Changed to long to match Video's primary key type

    @ColumnInfo(name = "customer_id")
    private long customerId;

    @ColumnInfo(name = "quantity")
    private int quantity;

    // No-arg constructor for Room
    public CartItem() {}

    public CartItem(long gameId, int quantity, long customerId) {
        this.gameId = gameId;
        this.quantity = quantity;
        this.customerId = customerId;
    }

    // Getters and Setters for all fields
    public long getCartItemId() { return cartItemId; }
    public void setCartItemId(long cartItemId) { this.cartItemId = cartItemId; }

    public long getGameId() { return gameId; }
    public void setGameId(long gameId) { this.gameId = gameId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(long customerId) {
        this.customerId = customerId;
    }

    // Method to calculate the total price of the cart item
    public double getItemTotal(Video video) {
        if (video != null) {
            return video.getPrice() * quantity;

        }
        return 0.0; // Or handle the null case as appropriate for your application
    }
}
