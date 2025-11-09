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
import ru.yandex.practicum.stellarburgers.pageobjects.ProfilePage;
import ru.yandex.practicum.stellarburgers.utils.DriverFactory;

import static org.junit.Assert.assertTrue;

@DisplayName("Тесты навигации в личный кабинет")
public class ProfileNavigationTest {

    private WebDriver driver;
    private MainPage mainPage;
    private LoginPage loginPage;
    private ProfilePage profilePage;
    private UserApiHelper apiHelper;
    private User testUser;

    @Before
    public void setUp() {
        driver = DriverFactory.createDriver();
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        profilePage = new ProfilePage(driver);
        apiHelper = new UserApiHelper();

        // Создание тестового пользователя через API
        String timestamp = String.valueOf(System.currentTimeMillis());
        testUser = new User(
                "test_user_" + timestamp + "@example.com",
                "password123",
                "TestUser" + timestamp
        );
        apiHelper.createUser(testUser);

        // Авторизация
        mainPage.open();
        mainPage.clickLoginButton();
        loginPage.login(testUser.getEmail(), testUser.getPassword());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на 'Конструктор'")
    @Description("Проверка перехода из личного кабинета в конструктор по кнопке 'Конструктор'")
    public void testNavigationFromProfileToConstructorViaButton() {
        // Переход в личный кабинет
        mainPage.clickPersonalAccountButton();

        // Проверка, что мы в личном кабинете
        assertTrue("Страница профиля не отображается",
                profilePage.isProfilePageDisplayed());

        // Клик по кнопке "Конструктор"
        mainPage.clickConstructorButton();

        // Проверка отображения кнопки "Оформить заказ" на главной странице
        assertTrue("Кнопка 'Оформить заказ' не отображается после перехода в конструктор",
                mainPage.isPlaceOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на логотип")
    @Description("Проверка перехода из личного кабинета в конструктор по логотипу Stellar Burgers")
    public void testNavigationFromProfileToConstructorViaLogo() {
        // Переход в личный кабинет
        mainPage.clickPersonalAccountButton();

        // Проверка, что мы в личном кабинете
        assertTrue("Страница профиля не отображается",
                profilePage.isProfilePageDisplayed());

        // Клик по логотипу Stellar Burgers
        mainPage.clickLogo();

        // Проверка отображения кнопки "Оформить заказ" на главной странице
        assertTrue("Кнопка 'Оформить заказ' не отображается после перехода в конструктор",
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
