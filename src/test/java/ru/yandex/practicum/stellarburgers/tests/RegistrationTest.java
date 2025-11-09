package ru.yandex.practicum.stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.practicum.stellarburgers.helpers.User;
import ru.yandex.practicum.stellarburgers.helpers.UserApiHelper;
import ru.yandex.practicum.stellarburgers.pageobjects.LoginPage;
import ru.yandex.practicum.stellarburgers.pageobjects.MainPage;
import ru.yandex.practicum.stellarburgers.pageobjects.RegistrationPage;
import ru.yandex.practicum.stellarburgers.utils.DriverFactory;

import static org.junit.Assert.assertTrue;

@DisplayName("Тесты регистрации пользователя")
public class RegistrationTest {

    private WebDriver driver;
    private MainPage mainPage;
    private RegistrationPage registrationPage;
    private LoginPage loginPage;
    private UserApiHelper apiHelper;
    private User testUser;

    @Before
    public void setUp() {
        driver = DriverFactory.createDriver();
        mainPage = new MainPage(driver);
        registrationPage = new RegistrationPage(driver);
        loginPage = new LoginPage(driver);
        apiHelper = new UserApiHelper();
    }

    @Test
    @DisplayName("Успешная регистрация пользователя")
    @Description("Проверка успешной регистрации нового пользователя с корректными данными")
    public void testSuccessfulRegistration() {
        // Генерация уникальных данных для нового пользователя
        String timestamp = String.valueOf(System.currentTimeMillis());
        String email = "test_user_" + timestamp + "@example.com";
        String password = "password123";
        String name = "TestUser" + timestamp;

        testUser = new User(email, password, name);

        // Переход на главную страницу
        mainPage.open();

        // Переход на страницу регистрации через кнопку "Войти в аккаунт"
        mainPage.clickLoginButton();
        loginPage.clickRegisterLink();

        // Регистрация нового пользователя
        registrationPage.register(name, email, password);

        // Проверка успешной регистрации - должна открыться страница входа
        assertTrue("Страница входа не отображается после успешной регистрации",
                loginPage.isLoginPageDisplayed());
    }

    @Test
    @DisplayName("Ошибка регистрации с некорректным паролем")
    @Description("Проверка отображения ошибки при регистрации с паролем менее 6 символов")
    public void testRegistrationWithInvalidPassword() {
        // Данные для регистрации с некорректным паролем
        String timestamp = String.valueOf(System.currentTimeMillis());
        String email = "test_user_" + timestamp + "@example.com";
        String shortPassword = "12345"; // Пароль из 5 символов (менее 6)
        String name = "TestUser" + timestamp;

        // Переход на главную страницу
        mainPage.open();

        // Переход на страницу регистрации
        mainPage.clickLoginButton();
        loginPage.clickRegisterLink();

        // Попытка регистрации с некорректным паролем
        registrationPage.register(name, email, shortPassword);

        // Проверка отображения ошибки "Некорректный пароль"
        assertTrue("Ошибка 'Некорректный пароль' не отображается",
                registrationPage.isIncorrectPasswordErrorDisplayed());
    }

    @After
    public void tearDown() {
        // Удаление тестового пользователя через API, если он был создан
        if (testUser != null && apiHelper != null) {
            try {
                // Авторизуемся для получения токена
                apiHelper.loginUser(testUser.getEmail(), testUser.getPassword());
                // Удаляем пользователя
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
