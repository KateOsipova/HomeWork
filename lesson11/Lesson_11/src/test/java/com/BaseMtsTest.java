package com;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Description;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.Map;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BaseMtsTest {
    private WebDriver driver;
    private BasePage basePage;
    public static final String URL = "http://mts.by";

    @BeforeAll
    public void setUp() {
        driver = WebDriverManager.chromedriver().create();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        driver.get(URL);
        basePage = new BasePage(driver);

        WebElement acceptButton = driver.findElement(By.xpath("//button[contains(text(),'Принять')]"));
        if (acceptButton.isDisplayed()) {
            acceptButton.click();
        }
    }

    @BeforeEach
    public void openHomePage() {
        driver.get(URL);
    }

    @Test
    @DisplayName("Проверка названия блока «Онлайн пополнение без комиссии»")
    @Description("Проверка наличия названия блока и его соответствия ожидаемому значению")
    public void checkTheNameOfTheBlock() {
        String expectNameOfTheBlock = "Онлайн пополнение\n" +
                "без комиссии";
        assertNotNull(basePage.getTheNameOfTheBlockElement(), "Название блока не найдено.");
        assertTrue(basePage.getTheNameOfTheBlock().equals(expectNameOfTheBlock), "Название блока не совпадает.");
    }

    @Test
    @DisplayName("Проверка наличия логотипов платёжных систем")
    @Description("Проверка визуальных элементов, подтверждающих поддержку платежных систем Visa, MasterCard, Белкарт, " +
            "технологий дополнительной защиты при онлайн-операциях Verified By Visa и MasterCard SecureCode")
    public void checkLogos() {
        assertTrue(basePage.getLogoVisa().isDisplayed(), "Логотип 'Visa' отсутствует.");
        assertTrue(basePage.getLogoVerifiedByVisa().isDisplayed(), "Логотип 'Verified By Visa' отсутствует.");
        assertTrue(basePage.getLogoMasterCard().isDisplayed(), "Логотип 'MasterCard' отсутствует.");
        assertTrue(basePage.getLogoMasterCardSecureCode().isDisplayed(), "Логотип 'MasterCard SecureCode' отсутствует.");
        assertTrue(basePage.getLogoBelcard().isDisplayed(), "Логотип 'Белкарт' отсутствует.");
    }

    @Test
    @DisplayName("Проверка работы ссылки «Подробнее о сервисе»")
    @Description("Проверка наличия ссылки 'Подробнее о сервисе' и перехода на корректную страницу после нажатия")
    public void checkTheLink() {
        assertTrue(basePage.getLink().isDisplayed(), "Ссылка 'Подробнее о сервисе' не отображается.");
        basePage.clickLink();
        assertTrue(basePage.equalsCurrentToExpectedUrl(), "Переход по ссылке 'Подробнее о сервисе' не произошел.");
    }

    @Test
    @DisplayName("Заполнение полей и проверка работы кнопки 'Продолжить'")
    @Description("Проверка, что после ввода номера телефона и суммы кнопка 'Продолжить' становится активной и по нажатию " +
            "открывается форма оплаты")
    public void checkTheButtonContinue() {
        basePage.enterPhoneNumber();
        basePage.enterAmount();
        assertTrue(basePage.buttonContinueEnabled(), "Кнопка 'Продолжить' должна быть  активна.");
        basePage.clickContinueButton();
        assertNotNull(basePage.paymentFormDisplayed(), "Форма оплаты не появилась.");
    }

    @Test
    @DisplayName("Проверка надписей в незаполненных полях каждого варианта оплаты услуг")
    @Description("Проверка, что в незаполненных полях для каждого варианта оплаты услуг: услуги связи, домашний интернет, " +
            "рассрочка, надписи являются корректными")
    public void testPlaceholders() {
        basePage.checkPlaceholders("Услуги связи", Map.of(
                "connection-phone", "Номер телефона",
                "connection-sum", "Сумма",
                "connection-email", "E-mail для отправки чека"));

        basePage.checkPlaceholders("Домашний интернет", Map.of(
                "internet-phone", "Номер абонента",
                "internet-sum", "Сумма",
                "internet-email", "E-mail для отправки чека"));

        basePage.checkPlaceholders("Рассрочка", Map.of(
                "score-instalment", "Номер счета на 44",
                "instalment-sum", "Сумма",
                "instalment-email", "E-mail для отправки чека"));

        basePage.checkPlaceholders("Задолженность", Map.of(
                "score-arrears", "Номер счета на 2073",
                "arrears-sum", "Сумма",
                "arrears-email", "E-mail для отправки чека"));
    }

    @Test
    @DisplayName("Проверка корректности отображения суммы, номера телефона, а также надписей в незаполненных " +
            "полях для ввода реквизитов карты, наличия иконок платёжных систем для варианта «Услуги связи»")
    @Description("Проверка формы оплаты для варианта «Услуги связи»: корректность отображения суммы(в том числе на кнопке), " +
            "номера телефона, надписей в незаполненных полях ввода реквизитов карты, а также наличие иконок платёжных систем.")
    public void testPaymentForm() {
        checkTheButtonContinue();
        assertTrue(basePage.getAmountText().equals("10.00 BYN"), "Некорректное отображение суммы в открывшемся окне.");
        assertTrue(basePage.getAmountButtonText().equals("Оплатить 10.00 BYN"), "Некорректное отображение суммы на кнопке.");
        assertTrue(basePage.getDisplayedPhone().contains("297777777"), "Некорректное отображение номера телефона в " +
                "открывшемся окне.");
        assertTrue(basePage.getCardNumberPlaceholder().equals("Номер карты"), "В незаполненном поле для ввода реквизитов " +
                "карты ожидается надпись 'Номер карты'.");
        assertTrue(basePage.getValidityPeriodPlaceholder().equals("Срок действия"), "В незаполненном поле для ввода реквизитов " +
                "карты ожидается надпись 'Срок действия'.");
        assertTrue(basePage.getCvcPlaceholder().equals("CVC"), "В незаполненном поле для ввода реквизитов карты " +
                "ожидается надпись 'CVC'.");
        assertTrue(basePage.getNameAndSurnamePlaceholder().equals("Имя и фамилия на карте"), "В незаполненном поле для ввода " +
                "реквизитов карты ожидается надпись 'Имя и фамилия на карте'.");
        assertTrue(basePage.getPaymentIconsCount() == 5, "Ожидалось 5 иконок платежных систем.");
    }

    @AfterAll
    public void close() {
        if (driver != null) {
            driver.quit();
        }
    }
}
