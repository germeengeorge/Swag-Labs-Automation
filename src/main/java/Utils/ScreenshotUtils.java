package Utils;

import Utils.Reports.AllureAttachment;
import Utils.logs.LogsUtils;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;


public class ScreenshotUtils {
    public static String Screenshot_path = "test-output/screenshots/";
    public static void takeScreenshot(WebDriver driver, String screenshotName) {
        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(Screenshot_path + screenshotName+'-'+TimeUtils.getTimeStamp() + ".png");
            FileUtils.copyFile(srcFile, destFile);
            AllureAttachment.attachScreenshot(screenshotName, destFile.getAbsolutePath());
            LogsUtils.info("Screenshot taken");
        } catch (Exception e) {
            LogsUtils.error("Failed to take screenshot: " , e.getMessage());
        }
    }

    public static void takeElementScreenshot(WebDriver driver, String screenshotName, By elementLocator) {
        try {
         File srcFile= driver.findElement(elementLocator).getScreenshotAs(OutputType.FILE);
            File destFile = new File(Screenshot_path + screenshotName+'-'+TimeUtils.getTimeStamp() + ".png");
            FileUtils.copyFile(srcFile, destFile);
            LogsUtils.info("Element screenshot taken");
        } catch (Exception e) {
            LogsUtils.error("Failed to take element screenshot: " , e.getMessage());
        }
    }
}
