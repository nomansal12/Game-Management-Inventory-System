package edu.qc.seclass.gim;

import static androidx.room.ForeignKey.CASCADE;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(tableName = "employee",
        foreignKeys = {
                @ForeignKey(entity = User.class,
                            parentColumns = "user_id",
                            childColumns = "user_id",
                            onUpdate = CASCADE,
                            onDelete = CASCADE
                )
        })
public class Employee extends User {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "employee_id")
    private int employee_id;

    @ColumnInfo(name = "user_id")
    private int user_id;

    public Employee(String username, String password) {
        super(username, password);
    public Employee(String username, String hashedPassword, String salt) {
        super(username, hashedPassword, salt);
    }
}
