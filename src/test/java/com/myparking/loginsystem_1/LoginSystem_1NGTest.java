/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package com.myparking.loginsystem_1;



/**
 *
 * @author hp
 */
public class LoginSystem_1NGTest {
    
    public LoginSystem_1NGTest() {
    }

   // @org.testng.annotations.BeforeClass
    public static void setUpClass() throws Exception {
    }

  //  @org.testng.annotations.AfterClass
    public static void tearDownClass() throws Exception {
    }

  //  @org.testng.annotations.BeforeMethod
    public void setUpMethod() throws Exception {
    }

   // @org.testng.annotations.AfterMethod
    public void tearDownMethod() throws Exception {
    }

    /**
     * Test of checkUserName method, of class LoginSystem_1.
     */
   // @org.testng.annotations.Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        String username = "";
        boolean expResult = false;
        boolean result = LoginSystem_1.checkUserName(username);
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of checkPasswordComplexity method, of class LoginSystem_1.
     */
  //  @org.testng.annotations.Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "";
        boolean expResult = false;
        boolean result = LoginSystem_1.checkPasswordComplexity(password);
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    /**
     * Test of checkCellPhoneNumber method, of class LoginSystem_1.
     */
   // @org.testng.annotations.Test
    public void testCheckCellPhoneNumber() {
        System.out.println("checkCellPhoneNumber");
        String number = "";
        boolean expResult = false;
        boolean result = LoginSystem_1.checkCellPhoneNumber(number);
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
      //  fail("The test case is a prototype.");
    }

    /**
     * Test of registerUser method, of class LoginSystem_1.
     */
  //  @org.testng.annotations.Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        String username = "";
        String password = "";
        String expResult = "";
        String result = LoginSystem_1.registerUser(username, password);
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
      //  fail("The test case is a prototype.");
    }

    /**
     * Test of loginUser method, of class LoginSystem_1.
     */
   // @org.testng.annotations.Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String username = "";
        String password = "";
        String storedUsername = "";
        String storedPassword = "";
        boolean expResult = false;
        boolean result = LoginSystem_1.loginUser(username, password, storedUsername, storedPassword);
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
      //  fail("The test case is a prototype.");
    }

    /**
     * Test of returnLoginStatus method, of class LoginSystem_1.
     */
  //  @org.testng.annotations.Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        boolean status = false;
        String expResult = "";
        String result = LoginSystem_1.returnLoginStatus(status);
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
      //  fail("The test case is a prototype.");
    }

    /**
     * Test of main method, of class LoginSystem_1.
     */
  //  @org.testng.annotations.Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        LoginSystem_1.main(args);
        // TODO review the generated test code and remove the default call to fail.
      //  fail("The test case is a prototype.");
    }

    private void assertEquals(boolean result, boolean expResult) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void assertEquals(String result, String expResult) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
