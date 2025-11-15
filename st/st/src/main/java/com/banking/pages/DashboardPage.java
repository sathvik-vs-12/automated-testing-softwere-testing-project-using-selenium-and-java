package com.banking.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {
    WebDriver driver;

    @FindBy(id = "dashboard")
    private WebElement dashboard;

    @FindBy(id = "userName")
    private WebElement userNameDisplay;

    @FindBy(xpath = "//button[contains(text(), 'Transfer Funds')]")
    private WebElement transferButton;

    @FindBy(xpath = "//button[contains(text(), 'Logout')]")
    private WebElement logoutButton;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isDashboardVisible() {
        return dashboard.isDisplayed();
    }

    public String getWelcomeMessage() {
        return userNameDisplay.getText();
    }

    public void clickTransferFunds() {
        transferButton.click();
    }

    public void clickLogout() {
        logoutButton.click();
    }
}
