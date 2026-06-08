package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.selenide.AllureSelenide;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.BasePage;
import pages.LoginPage;
import pages.NewProjectPage;
import utils.PropertyReader;

public class BaseTest {

    protected final String user = System.getProperty("user", PropertyReader.getProperty("user"));
    protected final String password = System.getProperty("password", PropertyReader.getProperty("password"));

    protected LoginPage loginPage;
    protected NewProjectPage projectPage;

    @BeforeMethod
    public void setup() {
        Configuration.timeout = 10000;
        Configuration.baseUrl = "https://qase.io/";
        Configuration.clickViaJs = true;
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notification");
        options.addArguments("--disable-popup_blocking");
        options.addArguments("--disable-infobars");
        Configuration.browserCapabilities = options;

        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
        loginPage = new LoginPage();
        projectPage = new NewProjectPage();
    }

    @AfterMethod(alwaysRun = true)
    @Description("Закрытие браузера")
    public void tearDown(ITestContext ctx) {
        com.codeborne.selenide.Selenide.closeWebDriver();
        ctx.removeAttribute("driver");
    }
}