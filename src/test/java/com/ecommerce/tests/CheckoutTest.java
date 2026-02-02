package com.ecommerce.tests;

import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.CheckoutPage;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * CheckoutTest class - Contains all test cases for Checkout functionality
 */
public class CheckoutTest extends BaseTest {
    
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    
    private final String FIRST_NAME = "John";
    private final String LAST_NAME = "Doe";
    private final String POSTAL_CODE = "12345";
    
    @BeforeMethod
    public void loginAndAddProduct() {
        loginPage = new LoginPage(driver);
        loginPage.login(VALID_USERNAME, VALID_PASSWORD);
        
        productsPage = new ProductsPage(driver);
        productsPage.addProductToCart("sauce-labs-backpack");
        productsPage.clickShoppingCart();
        
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }
    
    @Test(priority = 1, description = "Verify complete checkout flow with valid data")
    public void testSuccessfulCheckout() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation(FIRST_NAME, LAST_NAME, POSTAL_CODE);
        checkoutPage.clickContinue();
        
        Assert.assertTrue(checkoutPage.isOverviewPageDisplayed(), 
            "Checkout overview page should be displayed");
        Assert.assertEquals(checkoutPage.getCheckoutItemCount(), 1, 
            "Should have 1 item in checkout");
        
        checkoutPage.clickFinish();
        
        Assert.assertTrue(checkoutPage.isOrderComplete(), 
            "Order completion page should be displayed");
        Assert.assertTrue(checkoutPage.isCompleteHeaderCorrect(), 
            "Completion header should contain 'Thank you'");
    }
    
    @Test(priority = 2, description = "Verify checkout validation for empty first name")
    public void testCheckoutWithEmptyFirstName() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation("", LAST_NAME, POSTAL_CODE);
        checkoutPage.clickContinue();
        
        Assert.assertTrue(checkoutPage.isErrorDisplayed(), 
            "Error message should be displayed");
        Assert.assertTrue(checkoutPage.getErrorMessage().contains("First Name is required"), 
            "Error should indicate first name is required");
    }
    
    @Test(priority = 3, description = "Verify checkout validation for empty last name")
    public void testCheckoutWithEmptyLastName() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation(FIRST_NAME, "", POSTAL_CODE);
        checkoutPage.clickContinue();
        
        Assert.assertTrue(checkoutPage.isErrorDisplayed(), 
            "Error message should be displayed");
        Assert.assertTrue(checkoutPage.getErrorMessage().contains("Last Name is required"), 
            "Error should indicate last name is required");
    }
    
    @Test(priority = 4, description = "Verify checkout validation for empty postal code")
    public void testCheckoutWithEmptyPostalCode() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation(FIRST_NAME, LAST_NAME, "");
        checkoutPage.clickContinue();
        
        Assert.assertTrue(checkoutPage.isErrorDisplayed(), 
            "Error message should be displayed");
        Assert.assertTrue(checkoutPage.getErrorMessage().contains("Postal Code is required"), 
            "Error should indicate postal code is required");
    }
    
    @Test(priority = 5, description = "Verify checkout validation for all empty fields")
    public void testCheckoutWithAllEmptyFields() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation("", "", "");
        checkoutPage.clickContinue();
        
        Assert.assertTrue(checkoutPage.isErrorDisplayed(), 
            "Error message should be displayed");
        Assert.assertTrue(checkoutPage.getErrorMessage().contains("First Name is required"), 
            "Error should indicate first name is required");
    }
    
    @Test(priority = 6, description = "Verify cancel returns to cart")
    public void testCancelCheckoutInfo() {
        cartPage.clickCheckout();
        checkoutPage.clickCancel();
        
        Assert.assertTrue(cartPage.isCartPageDisplayed(), 
            "Should return to cart page");
        Assert.assertEquals(cartPage.getCartItemCount(), 1, 
            "Cart should still have 1 item");
    }
    
    @Test(priority = 7, description = "Verify cancel on overview returns to products")
    public void testCancelCheckoutOverview() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation(FIRST_NAME, LAST_NAME, POSTAL_CODE);
        checkoutPage.clickContinue();
        checkoutPage.clickCancelOverview();
        
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
            "Should return to products page");
    }
    
    @Test(priority = 8, description = "Verify item total is calculated correctly")
    public void testCheckoutItemTotal() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation(FIRST_NAME, LAST_NAME, POSTAL_CODE);
        checkoutPage.clickContinue();
        
        String itemTotal = checkoutPage.getItemTotal();
        Assert.assertNotNull(itemTotal, "Item total should be displayed");
        Assert.assertTrue(itemTotal.contains("$"), "Item total should contain $ symbol");
    }
    
    @Test(priority = 9, description = "Verify tax is displayed")
    public void testCheckoutTax() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation(FIRST_NAME, LAST_NAME, POSTAL_CODE);
        checkoutPage.clickContinue();
        
        String tax = checkoutPage.getTax();
        Assert.assertNotNull(tax, "Tax should be displayed");
        Assert.assertTrue(tax.contains("$"), "Tax should contain $ symbol");
    }
    
    @Test(priority = 10, description = "Verify total is calculated correctly")
    public void testCheckoutTotal() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation(FIRST_NAME, LAST_NAME, POSTAL_CODE);
        checkoutPage.clickContinue();
        
        String itemTotal = checkoutPage.getItemTotal();
        String tax = checkoutPage.getTax();
        String total = checkoutPage.getTotal();
        
        Assert.assertNotNull(total, "Total should be displayed");
        Assert.assertTrue(total.contains("$"), "Total should contain $ symbol");
        
        double itemTotalValue = checkoutPage.extractPrice(itemTotal);
        double taxValue = checkoutPage.extractPrice(tax);
        double totalValue = checkoutPage.extractPrice(total);
        
        Assert.assertEquals(totalValue, itemTotalValue + taxValue, 0.01, 
            "Total should equal item total plus tax");
    }
    
    @Test(priority = 11, description = "Verify checkout with multiple products")
    public void testCheckoutMultipleItems() {
        cartPage.clickContinueShopping();
        productsPage.addProductToCart("sauce-labs-bike-light");
        productsPage.addProductToCart("sauce-labs-bolt-t-shirt");
        productsPage.clickShoppingCart();
        
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation(FIRST_NAME, LAST_NAME, POSTAL_CODE);
        checkoutPage.clickContinue();
        
        Assert.assertEquals(checkoutPage.getCheckoutItemCount(), 3, 
            "Should have 3 items in checkout");
    }
    
    @Test(priority = 12, description = "Verify back home button returns to products")
    public void testBackHomeAfterCheckout() {
        cartPage.clickCheckout();
        checkoutPage.completeCheckout(FIRST_NAME, LAST_NAME, POSTAL_CODE);
        checkoutPage.clickBackHome();
        
        Assert.assertTrue(productsPage.isProductsPageDisplayed(), 
            "Should return to products page");
        
        String cartCount = productsPage.getCartItemCount();
        Assert.assertTrue(cartCount.equals("0") || cartCount.isEmpty(), 
            "Cart should be empty after checkout");
    }
}