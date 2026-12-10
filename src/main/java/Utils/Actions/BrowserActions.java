package Utils.Actions;

import Utils.logs.LogsUtils;
import org.openqa.selenium.WebDriver;

public class BrowserActions {
    private final WebDriver driver;
    public BrowserActions(WebDriver driver) {
        this.driver = driver;
    }

    public void maximizeWindow() {
        driver.manage().window().maximize();
    }
    public String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        LogsUtils.info("Current URL: " + url);
        return url;
    }
    public void navigateTo(String url) {
        driver.navigate().to(url);
        LogsUtils.info("Navigating to URL: " + url);
    }
    public void refreshPage() {
        driver.navigate().refresh();
    }
    public void closeWindow() {
        driver.close();
    }
    public void navigateBack() {
        driver.navigate().back();
    }
}
