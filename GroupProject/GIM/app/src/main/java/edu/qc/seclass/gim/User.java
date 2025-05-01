package edu.qc.seclass.gim;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity(tableName = "user")
public class User {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "user_id")
    private int user_id;
    @ColumnInfo(name = "username")
    private String username;
    @ColumnInfo(name = "password")
    private String password;
    private boolean existingUser;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.existingUser = true;
    }

    public User() {
        this.username = "";
        this.password = "";
        this.existingUser = true;
    }

    public int getUserId() {
        return this.user_id;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isUser() {
        return this.existingUser;
    }

    //public  searchProduct(string search) {
    //}
}
