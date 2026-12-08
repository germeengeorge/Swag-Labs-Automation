package Listeners;

import Drivers.WebDriverProvider;
import Utils.AllureUtils;
import Utils.DataReader.PropertyReader;
import Utils.FilesUtils;
import Utils.Reports.AllureAttachment;
import Utils.Reports.AllureEnvironment;
import Utils.Reports.AllureGenerator;
import Utils.ScreenshotUtils;
import Utils.logs.LogsUtils;
import Validations.SoftAssertion;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import java.io.File;
import java.nio.file.Paths;

import static Utils.DataReader.PropertyReader.loadProperties;

public class ITestNGListener implements IInvokedMethodListener, ITestListener,IExecutionListener {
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
            SoftAssertion.assertAll();
           }
// ITestResult has any running instance
            if (result.getInstance() instanceof WebDriverProvider provider)
                driver = provider.getDriver();
            switch (result.getStatus()) {
                case ITestResult.FAILURE -> ScreenshotUtils.takeScreenshot(driver, "failed-" + result.getName());
                case ITestResult.SUCCESS -> ScreenshotUtils.takeScreenshot(driver, "passed-" + result.getName());
                case ITestResult.SKIP -> ScreenshotUtils.takeScreenshot(driver, "skipped-" + result.getName());

            }
            AllureAttachment.attachLogs();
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
        FilesUtils.cleanDirectory(
                Paths.get(PropertyReader.getProperty("allure.results.directory")).toFile()
        );        FilesUtils.cleanDirectory(screenshots);
        FilesUtils.cleanDirectory(logs);
    }

    private void createTestOutputDirectories() {
        FilesUtils.createDirectory(ScreenshotUtils.Screenshot_path);
    }
}
