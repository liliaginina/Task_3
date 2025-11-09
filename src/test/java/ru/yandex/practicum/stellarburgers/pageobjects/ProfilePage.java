package ru.yandex.practicum.stellarburgers.pageobjects;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProfilePage extends BasePage {

    // Кнопка "Выход"
    @FindBy(xpath = "//button[text()='Выход']")
    private WebElement logoutButton;

    // Поле ввода имени в профиле
    @FindBy(xpath = "//label[text()='Имя']/following-sibling::input")
    private WebElement nameInput;

    // Ссылка "Профиль" в боковом меню
    @FindBy(xpath = "//a[@href='/account/profile']")
    private WebElement profileLink;

    // Описание профиля
    @FindBy(xpath = "//p[contains(text(), 'личных данных')]")
    private WebElement profileDescription;

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажать кнопку 'Выход'")
    public void clickLogoutButton() {
        waitForElementToBeClickable(logoutButton);
        logoutButton.click();
    }

    @Step("Проверить отображение страницы профиля")
    public boolean isProfilePageDisplayed() {
        try {
            waitForElementToBeVisible(logoutButton);
            return logoutButton.isDisplayed() && nameInput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверить отображение описания профиля")
    public boolean isProfileDescriptionDisplayed() {
        try {
            waitForElementToBeVisible(profileDescription);
            return profileDescription.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
