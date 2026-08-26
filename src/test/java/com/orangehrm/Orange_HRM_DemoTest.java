package com.orangehrm;

import commons.BaseTest;
import commons.PageGenerator;
import lombok.extern.log4j.Log4j2;
import net.datafaker.Faker;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pageobjects.*;

import java.util.Locale;

@Log4j2
public class Orange_HRM_DemoTest extends BaseTest {
    private static final Faker FAKER = new Faker(new Locale("en"));
    private final String username = "admin";
    private String employeeUsername;
    private final String password = "Minky089@";
    private final String employeePassword = "Minky089@";
    private String employeeLastName, employeeFirstName;
    private WebDriver driver;
    private AddEmployeePageObject addEmployeePage;
    private EmployeeListPageObject employeeListPage;
    private PersonalDetailPageObject personalDetailPage;
    private DashboardPageObject dashboardPage;
    private LoginPageObject loginPage;

    @Parameters("browser")
    @BeforeClass
    public void beforeClass(@Optional("FIREFOX") String browserName) {
        driver = getDriverBrowser(browserName);
        loginPage = PageGenerator.getPage(LoginPageObject.class, driver);
        dashboardPage = loginPage.loginToSystem(username, password);
        employeeFirstName = FAKER.name().firstName();
        employeeLastName = FAKER.name().lastName();
        employeeUsername = employeeFirstName.charAt(0) + employeeLastName;
    }

    @Test
    public void Employee_01_NewEmployee() {
        dashboardPage.clickToModuleItemName("PIM");
        employeeListPage = PageGenerator.getPage(EmployeeListPageObject.class, driver);
        employeeListPage.clickToButtonByText("Add");
        employeeListPage.waitAllSpinnerDisappeared();

        addEmployeePage = PageGenerator.getPage(AddEmployeePageObject.class, driver);
        addEmployeePage.enterToTextboxByName("firstName", employeeFirstName);
        addEmployeePage.enterToTextboxByName("lastName", employeeLastName);

        String employeeID = addEmployeePage.getTextboxValueByLabel("Employee Id");
        addEmployeePage.clickToCheckboxByLabel("Create Login Details");

        addEmployeePage.enterToTextboxByLabel("Username", employeeUsername);
        addEmployeePage.enterToTextboxByLabel("Password", employeePassword);
        addEmployeePage.enterToTextboxByLabel("Confirm Password", employeePassword);

        addEmployeePage.clickToButtonByText("Save");
        Assert.assertTrue(addEmployeePage.isToastMessageDisplayed("Successfully Saved"));
        personalDetailPage = PageGenerator.getPage(PersonalDetailPageObject.class, driver);
        Assert.assertEquals(personalDetailPage.getTextboxValueByName("firstName"), employeeFirstName);
        Assert.assertEquals(personalDetailPage.getTextboxValueByName("lastName"), employeeLastName);
        Assert.assertEquals(personalDetailPage.getTextboxValueByLabel("Employee Id"), employeeID);

        // Logout
        loginPage = personalDetailPage.clickLogoutOnTopMenu(driver);

        // Login with created employee user
        loginPage.enterToTextboxByLabel("Username", employeeUsername);
        loginPage.enterToTextboxByLabel("Password", employeePassword);
        loginPage.clickToButtonByText("Login");
        dashboardPage = PageGenerator.getPage(DashboardPageObject.class, driver);

        // Go to Dashboard page
        Assert.assertTrue(dashboardPage.isModuleByTextInMenuItemDisplayed("My Info"));
        dashboardPage.clickToModuleItemName("My Info");
        personalDetailPage = PageGenerator.getPage(PersonalDetailPageObject.class, driver);

        personalDetailPage.waitAllSpinnerDisappeared();

        Assert.assertEquals(personalDetailPage.getTextboxValueByName("firstName"), employeeFirstName);
        Assert.assertEquals(personalDetailPage.getTextboxValueByName("lastName"), employeeLastName);
        Assert.assertEquals(personalDetailPage.getTextboxValueByLabel("Employee Id"), employeeID);
    }

    @Test
    public void Employee_02_UploadAvatar() {
    }

    @Test
    public void Employee_03_PersonalDetails() {
    }

    @AfterClass
    public void afterClass() {
        driver.quit();
    }
}
