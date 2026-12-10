package Pages;

import Drivers.GUIDriver;
import Utils.Actions.ElementActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class CartPage {
    private final GUIDriver driver;

    private final By Checkoutbtn=By.id("checkout");
    private final By ContinueShoppingBtn=By.id("continue-shopping");
    private final By cartIcon=By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By products = By.className("cart_item");
    private final By filterIcon = By.tagName("select");
    private final By checkoutInfo= By.className("checkout_info");
    private final By RemoveBtns = By.xpath("//button[.='Remove']");



    public CartPage(GUIDriver driver) {
        this.driver = driver;
    }

//    public CartPage OpenCart(){
//        driver.findElement(cartIcon).click();
//        return this;
//    }
    public CheckoutPage GoToCheckout(){
       driver.Element().click(Checkoutbtn);
        return new CheckoutPage(driver);
    }

    @Step("Verify if cart page is opened")
    public void IsCartPageOpened(){
        driver.Assertion().validateElementVisible(Checkoutbtn);
        //Assert.assertTrue(driver.findElement(ContinueShoppingBtn).isDisplayed());
    }

    @Step("Verify if product numbers match badge")
    public void ProductsNumbersMatchBadge(){
        int badgeNumber = Integer.parseInt(driver.Element().getText(cartBadge));
        int productsNumber = driver.Element().findVisibleElements(products).size();
        driver.Assertion().validateEquals(badgeNumber, productsNumber);
    }

    @Step("Continue shopping")
    public void ContinueShopping(){
        driver.Element().click(ContinueShoppingBtn);
        driver.Assertion().validateElementVisible(filterIcon);
    }

    @Step("Verify if checkout button exists")
     public void CheckoutBtnExist(){
        driver.Element().click(Checkoutbtn);
        driver.Assertion().validateElementVisible(checkoutInfo);
     }

     @Step("Remove product from cart")
    public void RemoveFromCart() {
        int productsNumberBefore = driver.Element().findElements(products).size();
        driver.Element().click(RemoveBtns);
        int productsNumberAfter = driver.Element().findElements(products).size();
        driver.Assertion().validateEquals(productsNumberAfter, productsNumberBefore - 1);
        if (productsNumberAfter == 0) {
            driver.Assertion().Empty(cartBadge);
        } else {
            int badgeNumber = Integer.parseInt(driver.Element().getText(cartBadge));
            driver.Assertion().validateEquals(badgeNumber, productsNumberAfter);
        }
//        driver.SoftAssertion().assertAll();

    }

    @Step("Verify checkout button is disabled when cart is empty")
    public void CheckoutBtnWhenCartIsEmpty(){
        driver.Assertion().validateFalse(driver.Element().findElement(Checkoutbtn).isEnabled());
    }

    @Step("Verify products exist in cart")
    public void ProductsAreVisible(){
        int productsNumber = driver.Element().findVisibleElements(products).size();
        driver.Element().click(ContinueShoppingBtn);
       driver.Element().click(cartIcon);
        int productsNumberAfter = driver.Element().findVisibleElements(products).size();
        driver.Assertion().validateEquals(productsNumberAfter, productsNumber);
    }







}
