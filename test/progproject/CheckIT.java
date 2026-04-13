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
 * @author Student
 */
public class CheckIT {
    
    public CheckIT() {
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
    public void testCheckusernameTrue() {
        System.out.println("checkusername");
        String username = "kyl_1";
        Check instance = new Check();
        boolean expResult = true;
        boolean result = instance.checkusername(username);
        assertEquals(expResult, result);
        
    }
 @Test
    public void testCheckusernameFalse() {
        System.out.println("checkusername");
        String username = "kyle!!!!!!!";
        Check instance = new Check();
        boolean expResult = false;
        boolean result = instance.checkusername(username);
        assertEquals(expResult, result);
        
    }

    /**
     * Test of checkpasswordcomplexity method, of class Check.
     */
    @Test
    public void testCheckpasswordcomplexityTrue() {
        System.out.println("checkpasswordcomplexity");
        String password = "Ch&&sec@ke99!";
        Check instance = new Check();
        boolean expResult = true;
        boolean result = instance.checkpasswordcomplexity(password);
        assertEquals(expResult, result);
  
    }
 @Test
    public void testCheckpasswordcomplexityFalse() {
        System.out.println("checkpasswordcomplexity");
        String password = "password";
        Check instance = new Check();
        boolean expResult = false;
        boolean result = instance.checkpasswordcomplexity(password);
        assertEquals(expResult, result);
  
    }
    /**
     * Test of checkcellphonenumber method, of class Check.
     */
    @Test
    public void testCheckcellphonenumberTrue() {
        System.out.println("checkcellphonenumber");
        String cellphonenumber = "+27838968976";
        Check instance = new Check();
        boolean expResult = true;
        boolean result = instance.checkcellphonenumber(cellphonenumber);
        assertEquals(expResult, result);
     
    }
 @Test
    public void testCheckcellphonenumberFalse() {
        System.out.println("checkcellphonenumber");
        String cellphonenumber = "08966553";
        Check instance = new Check();
        boolean expResult = false;
        boolean result = instance.checkcellphonenumber(cellphonenumber);
        assertEquals(expResult, result);
     

    }
    /**
     * Test of registeruser method, of class Check.
     */
    @Test
    public void testRegisteruser() {
        System.out.println("registeruser");
        Check instance = new Check();
        instance.registeruser();
        
    }

    /**
     * Test of userlogin method, of class Check.
     */
    @Test
    public void testUserloginTrue() {
        System.out.println("userlogin");
         Check instance = new Check();
       
        boolean expResult = true;
        boolean result = instance.userlogin();
        assertEquals(expResult, result);
       
    }
     @Test
    public void testUserloginFalse() {
        System.out.println("userlogin");
        Check instance = new Check();
       
        boolean expResult = false;
        boolean result = instance.userlogin();
        assertEquals(expResult, result);
       
    }
}
