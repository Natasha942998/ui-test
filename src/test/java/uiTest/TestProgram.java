package uiTest;


import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Map;

import static com.codeborne.selenide.Selenide.open;

public class TestProgram {
    private Locators locators = new Locators();
    private static WebDriver driver;

    private static void configuratioRemote() {
        Configuration.baseUrl = "https://demoqa.com/";
        if (System.getenv("StartRemote").equals("yes")) {
            Configuration.remote = System.getenv("SELENOID_URI");
            Configuration.browser = "chrome";
        }

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        options.addArguments("--ignore-certificate-errors");
        options.addArguments("--window-size=1920,1080");

        options.setCapability("browserName", "chrome");
        options.setCapability("acceptInsecureCerts", "true");
        options.setCapability("selenoid:options", Map.of(
                "enableVNC", true
        ));

        URI selenoidURI = null;
        try {
            selenoidURI = new URI(Configuration.remote);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
        try {
            driver = new RemoteWebDriver(selenoidURI.toURL(),options);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    @BeforeAll
    public static void setUp() throws MalformedURLException, URISyntaxException {
        configuratioRemote();
    }

    @BeforeEach
    public void prepareForTest(TestInfo testInfo) {
        open("/");
    }

    @AfterAll
    public static void tearDown() {
        Selenide.closeWebDriver();
    }

    @Test
    @DisplayName("Переход в раздел Elements")
    public void programTest() {
        locators.clickButtonElements("Elements");
        locators.checkTextInTitle("Text Box");
          }
}
