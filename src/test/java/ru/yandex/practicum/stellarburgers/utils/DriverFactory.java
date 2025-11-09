package ru.yandex.practicum.stellarburgers.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class DriverFactory {

    private static final String BROWSER_PROPERTY = "browser";
    private static final String DEFAULT_BROWSER = "chrome";

    public static WebDriver createDriver() {
        String browser = System.getProperty(BROWSER_PROPERTY, DEFAULT_BROWSER).toLowerCase();
        WebDriver driver;

        switch (browser) {
            case "yandex":
                driver = createYandexDriver();
                break;
            case "chrome":
            default:
                driver = createChromeDriver();
                break;
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        return driver;
    }

    private static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        return new ChromeDriver(options);
    }

    private static WebDriver createYandexDriver() {
        WebDriverManager.chromedriver().driverVersion("latest").setup();
        ChromeOptions options = new ChromeOptions();

        // Yandex Browser на macOS обычно находится здесь
        String yandexBinaryPath = "/Applications/Yandex.app/Contents/MacOS/Yandex";
        options.setBinary(yandexBinaryPath);
        options.addArguments("--remote-allow-origins=*");

        return new ChromeDriver(options);
    }
}
