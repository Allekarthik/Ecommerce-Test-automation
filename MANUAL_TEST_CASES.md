# 📝 Manual Test Cases - E-Commerce Website

## Project Information
- **Application**: Sauce Demo E-Commerce Website
- **URL**: https://www.saucedemo.com
- **Test Date**: 2024
- **Tester**: [Your Name]
- **Environment**: Production

---

## 🔐 LOGIN MODULE

### TC-LOGIN-001: Valid Login
**Objective**: Verify user can login with valid credentials  
**Preconditions**: User is on login page  
**Test Data**:
- Username: `standard_user`
- Password: `secret_sauce`

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Navigate to https://www.saucedemo.com | Login page is displayed |
| 2 | Enter username: `standard_user` | Username is entered in field |
| 3 | Enter password: `secret_sauce` | Password is entered (masked) |
| 4 | Click "Login" button | User is redirected to products page |
| 5 | Verify URL contains "/inventory.html" | URL is correct |
| 6 | Verify "Products" title is displayed | Title is visible |

**Priority**: High  
**Status**: Pass/Fail  
**Comments**: 

---

### TC-LOGIN-002: Invalid Username
**Objective**: Verify login fails with invalid username  
**Preconditions**: User is on login page

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Navigate to login page | Login page is displayed |
| 2 | Enter username: `invalid_user` | Username is entered |
| 3 | Enter password: `secret_sauce` | Password is entered |
| 4 | Click "Login" button | Error message is displayed |
| 5 | Verify error message contains "Epic sadface" | Error message is visible |
| 6 | Verify user remains on login page | Still on login page |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-LOGIN-003: Invalid Password
**Objective**: Verify login fails with invalid password

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Navigate to login page | Login page is displayed |
| 2 | Enter username: `standard_user` | Username is entered |
| 3 | Enter password: `wrong_password` | Password is entered |
| 4 | Click "Login" button | Error message is displayed |
| 5 | Verify error text mentions credentials mismatch | Error is shown |
| 6 | Verify login button is still present | Still on login page |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-LOGIN-004: Empty Username
**Objective**: Verify validation for empty username field

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Navigate to login page | Login page is displayed |
| 2 | Leave username field empty | Field is empty |
| 3 | Enter password: `secret_sauce` | Password is entered |
| 4 | Click "Login" button | Error message is displayed |
| 5 | Verify error says "Username is required" | Validation message shown |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-LOGIN-005: Empty Password
**Objective**: Verify validation for empty password field

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Navigate to login page | Login page is displayed |
| 2 | Enter username: `standard_user` | Username is entered |
| 3 | Leave password field empty | Field is empty |
| 4 | Click "Login" button | Error message is displayed |
| 5 | Verify error says "Password is required" | Validation message shown |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-LOGIN-006: Both Fields Empty
**Objective**: Verify validation when both fields are empty

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Navigate to login page | Login page is displayed |
| 2 | Leave both fields empty | Both fields are empty |
| 3 | Click "Login" button | Error message is displayed |
| 4 | Verify error message is shown | Validation works |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-LOGIN-007: Locked Out User
**Objective**: Verify locked user cannot login

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Navigate to login page | Login page is displayed |
| 2 | Enter username: `locked_out_user` | Username is entered |
| 3 | Enter password: `secret_sauce` | Password is entered |
| 4 | Click "Login" button | Error message is displayed |
| 5 | Verify error mentions "locked out" | Appropriate error shown |
| 6 | Verify user cannot access the system | Access denied |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-LOGIN-008: Close Error Message
**Objective**: Verify error message can be dismissed

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Trigger an error (empty username) | Error is displayed |
| 2 | Click the X button on error | Error message is hidden |
| 3 | Verify error is no longer visible | Error dismissed |

**Priority**: Low  
**Status**: Pass/Fail

---

## 🔍 PRODUCT SEARCH/BROWSE MODULE

