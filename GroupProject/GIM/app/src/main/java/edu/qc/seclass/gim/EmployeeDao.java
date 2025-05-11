package edu.qc.seclass.gim;

import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

public interface EmployeeDao {
    void insert(Employee customer);

    @Insert
    void insertAll(List<Employee> employees);

    @Query("SELECT * FROM Employee")
    List<Customer> getAllEmployees();

    @Query("SELECT * FROM Employee WHERE employee_id = :employeeId")
    Customer getEmployeeById(int employeeId);

    @Query("SELECT * FROM Employee WHERE username = :username")
    Customer getEmployeeByUsername(String username);

    @Delete
    void delete(Employee user);
}
