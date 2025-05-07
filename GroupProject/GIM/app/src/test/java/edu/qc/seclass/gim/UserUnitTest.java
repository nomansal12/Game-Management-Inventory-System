package edu.qc.seclass.gim;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class UserUnitTest {
    private User testUser1;
    private User testUser2;

    @Before
    public void setUp() {
     //   testUser1 = new User("Test", "TestPassword");
      //  testUser2 = new User();
    }

    @After
    public void tearDown() {
        testUser1 = null;
        testUser2 = null;
    }

    /*
    @Test
    public void getId() {
        assertTrue(testUser1.getId() >= 0);
        assertTrue(testUser2.getId() >= 0);
    }*/

    @Test
    public void getUsername() {
        assertEquals("Test", testUser1.getUsername());
        assertEquals("", testUser2.getUsername());
    }

    @Test
    public void setUsername() {
        testUser1.setUsername("Tom");
        testUser2.setUsername("Jerry");
        assertEquals("Tom", testUser1.getUsername());
        assertEquals("Jerry", testUser2.getUsername());
    }

    @Test
    public void getPassword() {
       // assertEquals("TestPassword", testUser1.getPassword());
        //assertEquals("", testUser2.getPassword());
    }

    @Test
    public void setPassword() {
       // testUser1.setPassword("king0fDaH1ll");
      //  testUser2.setPassword("xx!ripXX32!");
     //   assertEquals("king0fDaH1ll", testUser1.getPassword());
     //   assertEquals("xx!ripXX32!", testUser2.getPassword());
    }
}