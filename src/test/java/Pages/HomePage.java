package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    WebDriver driver;
    WebElement usernameField;
    WebElement passwordField;
    WebElement loginButton;
    WebElement errorMessage;
    WebElement loginForm;



    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getUsernameField() {
        return driver.findElement(By.id("username"));
    }

    public WebElement getPasswordField() {
        return driver.findElement(By.id("password"));
    }

    public WebElement getLoginButton() {
        return driver.findElement(By.className("radius"));
    }

    //-----------------------------------

    public void inputUsernameIntoUsernameField(String username) {
       getUsernameField().clear();
       getUsernameField().sendKeys(username);
    }

    public void inputPasswordIntoPasswordField(String password) {
        getPasswordField().clear();
        getPasswordField().sendKeys(password);
    }

    public void clickOnLoginButton() {
        getLoginButton().click();
    }


    public WebElement getErrorMessage() {
        return driver.findElement(By.id("flash"));
    }

    public WebElement getLoginForm() {
        return driver.findElement(By.id("login"));
    }
}
