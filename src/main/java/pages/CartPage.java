package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    By cartBtn = By.id("nav-cart");
    By proceedToCheckoutBtn = By.name("proceedToRetailCheckout");

    public CartPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ✅ Go to cart
    public void goToCart(){
        wait.until(ExpectedConditions.elementToBeClickable(cartBtn)).click();
    }

    // ✅ Validate cart page
    public boolean isCartPageLoaded(){
        return driver.getCurrentUrl().contains("cart");
    }

    // ✅ Click checkout
    public void clickCheckout(){
        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutBtn)).click();
    }

    // ✅ Validation (login page appears)
    public boolean isCheckoutPageDisplayed(){
        String url = driver.getCurrentUrl();

        return url.contains("signin") || url.contains("checkout") || url.contains("ap/signin");
    }
}