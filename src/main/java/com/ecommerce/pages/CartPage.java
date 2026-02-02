package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * CartPage class - Page Object for Shopping Cart page
 */
public class CartPage extends BasePage {
    
    // Locators
    private By pageTitle = By.className("title");
    private By cartItems = By.className("cart_item");
    private By cartItemNames = By.className("inventory_item_name");
    private By cartItemPrices = By.className("inventory_item_price");
    private By cartItemQuantities = By.className("cart_quantity");
    private By removeButtons = By.cssSelector("button[id^='remove']");
    private By continueShoppingButton = By.id("continue-shopping");
    private By checkoutButton = By.id("checkout");
    
    // Constructor
    public CartPage(WebDriver driver) {
        super(driver);
    }
    
    /**
     * Check if cart page is displayed
     */
    public boolean isCartPageDisplayed() {
        return isDisplayed(pageTitle) && getText(pageTitle).equals("Your Cart");
    }
    
    /**
     * Get page title
     */
    public String getPageTitle() {
        return getText(pageTitle);
    }
    
    /**
     * Get number of items in cart
     */
    public int getCartItemCount() {
        List<WebElement> items = driver.findElements(cartItems);
        return items.size();
    }
    
    /**
     * Get list of product names in cart
     */
    public List<String> getCartProductNames() {
        List<WebElement> names = driver.findElements(cartItemNames);
        return names.stream().map(WebElement::getText).toList();
    }
    
    /**
     * Check if product exists in cart by name
     */
    public boolean isProductInCart(String productName) {
        List<String> productNames = getCartProductNames();
        return productNames.contains(productName);
    }
    
    /**
     * Get product price by name
     */
    public String getProductPrice(String productName) {
        List<WebElement> items = driver.findElements(cartItems);
        for (WebElement item : items) {
            String name = item.findElement(By.className("inventory_item_name")).getText();
            if (name.equals(productName)) {
                return item.findElement(By.className("inventory_item_price")).getText();
            }
        }
        return "";
    }
    
    /**
     * Remove product from cart by name
     */
    public void removeProductFromCart(String productName) {
        String buttonId = "remove-" + productName.toLowerCase().replace(" ", "-");
        click(By.id(buttonId));
        sleep(500); // Wait for cart to update
    }
    
    /**
     * Remove all products from cart
     */
    public void removeAllProducts() {
        List<WebElement> buttons = driver.findElements(removeButtons);
        int count = buttons.size();
        
        for (int i = 0; i < count; i++) {
            List<WebElement> currentButtons = driver.findElements(removeButtons);
            if (!currentButtons.isEmpty()) {
                currentButtons.get(0).click();
                sleep(400); // Wait for DOM to update
            }
        }
        sleep(500); // Final wait
    }
    
    /**
     * Click continue shopping button
     */
    public void clickContinueShopping() {
        click(continueShoppingButton);
        sleep(1000); // Wait for products page
    }
    
    /**
     * Click checkout button
     */
    public void clickCheckout() {
        click(checkoutButton);
        sleep(1000); // Wait for checkout page
    }
    
    /**
     * Check if cart is empty
     */
    public boolean isCartEmpty() {
        return getCartItemCount() == 0;
    }
    
    /**
     * Get total quantity of all items
     */
    public int getTotalQuantity() {
        List<WebElement> quantities = driver.findElements(cartItemQuantities);
        int total = 0;
        for (WebElement quantity : quantities) {
            total += Integer.parseInt(quantity.getText());
        }
        return total;
    }
}