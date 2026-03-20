package pages;

import org.openqa.selenium.*;
import java.util.List;

public class SearchResultsPage {

    WebDriver driver;

    By results = By.cssSelector(".s-main-slot .s-result-item");

    public SearchResultsPage(WebDriver driver){
        this.driver = driver;
    }

    // ✅ click first product (safe version)
    public void clickFirstProduct(){
        List<WebElement> items = driver.findElements(results);

        if(items.size() > 0){
            items.get(0).click();
        } else {
            throw new RuntimeException("No products found to click");
        }
    }

    // ✅ validation
    public boolean isResultsDisplayed(){
        return driver.findElements(results).size() > 0;
    }
}