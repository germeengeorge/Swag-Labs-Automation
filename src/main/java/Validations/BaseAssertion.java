package Validations;

import Utils.Actions.ElementActions;
import Utils.Reports.AllureStepParameterHelper;
import Utils.WaitBot;
import Utils.logs.LogsUtils;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.Objects;

public abstract class BaseAssertion {
    protected WebDriver driver;
    protected ElementActions elementActions;
    protected WaitBot waitBot;
    public BaseAssertion(WebDriver driver , ElementActions elementActions, WaitBot waitBot) {
        this.driver=driver;
        this.elementActions = elementActions;
        this.waitBot = waitBot;
    }

    protected abstract void assertTrue(boolean condition, String message);
    protected abstract void assertFalse(boolean condition, String message);
    protected abstract void assertEquals(Object actual, Object expected, String message);


    @Step("Verify element is displayed")
    public void verifyDropdownSelectedByText(By by, String text) {
        Select select = new Select(elementActions.findElement(by));
        String selectedOption = select.getFirstSelectedOption().getText();
        LogsUtils.info("Verify Option Selected by text: " + selectedOption);
        assertTrue(selectedOption.equals(text), "The option is not selected");
    }


    @Step("Verify condition is true: {condition}")
    public void validateTrue(boolean condition) {
        assertTrue(condition, "The condition is not true");
    }

    @Step("Verify condition is false: {condition}")
    public void validateFalse(boolean condition) {
        assertFalse(condition, "The condition is not false");
    }

    @Step("Verify text is equal: {actualText} == {expectedText}")
    public <T> void validateEquals(T actual, T expected) {
        assertEquals(actual, expected, "The text is not as expected");
    }


    @Step("Verify element is visible")
    public void validateElementVisible(By by) {
        String elementName = elementActions.findElement(by).getAccessibleName();
        Allure.step("Verify element " + elementName + " is visible ", () -> {
            AllureStepParameterHelper.addStepParameters(new String[][]{
                    {"element", elementName}
            });
            waitBot.waitForElementVisible(by);
            assertTrue(elementActions.findElement(by).isDisplayed(), "The element is not visible");
        });
    }
    public void validateElementVisible(WebElement element) {
        String elementName = element.getAccessibleName();

        Allure.step("Verify element " + elementName + " is visible", () -> {
            AllureStepParameterHelper.addStepParameters(new String[][]{
                    {"element", elementName}
            });

            waitBot.waitForElementVisible(element);
            assertTrue(element.isDisplayed(), "The element is not visible");
        });
    }

    @Step("Verify page title: {pageTitle}")
    public void validatePageTitle(String pageTitle) {
        boolean forPageTitle = waitBot.waitForPageTitle(pageTitle);
        assertTrue(forPageTitle, "The title is not as expected");
    }

    @Step("Verify page contains text: {text}")
    public void validatePageContainsText(String text) {
        LogsUtils.info("Verify page contains text: " + text);
        boolean contains = Objects.requireNonNull(driver.getPageSource()).contains(text);
        assertTrue(contains, "The text is not present in the page source");
    }

    public void Empty(By by) {
        assertTrue(elementActions.findElements(by).isEmpty(),"Element is not empty");
}
}
