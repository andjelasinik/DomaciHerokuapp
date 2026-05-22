package Base;

import Pages.HomePage;
import Pages.LoggedInPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;

import java.io.IOException;

public class BaseTest {

    public WebDriver driver;
    public ExcelReader excelReader;
    public WebDriverWait wait;
    public HomePage homePage;
    public LoggedInPage loggedInPage;

    @BeforeClass
    public void setUp() throws IOException {
        WebDriverManager.chromedriver().setup();
        excelReader = new ExcelReader("C:\\Users\\Djela\\Downloads\\users.xlsx");
    }
}
