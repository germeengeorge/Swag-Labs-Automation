package Drivers;

import Utils.Actions.BrowserActions;
import Utils.Actions.ElementActions;
import Utils.Actions.FrameActions;
import Utils.DataReader.PropertyReader;
import Utils.WaitBot;
import Validations.Assertion;
import Validations.SoftAssertion;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class GUIDriver {
    private final static String browser = PropertyReader.getProperty("browserType");
    private static ThreadLocal<WebDriver> threadLocal = new ThreadLocal();

    public GUIDriver() {
        Browser browserType = Browser.valueOf(browser.toUpperCase());
        AbstractDriver abstractDriver = browserType.getDriverFactory();
        WebDriver driver = ThreadGuard.protect(abstractDriver.createDriver());
        threadLocal.set(driver);
    }

    public WebDriver get() {
        return threadLocal.get();
    }

    public void quitDriver() {
        threadLocal.get().quit();
        threadLocal.remove();
    }
    public ElementActions Element() {
        return new ElementActions(get());
    }
    public BrowserActions browser(){
        return new BrowserActions(get());
    }
    public FrameActions frame(){
        return new FrameActions(get());
    }

    public Assertion Assertion() {
        return new Assertion(get(), Element(), new WaitBot(get()));
    }
    public SoftAssertion SoftAssertion() {
        return new SoftAssertion(get(), Element(), new WaitBot(get()));
    }

}

