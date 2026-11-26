package pageobjects;

import commons.BasePage;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import pageuis.PersonalDetailsPageUI;

public class PersonalDetailPageObject extends BasePage {
    private final WebDriver driver;

    public PersonalDetailPageObject(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public void clickToProfileImage() {
        waitForElementClickable(PersonalDetailsPageUI.PROFILE_IMAGE);
        clickToElement(PersonalDetailsPageUI.PROFILE_IMAGE);
    }

    public String getErrorMessageAtProfileImage() {
        waitForElementVisible(PersonalDetailsPageUI.PROFILE_IMAGE_ERROR_MESSAGE);
        return getElementText(PersonalDetailsPageUI.PROFILE_IMAGE_ERROR_MESSAGE);
    }

    public Dimension getProfileNaturalImageSize() {
        waitForElementVisible(PersonalDetailsPageUI.PROFILE_IMAGE);
        int x = Integer.parseInt(getElementDOMProperty(PersonalDetailsPageUI.PROFILE_IMAGE, "naturalWidth"));
        int y = Integer.parseInt(getElementDOMProperty(PersonalDetailsPageUI.PROFILE_IMAGE, "naturalHeight"));
        return new Dimension(x, y);
    }

    public void waitForImageSizeChanged(String oldSize) {
        waitForElementSizeChanged(PersonalDetailsPageUI.PROFILE_IMAGE, oldSize);
    }
}
