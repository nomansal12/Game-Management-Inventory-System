package edu.qc.seclass.gim;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import edu.qc.seclass.gim.CartItem;

@Dao
public interface CartItemDao {
    @Query("SELECT * FROM cart_items WHERE user_id = :userId")
    CartItem getCartItem(int userId);

    @Query("SELECT * FROM cart_items WHERE user_id = :userId")
    List<CartItem> getCartItemsByUserId(int userId);

    @Insert
    void insertCartItem(CartItem cartItem);

    @Update
    void updateCartItem(CartItem cartItem);

    @Delete
    void deleteCartItem(CartItem cartItem);

    @Query("DELETE FROM cart_items WHERE user_id = :userId")
    void deleteCartItemsByUserId(int userId);
}