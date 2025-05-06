package edu.qc.seclass.gim;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface CustomerDao {

    @Insert
    void insert(User user);

    @Insert
    void insertAll(List<User> users);

    @Query("SELECT * FROM User")
    List<User> getAllUsers();

    @Query("SELECT * FROM User WHERE user_id = :userId")
    User getUserById(int userId);

    @Query("SELECT * FROM User WHERE username = :username")
    User getUserByUsername(String username);

    @Delete
    void delete(User user);
}