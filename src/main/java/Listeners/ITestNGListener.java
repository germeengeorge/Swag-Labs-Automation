package Listeners;

import Drivers.WebDriverProvider;
import Utils.DataReader.PropertyReader;
import Utils.FilesUtils;
import Utils.Reports.AllureAttachment;
import Utils.Reports.AllureEnvironment;
import Utils.Reports.AllureGenerator;
import Utils.ScreenshotUtils;
import Utils.logs.LogsUtils;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import java.io.File;
import java.nio.file.Paths;

import static Utils.DataReader.PropertyReader.loadProperties;

public class ITestNGListener implements IInvokedMethodListener, ITestListener,IExecutionListener, IRetryAnalyzer {
    File screenshots = new File("test-outputs/screenshots");
    File logs = new File("test-outputs/Logs");

    @Override
    public void onExecutionStart() {
        LogsUtils.info("Test Execution started");
        cleanTestOutputDirectories();
        LogsUtils.info("Directories cleaned");
        createTestOutputDirectories();
        LogsUtils.info("Directories created");
        loadProperties();
        System.setProperty(
                "allure.results.directory",
                PropertyReader.getProperty("allure.results.directory")
        );
        LogsUtils.info("Properties loaded");
        AllureEnvironment.setEnvironmentVariables();
        LogsUtils.info("Allure environment set");
    }


    @Override
    public void onExecutionFinish() {
        AllureGenerator.generateReports(false);
        AllureGenerator.copyHistory();
        LogsUtils.info("History copied");
        AllureGenerator.generateReports(true);
        String newFileName = AllureGenerator.renameReport();
        AllureGenerator.openReport(newFileName);
        LogsUtils.info("Test Execution Finished");
    }

    @Override
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            LogsUtils.info("Test Case " + testResult.getName() + " started");
        }
    }


    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult result) {
        WebDriver driver = null;
        if (method.isTestMethod()) {
            if (result.getInstance() instanceof WebDriverProvider provider)
                driver = provider.getDriver();
            switch (result.getStatus()) {
                case ITestResult.FAILURE -> ScreenshotUtils.takeScreenshot(driver, "failed-" + result.getName());

                case ITestResult.SUCCESS -> ScreenshotUtils.takeScreenshot(driver, "passed-" + result.getName());

                case ITestResult.SKIP -> ScreenshotUtils.takeScreenshot(driver, "skipped-" + result.getName());

            }
            AllureAttachment.attachLogs();
        } else if (method.isConfigurationMethod()) {
            // For Configuration Methods: Log Only
            switch (result.getStatus()) {
                case ITestResult.FAILURE -> LogsUtils.info("Configuration Method ", result.getName(), "failed");
                case ITestResult.SUCCESS -> LogsUtils.info("Configuration Method ", result.getName(), "passed");
                case ITestResult.SKIP -> LogsUtils.info("Configuration Method ", result.getName(), "skipped");
            }
        }
    }


    @Override
    public void onTestSuccess(ITestResult result) {
        LogsUtils.info("Test case", result.getName(), "passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LogsUtils.info("Test case", result.getName(), "failed");

    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LogsUtils.info("Test case", result.getName(), "skipped");
    }

    private void cleanTestOutputDirectories() {
        System.out.println("Property value: " +
               PropertyReader.getProperty("allure.results.directory"));

        System.out.println("Resolved path: " +
                PropertyReader.getProperty("allure.results.directory"));
        FilesUtils.cleanDirectory(
                Paths.get(PropertyReader.getProperty("allure.results.directory")).toFile()
        );        FilesUtils.cleanDirectory(screenshots);
        FilesUtils.cleanDirectory(logs);
    }

    private void createTestOutputDirectories() {
        FilesUtils.createDirectory(ScreenshotUtils.Screenshot_path);
    }

    int retryCount = 0;
    @Override
    public boolean retry(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE && retryCount == 0) {
            retryCount++;
            return true;
        }
        return false;
    }
}
