package Tests;

import Pages.HomePage;
import Pages.LoginPage;
import io.qameta.allure.Allure;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Test
public class HomeTest extends BaseTest {

    HomePage homePage;

    @BeforeMethod
    public void login() {
        new LoginPage(driver)
                .Login(jsonReader.getJsonData("$.login.valid.username"),
                        jsonReader.getJsonData("$.login.valid.password"))
                .IsLoginSuccessful();
    }

    public void AddToCart() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify adding products to the cart"));

        new HomePage(driver)
                .AddNToCart(3)
                .CompareCartCount();
    }

    public void CheckIemsCount() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify the number of products displayed on the home page"));

        new HomePage(driver)
                .CheckCount(6);
    }

    public void CheckImagesVisibility() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify all product images are visible on the home page"));

        new HomePage(driver)
                .CheckImagesAreVisible(6);
    }

    public void CheckFilterIcon() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify the product filter dropdown is displayed"));

        new HomePage(driver)
                .IsFilterIconDisplayed();
    }

    public void ProductDetailsPage() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify navigation to each product details page"));

        new HomePage(driver)
                .goToProductDetailsPage();
    }

    public void AddAllProducts() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify adding all products to the cart and validating the cart count"));

        new HomePage(driver)
                .AddAllProducts()
                .CompareCartCount();
    }

    public void RemoveAllProducts() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify removing all products from the cart"));

        new HomePage(driver)
                .AddAllProducts()
                .CompareCartCount()
                .RemoveAllProducts();
    }

    public void addOneProductandRemoveThis() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify adding one product to the cart and removing it"));

        new HomePage(driver)
                .AddNToCart(1)
                .CompareCartCount()
                .RemoveAllProducts();
    }

    public void filterByNameAsc() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify sorting products by name in ascending order"));

        new HomePage(driver)
                .FilterByNameAsc();
    }

    public void filterByNameDesc() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify sorting products by name in descending order"));

        new HomePage(driver)
                .FilterByNameDesc();
    }

    public void filterByPriceLow() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify sorting products by price from low to high"));

        new HomePage(driver)
                .FilterBypriceLow();
    }

    public void filterByPriceHigh() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify sorting products by price from high to low"));

        new HomePage(driver)
                .FilterBypriceLHigh();
    }

    public void CheckCusrorPointer() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify the cart icon cursor changes to pointer on hover"));

        new HomePage(driver)
                .IsCartCursorPointer();
    }

    public void AddToCartFromPDP() {
        Allure.getLifecycle().updateTestCase(
                TC -> TC.setName("Verify adding a product to the cart from the product details page"));

        new HomePage(driver)
                .AddToCartFromPDP();
    }
}