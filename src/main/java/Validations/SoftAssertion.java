package Validations;

import Utils.Actions.ElementActions;
import Utils.WaitBot;
import Utils.logs.LogsUtils;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

public class SoftAssertion extends BaseAssertion{
    private static SoftAssert softAssert = new SoftAssert();
    private static boolean isSoftAssertion=false;

   public SoftAssertion(WebDriver driver, ElementActions elementActions, WaitBot waitBot) {
       super(driver,elementActions,waitBot);
   }
   @Override
    protected void assertTrue(boolean condition, String message) {
        isSoftAssertion=true;
        softAssert.assertTrue(condition, message);
    }
    @Override
    protected void assertFalse(boolean condition, String message) {
        isSoftAssertion=true;
        softAssert.assertFalse(condition, message);
    }
    @Override
    protected void assertEquals(Object actual, Object expected, String message) {
        isSoftAssertion=true;
        softAssert.assertEquals(actual, expected, message);
   }

   public static void assertAll() {
        if(!isSoftAssertion) return;
        try{
            softAssert.assertAll();
        }
        catch (Error e) {
            LogsUtils.error("Soft assertion failed: " + e.getMessage());
            throw e;
        }
        finally {
            //this is to reset the softAssert instance to ensure that subsequent tests do not carry over the previous soft assertions
            softAssert = new SoftAssert();
            isSoftAssertion=false;
        }

    }

}
