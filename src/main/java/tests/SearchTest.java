package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.Homepage;
import pages.SearchResultsPage;
import pages.ProductPage;
import pages.CartPage;

public class SearchTest extends BaseTest {

    @Test
    public void searchProductTest(){

        Homepage home = new Homepage(driver);

        home.handleContinue();
        home.waitForHomePage();
        Assert.assertTrue(home.isHomePageLoaded(), "Homepage not loaded");

        home.searchProduct("ssd 512 gb");

        SearchResultsPage results = new SearchResultsPage(driver);
        Assert.assertTrue(results.isResultsDisplayed(), "No results found");

        results.clickFirstProduct();

        ProductPage product = new ProductPage(driver);
        product.switchToNewTab();
        product.addToCart();

        Assert.assertTrue(product.isAddToCartSuccess(), "Add to cart failed");

        // ✅ Cart flow starts here
        CartPage cart = new CartPage(driver);

        cart.goToCart();
        Assert.assertTrue(cart.isCartPageLoaded(), "Cart page not loaded");

        // ✅ Click checkout
        cart.clickCheckout();

        // ✅ FIX 2: Print URL (for debugging)
        System.out.println("After checkout URL: " + driver.getCurrentUrl());

        // ✅ FIX 3: Wait (temporary - for stability)
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // ✅ Final Assertion
        Assert.assertTrue(cart.isCheckoutPageDisplayed(), "Checkout not reached");

        System.out.println("End-to-end flow executed successfully!");
    }
}