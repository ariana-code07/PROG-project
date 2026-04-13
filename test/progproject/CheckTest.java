/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package progproject;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author me
 */
public class CheckTest {
    
    public CheckTest() {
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
     * Test of checkusername method, of class Check.
     */
    @Test
    public void testCheckusername() {
        System.out.println("checkusername");
        String username = "";
        Check instance = new Check();
        boolean expResult = false;
        boolean result = instance.checkusername(username);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkpasswordcomplexity method, of class Check.
     */
    @Test
    public void testCheckpasswordcomplexity() {
        System.out.println("checkpasswordcomplexity");
        String password = "";
        Check instance = new Check();
        boolean expResult = false;
        boolean result = instance.checkpasswordcomplexity(password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkcellphonenumber method, of class Check.
     */
    @Test
    public void testCheckcellphonenumber() {
        System.out.println("checkcellphonenumber");
        String cellphonenumber = "";
        Check instance = new Check();
        boolean expResult = false;
        boolean result = instance.checkcellphonenumber(cellphonenumber);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of registeruser method, of class Check.
     */
    @Test
    public void testRegisteruser() {
        System.out.println("registeruser");
        Check instance = new Check();
        instance.registeruser();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of userlogin method, of class Check.
     */
    @Test
    public void testUserlogin() {
        System.out.println("userlogin");
        Check instance = new Check();
        boolean expResult = false;
        boolean result = instance.userlogin();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
