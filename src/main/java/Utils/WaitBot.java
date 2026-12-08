package Utils;

import Utils.DataReader.PropertyReader;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.internal.PropertyUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class WaitBot {
    private WebDriver driver;
    private final long defaultWait = Long.parseLong(PropertyReader.getProperty("DefaultWait"));
    private final long pollingInterval = Long.parseLong(PropertyReader.getProperty("PolingInterval"));

    public WaitBot(WebDriver driver) {
        this.driver = driver;
    }

    public FluentWait<WebDriver> fluentWait() {
       return new FluentWait<>(driver)
               .withTimeout(Duration.ofSeconds(defaultWait))
               .pollingEvery(Duration.ofMillis(pollingInterval))
               .ignoreAll(exceptionsToIgnore());
    }

    private ArrayList<Class<?extends Exception>> exceptionsToIgnore() {
        ArrayList<Class<? extends Exception>> exceptions = new ArrayList<>();
        exceptions.add(NoSuchElementException.class);
        exceptions.add(StaleElementReferenceException.class);
        exceptions.add(ElementNotInteractableException.class);
        exceptions.add(ElementClickInterceptedException.class);
        return exceptions;
    }
}
