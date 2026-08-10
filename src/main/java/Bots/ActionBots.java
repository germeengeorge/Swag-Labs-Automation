package Bots;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class ActionBots {
    private WebDriver driver;
    private WaitBot waitBot;
    public ActionBots(WebDriver driver) {
        this.driver = driver;
        this.waitBot = new WaitBot(driver);
    }

    public void click(By locator){
        waitBot.fluentWait().until(d->
                {
                    try {
                        WebElement element = driver.findElement(locator);
                        new Actions(driver).scrollToElement(element);
                        element.click();
                        return true;
                    }
                    catch (Exception e) {
                        return false;
                    }
                }

        );
    }

    public void type(By locator, String text){
        waitBot.fluentWait().until(d->
                {
                    try {
                        WebElement element = driver.findElement(locator);
                        new Actions(driver).scrollToElement(element);
                        element.click();
                        element.clear();
                        element.sendKeys(text);
                        return true;
                    }
                    catch (Exception e) {
                        return false;
                    }
                }
        );
    }
    public String getText(By locator) {
        return waitBot.fluentWait().until(d ->
                {
                    try {
                        WebElement element = d.findElement(locator);
                        new Actions(d).scrollToElement(element);
                        String msg = element.getText();
                        return !msg.isEmpty() ? msg : null;
                    } catch (Exception e) {
                        return null;
                    }
                }
        );
    }
    public WebElement findElement(By locator) {
        return waitBot.fluentWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public List<WebElement> findElements(By locator) {
        return waitBot.fluentWait().until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

}
