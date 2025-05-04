package edu.qc.seclass.gim;

public class Employee extends User {

    public Employee(String username, String hashedPassword, String salt) {
        super(username, hashedPassword, salt);
    }
}
