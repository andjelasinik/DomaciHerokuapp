package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoggedInPage {

    WebDriver driver;
    WebElement successMessage;
    WebElement logoutButton;

    public LoggedInPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getSuccessMessage() {
        return driver.findElement(By.id("flash"));
    }

    public WebElement getLogoutButton() {
        return driver.findElement(By.xpath("/html/body/div[2]/div/div/a/i"));
    }
}
