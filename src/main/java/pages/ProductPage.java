package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    By addToCartBtn = By.id("add-to-cart-button");

    public ProductPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ✅ Switch to new tab (IMPORTANT)
    public void switchToNewTab(){
        for(String window : driver.getWindowHandles()){
            driver.switchTo().window(window);
        }
    }

    // ✅ Add to cart
    public void addToCart(){
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
    }

    // ✅ Validation
    public boolean isAddToCartSuccess(){
        return driver.getPageSource().contains("Added to Cart");
    }
}