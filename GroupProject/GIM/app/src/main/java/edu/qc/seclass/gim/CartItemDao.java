package edu.qc.seclass.gim;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import edu.qc.seclass.gim.CartItem;

@Dao // This annotation marks the interface as a DAO
public interface CartItemDao {

    // Insert a single CartItem into the database
    @Insert(onConflict = OnConflictStrategy.REPLACE) // If a conflict occurs (e.g., primary key exists), replace the old item
    long insertCartItem(CartItem cartItem); // Returns the row ID of the inserted item

    // Insert multiple CartItems
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAllCartItems(List<CartItem> cartItems);

    // Update an existing CartItem in the database
    @Update
    int updateCartItem(CartItem cartItem); // Returns the number of rows updated

    // Delete a CartItem from the database
    @Delete
    int deleteCartItem(CartItem cartItem); // Returns the number of rows deleted

    // Query to get all CartItems
    @Query("SELECT * FROM cart_items") // SQL query to retrieve all entries from the 'cart_items' table
    List<CartItem> getAllCartItems();



    // Query to get cart items for a specific game ID
    @Query("SELECT * FROM cart_items WHERE gameId = :gameId")
    CartItem getCartItemByGameId(long gameId);

    // Query to get cart items for a specific game ID


    // Query to delete all cart items for a specific game ID
    @Query("DELETE FROM cart_items WHERE gameId = :gameId")
    int deleteCartItemsByGameId(String gameId);

    // New query to check if a gameId exists
    @Query("SELECT EXISTS(SELECT 1 FROM cart_items WHERE gameId = :gameId)")
    boolean doesGameIdExist(long gameId);

}