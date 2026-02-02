package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * LoginPage class - Page Object for Login functionality
 */
public class LoginPage extends BasePage {
    
    // Locators
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("[data-test='error']");
    private By errorButton = By.className("error-button");
    
    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }
    
    /**
     * Enter username
     */
    public LoginPage enterUsername(String username) {
        type(usernameField, username);
        return this;
    }
    
    /**
     * Enter password
     */
    public LoginPage enterPassword(String password) {
        type(passwordField, password);
        return this;
    }
    
    /**
     * Click login button
     */
    public void clickLogin() {
        click(loginButton);
        sleep(1000); // Wait for login to process
    }
    
    /**
     * Complete login action
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
    
    /**
     * Get error message text
     */
    public String getErrorMessage() {
        return getText(errorMessage);
    }
    
    /**
     * Check if error message is displayed
     */
    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }
    
    /**
     * Check if login page is displayed
     */
    public boolean isLoginPageDisplayed() {
        return isDisplayed(loginButton);
    }
    
    /**
     * Close error message
     */
    public void closeErrorMessage() {
        if (isDisplayed(errorButton)) {
            click(errorButton);
        }
    }
}