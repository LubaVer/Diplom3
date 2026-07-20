package service;

import api.model.User;
import org.openqa.selenium.WebDriver;
import ui.page.LoginPage;
import ui.page.MainPage;

import static org.junit.Assert.assertTrue;

public class LoginService {
    private final MainPage mainPage;
    private final LoginPage loginPage;
    private final User user;

    public LoginService(WebDriver driver, User testUser) {
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        user = testUser;
    }

    public void login() {
        mainPage.open();
        mainPage.clickPersonalAccountButton();
        loginPage.login(user.getEmail(), user.getPassword());

        assertTrue("Должна быть активна вкладка конструктора", mainPage.isBunTabActive());
    }
}
