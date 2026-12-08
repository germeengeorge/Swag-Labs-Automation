package Validations;

import Utils.Actions.ElementActions;
import Utils.WaitBot;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class Assertion extends BaseAssertion{
    public Assertion(WebDriver driver, ElementActions elementActions, WaitBot waitBot) {
        super(driver, elementActions, waitBot);
    }

    @Override
    protected void assertTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
    }

    @Override
    protected void assertFalse(boolean condition, String message) {
        Assert.assertFalse(condition, message);
    }

    @Override
    protected void assertEquals(Object actual, Object expected, String message) {
        Assert.assertEquals(actual, expected, message);
    }

}
