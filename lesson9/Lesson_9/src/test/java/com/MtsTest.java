package com;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MtsTest {
    private WebDriver driver;
    private WebDriverWait wait;
    public static final String URL = "http://mts.by";

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, 5);
        driver.manage().window().maximize();
        driver.get(URL);
        //Динамически появляющееся согласие на обработку файлов cookie
        WebElement acceptButton = driver.findElement(By.xpath("//button[contains(text(),'Принять')]"));
        if (acceptButton.isDisplayed()) {
            acceptButton.click();
        }
    }

    @Test
    @DisplayName("Проверка названия блока «Онлайн пополнение без комиссии»")
    public void checkTheNameOfTheBlock() {
        String expectNameOfTheBlock = "Онлайн пополнение\n" +
                "без комиссии";
        By blockTitleLocator = By.xpath("//*[contains(text(),'Онлайн пополнение ')]");

        WebElement blockTitle = wait.until(ExpectedConditions.presenceOfElementLocated(blockTitleLocator));

        assertNotNull(blockTitle, "Название блока не найдено.");
        assertTrue(blockTitle.getText().equals(expectNameOfTheBlock), "Название блока не совпадает.");
    }

    @Test
    @DisplayName("Проверка наличия логотипов платёжных систем")
    public void checkLogos() {
        By logoVisaLocator = By.xpath("//img[@alt='Visa']");
        By logoVerifiedByVisaLocator = By.xpath("//img[@alt='Verified By Visa']");
        By logoMasterCardLocator = By.xpath("//img[@src='/local/templates/new_design/assets/html/images/pages/index/pay/mastercard.svg']");
        By logoMasterCardSecureCodeLocator = By.xpath("//img[@alt='MasterCard Secure Code']");
        By logoBelcardLocator = By.xpath("//img[@src='/local/templates/new_design/assets/html/images/pages/index/pay/belkart.svg']");

        WebElement logoVisa = driver.findElement(logoVisaLocator);
        WebElement logoVerifiedByVisa = driver.findElement(logoVerifiedByVisaLocator);
        WebElement logoMasterCard = driver.findElement(logoMasterCardLocator);
        WebElement logoMasterCardSecureCode = driver.findElement(logoMasterCardSecureCodeLocator);
        WebElement logoBelcard = driver.findElement(logoBelcardLocator);

        assertTrue(logoVisa.isDisplayed(), "Логотип 'Visa' отсутствует.");
        assertTrue(logoVerifiedByVisa.isDisplayed(), "Логотип 'Verified By Visa' отсутствует.");
        assertTrue(logoMasterCard.isDisplayed(), "Логотип 'MasterCard' отсутствует.");
        assertTrue(logoMasterCardSecureCode.isDisplayed(), "Логотип 'MasterCard SecureCode' отсутствует.");
        assertTrue(logoBelcard.isDisplayed(), "Логотип 'Белкарт' отсутствует.");
    }

    @Test
    @DisplayName("Проверка работы ссылки «Подробнее о сервисе»")
    public void checkTheLink() {
        By linkLocator = By.xpath("//a[@href='/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/']");
        String expectedUrl = "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/";

        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(linkLocator));
        assertTrue(link.isDisplayed(), "Ссылка 'Подробнее о сервисе' не отображается.");
        link.click();

        assertTrue(driver.getCurrentUrl().equals(expectedUrl), "Переход по ссылке 'Подробнее о сервисе' не произошел.");
    }

    @Test
    @DisplayName("Заполнение полей и проверка работы кнопки «Продолжить»")
    public void checkTheButtonContinue() {
        String testNumberPhone = "297777777";
        String testAmount = "10";
        By phoneNumberLocator = By.xpath("//input[@id ='connection-phone']");
        By amountLocator = By.xpath("//input[@id ='connection-sum']");
        By buttonContinueLocator = By.xpath("(//button[@class='button button__default '])[1]");

        WebElement phoneNumber = driver.findElement(phoneNumberLocator);
        phoneNumber.sendKeys(testNumberPhone);
        WebElement amount = driver.findElement(amountLocator);
        amount.sendKeys(testAmount);
        WebElement buttonContinue = driver.findElement(buttonContinueLocator);
        assertTrue(buttonContinue.isEnabled(), "Кнопка 'Продолжить' должна быть  активна.");
        buttonContinue.click();

        By paymentFormLocator = By.xpath("//iframe[@class='bepaid-iframe']");
        WebElement paymentForm = wait.until(ExpectedConditions.presenceOfElementLocated(paymentFormLocator));
        assertNotNull(paymentForm, "Форма оплаты не появилась.");
    }

    @AfterEach
    public void close() {
        if (driver != null) {
            driver.quit();
        }
    }
}

