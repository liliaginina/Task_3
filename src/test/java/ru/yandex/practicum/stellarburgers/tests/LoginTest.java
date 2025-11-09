package ru.yandex.practicum.stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.practicum.stellarburgers.helpers.User;
import ru.yandex.practicum.stellarburgers.helpers.UserApiHelper;
import ru.yandex.practicum.stellarburgers.pageobjects.*;
import ru.yandex.practicum.stellarburgers.utils.DriverFactory;

import static org.junit.Assert.assertTrue;

@DisplayName("Тесты входа в систему")
public class LoginTest {

    private WebDriver driver;
    private MainPage mainPage;
    private LoginPage loginPage;
    private RegistrationPage registrationPage;
    private ForgotPasswordPage forgotPasswordPage;
    private UserApiHelper apiHelper;
    private User testUser;

    @Before
    public void setUp() {
        driver = DriverFactory.createDriver();
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registrationPage = new RegistrationPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
        apiHelper = new UserApiHelper();

        // Создание тестового пользователя через API
        String timestamp = String.valueOf(System.currentTimeMillis());
        testUser = new User(
                "test_user_" + timestamp + "@example.com",
                "password123",
                "TestUser" + timestamp
        );
        apiHelper.createUser(testUser);
    }

    @Test
    @DisplayName("Вход по кнопке 'Войти в аккаунт' на главной странице")
    @Description("Проверка входа в систему через кнопку 'Войти в аккаунт' на главной странице")
    public void testLoginViaMainPageButton() {
        // Переход на главную страницу
        mainPage.open();

        // Клик по кнопке "Войти в аккаунт"
        mainPage.clickLoginButton();

        // Вход в систему
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        // Проверка успешного входа - должна отобразиться кнопка "Оформить заказ"
        assertTrue("Кнопка 'Оформить заказ' не отображается после входа",
                mainPage.isPlaceOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный Кабинет'")
    @Description("Проверка входа в систему через кнопку 'Личный Кабинет'")
    public void testLoginViaPersonalAccountButton() {
        // Переход на главную страницу
        mainPage.open();

        // Клик по кнопке "Личный Кабинет"
        mainPage.clickPersonalAccountButton();

        // Вход в систему
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        // Проверка успешного входа - должна отобразиться кнопка "Оформить заказ"
        assertTrue("Кнопка 'Оформить заказ' не отображается после входа",
                mainPage.isPlaceOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Проверка входа в систему через ссылку 'Войти' на странице регистрации")
    public void testLoginViaRegistrationForm() {
        // Переход на главную страницу
        mainPage.open();

        // Переход на страницу регистрации
        mainPage.clickLoginButton();
        loginPage.clickRegisterLink();

        // Переход на страницу входа через ссылку "Войти"
        registrationPage.clickLoginLink();

        // Вход в систему
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        // Проверка успешного входа
        assertTrue("Кнопка 'Оформить заказ' не отображается после входа",
                mainPage.isPlaceOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверка входа в систему через ссылку 'Войти' на странице восстановления пароля")
    public void testLoginViaForgotPasswordForm() {
        // Переход на главную страницу
        mainPage.open();

        // Переход на страницу входа
        mainPage.clickLoginButton();

        // Переход на страницу восстановления пароля
        loginPage.clickForgotPasswordLink();

        // Переход на страницу входа через ссылку "Войти"
        forgotPasswordPage.clickLoginLink();

        // Вход в систему
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        // Проверка успешного входа
        assertTrue("Кнопка 'Оформить заказ' не отображается после входа",
                mainPage.isPlaceOrderButtonDisplayed());
    }

    @After
    public void tearDown() {
        // Удаление тестового пользователя через API
        if (apiHelper != null && testUser != null) {
            try {
                apiHelper.deleteUser();
            } catch (Exception e) {
                // Игнорируем ошибки при удалении
            }
        }

        // Закрытие браузера
        if (driver != null) {
            driver.quit();
        }
    }
}
