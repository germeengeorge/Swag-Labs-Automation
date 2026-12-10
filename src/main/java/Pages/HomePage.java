package Pages;

import Drivers.GUIDriver;
import Utils.Actions.ElementActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HomePage {
//    WebDriver driver;
    private final GUIDriver driver;
//    private ElementActions elementActions;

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


    public HomePage(GUIDriver driver) {
        this.driver = driver;
        //elementActions = new ElementActions(driver);
    }

//    public Pages.HomePage AddToCart() {
//        driver.findElements(addToCartBtns).getFirst().click();
//        return this;
//    }
    @Step("Add all products to cart")
    public HomePage AddAllProducts() {
        List<WebElement> buttons = driver.Element().findElements(addToCartBtns);
        for (WebElement btn : buttons) {
            btn.click();
        }
        return this;
    }
    @Step("Add {0} products to cart")
    public HomePage AddNToCart(int count) {
        List<WebElement> buttons = driver.Element().findElements(addToCartBtns);
        for (int i = 0; i < count; i++)
            buttons.get(i).click();
        return this;
    }

//    public void IsAddToCart() {
//        Assert.assertEquals(driver.findElement((addToCartBtns)).getText(), "Remove");
//        Assert.assertTrue(driver.findElement(cartBadge).isDisplayed());
//    }

    @Step("Go to cart")
    public CartPage GoToCart() {
        driver.Element().click(cartIcon);
        return new CartPage(driver);
    }

    @Step("Verify if filter icon is displayed")
    public void IsFilterIconDisplayed() {
        driver.Assertion().validateElementVisible(filterIcon);
    }

    @Step("Verify if count of products is {0}")
    public void CheckCount(int num) {
        driver.Assertion().validateEquals(driver.Element().findVisibleElements(inventoryItems).size(), num);
    }

    @Step("Verify if products are visible")
    public void CheckImagesAreVisible(int num) {
        List<WebElement> imgs = driver.Element().findVisibleElements(images);
        Assert.assertEquals(imgs.size(), num);
        for (WebElement img : imgs) {
//            Assert.assertTrue(img.isDisplayed(),"img");
            driver.Assertion().validateElementVisible(img);
        }
    }
    @Step("Go to product details page")
    public void goToProductDetailsPage() {
        int count = driver.Element().findVisibleElements(products).size();
        for (int i = 0; i < count; i++) {
            List<WebElement> items = driver.Element().findVisibleElements(products);
            items.get(i).click();
            driver.Assertion().validateElementVisible(backToProductsBtn);
            driver.browser().navigateBack();
        }
    }

    @Step("Add product to cart from Product Details Page")
    public void AddToCartFromPDP() {
        driver.Element().findVisibleElements(products).getFirst().click();
        driver.Element().findElement(addToCartBtns).click();
        driver.Assertion().validateEquals("Remove", driver.Element().findElement(addToCartBtns).getText());
        driver.Assertion().validateElementVisible(cartBadge);
    }

    public HomePage CompareCartCount() {
        int selectedItems = driver.Element().findVisibleElements(RemoveBtns).size();
        String cartCountText = driver.Element().findElement(cartBadge).getText();
        int cartCount = Integer.parseInt(cartCountText);
        driver.Assertion().validateEquals(selectedItems, cartCount);
        return this;
    }

    @Step("Remove all products")
    public void RemoveAllProducts() {
        List<WebElement> removeButtons = driver.Element().findVisibleElements(RemoveBtns);
        for (WebElement btn : removeButtons) {
            btn.click();
        }
        driver.Assertion().Empty(cartBadge);
    }
    @Step("Apply filter by name ascending")
    public HomePage FilterByNameAsc(){
        driver.Element().selectByVisibleText(filterIcon,"Name (A to Z)");
        List<String> ActualList = new ArrayList<>();
        for (WebElement product : driver.Element().findVisibleElements(products)) {
            ActualList.add(product.getText());
        }
        List<String> ExpectedList = new ArrayList<>(ActualList);
        Collections.sort(ExpectedList);
        driver.Assertion().validateEquals(ActualList,ExpectedList);
            return this;
    }

    @Step("Apply filter by name descending")
    public HomePage FilterByNameDesc(){
        driver.Element().selectByVisibleText(filterIcon, "Name (Z to A)");
        List<String> ActualList = new ArrayList<>();
        for (WebElement product : driver.Element().findVisibleElements(products)) {
            ActualList.add(product.getText());
        }
        List<String> ExpectedList = new ArrayList<>(ActualList);
        ExpectedList.sort(Collections.reverseOrder());
        driver.Assertion().validateEquals(ActualList,ExpectedList);
        return this;
    }

    @Step("Apply filter by price low to high")
    public HomePage FilterBypriceLow(){
        driver.Element().selectByVisibleText(filterIcon, "Price (low to high)");
        List<Double> ActualList = new ArrayList<>();
        for (WebElement product : driver.Element().findVisibleElements(products)) {
            ActualList.add(Double.parseDouble(product.findElement(prices).getText().replace("$", "")));
        }
        List<Double> ExpectedList = new ArrayList<>(ActualList);
        Collections.sort(ExpectedList);
        driver.Assertion().validateEquals(ActualList,ExpectedList);
        return this;
    }

    @Step("Apply filter by price high to low")
    public HomePage FilterBypriceLHigh(){
        driver.Element().selectByVisibleText(filterIcon, "Price (high to low)");
        List<Double> ActualList = new ArrayList<>();
        for (WebElement product : driver.Element().findVisibleElements(products)) {
            ActualList.add(Double.parseDouble(product.findElement(prices).getText().replace("$", "")));
        }
        List<Double> ExpectedList = new ArrayList<>(ActualList);
        ExpectedList.sort(Collections.reverseOrder());
        driver.Assertion().validateEquals(ActualList,ExpectedList);
        return this;
    }

    @Step("Verify if cart icon has cursor pointer")
    public void IsCartCursorPointer(){
        String cursorStyle = driver.Element().findElement(cartIcon).getCssValue("cursor");
        Assert.assertEquals(cursorStyle, "pointer");
    }





}