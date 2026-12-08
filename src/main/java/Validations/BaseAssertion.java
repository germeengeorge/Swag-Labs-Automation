package Validations;

import Utils.Actions.ElementActions;
import Utils.WaitBot;
import org.openqa.selenium.WebDriver;

public abstract class BaseAssertion {
    protected WebDriver driver;
    protected ElementActions elementActions;
    protected WaitBot waitBot;
    public BaseAssertion(WebDriver driver , ElementActions elementActions, WaitBot waitBot) {
        this.driver=driver;
        this.elementActions = elementActions;
        this.waitBot = waitBot;
    }

    protected abstract void assertTrue(boolean condition, String message);
    protected abstract void assertFalse(boolean condition, String message);
    protected abstract void assertEquals(Object actual, Object expected, String message);
}
