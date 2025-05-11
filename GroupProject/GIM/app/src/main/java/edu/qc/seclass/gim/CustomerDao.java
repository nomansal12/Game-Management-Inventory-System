package edu.qc.seclass.gim;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface CustomerDao {

    @Insert
    void insert(Customer customer);

    @Insert
    void insertAll(List<Customer> customers);

    @Query("SELECT * FROM Customer")
    List<Customer> getAllCustomers();

    @Query("SELECT * FROM Customer WHERE customer_id = :customerId")
    Customer getCustomerById(int customerId);

    @Query("SELECT * FROM Customer WHERE username = :username")
    Customer getCustomerByUsername(String username);


    @Delete
    void delete(Customer user);

    // New Query: Get customer_id by username
    @Query("SELECT customer_id FROM Customer WHERE username = :username")
    int getCustomerIdByUsername(String username);
}