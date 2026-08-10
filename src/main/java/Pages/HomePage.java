package Pages;

import Bots.ActionBots;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HomePage {
    WebDriver driver;
    private ActionBots actionBots;

    private final By addToCartBtns = By.xpath("//div[.='Sauce Labs Backpack'] //following::button");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By filterIcon = By.tagName("select");
    private final By inventoryItems = By.className("inventory_item");
    private final By images = By.cssSelector("a > img");
    private final By products = By.xpath("//div[@class='inventory_item_name ']");
    private final By backToProductsBtn = By.id("back-to-products");
    private final By RemoveBtns = By.xpath("//button[.='Remove']");
    private final By prices = By.xpath("//div[@class='inventory_item_price']");
    private final By cartIcon= By.className("shopping_cart_link");


    public HomePage(WebDriver driver) {
        this.driver = driver;
        actionBots = new ActionBots(driver);
    }

//    public Pages.HomePage AddToCart() {
//        driver.findElements(addToCartBtns).getFirst().click();
//        return this;
//    }
    public HomePage AddAllProducts() {
        List<WebElement> buttons = actionBots.findElements(addToCartBtns);
        for (WebElement btn : buttons) {
            btn.click();
        }
        return this;
    }
    public HomePage AddNToCart(int count) {
        List<WebElement> buttons = actionBots.findElements(addToCartBtns);
        for (int i = 0; i < count; i++)
            buttons.get(i).click();
        return this;
    }

//    public void IsAddToCart() {
//        Assert.assertEquals(driver.findElement((addToCartBtns)).getText(), "Remove");
//        Assert.assertTrue(driver.findElement(cartBadge).isDisplayed());
//    }

    public CartPage GoToCart() {
        actionBots.click(cartIcon);
        return new CartPage(driver);
    }

    public void IsFilterIconDisplayed() {
        Assert.assertTrue(actionBots.findElement(filterIcon).isDisplayed());
    }

    public void CheckCount(int num) {
        Assert.assertEquals(actionBots.findElements(inventoryItems).size(), num);
    }


    public void CheckImagesAreVisible(int num) {
        List<WebElement> imgs = actionBots.findElements(images);
        Assert.assertEquals(imgs.size(), num);
        for (WebElement img : imgs) {
            Assert.assertTrue(img.isDisplayed(),"img");
        }
    }

    public void goToProductDetailsPage() {
        int count = actionBots.findElements(products).size();
        for (int i = 0; i < count; i++) {
            List<WebElement> items = actionBots.findElements(products);
            items.get(i).click();
            Assert.assertTrue(actionBots.findElement(backToProductsBtn).isDisplayed());
            driver.navigate().back();
        }
    }

    public void AddToCartFromPDP() {
        actionBots.findElements(products).getFirst().click();
        actionBots.findElement(addToCartBtns).click();
        Assert.assertEquals(actionBots.findElement((addToCartBtns)).getText(), "Remove");
        Assert.assertTrue(actionBots.findElement(cartBadge).isDisplayed());
    }

    public HomePage CompareCartCount() {
        int selectedItems = actionBots.findElements(RemoveBtns).size();
        String cartCountText = actionBots.findElement(cartBadge).getText();
        int cartCount = Integer.parseInt(cartCountText);
        Assert.assertEquals(cartCount, selectedItems);
        return this;
    }


    public void RemoveAllProducts() {
        List<WebElement> removeButtons = actionBots.findElements(RemoveBtns);
        for (WebElement btn : removeButtons) {
            btn.click();
        }
        Assert.assertTrue(driver.findElements(cartBadge).isEmpty());
    }

    public HomePage FilterByNameAsc(){
        new Select(actionBots.findElement(filterIcon)).selectByVisibleText("Name (A to Z)");
        List<String> ActualList = new ArrayList<>();
        for (WebElement product : actionBots.findElements(products)) {
            ActualList.add(product.getText());
        }
        List<String> ExpectedList = new ArrayList<>(ActualList);
        Collections.sort(ExpectedList);
        Assert.assertEquals(ActualList,ExpectedList);
            return this;
    }

    public HomePage FilterByNameDesc(){
        new Select(actionBots.findElement(filterIcon)).selectByVisibleText("Name (Z to A)");
        List<String> ActualList = new ArrayList<>();
        for (WebElement product : actionBots.findElements(products)) {
            ActualList.add(product.getText());
        }
        List<String> ExpectedList = new ArrayList<>(ActualList);
        ExpectedList.sort(Collections.reverseOrder());
        Assert.assertEquals(ActualList,ExpectedList);
        return this;
    }

    public HomePage FilterBypriceLow(){
        new Select(actionBots.findElement(filterIcon)).selectByVisibleText("Price (low to high)");
        List<Double> ActualList = new ArrayList<>();
        for (WebElement product : actionBots.findElements(products)) {
            ActualList.add(Double.parseDouble(product.findElement(prices).getText().replace("$", "")));
        }
        List<Double> ExpectedList = new ArrayList<>(ActualList);
        Collections.sort(ExpectedList);
        Assert.assertEquals(ActualList,ExpectedList);
        return this;
    }

    public HomePage FilterBypriceLHigh(){
        new Select(actionBots.findElement(filterIcon)).selectByVisibleText("Price (high to low)");
        List<Double> ActualList = new ArrayList<>();
        for (WebElement product : actionBots.findElements(products)) {
            ActualList.add(Double.parseDouble(product.findElement(prices).getText().replace("$", "")));
        }
        List<Double> ExpectedList = new ArrayList<>(ActualList);
        ExpectedList.sort(Collections.reverseOrder());
        Assert.assertEquals(ActualList,ExpectedList);
        return this;
    }

    public void IsCartCursorPointer(){
        String cursorStyle = actionBots.findElement(cartIcon).getCssValue("cursor");
        Assert.assertEquals(cursorStyle, "pointer");
    }





}