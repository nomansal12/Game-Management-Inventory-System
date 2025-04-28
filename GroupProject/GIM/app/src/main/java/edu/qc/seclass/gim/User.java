package edu.qc.seclass.gim;

public class User {
    private int id;
    private String username;
    private String password;
    private boolean existingUser;

    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.existingUser = true;
    }

    public User() {
        this.id = -1;
        this.username = "";
        this.password = "";
        this.existingUser = true;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isUser() {
        return existingUser;
    }

    //public  searchProduct(string search) {
    //}
}
