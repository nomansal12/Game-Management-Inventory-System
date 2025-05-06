package edu.qc.seclass.gim;

import static androidx.room.ForeignKey.CASCADE;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Employee")
public class Employee extends User {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "employee_id")
    private int employeeId;

    public Employee(String username, String hashedPassword, String salt) {
        super(username, hashedPassword, salt);
    }

    public int getEmployeeId() { return this.employeeId; }

    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }
}