### TC-PRODUCT-001: Product Display
**Objective**: Verify products are displayed after login

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login with valid credentials | Products page loads |
| 2 | Verify "Products" title is displayed | Title is visible |
| 3 | Verify at least 1 product is shown | Products are visible |
| 4 | Count total products | 6 products displayed |
| 5 | Verify each product has an image | All images load |
| 6 | Verify each product has a price | All prices shown |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-PRODUCT-002: Sort A to Z
**Objective**: Verify products can be sorted alphabetically

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login and navigate to products | Products page loads |
| 2 | Click sort dropdown | Dropdown opens |
| 3 | Select "Name (A to Z)" | Option is selected |
| 4 | Verify first product name starts with 'S' | Sorted correctly |
| 5 | Verify products are in alphabetical order | Order is correct |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-PRODUCT-003: Sort Z to A
**Objective**: Verify reverse alphabetical sorting

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login and navigate to products | Products page loads |
| 2 | Click sort dropdown | Dropdown opens |
| 3 | Select "Name (Z to A)" | Option is selected |
| 4 | Verify first product name starts with 'T' | Sorted correctly |
| 5 | Verify products are in reverse order | Order is correct |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-PRODUCT-004: Sort Price Low to High
**Objective**: Verify sorting by price ascending

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login and navigate to products | Products page loads |
| 2 | Select "Price (low to high)" | Option is selected |
| 3 | Verify first product price is $7.99 | Lowest price first |
| 4 | Verify prices are in ascending order | Sorted correctly |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-PRODUCT-005: Sort Price High to Low
**Objective**: Verify sorting by price descending

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login and navigate to products | Products page loads |
| 2 | Select "Price (high to low)" | Option is selected |
| 3 | Verify first product price is $49.99 | Highest price first |
| 4 | Verify prices are in descending order | Sorted correctly |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-PRODUCT-006: Product Information
**Objective**: Verify product details are complete

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login to application | Products displayed |
| 2 | Select first product | Product is visible |
| 3 | Verify product name is displayed | Name is shown |
| 4 | Verify product description exists | Description visible |
| 5 | Verify product price is shown | Price is displayed |
| 6 | Verify product image is loaded | Image is visible |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-PRODUCT-007: Specific Products Exist
**Objective**: Verify expected products are available

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login to application | Products displayed |
| 2 | Verify "Sauce Labs Backpack" exists | Product found |
| 3 | Verify "Sauce Labs Bike Light" exists | Product found |
| 4 | Verify "Sauce Labs Bolt T-Shirt" exists | Product found |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-PRODUCT-008: Product Prices Display
**Objective**: Verify all products have valid prices

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login to application | Products displayed |
| 2 | Check each product | All have prices |
| 3 | Verify prices contain $ symbol | Format is correct |
| 4 | Verify prices are numeric | Valid format |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-PRODUCT-009: Page Title
**Objective**: Verify correct page title

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login to application | Products page loads |
| 2 | Verify page title is "Products" | Title is correct |

**Priority**: Low  
**Status**: Pass/Fail

---

### TC-PRODUCT-010: Logout Functionality
**Objective**: Verify user can logout

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login to application | Products page loads |
| 2 | Click hamburger menu | Menu opens |
| 3 | Click "Logout" | User is logged out |
| 4 | Verify redirected to login page | On login page |
| 5 | Verify cannot access products without login | Access denied |

**Priority**: High  
**Status**: Pass/Fail

---

## 🛒 SHOPPING CART MODULE

