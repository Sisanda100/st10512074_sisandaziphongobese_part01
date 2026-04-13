/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.prog5121part01;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class PROG5121PART01Test {
    
    public PROG5121PART01Test() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of checkUsername method, of class PROG5121PART01.
     */
    @Test
    public void testCheckUsername() {
        System.out.println("checkUsername");
        String Username = "ky1_1";
        boolean expResult = true;
        boolean result = PROG5121PART01.checkUsername(Username);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of checkPasswordComplexity method, of class PROG5121PART01.
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println ("checkPasswordComplexity");
        String Password = "Ch&&sec@ke99";
        boolean expResult = false;
        boolean result = PROG5121PART01.checkPasswordComplexity(Password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of checkPhoneNumber method, of class PROG5121PART01.
     */
    @Test
    public void testCheckPhoneNumber() {
        System.out.println("checkPhoneNumber");
        String PhoneNumber = "+27602011967";
        boolean expResult = false;
        boolean result = PROG5121PART01.checkPhoneNumber(PhoneNumber);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
      //  fail("The test case is a prototype.");
    }

    /**
     * Test of registerUser method, of class PROG5121PART01.
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        String Username = "kyl_1";
        String Password = "^(?=.[A-Z])(?=.\\d)(?=.*[@#$%^&+=!]).{8,}$";
        String expResult = "Username or Password sucessfully captured. User registered!";
        String result = PROG5121PART01.registerUser(Username, Password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
      //  fail("The test case is a prototype.");
    }

    /**
     * Test of loginUser method, of class PROG5121PART01.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String Username = "kyl_1";
        String Password = "^(?=.[A-Z])(?=.\\d)(?=.*[@#$%^&+=!]).{8,}$";
        String storedUsername = "kyl_1";
        String storedPassword = "^(?=.[A-Z])(?=.\\d)(?=.*[@#$%^&+=!]).{8,}$";
        boolean expResult = true;
        boolean result = PROG5121PART01.loginUser(Username, Password, storedUsername, storedPassword);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of returnLoginStatus method, of class PROG5121PART01.
     */
    @Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        boolean status = false;
        String expResult = "Username or Password incorrect,please try again.";
        String result = PROG5121PART01.returnLoginStatus(status);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
      //  fail("The test case is a prototype.");
    }

    /**
     * Test of main method, of class PROG5121PART01.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        PROG5121PART01.main(args);
        // TODO review the generated test code and remove the default call to fail.
      //  fail("The test case is a prototype.");
    }
    
}
