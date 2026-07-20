package ui.page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {
    private final WebDriverWait wait;
    private final By exitButton = By.xpath(".//button[text()='Выход']");

    public ProfilePage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Кликнуть по кнопке 'Выйти' на странице профиля")
    public void clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(exitButton)).click();
    }

    @Step("Отобржение кнопки 'Выйти'")
    public boolean isLogoutButtonVisible() {
        return wait.until(ExpectedConditions.elementToBeClickable(exitButton)).isDisplayed();
    }
}

