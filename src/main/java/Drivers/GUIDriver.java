package Drivers;

import Utils.DataReader.PropertyReader;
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
}
