package edu.qc.seclass.gim;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class UserUnitTest {
    private User testUser;

    @Before
    public void setUp() {
        try {
            String encodedSalt = PasswordSaltGenerator.generateSalt();
            byte[] hashedPasswordBytes = PasswordSaltGenerator.hashPasswordWithSalt(, encodedSalt);
            String encodedHashedPassword = Base64.getEncoder().encodeToString(hashedPasswordBytes);
            testUser = new User("theo", encodedHashedPassword, encodedSalt);
        } catch (NoSuchAlgorithmException e) {
            System.err.println("Error: SHA-256 algorithm not available.");
            e.printStackTrace();
        }
    }

    @After
    public void tearDown() {
        testUser = null;
    }


    @Test
    public void getUsername() {
        assertEquals("theo", testUser.getUsername());
    }

    @Test
    public void setUsername() {
        testUser.setUsername("Tom");
        assertEquals("Tom", testUser.getUsername());
    }

    @Test
    public void getHashedPassword() {
        assertEquals("XXhackerXX", testUser.getHashedPassword());
    }

    @Test
    public void setPassword() {
        testUser1.setPassword("king0fDaH1ll");
        testUser2.setPassword("xx!ripXX32!");
        assertEquals("king0fDaH1ll", testUser1.getPassword());
        assertEquals("xx!ripXX32!", testUser2.getPassword());
    }
}