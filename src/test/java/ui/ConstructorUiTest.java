package ui;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import ui.factory.BrowserDriverFactory;
import ui.page.MainPage;
import java.util.Collection;
import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class ConstructorUiTest {
    private WebDriver driver;

    private final String browser;

    public ConstructorUiTest(String browser) {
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
        driver.manage().timeouts().implicitlyWait(10, java.util.concurrent.TimeUnit.SECONDS);
        driver.manage().deleteAllCookies();
    }

    @After
    public void tearDown() {
        BrowserDriverFactory.closeDriver();
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    @Description("Проверка активации вкладки 'Соусы' при клике на неё")
    public void testConstructorSauceTabSwitching() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        mainPage.clickSauceTab();

        assertTrue("Раздел Соусы должен выделиться как активный", mainPage.isSauceTabActive());
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    @Description("Проверка активации вкладки 'Начинки' при клике на неё")
    public void testConstructorFillingTabSwitching() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        mainPage.clickFillingTab();

        assertTrue("Раздел Начинки должен выделиться как активный", mainPage.isFillingTabActive());
    }

    @Test
    @DisplayName("Переход к разделу 'Булки'")
    @Description("Проверка активации вкладки 'Булки' после переключения на другой раздел")
    public void testConstructorBunTabSwitching() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();

        mainPage.clickSauceTab();
        mainPage.clickBunTab();

        assertTrue("Раздел Булки должен снова стать активным", mainPage.isBunTabActive());
    }
}