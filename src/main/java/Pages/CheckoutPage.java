package Pages;

import Drivers.GUIDriver;
import Utils.Actions.ElementActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class CheckoutPage {
    public GUIDriver driver;
    private final By Checkoutbtn=By.id("checkout");
    private final By firstName=By.id("first-name");
    private final By lastName=By.id("last-name");
    private final By postalCode=By.id("postal-code");
    private final By cancelBtn=By.id("cancel");
    private final By errorMsg=By.cssSelector("h3[data-test='error']");
    private final By continueBtn=By.id("continue");
    private final By cartIcon=By.className("shopping_cart_link");
    private final By products = By.className("cart_item");
    private final By prices= By.className("inventory_item_price");
    private final By finishBtn=By.id("finish");
    private final By priceBeforeTax=By.className("summary_subtotal_label");
    private final By tax=By.className("summary_tax_label");
    private final By priceAfterTax =By.className("summary_total_label");
    private final By imgOrderConfirmed = By.className("pony_express");
    private final By txtOrderConfirmed=By.className("complete-text");
    private final By BackHomeBtn = By.id("back-to-products");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By RemoveBtns = By.xpath("//button[.='Remove']");


    public CheckoutPage(GUIDriver driver) {
        this.driver = driver;
    }

    @Step("Fill checkout information with first name: {0}, last name: {1}, postal code: {2}")
    public CheckoutPage FillCheckoutInfo(String fName, String lName, String postal){
       driver.Element().type(firstName,fName);
        driver.Element().type(lastName,lName);
        driver.Element().type(postalCode,postal);
        driver.Element().click(continueBtn);
        return this;
    }
    @Step("Enter text in postal code")
    public CheckoutPage enterTxtInPostalCode(String postal){
        driver.Element().type(postalCode,postal);
        String actualValue = driver.Element().findElement(postalCode).getAttribute("value");
        driver.Assertion().validateTrue(actualValue.matches("\\d+"));
        return this;
    }

    @Step("Verify if error message is displayed")
    public void IsErrorMessageDisplayed(String error){
        driver.Assertion().validatePageContainsText(error);
    }

    @Step("Cancel checkout")
    public void CancelCheckout(){
       driver.Element().click(cancelBtn);
        driver.Assertion().validateElementVisible(Checkoutbtn);
    }


    @Step("Verify prices before and after tax")
    public CheckoutPage VerifyPrices(){
        double sum=0;
        for (int i=0; i<driver.Element().findVisibleElements(prices).size(); i++){
            String priceText = driver.Element().findVisibleElements(prices).get(i).getText().replace("$", "");
            sum += Double.parseDouble(priceText);
        }
        String priceBeforeTaxText = driver.Element().findElement(priceBeforeTax).getText().replace("Item total: $", "");
        double priceBeforeTaxValue = Double.parseDouble(priceBeforeTaxText);
        driver.Assertion().validateEquals(sum, priceBeforeTaxValue);

        String taxText = driver.Element().findElement(tax).getText().replace("Tax: $", "");
        double taxValue = Double.parseDouble(taxText);

        String priceAfterTaxText = driver.Element().findElement(priceAfterTax).getText().replace("Total: $", "");
        double priceAfterTaxValue = Double.parseDouble(priceAfterTaxText);
        double expectedPriceAfterTax = sum + taxValue;
        driver.Assertion().validateEquals(priceAfterTaxValue, expectedPriceAfterTax);
            return this;
    }

    @Step("Finish checkout")
    public CheckoutPage FinishCheckout(){
        driver.Element().click(finishBtn);
//        new WebDriverWait(driver, Duration.ofSeconds(10))
//                .until(ExpectedConditions.visibilityOfElementLocated(imgOrderConfirmed));
        driver.Assertion().validateElementVisible(imgOrderConfirmed);
        driver.Assertion().validatePageContainsText("Your order has been dispatched");
        return this;
    }

    @Step("Go back to home page")
    public void BackToHome(){
        driver.Element().click(BackHomeBtn);
        driver.Assertion().validateElementVisible(cartIcon);
        driver.Assertion().Empty(cartBadge);
    }

    @Step("Compare product count")
    public CheckoutPage compareProductCount(){
      int productsNumber=driver.Element().findVisibleElements(products).size();
      String countOnBadge= driver.Element().getText(cartBadge);
      int badgeNum=Integer.parseInt(countOnBadge);
        driver.Assertion().validateEquals(productsNumber, badgeNum);
        return this;
    }

    @Step("Remove all products from cart")
    public CheckoutPage RemoveAllProducts() {
        List<WebElement> removeButtons = driver.Element().findVisibleElements(RemoveBtns);
        for (WebElement btn : removeButtons) {
            btn.click();
        }
        driver.Assertion().Empty(cartBadge);
        return this;
    }




}
