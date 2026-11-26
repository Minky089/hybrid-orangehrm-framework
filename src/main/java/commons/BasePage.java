package commons;

import commons.constant.GlobalConstants;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageobjects.LoginPageObject;
import pageuis.BasePageUI;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class BasePage {
    private final WebDriver driver;
    private final int longTimeout = 30;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected void openPageUrl(String url) {
        driver.get(url);
    }

    protected void backToPage() {
        driver.navigate().back();
    }

    protected void forwardToPage() {
        driver.navigate().forward();
    }

    protected void refreshCurrentPage() {
        driver.navigate().refresh();
    }

    protected void clickToElement(String locator) {
        getElement(locator).click();
    }

    protected void sendkeyToElement(String locator, String value) {
        getElement(locator).sendKeys(Keys.chord(Keys.CONTROL, "a"));
        getElement(locator).sendKeys(Keys.BACK_SPACE);
        sleepInMiliSeconds(200);
        getElement(locator).sendKeys(value);
    }

    protected void selectItemInDropdown(String locator, String textItem) {
        new Select(getElement(locator)).selectByVisibleText(textItem);
    }

    protected void checkToCheckboxRadio(String locator) {
        if (!getElement(locator).isSelected()) {
            getElement(locator).click();
        }
    }

    protected void uncheckToCheckboxRadio(String locator) {
        if (getElement(locator).isSelected()) {
            getElement(locator).click();
        }
    }

    protected String getSelectedItemInDropdown(String locator) {
        return new Select(getElement(locator)).getFirstSelectedOption().getText();
    }

    protected boolean isDropdownMultiple(String locator) {
        return new Select(getElement(locator)).isMultiple();
    }

    protected void selectItemInCustomDropdown(String locator, String childItemLocator, String expectedItem) {
        getElement(locator).click();
        sleepInSeconds(2);

        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        List<WebElement> allItems = explicitWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(getByLocator(childItemLocator)));

        sleepInSeconds(2);
        for (WebElement item : allItems) {
            if (item.getText().trim().equals(expectedItem)) {
                item.click();
                break;
            }
        }
    }

    protected String getElementText(String locator) {
        return getElement(locator).getText();
    }

    protected String getElementAttribute(String locator, String attributeName) {
        return getElement(locator).getAttribute(attributeName);
    }

    protected String getElementCSSValue(String locator, String propertyName) {
        return getElement(locator).getCssValue(propertyName);
    }

    protected String getElementDOMProperty(String locator, String propertyName) {
        return getElement(locator).getDomProperty(propertyName);
    }

    protected String getHexColorFromRGBA(String rgbaValue) {
        return Color.fromString(rgbaValue).toString();
    }

    protected int getListElementSize(String locator) {
        return getListElement(locator).size();
    }

    protected String getPageTitle() {
        return driver.getTitle();
    }

    protected String getPageUrl() {
        return driver.getCurrentUrl();
    }

    protected String getPageSource() {
        return driver.getPageSource();
    }

    protected Alert waitAlertPresence() {
        return new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.alertIsPresent());
    }

    protected void acceptAlert() {
        waitAlertPresence().accept();
    }

    protected void cancelAlert() {
        waitAlertPresence().dismiss();
    }

    protected void sendkeyToAlert(String value) {
        waitAlertPresence().sendKeys(value);
    }

    protected String getAlertText() {
        return waitAlertPresence().getText();
    }

    protected boolean isElementDisplayed(String locator) {
        try {
            return getElement(locator).isDisplayed();
        } catch (NoSuchElementException exception) {
            return false;
        }
    }

    protected boolean isElementSelected(String locator) {
        return getElement(locator).isSelected();
    }

    protected boolean isElementEnabled(String locator) {
        return getElement(locator).isEnabled();
    }

    protected void switchToWindowByID(String parentID) {
        Set<String> allWindows = driver.getWindowHandles();
        for (String runWindow : allWindows) {
            if (!runWindow.equals(parentID)) {
                driver.switchTo().window(runWindow);
                break;
            }
        }
    }

    protected void switchToWindowByTitle(String title) {
        Set<String> allWindows = driver.getWindowHandles();
        for (String runWindows : allWindows) {
            driver.switchTo().window(runWindows);
            String currentWin = driver.getTitle();
            if (currentWin.equals(title)) {
                break;
            }
        }
    }

    protected void closeAllWindowsWithoutParent(String parentID) {
        Set<String> allWindows = driver.getWindowHandles();
        for (String runWindows : allWindows) {
            if (!runWindows.equals(parentID)) {
                driver.switchTo().window(runWindows);
                driver.close();
            }
        }
        driver.switchTo().window(parentID);
    }

    protected void switchToIframe(String locator) {
        driver.switchTo().frame(getElement(locator));
    }

    protected void switchToDefaultPage() {
        driver.switchTo().defaultContent();
    }

    protected void hoverToElement(String locator) {
        new Actions(driver).moveToElement(getElement(locator)).perform();
    }

    protected void clickAndHoldToElement(String locator) {
        new Actions(driver).clickAndHold(getElement(locator)).perform();
    }

    protected void doubleClickToElement(String locator) {
        new Actions(driver).doubleClick(getElement(locator)).perform();
    }

    protected void rightClickToElement(String locator) {
        new Actions(driver).contextClick(getElement(locator)).perform();
    }

    protected void dragAndDropElement(String srcLocator, String tgtLocator) {
        new Actions(driver).dragAndDrop(getElement(srcLocator), getElement(tgtLocator)).perform();
    }

    protected void pressKeyToElement(String locator, String key) {
        new Actions(driver).sendKeys(getElement(locator), key).perform();
    }

    protected void scrollToElement(String locator) {
        new Actions(driver).scrollToElement(getElement(locator)).perform();
    }

    protected void scrollToBottomPageByJS() {
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,document.body.scrollHeight)");
    }

    protected void navigateToUrlByJS(String url) {
        ((JavascriptExecutor) driver).executeScript("window.location =  '" + url + "'");
        sleepInSeconds(3);
    }

    protected void highlightElement(String locator) {
        WebElement element = getElement(locator);
        String originalStyle = element.getAttribute("style");
        ((JavascriptExecutor) driver).executeScript("arguments[0].setAttribute('style', arguments[1])", element, "border: 2px solid red; border-style: dashed;");
        sleepInSeconds(2);
        ((JavascriptExecutor) driver).executeScript("arguments[0].setAttribute('style', arguments[1])", element, originalStyle);
    }

    protected void clickToElementByJS(String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", getElement(locator));
        sleepInSeconds(3);
    }

    protected void scrollToElementOnTopByJS(String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", getElement(locator));
    }

    protected void scrollToElementOnDownByJS(String locator) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", getElement(locator));
    }

    protected void removeAttributeInDOM(String locator, String attributeRemove) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].removeAttribute('" + attributeRemove + "');", getElement(locator));
    }

    protected void sendkeyToElementByJS(String locator, String value) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].setAttribute('value', '" + value + "');", getElement(locator));
    }

    protected String getElementAttributeByJS(String locator, String attributeName) {
        return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].getAttribute(" + attributeName + ");", getElement(locator));
    }

    protected String getElementPropertyByJS(String locator, String propertyName) {
        return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0]." + propertyName + ";", getElement(locator));
    }

    protected String getElementValidationMessage(String locator) {
        return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].validationMessage;", getElement(locator));
    }

    protected boolean isImageLoaded(String locator) {
        Object result = ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].complete && typeof arguments[0].naturalWidth != 'undefined' && arguments[0].naturalWidth > 0",
                getElement(locator));

        return result != null && (boolean) result;
    }

    protected void waitForElementVisible(String locator) {
        new WebDriverWait(driver, Duration.ofSeconds(longTimeout)).until(ExpectedConditions.visibilityOfElementLocated(getByLocator(locator)));
    }

    protected void waitForElementSizeChanged(String locator, String oldSize) {
        new WebDriverWait(driver, Duration.ofSeconds(longTimeout)).until(driver -> {
            String width = getElement(locator).getDomProperty("naturalWidth");
            return width != null && !width.equals("0") && !width.equals(oldSize);
        });
    }

    protected void waitForElementPresence(String locator) {
        new WebDriverWait(driver, Duration.ofSeconds(longTimeout)).until(ExpectedConditions.presenceOfAllElementsLocatedBy(getByLocator(locator)));
    }

    protected void waitForElementInvisible(String locator) {
        new WebDriverWait(driver, Duration.ofSeconds(longTimeout)).until(ExpectedConditions.invisibilityOfElementLocated(getByLocator(locator)));
    }

    protected void waitListElementInvisible(String locator) {
        new WebDriverWait(driver, Duration.ofSeconds(longTimeout)).until(ExpectedConditions.invisibilityOfAllElements(getListElement(locator)));
    }

    protected void waitForElementClickable(String locator) {
        new WebDriverWait(driver, Duration.ofSeconds(longTimeout)).until(ExpectedConditions.elementToBeClickable(getByLocator(locator)));
    }

    protected WebElement findElementWithTimer(WebDriver driver, String locator) {
        long startTime = System.currentTimeMillis();
        try {
            WebElement element = driver.findElement(getByLocator(locator));
            long endTime = System.currentTimeMillis();
            System.out.println("✅ Found [" + locator + "] in: " + (endTime - startTime) / 1000.0 + " seconds.");
            return element;
        } catch (NoSuchElementException e) {
            long endTime = System.currentTimeMillis();
            System.out.println("❌ Failed! Threw NoSuchElementException after: " + (endTime - startTime) / 1000.0 + " seconds.");
            throw e;
        }
    }

    protected WebElement getElement(String locator) {
        return driver.findElement(getByLocator(locator));
    }

    protected List<WebElement> getListElement(String locator) {
        return driver.findElements(getByLocator(locator));
    }

    private By getByLocator(String locatorType) {
        if (locatorType == null || locatorType.trim().isEmpty()) {
            throw new IllegalArgumentException("Locator type cannot be null or empty.");
        }

        String[] locatorArr = locatorType.split("=", 2);
        String locatorPrefix = locatorArr[0].trim();
        String locatorValue = locatorArr[1].trim();

        return switch (locatorPrefix.toUpperCase()) {
            case "ID" -> By.id(locatorValue);
            case "CLASS" -> By.className(locatorValue);
            case "NAME" -> By.name(locatorValue);
            case "CSS" -> By.cssSelector(locatorValue);
            case "XPATH" -> By.xpath(locatorValue);
            default -> throw new IllegalArgumentException("Locator type is not supported: " + locatorType);
        };
    }

    public void sleepInMiliSeconds(int timeInMiliSeconds) {
        try {
            Thread.sleep(timeInMiliSeconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void sleepInSeconds(int timeInSeconds) {
        try {
            Thread.sleep(timeInSeconds * 1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void clickToModuleItemName(String moduleName) {
        clickToElement(String.format(BasePageUI.MENU_ITEM, moduleName));
    }

    public boolean isModuleByTextInMenuItemDisplayed(String moduleName) {
        return isElementDisplayed(String.format(BasePageUI.MENU_ITEM, moduleName));
    }

    public LoginPageObject clickLogoutOnTopMenu(WebDriver driver) {
        clickToElement(BasePageUI.USER_DROPDOWN);
        clickToElement(BasePageUI.LOGOUT_BUTTON);
        return new LoginPageObject(driver);
    }

    public void clickToButtonByText(String buttonText) {
        clickToElement(String.format(BasePageUI.BUTTON_BY_TEXT, buttonText));
    }

    public void enterToTextboxByName(String textboxName, String value) {
        sendkeyToElement(String.format(BasePageUI.TEXTBOX_BY_NAME, textboxName), value);
    }

    public void enterToTextboxByLabel(String textboxLabel, String value) {
        sendkeyToElement(String.format(BasePageUI.TEXTBOX_BY_LABEL, textboxLabel), value);
    }

    public String getTextboxValueByLabel(String textboxLabel) {
        return getElementText(String.format(BasePageUI.TEXTBOX_BY_LABEL, textboxLabel));
    }

    public void getTextboxValueTest(String textboxLabel) {
        System.out.println("Selenium value: " +  getElementAttribute(String.format(BasePageUI.TEXTBOX_BY_NAME, textboxLabel), "value"));
        System.out.println("JS value: " +  getElementAttributeByJS(String.format(BasePageUI.TEXTBOX_BY_NAME, textboxLabel), "value"));
    }


    public String getTextboxValueByName(String textboxName) {
        return getElementAttribute(String.format(BasePageUI.TEXTBOX_BY_NAME, textboxName), "value");
    }

    public void clickToCheckboxByLabel(String checkboxLabel) {
        clickToElement(String.format(BasePageUI.CHECKBOX_BY_LABEL, checkboxLabel));
    }

    public boolean isToastMessageDisplayed(String successfullySaved) {
        waitForElementVisible(String.format(BasePageUI.SUCCESS_TOAST_MESSAGE, successfullySaved));
        return isElementDisplayed(String.format(BasePageUI.SUCCESS_TOAST_MESSAGE, successfullySaved));
    }

    public String getMessageText() {
        waitForElementVisible(BasePageUI.GENERAL_TOAST_MESSAGE);
        return getElementText(BasePageUI.GENERAL_TOAST_MESSAGE);
    }

    public void waitAllSpinnerDisappeared() {
        waitListElementInvisible(BasePageUI.SPINNER_ICON);
    }

    public void uploadMultipleFiles(String... fileNames) {
        String filePath = GlobalConstants.UPLOAD_PATH;
        StringBuilder fullFileName = new StringBuilder();
        for (String file : fileNames) {
            fullFileName.append(filePath).append(file).append("\n");
        }
        getElement(BasePageUI.UPLOAD_FILE_TYPE).sendKeys(fullFileName.toString().trim());
    }

}
