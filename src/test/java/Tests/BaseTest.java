package Tests;

import Drivers.WebDriverFactory;
import Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    WebDriver driver;
    @BeforeMethod
    public void setup() {
        driver = WebDriverFactory.createDriver("chrome");
        driver.get("https://www.saucedemo.com/");

    }
    @AfterMethod
    public void tearDown() {
        WebDriverFactory.quitDriver();
    }
}
