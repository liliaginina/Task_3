package ru.yandex.practicum.stellarburgers.pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

    // Поле ввода имени
    @FindBy(xpath = "//label[text()='Имя']/following-sibling::input")
    private WebElement nameInput;

    // Поле ввода email
    @FindBy(xpath = "//label[text()='Email']/following-sibling::input")
    private WebElement emailInput;

    // Поле ввода пароля
    @FindBy(xpath = "//label[text()='Пароль']/following-sibling::input")
    private WebElement passwordInput;

    // Кнопка "Зарегистрироваться"
    @FindBy(xpath = "//button[text()='Зарегистрироваться']")
    private WebElement registerButton;

    // Ссылка "Войти"
    @FindBy(xpath = "//a[@href='/login']")
    private WebElement loginLink;

    // Сообщение об ошибке для некорректного пароля
    @FindBy(xpath = "//p[text()='Некорректный пароль']")
    private WebElement incorrectPasswordError;

    // Заголовок "Регистрация"
    @FindBy(xpath = "//h2[text()='Регистрация']")
    private WebElement registrationHeader;

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ввести имя: {name}")
    public void enterName(String name) {
        waitForElementToBeVisible(nameInput);
        nameInput.clear();
        nameInput.sendKeys(name);
    }

    @Step("Ввести email: {email}")
    public void enterEmail(String email) {
        waitForElementToBeVisible(emailInput);
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    @Step("Ввести пароль")
    public void enterPassword(String password) {
        waitForElementToBeVisible(passwordInput);
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    @Step("Нажать кнопку 'Зарегистрироваться'")
    public void clickRegisterButton() {
        waitForElementToBeClickable(registerButton);
        registerButton.click();
    }

    @Step("Выполнить регистрацию с данными: {name}, {email}")
    public void register(String name, String email, String password) {
        enterName(name);
        enterEmail(email);
        enterPassword(password);
        clickRegisterButton();
    }

    @Step("Нажать на ссылку 'Войти'")
    public void clickLoginLink() {
        waitForElementToBeClickable(loginLink);
        loginLink.click();
    }

    @Step("Проверить отображение ошибки 'Некорректный пароль'")
    public boolean isIncorrectPasswordErrorDisplayed() {
        try {
            waitForElementToBeVisible(incorrectPasswordError);
            return incorrectPasswordError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить отображение страницы регистрации")
    public boolean isRegistrationPageDisplayed() {
        try {
            waitForElementToBeVisible(registrationHeader);
            return registrationHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
