package com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.Map;

public class BasePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By blockTitleLocator = By.xpath("//*[contains(text(),'Онлайн пополнение ')]");
    private By logoVisaLocator = By.xpath("//img[@alt='Visa']");
    private By logoVerifiedByVisaLocator = By.xpath("//img[@alt='Verified By Visa']");
    private By logoMasterCardLocator = By.xpath("//img[@src='/local/templates/new_design/assets/html/images/pages/index/pay" +
            "/mastercard.svg']");
    private By logoMasterCardSecureCodeLocator = By.xpath("//img[@alt='MasterCard Secure Code']");
    private By logoBelcardLocator = By.xpath("//img[@src='/local/templates/new_design/assets/html/images/pages/index/pay" +
            "/belkart.svg']");
    private By linkLocator = By.xpath("//a[@href='/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/']");
    private String expectedUrl = "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/";
    private String testPhoneNumber = "297777777";
    private String testAmount = "10";
    private By phoneNumberLocator = By.xpath("//input[@id ='connection-phone']");
    private By amountLocator = By.xpath("//input[@id ='connection-sum']");
    private By buttonContinueLocator = By.xpath("(//button[@class='button button__default '])[1]");
    private By paymentFormLocator = By.xpath("//iframe[@class='bepaid-iframe']");
    private By buttonSelectHeaderLocator = By.xpath("//button[@class='select__header']");
    private By amountSpanLocator = By.xpath("//span[contains(text(), 'BYN')]");
    private By amountButtonLocator = By.xpath("//button[@class='colored disabled']");
    private By phoneDisplayLocator = By.xpath("//span[contains(text(), 'Оплата')]");
    private By cardNumberPlaceholderLocator = By.xpath("//label[contains(text(), 'Номер')]");
    private By validityPeriodPlaceholderLocator = By.xpath("//label[contains(text(), 'Срок')]");
    private By cvcPlaceholderLocator = By.xpath("//label[contains(text(), 'CVC')]");
    private By nameAndSurnamePlaceholderLocator = By.xpath("//label[contains(text(), 'Имя')]");
    private By paymentIcons = By.xpath("//img[contains(@src, 'payment-icons')]");

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 5);
    }

    public WebElement getTheNameOfTheBlockElement() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(blockTitleLocator));
    }

    public String getTheNameOfTheBlock() {
        return getTheNameOfTheBlockElement().getText();
    }

    public WebElement getLogoVisa() {
        return driver.findElement(logoVisaLocator);
    }

    public WebElement getLogoVerifiedByVisa() {
        return driver.findElement(logoVerifiedByVisaLocator);
    }

    public WebElement getLogoMasterCard() {
        return driver.findElement(logoMasterCardLocator);
    }

    public WebElement getLogoMasterCardSecureCode() {
        return driver.findElement(logoMasterCardSecureCodeLocator);
    }

    public WebElement getLogoBelcard() {
        return driver.findElement(logoBelcardLocator);
    }

    public WebElement getLink() {
        return wait.until(ExpectedConditions.elementToBeClickable(linkLocator));
    }

    public void clickLink() {
        getLink().click();
    }

    public boolean equalsCurrentToExpectedUrl() {
        return driver.getCurrentUrl().equals(expectedUrl);
    }

    public void enterPhoneNumber() {
        driver.findElement(phoneNumberLocator).sendKeys(testPhoneNumber);
    }

    public void enterAmount() {
        driver.findElement(amountLocator).sendKeys(testAmount);
    }

    public boolean buttonContinueEnabled() {
        return driver.findElement(buttonContinueLocator).isEnabled();
    }

    public void clickContinueButton() {
        driver.findElement(buttonContinueLocator).click();
    }

    public WebElement paymentFormDisplayed() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(paymentFormLocator));
    }

    public void openTab(String tabName) {
        WebElement buttonSelectHeader = driver.findElement(buttonSelectHeaderLocator);
        buttonSelectHeader.click();
        WebElement tab = driver.findElement(By.xpath("//p[contains(text(),'" + tabName + "')]"));
        tab.click();
    }

    public String getPlaceholder(String fieldName) {
        WebElement input = driver.findElement(By.id(fieldName));
        return input.getAttribute("placeholder");
    }

    public void checkPlaceholders(String tabName, Map<String, String> expectedPlaceholders) {
        openTab(tabName);
        for (Map.Entry<String, String> entry : expectedPlaceholders.entrySet()) {
            String actual = getPlaceholder(entry.getKey());
            if (!actual.equals(entry.getValue())) {
                throw new RuntimeException("Ошибка в " + tabName + ": ожидалось " + entry.getValue() + ", получено " + actual);
            }
        }
    }

    public String getAmountText() {
        WebElement iframe = driver.findElement(paymentFormLocator);
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframe));
        WebElement amountSpan = wait.until(ExpectedConditions.visibilityOfElementLocated(amountSpanLocator));
        return amountSpan.getText();
    }

    public String getAmountButtonText() {
        return driver.findElement(amountButtonLocator).getText();
    }

    public String getDisplayedPhone() {
        return driver.findElement(phoneDisplayLocator).getText();
    }

    public String getCardNumberPlaceholder() {
        return driver.findElement(cardNumberPlaceholderLocator).getText();
    }

    public String getValidityPeriodPlaceholder() {
        return driver.findElement(validityPeriodPlaceholderLocator).getText();
    }

    public String getCvcPlaceholder() {
        return driver.findElement(cvcPlaceholderLocator).getText();
    }

    public String getNameAndSurnamePlaceholder() {
        return driver.findElement(nameAndSurnamePlaceholderLocator).getText();
    }

    public int getPaymentIconsCount() {
        List<WebElement> icons = driver.findElements(paymentIcons);
        return icons.size();
    }
}
