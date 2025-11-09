package ru.yandex.practicum.stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.yandex.practicum.stellarburgers.pageobjects.MainPage;
import ru.yandex.practicum.stellarburgers.utils.DriverFactory;

import static org.junit.Assert.assertTrue;

@DisplayName("Тесты раздела 'Конструктор'")
public class ConstructorTest {

    private WebDriver driver;
    private MainPage mainPage;

    @Before
    public void setUp() {
        driver = DriverFactory.createDriver();
        mainPage = new MainPage(driver);
        mainPage.open();
    }

    @Test
    @DisplayName("Переход к разделу 'Булки'")
    @Description("Проверка перехода к разделу 'Булки' в конструкторе")
    public void testNavigationToBunsSection() {
        // Сначала переходим на другую вкладку, чтобы проверить переход обратно к "Булки"
        mainPage.clickSaucesTab();

        // Клик по вкладке "Булки"
        mainPage.clickBunsTab();

        // Проверка, что вкладка "Булки" активна
        assertTrue("Вкладка 'Булки' не активна",
                mainPage.isBunsTabActive());
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    @Description("Проверка перехода к разделу 'Соусы' в конструкторе")
    public void testNavigationToSaucesSection() {
        // Клик по вкладке "Соусы"
        mainPage.clickSaucesTab();

        // Проверка, что вкладка "Соусы" активна
        assertTrue("Вкладка 'Соусы' не активна",
                mainPage.isSaucesTabActive());
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    @Description("Проверка перехода к разделу 'Начинки' в конструкторе")
    public void testNavigationToFillingsSection() {
        // Клик по вкладке "Начинки"
        mainPage.clickFillingsTab();

        // Проверка, что вкладка "Начинки" активна
        assertTrue("Вкладка 'Начинки' не активна",
                mainPage.isFillingsTabActive());
    }

    @After
    public void tearDown() {
        // Закрытие браузера
        if (driver != null) {
            driver.quit();
        }
    }
}
