package com.banking.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class TransferPage {
    WebDriver driver;

    @FindBy(id = "transferForm")
    private WebElement transferForm;

    @FindBy(id = "fromAccount")
    private WebElement fromAccountSelect;

    @FindBy(id = "toAccount")
    private WebElement toAccountSelect;

    @FindBy(id = "amount")
    private WebElement amountField;

    @FindBy(xpath = "//div[@id='transferForm']//button[contains(text(), 'Transfer')]")
    private WebElement transferButton;

    @FindBy(xpath = "//button[contains(text(), 'Back')]")
    private WebElement backButton;

    @FindBy(id = "transferMessage")
    private WebElement transferMessage;

    @FindBy(id = "fromBalance")
    private WebElement fromBalance;

    @FindBy(id = "toBalance")
    private WebElement toBalance;

    public TransferPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isTransferFormVisible() {
        return transferForm.isDisplayed();
    }

    public void selectFromAccount(String accountName) {
        Select select = new Select(fromAccountSelect);
        select.selectByValue(accountName);
    }

    public void selectToAccount(String accountName) {
        Select select = new Select(toAccountSelect);
        select.selectByValue(accountName);
    }

    public void enterAmount(String amount) {
        amountField.clear();
        amountField.sendKeys(amount);
    }

    public void clickTransfer() {
        transferButton.click();
    }

    public void transfer(String fromAccountId, String toAccountId, String amount) {
        selectFromAccount(fromAccountId);
        selectToAccount(toAccountId);
        enterAmount(amount);
        clickTransfer();
    }

    public String getTransferMessage() {
        return transferMessage.getText();
    }

    public String getFromBalance() {
        return fromBalance.getText();
    }

    public String getToBalance() {
        return toBalance.getText();
    }

    public void clickBack() {
        backButton.click();
    }
}
