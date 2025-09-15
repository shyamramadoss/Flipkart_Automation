package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    public void flipkartSearchactions(WebDriver driver, WebElement searchBoxElement, String searchText){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(searchBoxElement));            
            searchBoxElement.clear();
            searchBoxElement.click();
            searchBoxElement.sendKeys(searchText);
            searchBoxElement.sendKeys(Keys.ENTER);
            System.out.println("Search actions performed successfully.");
        } catch (Exception e) {
            System.out.println("Error performing search actions: " + e.getMessage());
        }
    }

    
    public void handleLoginPopup(WebDriver driver) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            // Wait for the close button to be visible before trying to click it
            WebElement closeButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='✕']")));
            closeButton.click();
            System.out.println("Login popup handled successfully.");

            // Wait for the popup overlay to disappear before continuing
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@class='_3skCyB']")));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@class='_23axDd']")));
            ////div[@class='_23axDd']

        } catch (Exception e) {
            System.out.println("Login popup not displayed, continuing with the test.");
        }
    }
            
}
