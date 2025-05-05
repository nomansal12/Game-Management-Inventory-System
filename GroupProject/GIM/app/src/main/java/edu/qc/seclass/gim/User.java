package edu.qc.seclass.gim;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "User")

public class User {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String username;
    // private String password;

    private String hashedPassword;
    private String salt;

    public User(String username, String hashedPassword, String salt) {

        this.username = username;
        this.hashedPassword = hashedPassword;
        this.salt = salt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }


    public String getHashedPassword() { return this.hashedPassword; }

    public String getSalt(String salt) { return this.salt; }

    public void setHashedPassword(String hashedPassword) { this.hashedPassword = hashedPassword; }

    public void setSalt(String salt) { this.salt = salt; }

    public String getSalt(){return salt; }


    //public searchProduct(string search) {
    //}
}
