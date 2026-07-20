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
import service.LoginService;
import ui.factory.BrowserDriverFactory;
import ui.factory.Config;
import ui.page.LoginPage;
import ui.page.MainPage;
import ui.page.ProfilePage;

import java.util.Collection;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class NavigationTest {
    private WebDriver driver;
    private UserClient userClient;
    private User testUser;
    private String accessToken;

    private final String browser;

    public NavigationTest(String browser) {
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
    @DisplayName("Переход в 'Личный кабинет'")
    public void testPersonalAccountNavigation() {
        LoginService loginService = new LoginService(driver, testUser);
        MainPage mainPage = new MainPage(driver);
        ProfilePage profilePage = new ProfilePage(driver);
        loginService.login();

        mainPage.clickPersonalAccountButton();

        assertTrue("страница входа не загрузилась", profilePage.isLogoutButtonVisible());
        String currentUrl = driver.getCurrentUrl();
        assertEquals("Переход в личный кабинет не произошел", Config.BASE_URL + "/account/profile", currentUrl);
    }

    @Test
    @DisplayName("Переход из 'Личный кабинет' на главную по кнопке конструктор")
    public void testPersonalAccountToConstructorNavigation() {
        LoginService loginService = new LoginService(driver, testUser);
        MainPage mainPage = new MainPage(driver);
        ProfilePage profilePage = new ProfilePage(driver);
        loginService.login();

        mainPage.clickPersonalAccountButton();

        assertTrue("страница входа не загрузилась", profilePage.isLogoutButtonVisible());
        String currentUrl = driver.getCurrentUrl();
        assertEquals("Переход в личный кабинет не произошел", Config.BASE_URL + "/account/profile", currentUrl);

        mainPage.clickConstructorButton();

        assertTrue("Главная страница не загрузилась", mainPage.isBunTabActive());
        currentUrl = driver.getCurrentUrl();
        assertEquals("Переход на главную не произошел", Config.BASE_URL + "/", currentUrl);
    }

    @Test
    @DisplayName("Переход из 'Личный кабинет' на главную по логотипу")
    public void testPersonalAccountToConstructorByLogoNavigation() {
        LoginService loginService = new LoginService(driver, testUser);
        MainPage mainPage = new MainPage(driver);
        ProfilePage profilePage = new ProfilePage(driver);
        loginService.login();

        mainPage.clickPersonalAccountButton();

        assertTrue("страница входа не загрузилась", profilePage.isLogoutButtonVisible());
        String currentUrl = driver.getCurrentUrl();
        assertEquals("Переход в личный кабинет не произошел", Config.BASE_URL + "/account/profile", currentUrl);

        mainPage.clickLogo();

        assertTrue("Главная страница не загрузилась", mainPage.isBunTabActive());
        currentUrl = driver.getCurrentUrl();
        assertEquals("Переход на главную не произошел", Config.BASE_URL + "/", currentUrl);
    }

    @Test
    @DisplayName("Переход неавторизованного пользователя в 'Личный кабинет'")
    public void testPersonalAccountWithoutAuthNavigation() {
        MainPage mainPage = new MainPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        mainPage.open();
        mainPage.clickPersonalAccountButton();

        assertTrue("страница входа не загрузилась", loginPage.isLoginButtonVisible());
        String currentUrl = driver.getCurrentUrl();
        assertEquals("Переход в личный кабинет не произошел", Config.BASE_URL + "/login", currentUrl);
    }
}