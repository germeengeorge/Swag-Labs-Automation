package Tests;

import Drivers.GUIDriver;
import Drivers.WebDriverProvider;
import Pages.LoginPage;
import Utils.DataReader.PropertyReader;
import Utils.DataReader.JsonReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest implements WebDriverProvider {
    public JsonReader jsonReader;
    public GUIDriver driver;
    @BeforeMethod
    public void setup() {
        jsonReader=new JsonReader("data");
        driver = new GUIDriver();
        new LoginPage(driver)
                .Login(jsonReader.getJsonData("$.login.valid.username"), jsonReader.getJsonData("$.login.valid.password"));
    }
    @AfterMethod
    public void tearDown() {
         driver.quitDriver();

    }

    @Override
    public WebDriver getDriver() {
        return driver.get();
    }
}
