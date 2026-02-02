package com.ecommerce.tests;

import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * SearchTest class - Contains all test cases for Product Search functionality
 */
public class SearchTest extends BaseTest {
    
    private LoginPage loginPage;
    private ProductsPage productsPage;
    
    @BeforeMethod
    public void loginBeforeTest() {
        loginPage = new LoginPage(driver);
        loginPage.login(VALID_USERNAME, VALID_PASSWORD);
        productsPage = new ProductsPage(driver);
    }
    
    @Test(priority = 1, description = "Verify products page displays products")
    public void testProductsDisplayed() {
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
            "Products page should be displayed");
        Assert.assertTrue(productsPage.getProductCount() > 0, 
            "At least one product should be displayed");
        Assert.assertEquals(productsPage.getProductCount(), 6, 
            "Should display 6 products");
    }
    
    @Test(priority = 2, description = "Verify products can be sorted A to Z")
    public void testSortProductsAtoZ() {
        productsPage.sortProducts("Name (A to Z)");
        String firstProduct = productsPage.getFirstProductName();
        Assert.assertTrue(firstProduct.startsWith("Sauce"), 
            "First product should start with 'Sauce' when sorted A to Z");
    }
    
    @Test(priority = 3, description = "Verify products can be sorted Z to A")
    public void testSortProductsZtoA() {
        productsPage.sortProducts("Name (Z to A)");
        String firstProduct = productsPage.getFirstProductName();
        Assert.assertTrue(firstProduct.startsWith("Test"), 
            "First product should start with 'Test' when sorted Z to A");
    }
    
    @Test(priority = 4, description = "Verify products can be sorted by price low to high")
    public void testSortProductsPriceLowToHigh() {
        productsPage.sortProducts("Price (low to high)");
        String firstPrice = productsPage.getFirstProductPrice();
        Assert.assertEquals(firstPrice, "$7.99", 
            "First product price should be $7.99 when sorted low to high");
    }
    
    @Test(priority = 5, description = "Verify products can be sorted by price high to low")
    public void testSortProductsPriceHighToLow() {
        productsPage.sortProducts("Price (high to low)");
        String firstPrice = productsPage.getFirstProductPrice();
        Assert.assertEquals(firstPrice, "$49.99", 
            "First product price should be $49.99 when sorted high to low");
    }
    
    @Test(priority = 6, description = "Verify specific product is displayed")
    public void testSpecificProductExists() {
        Assert.assertTrue(productsPage.isProductDisplayed("Sauce Labs Backpack"), 
            "Sauce Labs Backpack should be displayed");
        Assert.assertTrue(productsPage.isProductDisplayed("Sauce Labs Bike Light"), 
            "Sauce Labs Bike Light should be displayed");
        Assert.assertTrue(productsPage.isProductDisplayed("Sauce Labs Bolt T-Shirt"), 
            "Sauce Labs Bolt T-Shirt should be displayed");
    }
    
    @Test(priority = 7, description = "Verify product details can be accessed")
    public void testViewProductDetails() {
        String productName = productsPage.getFirstProductName();
        Assert.assertNotNull(productName, "Product name should not be null");
        Assert.assertFalse(productName.isEmpty(), "Product name should not be empty");
    }
    
    @Test(priority = 8, description = "Verify all products have prices displayed")
    public void testAllProductsHavePrices() {
        String firstPrice = productsPage.getFirstProductPrice();
        Assert.assertNotNull(firstPrice, "Product price should not be null");
        Assert.assertTrue(firstPrice.contains("$"), "Product price should contain '$' symbol");
    }
    
    @Test(priority = 9, description = "Verify products page title")
    public void testProductsPageTitle() {
        Assert.assertEquals(productsPage.getPageTitle(), "Products", 
            "Page title should be 'Products'");
    }
    
    @Test(priority = 10, description = "Verify user can logout")
    public void testLogoutFromProductsPage() {
        productsPage.logout();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), 
            "Login page should be displayed after logout");
    }
}