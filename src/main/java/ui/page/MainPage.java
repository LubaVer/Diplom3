package ui.page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ui.factory.Config;

import java.time.Duration;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By loginAccountButton = By.xpath(".//button[text()='Войти в аккаунт']");
    private final By personalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");
    private final By constructorButton = By.xpath(".//*[contains(text(),'Конструктор')]");
    private final By bunTab = By.xpath(".//span[text()='Булки']/parent::div");
    private final By sauceTab = By.xpath(".//span[text()='Соусы']/parent::div");
    private final By fillingTab = By.xpath(".//span[text()='Начинки']/parent::div");
    private final By burgerLogo = By.xpath(".//header/nav/div/a");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get(Config.BASE_URL + "/");
    }

    @Step("Кликнуть по кнопке 'Войти в аккаунт' на главной странице")
    public void clickLoginAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginAccountButton)).click();
    }

    @Step("Кликнуть по кнопке 'Личный Кабинет' в шапке")
    public void clickPersonalAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
    }

    @Step("Кликнуть по логотипу в шапке")
    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(burgerLogo)).click();
    }

    @Step("Перейти на вкладку 'Булки'")
    public void clickBunTab() {
        wait.until(ExpectedConditions.elementToBeClickable(bunTab)).click();
    }

    @Step("Перейти на вкладку 'Соусы'")
    public void clickSauceTab() {
        wait.until(ExpectedConditions.elementToBeClickable(sauceTab)).click();
    }

    @Step("Перейти на вкладку 'Начинки'")
    public void clickFillingTab() {
        wait.until(ExpectedConditions.elementToBeClickable(fillingTab)).click();
    }

    @Step("Кликнуть по кнопке 'Конструктор' в шапке")
    public void clickConstructorButton() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorButton)).click();
    }

    public boolean isBunTabActive() {
        return wait.until(ExpectedConditions.attributeContains(bunTab, "class", "tab_tab_type_current"));
    }

    public boolean isSauceTabActive() {
        return wait.until(ExpectedConditions.attributeContains(sauceTab, "class", "tab_tab_type_current"));
    }

    public boolean isFillingTabActive() {
        return wait.until(ExpectedConditions.attributeContains(fillingTab, "class", "tab_tab_type_current"));
    }
}