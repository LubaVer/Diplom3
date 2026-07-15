package ui;

import api.client.UserClient;
import api.model.User;
import api.model.UserCredentials;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import ui.factory.BrowserDriverFactory;
import ui.page.LoginPage;
import ui.page.RegisterPage;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class RegisterUiTest {
    private WebDriver driver;
    private UserClient userClient;
    private String accessToken;

    private final String browser;

    public RegisterUiTest(String browser) {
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
    }

    @After
    public void tearDown() {
        BrowserDriverFactory.closeDriver();

        if (accessToken != null && !accessToken.isEmpty()) {
            userClient.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Успешная регистрация пользователя")
    @Description("Проверка успешного создания аккаунта с паролем из 6 и более символов")
    public void testSuccessfulRegister() {
        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        registerPage.open();
        String uniqueEmail = "ui_user_" + System.currentTimeMillis() + "@yandex.ru";
        String password = "validPassword123";

        registerPage.register("Natalya", uniqueEmail, password);

        User createdUser = new User(uniqueEmail, password, "Natalya");
        Response loginResponse = userClient.loginUser(UserCredentials.from(createdUser));
        if (loginResponse.statusCode() == 200) {
            accessToken = loginResponse.path("accessToken");
        }


        assertTrue("После успешной регистрации должна отображаться кнопка Войти",
                loginPage.isLoginButtonVisible());
    }

    @Test
    @DisplayName("Ошибка регистрации при некорректном пароле")
    @Description("Проверка валидации поля Пароль при вводе строки короче 6 символов")
    public void testRegisterWithShortPasswordError() {
        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.open();
        String uniqueEmail = "ui_user_err_" + System.currentTimeMillis() + "@yandex.ru";
        registerPage.register("Natalya", uniqueEmail, "12345");


        assertTrue("Должна отображаться ошибка некорректного пароля",
                registerPage.isPasswordErrorDisplayed());
    }
}