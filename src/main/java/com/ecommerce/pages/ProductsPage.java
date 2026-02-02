package com.ecommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * ProductsPage class - Page Object for Products/Inventory page
 */
public class ProductsPage extends BasePage {
    
    // Locators
    private By pageTitle = By.className("title");
    private By productSortDropdown = By.className("product_sort_container");
    private By inventoryItems = By.className("inventory_item");
    private By inventoryItemNames = By.className("inventory_item_name");
    private By inventoryItemPrices = By.className("inventory_item_price");
    private By addToCartButtons = By.cssSelector("button[id^='add-to-cart']");
    private By removeButtons = By.cssSelector("button[id^='remove']");
    private By shoppingCartBadge = By.className("shopping_cart_badge");
    private By shoppingCartLink = By.className("shopping_cart_link");
    private By hamburgerMenu = By.id("react-burger-menu-btn");
    private By logoutLink = By.id("logout_sidebar_link");
    
    // Constructor
    public ProductsPage(WebDriver driver) {
        super(driver);
    }
    
    /**
     * Get page title
     */
    public String getPageTitle() {
        return getText(pageTitle);
    }
    
    /**
     * Check if products page is displayed
     */
    public boolean isProductsPageDisplayed() {
        return isDisplayed(pageTitle) && getText(pageTitle).equals("Products");
    }
    
    /**
     * Get number of products displayed
     */
    public int getProductCount() {
        List<WebElement> products = driver.findElements(inventoryItems);
        return products.size();
    }
    
    /**
     * Add product to cart by name
     */
    public void addProductToCart(String productName) {
        String buttonId = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
        click(By.id(buttonId));
        sleep(400); // Wait for cart badge to update
    }
    
    /**
     * Add first product to cart
     */
    public void addFirstProductToCart() {
        List<WebElement> addButtons = driver.findElements(addToCartButtons);
        if (!addButtons.isEmpty()) {
            addButtons.get(0).click();
            sleep(400);
        }
    }
    
    /**
     * Add multiple products to cart by index
     */
    public void addMultipleProductsToCart(int count) {
        List<WebElement> addButtons = driver.findElements(addToCartButtons);
        for (int i = 0; i < Math.min(count, addButtons.size()); i++) {
            addButtons.get(i).click();
            sleep(400);
        }
    }
    
    /**
     * Remove product from cart by name
     */
    public void removeProductFromCart(String productName) {
        String buttonId = "remove-" + productName.toLowerCase().replace(" ", "-");
        click(By.id(buttonId));
        sleep(400);
    }
    
    /**
     * Get cart item count from badge
     */
    public String getCartItemCount() {
        if (isDisplayed(shoppingCartBadge)) {
            return getText(shoppingCartBadge);
        }
        return "0";
    }
    
    /**
     * Click on shopping cart
     */
    public void clickShoppingCart() {
        click(shoppingCartLink);
        sleep(1000); // Wait for cart page to load
    }
    
    /**
     * Sort products
     */
    public void sortProducts(String sortOption) {
        WebElement dropdown = waitForElement(productSortDropdown);
        dropdown.click();
        dropdown.findElement(By.xpath("//option[text()='" + sortOption + "']")).click();
        sleep(500);
    }
    
    /**
     * Get first product name
     */
    public String getFirstProductName() {
        List<WebElement> names = driver.findElements(inventoryItemNames);
        return names.isEmpty() ? "" : names.get(0).getText();
    }
    
    /**
     * Get first product price
     */
    public String getFirstProductPrice() {
        List<WebElement> prices = driver.findElements(inventoryItemPrices);
        return prices.isEmpty() ? "" : prices.get(0).getText();
    }
    
    /**
     * Check if product exists by name
     */
    public boolean isProductDisplayed(String productName) {
        List<WebElement> names = driver.findElements(inventoryItemNames);
        return names.stream().anyMatch(name -> name.getText().equals(productName));
    }
    
    /**
     * Logout from application
     */
    public void logout() {
        click(hamburgerMenu);
        sleep(1000); // Wait for menu animation
        click(logoutLink);
        sleep(1000); // Wait for logout to complete
    }
}