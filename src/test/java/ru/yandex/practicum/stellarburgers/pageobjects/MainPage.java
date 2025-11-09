package ru.yandex.practicum.stellarburgers.pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import ru.yandex.practicum.stellarburgers.utils.Constants;

public class MainPage extends BasePage {

    // Кнопка "Войти в аккаунт" на главной странице
    @FindBy(xpath = "//button[text()='Войти в аккаунт']")
    private WebElement loginButton;

    // Кнопка "Личный Кабинет"
    @FindBy(xpath = "//p[text()='Личный Кабинет']")
    private WebElement personalAccountButton;

    // Логотип Stellar Burgers
    @FindBy(xpath = "//div[@class='AppHeader_header__logo__2D0X2']")
    private WebElement logo;

    // Кнопка "Конструктор"
    @FindBy(xpath = "//p[text()='Конструктор']")
    private WebElement constructorButton;

    // Кнопка "Оформить заказ"
    @FindBy(xpath = "//button[text()='Оформить заказ']")
    private WebElement placeOrderButton;

    // Вкладки конструктора
    @FindBy(xpath = "//span[text()='Булки']")
    private WebElement bunsTab;

    @FindBy(xpath = "//span[text()='Соусы']")
    private WebElement saucesTab;

    @FindBy(xpath = "//span[text()='Начинки']")
    private WebElement fillingsTab;

    // Активная вкладка (проверка через родительский div с классом)
    @FindBy(xpath = "//div[contains(@class, 'tab_tab_type_current')]//span[text()='Булки']")
    private WebElement activeBunsTab;

    @FindBy(xpath = "//div[contains(@class, 'tab_tab_type_current')]//span[text()='Соусы']")
    private WebElement activeSaucesTab;

    @FindBy(xpath = "//div[contains(@class, 'tab_tab_type_current')]//span[text()='Начинки']")
    private WebElement activeFillingsTab;

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get(Constants.BASE_URL);
    }

    @Step("Нажать на кнопку 'Войти в аккаунт'")
    public void clickLoginButton() {
        waitForElementToBeClickable(loginButton);
        loginButton.click();
    }

    @Step("Нажать на кнопку 'Личный Кабинет'")
    public void clickPersonalAccountButton() {
        safeClick(personalAccountButton);
    }

    @Step("Нажать на логотип Stellar Burgers")
    public void clickLogo() {
        waitForElementToBeClickable(logo);
        logo.click();
    }

    @Step("Нажать на кнопку 'Конструктор'")
    public void clickConstructorButton() {
        waitForElementToBeClickable(constructorButton);
        constructorButton.click();
    }

    @Step("Нажать на вкладку 'Булки'")
    public void clickBunsTab() {
        waitForElementToBeClickable(bunsTab);
        bunsTab.click();
    }

    @Step("Нажать на вкладку 'Соусы'")
    public void clickSaucesTab() {
        waitForElementToBeClickable(saucesTab);
        saucesTab.click();
    }

    @Step("Нажать на вкладку 'Начинки'")
    public void clickFillingsTab() {
        waitForElementToBeClickable(fillingsTab);
        fillingsTab.click();
    }

    @Step("Проверить отображение кнопки 'Оформить заказ'")
    public boolean isPlaceOrderButtonDisplayed() {
        waitForElementToBeVisible(placeOrderButton);
        return placeOrderButton.isDisplayed();
    }

    @Step("Проверить, что вкладка 'Булки' активна")
    public boolean isBunsTabActive() {
        try {
            waitForElementToBeVisible(activeBunsTab);
            return activeBunsTab.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить, что вкладка 'Соусы' активна")
    public boolean isSaucesTabActive() {
        try {
            waitForElementToBeVisible(activeSaucesTab);
            return activeSaucesTab.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить, что вкладка 'Начинки' активна")
    public boolean isFillingsTabActive() {
        try {
            waitForElementToBeVisible(activeFillingsTab);
            return activeFillingsTab.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