### TC-CART-001: Add Single Product
**Objective**: Verify single product can be added to cart

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login to application | Products page loads |
| 2 | Click "Add to cart" on first product | Button changes to "Remove" |
| 3 | Verify cart badge shows "1" | Badge displays 1 |
| 4 | Click cart icon | Cart page opens |
| 5 | Verify 1 product is in cart | Product is listed |
| 6 | Verify product name matches | Correct product added |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-CART-002: Add Multiple Products
**Objective**: Verify multiple products can be added

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login to application | Products page loads |
| 2 | Add product 1 to cart | Added successfully |
| 3 | Add product 2 to cart | Added successfully |
| 4 | Add product 3 to cart | Added successfully |
| 5 | Verify cart badge shows "3" | Badge shows 3 |
| 6 | Open cart and verify 3 items | All products listed |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-CART-003: Remove from Products Page
**Objective**: Verify product can be removed from products page

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login and add product to cart | Product added |
| 2 | Verify cart badge shows "1" | Badge shows 1 |
| 3 | Click "Remove" button | Button changes back |
| 4 | Verify cart badge shows "0" or disappears | Badge updated |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-CART-004: Remove from Cart Page
**Objective**: Verify product can be removed from cart page

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login and add product | Product in cart |
| 2 | Navigate to cart | Cart page opens |
| 3 | Click "Remove" button | Product removed |
| 4 | Verify cart is empty | No products shown |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-CART-005: Product Information in Cart
**Objective**: Verify correct product details in cart

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login and add product | Product added |
| 2 | Navigate to cart | Cart page opens |
| 3 | Verify product name is correct | Name matches |
| 4 | Verify product description is shown | Description present |
| 5 | Verify product price is correct | Price matches |
| 6 | Verify quantity is 1 | Quantity correct |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-CART-006: Continue Shopping
**Objective**: Verify continue shopping button works

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login and add product | Product in cart |
| 2 | Navigate to cart | Cart page opens |
| 3 | Click "Continue Shopping" | Redirected to products |
| 4 | Verify cart still has 1 item | Item persisted |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-CART-007: Empty Cart View
**Objective**: Verify empty cart displays correctly

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login to application | Products page loads |
| 2 | Click cart icon (no items added) | Cart page opens |
| 3 | Verify no products are shown | Cart is empty |
| 4 | Verify checkout button is present | Button visible |

**Priority**: Low  
**Status**: Pass/Fail

---

### TC-CART-008: Cart Persistence
**Objective**: Verify cart items persist across pages

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login and add 2 products | Products added |
| 2 | Navigate to cart | Cart shows 2 items |
| 3 | Go back to products | Products page loads |
| 4 | Verify cart badge still shows "2" | Items persisted |
| 5 | Navigate to cart again | Still 2 items |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-CART-009: Remove All Products
**Objective**: Verify all products can be removed

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login and add 3 products | Products in cart |
| 2 | Navigate to cart | Cart page opens |
| 3 | Remove product 1 | Product removed |
| 4 | Remove product 2 | Product removed |
| 5 | Remove product 3 | Product removed |
| 6 | Verify cart is empty | All products removed |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-CART-010: Cart Badge Display
**Objective**: Verify cart badge shows correct count

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login to application | Products page loads |
| 2 | Verify no cart badge initially | Badge not shown |
| 3 | Add 1 product | Badge shows "1" |
| 4 | Add another product | Badge shows "2" |
| 5 | Remove 1 product | Badge shows "1" |
| 6 | Remove last product | Badge disappears |

**Priority**: Medium  
**Status**: Pass/Fail

---

## 💳 CHECKOUT MODULE

### TC-CHECKOUT-001: Complete Checkout Flow
**Objective**: Verify successful checkout with valid information

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login and add product | Product in cart |
| 2 | Navigate to cart and click Checkout | Checkout info page loads |
| 3 | Enter First Name: "John" | Name entered |
| 4 | Enter Last Name: "Doe" | Name entered |
| 5 | Enter Postal Code: "12345" | Code entered |
| 6 | Click Continue | Overview page loads |
| 7 | Verify product is listed | Product shown |
| 8 | Verify prices are correct | Prices displayed |
| 9 | Click Finish | Completion page loads |
| 10 | Verify success message | "Thank you for your order!" shown |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-CHECKOUT-002: Empty First Name
**Objective**: Verify validation for empty first name

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Login, add product, go to checkout | Checkout page loads |
| 2 | Leave First Name empty | Field is empty |
| 3 | Enter Last Name and Postal Code | Other fields filled |
| 4 | Click Continue | Error message displayed |
| 5 | Verify error says "First Name is required" | Validation works |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-CHECKOUT-003: Empty Last Name
**Objective**: Verify validation for empty last name

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Navigate to checkout | Checkout page loads |
| 2 | Enter First Name and Postal Code | Fields filled |
| 3 | Leave Last Name empty | Field is empty |
| 4 | Click Continue | Error displayed |
| 5 | Verify error says "Last Name is required" | Validation works |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-CHECKOUT-004: Empty Postal Code
**Objective**: Verify validation for empty postal code

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Navigate to checkout | Checkout page loads |
| 2 | Enter First and Last Name | Names entered |
| 3 | Leave Postal Code empty | Field empty |
| 4 | Click Continue | Error displayed |
| 5 | Verify error says "Postal Code is required" | Validation works |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-CHECKOUT-005: All Fields Empty
**Objective**: Verify validation when all fields are empty

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Navigate to checkout | Checkout page loads |
| 2 | Leave all fields empty | All fields empty |
| 3 | Click Continue | Error displayed |
| 4 | Verify appropriate error message | Validation works |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-CHECKOUT-006: Cancel on Info Page
**Objective**: Verify cancel returns to cart

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Navigate to checkout info page | Page loads |
| 2 | Click Cancel button | Redirected to cart |
| 3 | Verify product still in cart | Product remains |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-CHECKOUT-007: Cancel on Overview Page
**Objective**: Verify cancel on overview returns to products

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Complete checkout info | Overview page loads |
| 2 | Click Cancel button | Redirected to products |
| 3 | Verify cart still has items | Items remain |

