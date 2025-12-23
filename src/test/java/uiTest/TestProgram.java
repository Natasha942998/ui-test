package uiTest;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.*;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Condition.*;

public class TestProgram {
    private Locators locators = new Locators();

    @BeforeAll
    public static void setUp() {
        Configuration.baseUrl = "https://demoqa.com";
        if (System.getenv("StartRemote") != null && System.getenv("StartRemote").equals("yes")) {
            Configuration.remote = System.getenv("SELENOID_URI");
            Configuration.browser = "chrome";
        }
    }

    @AfterAll
    public static void tearDown() {
        Selenide.closeWebDriver();
    }

    @Test
    @DisplayName("Переход в раздел Elements")
    public void elementsSectionTest() {
        locators.clickButtonElements();
        locators.checkTextInTitleTextBox();
    }

    @Test
    @DisplayName("Переход в раздел Forms")
    public void formsSectionTest() {
        locators.clickButtonForms();
        locators.checkTextInTitlePracticeForm();
    }
}