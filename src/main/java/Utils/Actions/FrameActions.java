package Utils.Actions;

import Utils.WaitBot;
import Utils.logs.LogsUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FrameActions {
    private final WebDriver driver;
    private final WaitBot waitBot;
    public FrameActions(WebDriver driver) {
        this.driver = driver;
        this.waitBot = new WaitBot(driver);
    }

    public void switchToFrameByIndex(int index) {
        waitBot.fluentWait().until(d -> {
            try {
                d.switchTo().frame(index);
                return true;
            } catch (Exception e) {
                LogsUtils.error("Failed to switch to frame by index: " ,e.getMessage());
                return false;
            }
        });
    }

    public void switchToFrameByElement(By locator) {
        waitBot.fluentWait().until(d -> {
            try {
                d.switchTo().frame(d.findElement(locator));
                return true;
            } catch (Exception e) {
                LogsUtils.error("Failed to switch to frame by element: " ,e.getMessage());
                return false;
            }
        });
    }

    public void switchToDefaultContent() {
        waitBot.fluentWait().until(d -> {
            try {
                d.switchTo().defaultContent();
                return true;
            } catch (Exception e) {
                LogsUtils.error("Failed to switch to default content: " ,e.getMessage());
                return false;
            }
        });
    }
}
