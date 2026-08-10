package Drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class WebDriverFactory {

    private static ThreadLocal<WebDriver> threadLocal = new ThreadLocal<>();


    private static AbstractDriver getDriver(String browser) {
        return switch (browser) {
            case "chrome" -> new ChromeFactory();
            case "edge" -> new EdgeFactory();
            default -> throw new IllegalArgumentException("browser not supported");
        };
    }
    public static WebDriver createDriver(String browser) {
        WebDriver driver = ThreadGuard.protect(getDriver(browser).initDriver());
       threadLocal.set(driver);
        return threadLocal.get();
    }


    public static void quitDriver() {
       threadLocal.get().quit();
    }
}
