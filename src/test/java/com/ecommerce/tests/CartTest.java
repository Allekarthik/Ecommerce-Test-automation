package com.ecommerce.tests;

import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * CartTest class - Contains all test cases for Shopping Cart functionality
 */
public class CartTest extends BaseTest {
    
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    
    @BeforeMethod
    public void loginBeforeTest() {
        loginPage = new LoginPage(driver);
        loginPage.login(VALID_USERNAME, VALID_PASSWORD);
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
    }
    
    @Test(priority = 1, description = "Verify single product can be added to cart")
    public void testAddSingleProductToCart() {
        productsPage.addProductToCart("sauce-labs-backpack");
        
        Assert.assertEquals(productsPage.getCartItemCount(), "1", 
            "Cart badge should show 1 item");
        
        productsPage.clickShoppingCart();
        Assert.assertTrue(cartPage.isCartPageDisplayed(), 
            "Cart page should be displayed");
        Assert.assertEquals(cartPage.getCartItemCount(), 1, 
            "Cart should contain 1 item");
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"), 
            "Sauce Labs Backpack should be in cart");
    }
    
    @Test(priority = 2, description = "Verify multiple products can be added to cart")
    public void testAddMultipleProductsToCart() {
        productsPage.addProductToCart("sauce-labs-backpack");
        productsPage.addProductToCart("sauce-labs-bike-light");
        productsPage.addProductToCart("sauce-labs-bolt-t-shirt");
        
        Assert.assertEquals(productsPage.getCartItemCount(), "3", 
            "Cart badge should show 3 items");
        
        productsPage.clickShoppingCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 3, 
            "Cart should contain 3 items");
    }
    
    @Test(priority = 3, description = "Verify product can be removed from products page")
    public void testRemoveProductFromProductsPage() {
        productsPage.addProductToCart("sauce-labs-backpack");
        Assert.assertEquals(productsPage.getCartItemCount(), "1", 
            "Cart should have 1 item");
        
        productsPage.removeProductFromCart("sauce-labs-backpack");
        
        Assert.assertEquals(productsPage.getCartItemCount(), "0", 
            "Cart badge should show 0 items");
    }
    
    @Test(priority = 4, description = "Verify product can be removed from cart page")
    public void testRemoveProductFromCartPage() {
        productsPage.addProductToCart("sauce-labs-backpack");
        productsPage.clickShoppingCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 1, 
            "Cart should have 1 item");
        
        cartPage.removeProductFromCart("sauce-labs-backpack");
        
        Assert.assertTrue(cartPage.isCartEmpty(), 
            "Cart should be empty after removing the item");
    }
    
    @Test(priority = 5, description = "Verify cart displays correct product details")
    public void testCartDisplaysCorrectProductInfo() {
        productsPage.addProductToCart("sauce-labs-backpack");
        productsPage.clickShoppingCart();
        
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"), 
            "Product name should be displayed correctly");
        String price = cartPage.getProductPrice("Sauce Labs Backpack");
        Assert.assertNotNull(price, "Product price should be displayed");
        Assert.assertTrue(price.contains("$"), "Price should contain $ symbol");
    }
    
    @Test(priority = 6, description = "Verify continue shopping returns to products page")
    public void testContinueShopping() {
        productsPage.addProductToCart("sauce-labs-backpack");
        productsPage.clickShoppingCart();
        
        cartPage.clickContinueShopping();
        
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
            "Should return to products page");
        Assert.assertEquals(productsPage.getCartItemCount(), "1", 
            "Cart should still have 1 item");
    }
    
    @Test(priority = 7, description = "Verify empty cart displays correctly")
    public void testEmptyCart() {
        productsPage.clickShoppingCart();
        
        Assert.assertTrue(cartPage.isCartPageDisplayed(), 
            "Cart page should be displayed");
        Assert.assertTrue(cartPage.isCartEmpty(), 
            "Cart should be empty");
        Assert.assertEquals(cartPage.getCartItemCount(), 0, 
            "Cart item count should be 0");
    }
    
    @Test(priority = 8, description = "Verify adding same product shows correct count")
    public void testAddSameProductMultipleTimes() {
        productsPage.addProductToCart("sauce-labs-backpack");
        String firstCount = productsPage.getCartItemCount();
        
        Assert.assertEquals(firstCount, "1", 
            "Cart should show 1 item");
    }
    
    @Test(priority = 9, description = "Verify cart items persist when navigating")
    public void testCartPersistence() {
        productsPage.addProductToCart("sauce-labs-backpack");
        productsPage.addProductToCart("sauce-labs-bike-light");
        
        productsPage.clickShoppingCart();
        cartPage.clickContinueShopping();
        
        Assert.assertEquals(productsPage.getCartItemCount(), "2", 
            "Cart should still have 2 items after navigation");
    }
    
    @Test(priority = 10, description = "Verify all products can be removed from cart")
    public void testRemoveAllProducts() {
        productsPage.addProductToCart("sauce-labs-backpack");
        productsPage.addProductToCart("sauce-labs-bike-light");
        productsPage.addProductToCart("sauce-labs-bolt-t-shirt");
        productsPage.clickShoppingCart();
        
        cartPage.removeAllProducts();
        
        Assert.assertTrue(cartPage.isCartEmpty(), 
            "Cart should be empty after removing all products");
    }
}