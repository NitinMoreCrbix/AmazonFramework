package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Homepage {

    WebDriver driver;
    WebDriverWait wait;   // ✅ ADD THIS

    By searchBox = By.id("twotabsearchtextbox");
    By continuBtn = By.xpath("//button[contains(text(),'Continue shopping')]");

    public Homepage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // ✅ INITIALIZE
    }

    public void handleContinue(){
        try{
            driver.findElement(continuBtn).click();
        }
        catch(Exception e){
            // ignore if not present
        }
    }

    public void waitForHomePage(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
    }

    public boolean isHomePageLoaded(){
        try {
            wait.until(ExpectedConditions.titleContains("Amazon"));
            return true;
        } catch (Exception e){
            return false;
        }
    }

    public void searchProduct(String product){
        driver.findElement(searchBox).sendKeys(product + Keys.ENTER);
    }
}