package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * CheckoutPage class - Page Object for Checkout process
 */
public class CheckoutPage extends BasePage {
    
    // Step 1: Checkout Information Locators
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By cancelButton = By.id("cancel");
    private By errorMessage = By.cssSelector("[data-test='error']");
    
    // Step 2: Checkout Overview Locators
    private By pageTitle = By.className("title");
    private By cartItems = By.className("cart_item");
    private By itemTotal = By.className("summary_subtotal_label");
    private By tax = By.className("summary_tax_label");
    private By total = By.className("summary_total_label");
    private By finishButton = By.id("finish");
    private By cancelOverviewButton = By.id("cancel");
    
    // Step 3: Checkout Complete Locators
    private By completeHeader = By.className("complete-header");
    private By completeText = By.className("complete-text");
    private By backHomeButton = By.id("back-to-products");
    
    // Constructor
    public CheckoutPage(WebDriver driver) {
        super(driver);
    }
    
    // ========== STEP 1: CHECKOUT INFORMATION ==========
    
    /**
     * Enter first name
     */
    public CheckoutPage enterFirstName(String firstName) {
        type(firstNameField, firstName);
        return this;
    }
    
    /**
     * Enter last name
     */
    public CheckoutPage enterLastName(String lastName) {
        type(lastNameField, lastName);
        return this;
    }
    
    /**
     * Enter postal code
     */
    public CheckoutPage enterPostalCode(String postalCode) {
        type(postalCodeField, postalCode);
        return this;
    }
    
    /**
     * Fill checkout information form
     */
    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }
    
    /**
     * Click continue button
     */
    public void clickContinue() {
        click(continueButton);
        sleep(1200); // Wait for overview page to load
    }
    
    /**
     * Click cancel button on info page
     */
    public void clickCancel() {
        click(cancelButton);
        sleep(1000); // Wait for page transition
    }
    
    /**
     * Get error message
     */
    public String getErrorMessage() {
        return getText(errorMessage);
    }
    
    /**
     * Check if error is displayed
     */
    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }
    
    // ========== STEP 2: CHECKOUT OVERVIEW ==========
    
    /**
     * Get page title
     */
    public String getPageTitle() {
        return getText(pageTitle);
    }
    
    /**
     * Check if overview page is displayed
     */
    public boolean isOverviewPageDisplayed() {
        sleep(500); // Small wait for page to stabilize
        return isDisplayed(pageTitle) && getText(pageTitle).equals("Checkout: Overview");
    }
    
    /**
     * Get number of items in checkout
     */
    public int getCheckoutItemCount() {
        List<WebElement> items = driver.findElements(cartItems);
        return items.size();
    }
    
    /**
     * Get item total (subtotal before tax)
     */
    public String getItemTotal() {
        return getText(itemTotal);
    }
    
    /**
     * Get tax amount
     */
    public String getTax() {
        return getText(tax);
    }
    
    /**
     * Get total amount
     */
    public String getTotal() {
        return getText(total);
    }
    
    /**
     * Extract numeric value from price string
     */
    public double extractPrice(String priceText) {
        String numericValue = priceText.replaceAll("[^0-9.]", "");
        return Double.parseDouble(numericValue);
    }
    
    /**
     * Click finish button
     */
    public void clickFinish() {
        click(finishButton);
        sleep(1500); // Wait for completion page
    }
    
    /**
     * Click cancel button on overview page
     */
    public void clickCancelOverview() {
        click(cancelOverviewButton);
        sleep(1000); // Wait for page transition
    }
    
    // ========== STEP 3: CHECKOUT COMPLETE ==========
    
    /**
     * Check if order is complete
     */
    public boolean isOrderComplete() {
        return isDisplayed(completeHeader);
    }
    
    /**
     * Get completion header text
     */
    public String getCompleteHeader() {
        return getText(completeHeader);
    }
    
    /**
     * Check if completion header is correct (case-insensitive)
     */
    public boolean isCompleteHeaderCorrect() {
        String header = getText(completeHeader).toUpperCase();
        return header.contains("THANK YOU");
    }
    
    /**
     * Get completion message text
     */
    public String getCompleteText() {
        return getText(completeText);
    }
    
    /**
     * Click back home button
     */
    public void clickBackHome() {
        click(backHomeButton);
        sleep(1000); // Wait for products page
    }
    
    // ========== COMPLETE CHECKOUT FLOW ==========
    
    /**
     * Complete entire checkout process
     */
    public void completeCheckout(String firstName, String lastName, String postalCode) {
        fillCheckoutInformation(firstName, lastName, postalCode);
        clickContinue();
        clickFinish();
    }
}