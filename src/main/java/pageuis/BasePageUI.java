package pageuis;

public class BasePageUI {
    public static final String MENU_ITEM = "xpath=//a[contains(@class,'oxd-main-menu-item')]//span[text()='%s']";
    public static final String USER_DROPDOWN = "xpath=//span[@class='oxd-userdropdown-tab']";
    public static final String LOGOUT_BUTTON = "xpath=//a[@class='oxd-userdropdown-link' and text()='Logout']";
    public static final String BUTTON_BY_TEXT = "xpath=//button[contains(@class, 'oxd-button') and text() = ' %s ']";
    public static final String TEXTBOX_BY_NAME = "xpath=//input[@name='%s']";
    public static final String TEXTBOX_BY_LABEL = "xpath=//label[text()='%s']/parent::div/following-sibling::div/input";
    public static final String CHECKBOX_BY_LABEL = "xpath=//p[text()='%s']/following-sibling::div/label";
    public static final String SPINNER_ICON = "class=oxd-loading-spinner";
    public static final String SUCCESS_TOAST_MESSAGE = "xpath=//p[contains(@class,'oxd-text--toast-message') and text()='%s']";
    public static final String GENERAL_TOAST_MESSAGE = "xpath=//p[contains(@class,'oxd-text--toast-message')]";
    public static final String UPLOAD_FILE_TYPE = "xpath=//input[@type='file']";
}
