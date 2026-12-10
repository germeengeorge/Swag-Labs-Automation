package Tests;

import Pages.LoginPage;
import Utils.DataReader.JsonReader;
import Utils.logs.LogsUtils;
import io.qameta.allure.Allure;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void ValidLogin(){
        Allure.getLifecycle().updateTestCase(
                TC->TC.setName("Verify login with valid credentials"));
        LogsUtils.info("Starting ValidLogin test");
      new LoginPage(driver)
                .Login(jsonReader.getJsonData("$.login.valid.username"),
                        jsonReader.getJsonData("$.login.valid.password"))
                .IsLoginSuccessful();
    }

    @Test
    public void InvalidLogin(){
        Allure.getLifecycle().updateTestCase(
                TC->TC.setName("Verify login with invalid credentials"));
        LogsUtils.info("Starting InvalidLogin test");
        new LoginPage(driver)
                .Login(jsonReader.getJsonData("$.login.invalid.username"),
                        jsonReader.getJsonData("$.login.invalid.password"))
                .IsErrorMessageDisplayed("Username and password do not match");
    }
    @Test
    public void EmptyLogin(){
        Allure.getLifecycle().updateTestCase(
                TC->TC.setName("Verify login with empty credentials"));
        LogsUtils.info("Starting EmptyLogin test");
        new LoginPage(driver)
                .Login("","")
                .IsErrorMessageDisplayed("Username is required");
    }

}
