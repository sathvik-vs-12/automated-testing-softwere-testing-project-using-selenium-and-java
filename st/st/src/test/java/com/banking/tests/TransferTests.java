package com.banking.tests;

import com.banking.pages.LoginPage;
import com.banking.pages.DashboardPage;
import com.banking.pages.TransferPage;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.testng.Assert;
import java.time.Duration;

public class TransferTests extends BaseTest {

    private void login() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("parabank", "password");
    }

    private void goToTransfer() {
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickTransferFunds();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("transferForm")));
    }

    @Test(description = "TC-05: Successful Fund Transfer")
    public void testSuccessfulTransfer() {
        login();
        goToTransfer();

        TransferPage transferPage = new TransferPage(driver);
        String initialFromBalance = transferPage.getFromBalance();
        double initialBalance = Double.parseDouble(initialFromBalance);

        transferPage.transfer("2001", "2002", "100");

        String message = transferPage.getTransferMessage();
        Assert.assertTrue(message.contains("Complete"), "Should show transfer complete message");

        String newFromBalance = transferPage.getFromBalance();
        double newBalance = Double.parseDouble(newFromBalance);
        Assert.assertEquals(newBalance, initialBalance - 100, 0.01, "From balance should decrease by 100");
    }

    @Test(description = "TC-06: Insufficient Funds")
    public void testInsufficientFunds() {
        login();
        goToTransfer();

        TransferPage transferPage = new TransferPage(driver);
        transferPage.transfer("2001", "2002", "9999");

        String message = transferPage.getTransferMessage();
        Assert.assertTrue(message.contains("Insufficient"), "Should show insufficient funds error");
    }

    @Test(description = "TC-07: Invalid Amount (Zero)")
    public void testInvalidAmount() {
        login();
        goToTransfer();

        TransferPage transferPage = new TransferPage(driver);
        transferPage.transfer("2001", "2002", "0");

        String message = transferPage.getTransferMessage();
        Assert.assertTrue(message.contains("greater than zero"), "Should show amount validation error");
    }
}
