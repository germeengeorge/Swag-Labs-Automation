package Utils;

import Utils.DataReader.PropertyReader;
import Utils.logs.LogsUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.internal.PropertyUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class WaitBot {
    private WebDriver driver;
    private WebDriverWait wait;
    private final long defaultWait = Long.parseLong(PropertyReader.getProperty("DefaultWait"));
    private final long pollingInterval = Long.parseLong(PropertyReader.getProperty("PollingInterval"));

    public WaitBot(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(defaultWait));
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
    public void waitForElementVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public void waitForElementVisible(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForElementClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }


    public boolean waitForPageTitle(String title) {
        try {
            return wait.until(ExpectedConditions.titleIs(title));
        } catch (Exception e) {
            LogsUtils.warn(" Timeout for the page, current title is: " + driver.getTitle());
            return false;
        }
    }
}
