package Drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

import java.util.Locale;

public class WebDriverFactory {

    private static ThreadLocal<WebDriver> threadLocal = new ThreadLocal<>();


    private static WebDriver getDriver(String browser) {
       Browser browserType = Browser.valueOf(browser.toUpperCase());
       AbstractDriver abstractDriver=browserType.getDriverFactory();
       return abstractDriver.initDriver();
    }
    public static WebDriver createDriver(String browser) {
        WebDriver driver = ThreadGuard.protect(getDriver(browser));
       threadLocal.set(driver);
        return threadLocal.get();
    }


    public static void quitDriver() {
       threadLocal.get().quit();
    }
}
