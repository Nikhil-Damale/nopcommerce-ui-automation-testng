package com.project.tests;

import pages.HomePage;
import pages.RegisterPage;
import utils.RegisteredUsers;
import utils.TestBase;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class RegistrationTest extends TestBase {

    @DataProvider(name = "users")
    public Object[][] users() {
        String ts = String.valueOf(System.currentTimeMillis()).substring(7);
        return new Object[][]{
                {"male", "Rani", "Agrawal", "rani.agrawal" + ts + "@example.com", "Password123!"},
                {"female", "Sita", "Sharma", "sita.sharma" + ts + "@example.com", "Password123!"}
        };
    }

    @Test(dataProvider = "users", groups = {"UI"})
    public void registerUsers(String gender, String firstName, String lastName, String email, String password) {
        HomePage home = new HomePage(driver);
        home.goToRegister();

        RegisterPage reg = new RegisterPage(driver);
        reg.selectGender(gender);
        reg.setFirstName(firstName);
        reg.setLastName(lastName);
        // choose DOB: 1 Jan 1990 (visible texts)
        reg.setDOB("1", "January", "1990");
        reg.setEmail(email);
        reg.setPassword(password);
        reg.clickRegister();

        String message = reg.getResultMessageText();
        Assert.assertTrue(message.contains("Your registration completed"), "Registration success message should be shown");

        // Save user data for later tests
        RegisteredUsers.addUser(new RegisteredUsers.User(firstName, lastName, email, password));

        // navigate back to home for next registration
        driver.get(baseUrl);
    }
}