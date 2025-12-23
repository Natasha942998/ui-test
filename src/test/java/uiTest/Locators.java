package uiTest;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Condition.text;

public class Locators {
    public void clickButtonElements() {
        $x("//span[contains(text(), 'Elements')]").click();
    }

    public void checkTextInTitleTextBox() {
        $x("//div[contains(text(), 'Text Box')]").should(text("Text Box"));
    }

    public void clickButtonForms() {
        $x("//span[contains(text(), 'Forms')]").click();
    }

    public void checkTextInTitlePracticeForm() {
        $x("//div[contains(text(), 'Practice Form')]").should(text("Practice Form"));
    }
}