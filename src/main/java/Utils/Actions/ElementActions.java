package Utils.Actions;

import Utils.WaitBot;
import Utils.logs.LogsUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.util.List;

public class ElementActions {
    private final WebDriver driver;
    private WaitBot waitBot;
    public ElementActions(WebDriver driver) {
        this.driver = driver;
        this.waitBot = new WaitBot(driver);
    }

    public void click(By locator){
        waitBot.fluentWait().until(d->
                {
                    try {
                        WebElement element = driver.findElement(locator);
                        scrollToElementJS(locator);
                        element.click();
                        LogsUtils.info("Clicked on element: " + locator);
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
                        scrollToElementJS(locator);
                        element.clear();
                        element.sendKeys(text);
                        LogsUtils.info("Typed in element: " + locator);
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
                        scrollToElementJS(locator);
                        String msg = element.getText();
                        return !msg.isEmpty() ? msg : null;
                    } catch (Exception e) {
                        LogsUtils.error("Failed to get text from element: " ,e.getMessage());
                        return null;
                    }
                }
        );
    }
    public WebElement findElement(By locator)    {
        return waitBot.fluentWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }
    public List<WebElement> findVisibleElements(By locator) {
        return waitBot.fluentWait().until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locator)
        );
    }


    public void scrollToElementJS(By locator) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'auto', block: 'center', inline: 'center'});",
                findElement(locator)
        );
    }

    public void uploadFile(By locator, String filePath) {
        String absolutePath = System.getProperty("user.dir") + File.separator + filePath;
        waitBot.fluentWait().until(d->
                {
                    try {
                        WebElement element = driver.findElement(locator);
                        scrollToElementJS(locator);
                        element.sendKeys(absolutePath);
                        return true;
                    }
                    catch (Exception e) {
                        LogsUtils.error("Failed to upload file: " ,e.getMessage());
                        return false;
                    }
                }
        );
    }

    public void selectByVisibleText(By element, String s) {
        new Select(findElement(element)).selectByVisibleText(s);
    }
    public void selectByValue(By element, String s) {
        new Select(findElement(element)).selectByValue(s);
    }
    public void selectByIndex(By element, int i) {
        new Select(findElement(element)).selectByIndex(i);
    }
}
