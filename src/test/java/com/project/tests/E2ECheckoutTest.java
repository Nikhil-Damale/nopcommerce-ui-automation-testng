package com.project.tests;

import pages.*;
import utils.RegisteredUsers;
import utils.TestBase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class E2ECheckoutTest extends TestBase {

    @Test(groups = {"UI"}, dependsOnMethods = {"com.project.tests.RegistrationTest.registerUsers"})
    public void login_search_addToCart_and_checkout() throws InterruptedException {
        // Use first registered user
        RegisteredUsers.User user = RegisteredUsers.getFirstUser();
        Assert.assertNotNull(user, "At least one registered user must be present");

        HomePage home = new HomePage(driver);
        home.goToLogin();

        LoginPage login = new LoginPage(driver);
        login.login(user.email, user.password);

        // Assert Log out visible (link text "Log out")
        WebElement logout = driver.findElement(By.linkText("Log out"));
        Assert.assertTrue(logout.isDisplayed(), "Logout link should be visible after login");

        // Search for product
        home.search("Apple MacBook Pro 13-inch");

        SearchResultsPage results = new SearchResultsPage(driver);
        // Open product page
        results.openMacBookProduct();

        ProductPage product = new ProductPage(driver);
        Assert.assertTrue(product.getProductTitle().contains("Apple MacBook Pro"), "On product page for MacBook");

        // Navigate back to home
        driver.findElement(By.cssSelector("div.header-logo a")).click();

        // Hover on Computers -> Notebooks
        WebElement computers = driver.findElement(By.linkText("Computers"));
        Actions actions = new Actions(driver);
        actions.moveToElement(computers).perform();

        WebElement notebooks = driver.findElement(By.linkText("Notebooks"));
        notebooks.click();

        NotebooksPage notebooksPage = new NotebooksPage(driver);
        Assert.assertEquals(notebooksPage.getTitle().trim(), "Notebooks", "Page title should be Notebooks");

        // Click MacBook from Notebooks
        notebooksPage.clickMacbook();

        // Add to cart with explicit wait inside page object
        product.clickAddToCart();

        // Go to shopping cart
        product.goToShoppingCart();

        CartPage cart = new CartPage(driver);
        cart.agreeTerms();
        cart.clickCheckout();

        // Fill billing address
        CheckoutPage checkout = new CheckoutPage(driver);
        // Provide sample billing data — Email sometimes prefilled
        checkout.fillBillingAddress(user.firstName, user.lastName, user.email, "India", "Mumbai", "123 Test Street", "400001", "9999999999");
        checkout.clickBillingContinue();

        // Shipping method - use default then continue (wait small)
        checkout.clickShippingMethodContinue();

        // Payment method - choose "Check / Money Order" (default), continue
        checkout.clickPaymentMethodContinue();

        // Payment info continue
        checkout.clickPaymentInfoContinue();

        // Confirm order
        checkout.clickConfirmOrder();

        OrderConfirmationPage orderConfirm = new OrderConfirmationPage(driver);
        // Wait a little for order confirmation block to appear
        try { Thread.sleep(2000); } catch (InterruptedException e) { /* not ideal but small wait for demo */ }

        String confirmation = orderConfirm.getConfirmationText();
        Assert.assertTrue(confirmation.toLowerCase().contains("your order has been successfully processed")
                || confirmation.toLowerCase().contains("order"), "Order should be successfully processed");
    }
}