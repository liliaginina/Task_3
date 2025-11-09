package ru.yandex.practicum.stellarburgers.pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    // Поле ввода email
    @FindBy(xpath = "//label[text()='Email']/following-sibling::input")
    private WebElement emailInput;

    // Поле ввода пароля
    @FindBy(xpath = "//label[text()='Пароль']/following-sibling::input")
    private WebElement passwordInput;

    // Кнопка "Войти"
    @FindBy(xpath = "//button[text()='Войти']")
    private WebElement loginButton;

    // Ссылка "Зарегистрироваться"
    @FindBy(xpath = "//a[@href='/register']")
    private WebElement registerLink;

    // Ссылка "Восстановить пароль"
    @FindBy(xpath = "//a[@href='/forgot-password']")
    private WebElement forgotPasswordLink;

    // Заголовок "Вход"
    @FindBy(xpath = "//h2[text()='Вход']")
    private WebElement loginHeader;

    public LoginPage(WebDriver driver) {
        super(driver);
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

    @Step("Нажать кнопку 'Войти'")
    public void clickLoginButton() {
        waitForElementToBeClickable(loginButton);
        loginButton.click();
    }

    @Step("Выполнить вход с email: {email}")
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    @Step("Нажать на ссылку 'Зарегистрироваться'")
    public void clickRegisterLink() {
        waitForElementToBeClickable(registerLink);
        registerLink.click();
    }

    @Step("Нажать на ссылку 'Восстановить пароль'")
    public void clickForgotPasswordLink() {
        waitForElementToBeClickable(forgotPasswordLink);
        forgotPasswordLink.click();
    }

    @Step("Проверить отображение страницы входа")
    public boolean isLoginPageDisplayed() {
        try {
            waitForElementToBeVisible(loginHeader);
            return loginHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
