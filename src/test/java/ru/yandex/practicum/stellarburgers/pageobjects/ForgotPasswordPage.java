package ru.yandex.practicum.stellarburgers.pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ForgotPasswordPage extends BasePage {

    // Поле ввода email
    @FindBy(xpath = "//label[text()='Email']/following-sibling::input")
    private WebElement emailInput;

    // Кнопка "Восстановить"
    @FindBy(xpath = "//button[text()='Восстановить']")
    private WebElement restoreButton;

    // Ссылка "Войти"
    @FindBy(xpath = "//a[@href='/login']")
    private WebElement loginLink;

    // Заголовок "Восстановление пароля"
    @FindBy(xpath = "//h2[text()='Восстановление пароля']")
    private WebElement forgotPasswordHeader;

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажать на ссылку 'Войти'")
    public void clickLoginLink() {
        waitForElementToBeClickable(loginLink);
        loginLink.click();
    }

    @Step("Проверить отображение страницы восстановления пароля")
    public boolean isForgotPasswordPageDisplayed() {
        try {
            waitForElementToBeVisible(forgotPasswordHeader);
            return forgotPasswordHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
