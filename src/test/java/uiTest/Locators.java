package uiTest;

import com.codeborne.selenide.Condition;

import static com.codeborne.selenide.Selenide.$x;

public class Locators {

    public void clickButtonElements(String name) {
        $x("//h5[text()='Elements']").click();
    }
    public void checkTextInTitle(String name) {
        $x("//span[text()='Text Box']").shouldHave(Condition.oneOfExactTexts(name));
    }
}