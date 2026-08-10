package Pages;

import Bots.ActionBots;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class CartPage {
    WebDriver driver;
    private ActionBots actionBots;
    private final By Checkoutbtn=By.id("checkout");
    private final By ContinueShoppingBtn=By.id("continue-shopping");
    private final By cartIcon=By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By products = By.className("cart_item");
    private final By filterIcon = By.tagName("select");
    private final By checkoutInfo= By.className("checkout_info");
    private final By RemoveBtns = By.xpath("//button[.='Remove']");



    public CartPage(WebDriver driver) {
        this.driver = driver;
        actionBots= new ActionBots(driver);
    }

//    public CartPage OpenCart(){
//        driver.findElement(cartIcon).click();
//        return this;
//    }
    public CheckoutPage GoToCheckout(){
        actionBots.click(Checkoutbtn);
        return new CheckoutPage(driver);
    }

    public void IsCartPageOpened(){
        Assert.assertTrue(actionBots.findElement(Checkoutbtn).isDisplayed());
        //Assert.assertTrue(driver.findElement(ContinueShoppingBtn).isDisplayed());
    }

    public void ProductsNumbersMatchBadge(){
        int badgeNumber = Integer.parseInt(actionBots.getText(cartBadge));
        int productsNumber = actionBots.findElements(products).size();
        Assert.assertEquals(badgeNumber, productsNumber);
    }

    public void ContinueShopping(){
        actionBots.click(ContinueShoppingBtn);
        Assert.assertTrue(actionBots.findElement(filterIcon).isDisplayed());
    }

     public void CheckoutBtnExist(){
        actionBots.click(Checkoutbtn);
        Assert.assertTrue(actionBots.findElement(checkoutInfo).isDisplayed());
     }

    public void RemoveFromCart() {
        int productsNumberBefore = driver.findElements(products).size();
        actionBots.click(RemoveBtns);
        int productsNumberAfter = driver.findElements(products).size();
        Assert.assertEquals(productsNumberAfter, productsNumberBefore - 1);
        if (productsNumberAfter == 0) {
            Assert.assertTrue(driver.findElements(cartBadge).isEmpty());
        } else {
            int badgeNumber = Integer.parseInt(actionBots.getText(cartBadge));
            Assert.assertEquals(badgeNumber, productsNumberAfter);
        }
    }

    public void CheckoutBtnWhenCartIsEmpty(){
        Assert.assertFalse(actionBots.findElement(Checkoutbtn).isEnabled());
    }

    public void ProductsAreVisible(){
        int productsNumber = driver.findElements(products).size();
        actionBots.click(ContinueShoppingBtn);
       actionBots.click(cartIcon);
        int productsNumberAfter = driver.findElements(products).size();
        Assert.assertEquals(productsNumberAfter, productsNumber);
    }







}
