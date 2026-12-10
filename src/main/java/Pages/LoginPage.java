package Pages;

import Drivers.GUIDriver;
import Utils.Actions.ElementActions;
import Utils.DataReader.PropertyReader;
import io.qameta.allure.Param;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage {
//    WebDriver driver;
    private final GUIDriver driver;
    //private ElementActions elementActions;
    private final By username=By.id("user-name");
    private final By password=By.id("password");
    private final By loginBtn=By.id("login-button");
    private final By cartIcon=By.className("shopping_cart_link");
    private final By errorMsg=By.cssSelector("h3[data-test='error']");



    public LoginPage(GUIDriver driver) {
        this.driver = driver;
    }

    @Step("Login with test data for user: {0}")
    public LoginPage Login(String userName, String pass) {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrl"));
        driver.Element().type(username, userName);
        driver.Element().type(password, pass);
        driver.Element().click(loginBtn);
        return this;
    }

    @Step("Verify if login was successful")
    public HomePage IsLoginSuccessful(){
        //Assert.assertTrue(driver.Element().findElement(cartIcon).isDisplayed());
        driver.Assertion().validateElementVisible(cartIcon);
        return new HomePage(driver);
    }

    @Step("Verify error message is displayed")
    public void IsErrorMessageDisplayed(String errormsg){
        driver.Assertion().validatePageContainsText(errormsg);
    }
}
