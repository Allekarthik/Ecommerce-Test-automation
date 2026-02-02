package com.ecommerce.tests;

import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * LoginTest class - Contains all test cases for Login functionality
 */
public class LoginTest extends BaseTest {
    
    @Test(priority = 1, description = "Verify login with valid credentials")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USERNAME, VALID_PASSWORD);
        
        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
            "Products page should be displayed after successful login");
        Assert.assertEquals(productsPage.getPageTitle(), "Products", 
            "Page title should be 'Products'");
    }
    
    @Test(priority = 2, description = "Verify login fails with invalid username")
    public void testInvalidUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invalid_user", VALID_PASSWORD);
        
        Assert.assertTrue(loginPage.isErrorDisplayed(), 
            "Error message should be displayed for invalid username");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface"), 
            "Error message should contain 'Epic sadface'");
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), 
            "Should remain on login page after failed login");
    }
    
    @Test(priority = 3, description = "Verify login fails with invalid password")
    public void testInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USERNAME, "wrong_password");
        
        Assert.assertTrue(loginPage.isErrorDisplayed(), 
            "Error message should be displayed for invalid password");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"), 
            "Error message should indicate credentials don't match");
    }
    
    @Test(priority = 4, description = "Verify login fails with empty username")
    public void testEmptyUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", VALID_PASSWORD);
        
        Assert.assertTrue(loginPage.isErrorDisplayed(), 
            "Error message should be displayed for empty username");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"), 
            "Error message should indicate username is required");
    }
    
    @Test(priority = 5, description = "Verify login fails with empty password")
    public void testEmptyPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(VALID_USERNAME, "");
        
        Assert.assertTrue(loginPage.isErrorDisplayed(), 
            "Error message should be displayed for empty password");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Password is required"), 
            "Error message should indicate password is required");
    }
    
    @Test(priority = 6, description = "Verify login fails with empty credentials")
    public void testEmptyCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");
        
        Assert.assertTrue(loginPage.isErrorDisplayed(), 
            "Error message should be displayed for empty credentials");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"), 
            "Error message should indicate username is required");
    }
    
    @Test(priority = 7, description = "Verify locked out user cannot login")
    public void testLockedOutUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", VALID_PASSWORD);
        
        Assert.assertTrue(loginPage.isErrorDisplayed(), 
            "Error message should be displayed for locked out user");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"), 
            "Error message should indicate user is locked out");
    }
    
    @Test(priority = 8, description = "Verify error message can be closed")
    public void testCloseErrorMessage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error should be displayed");
        
        loginPage.closeErrorMessage();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}