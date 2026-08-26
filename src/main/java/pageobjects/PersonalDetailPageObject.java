package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;

public class PersonalDetailPageObject extends BasePage {
    private final WebDriver driver;

    public PersonalDetailPageObject(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
}
