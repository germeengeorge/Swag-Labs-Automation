package Tests;

import Pages.HomePage;
import Pages.LoginPage;
import io.qameta.allure.Allure;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Test
public class CartTest extends BaseTest {

    @BeforeMethod
    public void login() {
        new LoginPage(driver)
                .Login(jsonReader.getJsonData("$.login.valid.username"),
                        jsonReader.getJsonData("$.login.valid.password"))
                .IsLoginSuccessful();
    }

    public void IsCartOpened() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify that the cart page is opened successfully"));

        new HomePage(driver)
                .GoToCart()
                .IsCartPageOpened();
    }

    public void CheckProductNumbersMatchBadge() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify that the number of products in the cart matches the cart badge count"));

        new HomePage(driver)
                .AddNToCart(3)
                .GoToCart()
                .ProductsNumbersMatchBadge();
    }

    public void CheckContinueShoppingBtn() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify that the Continue Shopping button navigates back to the home page"));

        new HomePage(driver)
                .GoToCart()
                .ContinueShopping();
    }

    public void CheckCheckoutBtn() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify that clicking the Checkout button navigates to the checkout information page"));

        new HomePage(driver)
                .AddNToCart(3)
                .GoToCart()
                .CheckoutBtnExist();
    }

    public void CheckCountAfterRemovingProduct() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify that the cart count is updated after removing a product"));

        new HomePage(driver)
                .AddNToCart(3)
                .GoToCart()
                .RemoveFromCart();
    }

    public void CheckoutIsDisabled() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify that the Checkout button is disabled when the cart is empty"));

        new HomePage(driver)
                .GoToCart()
                .CheckoutBtnWhenCartIsEmpty();
    }

    public void ExistanceOfProductsInCart() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify that added products remain visible in the cart"));

        new HomePage(driver)
                .AddNToCart(3)
                .GoToCart()
                .ProductsAreVisible();
    }

    public void AddOneAndRemoveFromCart() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify adding one product to the cart and removing it successfully"));

        new HomePage(driver)
                .AddNToCart(1)
                .GoToCart()
                .RemoveFromCart();
    }
}