**Priority**: Medium  
**Status**: Pass/Fail

---

### TC-CHECKOUT-008: Item Total Calculation
**Objective**: Verify item total is correct

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Add product with known price | Product added |
| 2 | Complete checkout to overview | Overview loads |
| 3 | Verify "Item total" matches product price | Total is correct |
| 4 | Verify format includes $ symbol | Format correct |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-CHECKOUT-009: Tax Calculation
**Objective**: Verify tax is calculated and displayed

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Complete checkout to overview | Overview loads |
| 2 | Verify tax amount is displayed | Tax shown |
| 3 | Verify tax is non-zero | Tax calculated |
| 4 | Verify format includes $ symbol | Format correct |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-CHECKOUT-010: Total Calculation
**Objective**: Verify total = item total + tax

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Complete checkout to overview | Overview loads |
| 2 | Note the Item Total value | Value noted |
| 3 | Note the Tax value | Value noted |
| 4 | Note the Total value | Value noted |
| 5 | Calculate: Item Total + Tax | Manual calculation |
| 6 | Verify calculated total matches displayed | Math is correct |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-CHECKOUT-011: Multiple Items Checkout
**Objective**: Verify checkout with multiple items

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Add 3 different products | Products in cart |
| 2 | Complete checkout to overview | Overview loads |
| 3 | Verify all 3 products are listed | All shown |
| 4 | Verify item total sums all prices | Total correct |
| 5 | Complete checkout | Order successful |

**Priority**: High  
**Status**: Pass/Fail

---

### TC-CHECKOUT-012: Back Home Button
**Objective**: Verify back home returns to products

| Step | Action | Expected Result |
|------|--------|----------------|
| 1 | Complete entire checkout | Completion page shown |
| 2 | Click "Back Home" button | Redirected to products |
| 3 | Verify cart is empty | Cart cleared |
| 4 | Verify products page loads | Page displays |

**Priority**: Medium  
**Status**: Pass/Fail

---

## 📊 Test Summary

| Module | Total Test Cases | Priority High | Priority Medium | Priority Low |
|--------|-----------------|---------------|-----------------|--------------|
| Login | 8 | 5 | 3 | 0 |
| Product Search | 10 | 4 | 5 | 1 |
| Shopping Cart | 10 | 6 | 4 | 0 |
| Checkout | 12 | 8 | 4 | 0 |
| **TOTAL** | **40** | **23** | **16** | **1** |

---

## 📋 Test Execution Tracking

| Test Case ID | Status | Tester | Date | Comments |
|--------------|--------|--------|------|----------|
| TC-LOGIN-001 | | | | |
| TC-LOGIN-002 | | | | |
| ... | | | | |

**Legend:**
- ✅ Pass
- ❌ Fail
- ⏸️ Blocked
- ⏭️ Skipped

---

**Document Version**: 1.0  
**Last Updated**: [Date]  
**Reviewed By**: [Name]
