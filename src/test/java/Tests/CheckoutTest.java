package Tests;

import Listeners.ITestNGListener;
import Pages.HomePage;
import Pages.LoginPage;
import io.qameta.allure.Allure;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Test
public class CheckoutTest extends BaseTest {

    @BeforeMethod
    public void login() {
        new LoginPage(driver)
                .Login(jsonReader.getJsonData("$.login.valid.username"),
                        jsonReader.getJsonData("$.login.valid.password"))
                .IsLoginSuccessful();
    }

    public void CheckCheckoutProcess() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify the complete checkout process successfully"));

        new HomePage(driver)
                .AddNToCart(3)
                .GoToCart()
                .GoToCheckout()
                .FillCheckoutInfo(jsonReader.getJsonData("$.checkout.valid.firstName"),
                        jsonReader.getJsonData("$.checkout.valid.lastName"),
                        jsonReader.getJsonData("$.checkout.valid.postalCode"))
                .compareProductCount()
                .VerifyPrices()
                .FinishCheckout()
                .BackToHome();
    }

    public void EmptyFirstNameCheckout() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify checkout validation when the first name is empty"));

        new HomePage(driver)
                .AddNToCart(3)
                .GoToCart()
                .GoToCheckout()
                .FillCheckoutInfo(jsonReader.getJsonData("$.checkout.invalid.firstName"),
                        jsonReader.getJsonData("$.checkout.valid.lastName"),
                        jsonReader.getJsonData("$.checkout.valid.postalCode"))
                .IsErrorMessageDisplayed("Error: First Name is required");
    }

    public void EmptyLastNameCheckout() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify checkout validation when the last name is empty"));

        new HomePage(driver)
                .AddNToCart(3)
                .GoToCart()
                .GoToCheckout()
                .FillCheckoutInfo(jsonReader.getJsonData("$.checkout.valid.firstName"),
                        jsonReader.getJsonData("$.checkout.invalid.lastName"),
                        jsonReader.getJsonData("$.checkout.valid.postalCode"))
                .IsErrorMessageDisplayed("Error: Last Name is required");
    }

    public void EmptyPostalCodeCheckout() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify checkout validation when the postal code is empty"));

        new HomePage(driver)
                .AddNToCart(3)
                .GoToCart()
                .GoToCheckout()
                .FillCheckoutInfo(jsonReader.getJsonData("$.checkout.valid.firstName"),
                        jsonReader.getJsonData("$.checkout.valid.lastName"),
                        jsonReader.getJsonData("$.checkout.invalid.emptyPostalCode"))
                .IsErrorMessageDisplayed("Error: Postal Code is required");
    }

    public void PostalCodeValue() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify that the postal code field accepts only numeric values"));

        new HomePage(driver)
                .AddNToCart(3)
                .GoToCart()
                .GoToCheckout()
                .FillCheckoutInfo(jsonReader.getJsonData("$.checkout.valid.firstName"),
                        jsonReader.getJsonData("$.checkout.valid.lastName"), "")
                .enterTxtInPostalCode(jsonReader.getJsonData("$.checkout.invalid.txtPostalCode"));
    }

    public void CancelCheckout() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify that clicking Cancel returns the user to the cart page"));

        new HomePage(driver)
                .AddNToCart(3)
                .GoToCart()
                .GoToCheckout()
                .CancelCheckout();
    }

    @Test(retryAnalyzer = ITestNGListener.class)
    public void FullProcessWithFilter() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify completing checkout after sorting products by price from high to low"));

        new HomePage(driver)
                .FilterBypriceLHigh()
                .AddNToCart(2)
                .GoToCart()
                .GoToCheckout()
                .FillCheckoutInfo(jsonReader.getJsonData("$.checkout.valid.firstName"),
                        jsonReader.getJsonData("$.checkout.valid.lastName"),
                        jsonReader.getJsonData("$.checkout.valid.postalCode"))
                .VerifyPrices()
                .FinishCheckout()
                .BackToHome();
    }
}