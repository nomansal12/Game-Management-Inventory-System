package edu.qc.seclass.gim;

import androidx.room.ColumnInfo;

public class User {
    @ColumnInfo(name = "username")
    private String username;

    @ColumnInfo(name = "hashedPassword")
    private String hashedPassword;

    @ColumnInfo(name = "salt")
    private String salt;


    public User(String username, String hashedPassword, String salt) {
        this.salt = salt;
        this.username = username;
        this.hashedPassword = hashedPassword;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getHashedPassword() {
        return this.hashedPassword;
    }

    public void setHashedPassword(String hashedPassword) {
        this.hashedPassword = hashedPassword;
    }

    public String getSalt() {
        return this.salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }
}
