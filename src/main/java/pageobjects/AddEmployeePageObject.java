package pageobjects;

import commons.BasePage;
import org.openqa.selenium.WebDriver;

public class AddEmployeePageObject extends BasePage {
    private final WebDriver driver;

    public AddEmployeePageObject(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
}
