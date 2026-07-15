package ui;

import api.client.UserClient;
import api.model.User;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import ui.factory.BrowserDriverFactory;
import ui.page.ForgotPasswordPage;
import ui.page.MainPage;
import ui.page.LoginPage;
import ui.page.RegisterPage;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class LoginUiTest {
    private WebDriver driver;
    private UserClient userClient;
    private User testUser;
    private String accessToken;

    private final String browser;

    public LoginUiTest(String browser) {
        this.browser = browser;
    }

    @Parameterized.Parameters(name = "Браузер: {0}")
    public static Collection<Object[]> getTestData() {
        return BrowserDriverFactory.getBrowsersList();
    }

    @Before
    public void setUp() {
        System.setProperty("browser", browser);

        driver = BrowserDriverFactory.getDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().deleteAllCookies();

        userClient = new UserClient();
        String uniqueId = String.valueOf(System.currentTimeMillis());
        testUser = new User("ui_login_" + uniqueId + "@yandex.ru", "pass1234", "Natalya");

        Response response = userClient.createUser(testUser);
        if (response.statusCode() == 200) {
            accessToken = response.path("accessToken");
        }
    }

    @After
    public void tearDown() {
        BrowserDriverFactory.closeDriver();

        if (accessToken != null && !accessToken.isEmpty()) {
            userClient.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Вход по кнопке 'Войти в аккаунт' на главной")
    public void testLoginFromMainPageButton() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.open();
        mainPage.clickLoginAccountButton();
        loginPage.login(testUser.getEmail(), testUser.getPassword());


        assertTrue("Должна быть активна вкладка конструктора", mainPage.isBunTabActive());
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    public void testLoginFromPersonalAccountButton() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.open();
        mainPage.clickPersonalAccountButton();
        loginPage.login(testUser.getEmail(), testUser.getPassword());


        assertTrue("Должна быть активна вкладка конструктора", mainPage.isBunTabActive());
    }

    @Test
    @DisplayName("Вход через ссылку 'Войти' на странице регистрации")
    public void testLoginFromRegisterPageLink() {
        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);

        registerPage.open();
        registerPage.clickLoginLink();
        loginPage.login(testUser.getEmail(), testUser.getPassword());


        assertTrue("Должна быть активна вкладка конструктора", mainPage.isBunTabActive());
    }

    @Test
    @DisplayName("Вход через ссылку 'Войти' на странице восстановления пароля")
    public void testLoginFromForgotPasswordPageLink() {
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        MainPage mainPage = new MainPage(driver);

        forgotPasswordPage.open();
        forgotPasswordPage.clickLoginLink();
        loginPage.login(testUser.getEmail(), testUser.getPassword());


        assertTrue("Должна быть активна вкладка конструктора", mainPage.isBunTabActive());
    }
}