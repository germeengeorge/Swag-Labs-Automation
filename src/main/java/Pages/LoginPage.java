package Pages;

import Bots.ActionBots;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage {
    WebDriver driver;
    private ActionBots actionBots;
    private final By username=By.id("user-name");
    private final By password=By.id("password");
    private final By loginBtn=By.id("login-button");
    private final By cartIcon=By.className("shopping_cart_link");
    private final By errorMsg=By.cssSelector("h3[data-test='error']");



    public LoginPage(WebDriver driver) {
        this.driver = driver;
        actionBots = new ActionBots(driver);
    }

    public LoginPage Login(String userName, String pass) {
        actionBots.type(username, userName);
        actionBots.type(password, pass);
        actionBots.click(loginBtn);
        return this;
    }

    public HomePage IsLoginSuccessful(){
        Assert.assertTrue(actionBots.findElement(cartIcon).isDisplayed());
        return new HomePage(driver);
    }

    public void IsErrorMessageDisplayed(String errormsg){
         Assert.assertTrue(actionBots.findElement(errorMsg).getText().contains(errormsg));
    }
}
