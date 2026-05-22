package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoggedInPage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/login");

        homePage = new HomePage(driver);
        loggedInPage = new LoggedInPage(driver);
    }


    @Test (priority = 1)
    public void userCanLogInWhitValidCredentials(){

    String validUsername = excelReader.getStringData("Sheet1", 1, 0);
    String validPassword = excelReader.getStringData("Sheet1", 1, 1);

    homePage.inputUsernameIntoUsernameField(validUsername);
    homePage.inputPasswordIntoPasswordField(validPassword);
    homePage.clickOnLoginButton();

        Assert.assertTrue(loggedInPage.getSuccessMessage().isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(loggedInPage.getLogoutButton()));
        Assert.assertTrue(loggedInPage.getLogoutButton().isDisplayed());
    }

    @Test (priority = 2)
    public void userCannotLoginWithInvalidPassword() {

        String validUsername = excelReader.getStringData("Sheet1", 1, 0);
        for (int i = 1; i <= excelReader.getLastRow("Sheet1"); i++) {
            String invalidPassword = excelReader.getStringData("Sheet1", i, 3);

            homePage.inputUsernameIntoUsernameField(validUsername);
            homePage.inputPasswordIntoPasswordField(invalidPassword);
            homePage.clickOnLoginButton();

            wait.until(ExpectedConditions.visibilityOf(homePage.getErrorMessage()));
            Assert.assertTrue(homePage.getErrorMessage().isDisplayed());
            Assert.assertTrue(homePage.getLoginForm().isDisplayed());
            driver.navigate().refresh();
        }
    }

    @Test (priority = 3)
    public void userCannotLoginWithInvalidUsername() {

        String validPassword = excelReader.getStringData("Sheet1", 1, 1);
        for (int i = 1; i <= excelReader.getLastRow("Sheet1"); i++) {
            String invalidUsername = excelReader.getStringData("Sheet1", i, 2);

            homePage.inputUsernameIntoUsernameField(invalidUsername);
            homePage.inputPasswordIntoPasswordField(validPassword);
            homePage.clickOnLoginButton();

            wait.until(ExpectedConditions.visibilityOf(homePage.getErrorMessage()));
            Assert.assertTrue(homePage.getErrorMessage().isDisplayed());
            Assert.assertTrue(homePage.getLoginForm().isDisplayed());
            driver.navigate().refresh();
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.manage().deleteAllCookies();
        driver.quit();
    }


}

