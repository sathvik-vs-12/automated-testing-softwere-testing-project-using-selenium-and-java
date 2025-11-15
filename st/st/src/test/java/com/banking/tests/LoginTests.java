package com.banking.tests;

import com.banking.pages.LoginPage;
import com.banking.pages.DashboardPage;
import org.testng.annotations.Test;
import org.testng.Assert;

public class LoginTests extends BaseTest {

    @Test(description = "TC-01: Successful Login")
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("parabank", "password");

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardVisible(), "Dashboard should be visible");
        Assert.assertTrue(dashboardPage.getWelcomeMessage().contains("Para Bank"),
                "Welcome message should contain username");
    }

    @Test(description = "TC-02: Invalid Password")
    public void testInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("parabank", "wrongpassword");

        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Invalid password"), "Should show invalid password error");
    }

    @Test(description = "TC-03: Invalid Username")
    public void testInvalidUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invaliduser", "password");

        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("not found"), "Should show username not found error");
    }

    @Test(description = "TC-04: Empty Credentials")
    public void testEmptyCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Please enter"), "Should show please enter credentials error");
    }
}
