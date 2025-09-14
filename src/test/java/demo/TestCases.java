package demo;

import org.openqa.selenium.By;
import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.beans.Transient;
import java.sql.Wrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.ArrayList;
import java.util.List;

// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers wrapper;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        wrapper = new Wrappers();

       
        
    }
    //Using -> "wrapper.handleLoginPopup(driver);" to avoid unpredcitable login pop up.

    @Test(description = "Search washing machine and print the count of items with rating less than or equal to 4 stars. ")
    public void testCase01() {
        driver.get("https://www.flipkart.com");
        wrapper.handleLoginPopup(driver);
        WebElement searchProduct = driver
                .findElement(By.xpath("//input[@title='Search for Products, Brands and More']"));
        wrapper.flipkartSearchactions(driver, searchProduct, "washing machine");
        String tabName = "Popularity";
        driver.findElement(By.xpath("//div[@class='sHCOk2']//div[contains(text(), '" + tabName + "')]")).click();

        List<WebElement> ratings = driver.findElements(By.xpath("//div[@class='XQDdHH']"));
        List<Double> ratingsLessthanFour = new ArrayList<>();
        for (WebElement ratingList : ratings) {
            String str = ratingList.getText();
            double num = Double.parseDouble(str);
            if (num <= 4) {
                ratingsLessthanFour.add(num);
            }
        }
        System.out.println("Number of washing machin less than 4 star ratings are : " + ratingsLessthanFour.size());
    }

    @Test(description = "Search iphone and print the Titles and discount % of items with more than 17% discount ")
    public void testCase02() throws Exception {
        driver.get("https://www.flipkart.com");
        wrapper.handleLoginPopup(driver);
        WebElement searchProduct = driver
                .findElement(By.xpath("//input[@title='Search for Products, Brands and More']"));
        wrapper.flipkartSearchactions(driver,searchProduct, "iphone");
        List<WebElement> parentTitleContianer = driver.findElements(By.xpath("//div[@class='tUxRFH']"));

        for (WebElement product : parentTitleContianer) {
            try {
                WebElement offerElement = product.findElement(By.xpath(".//div[@class='UkUFwK']/child::span"));
                WebElement titleELement = product.findElement(By.xpath(".//div[@class='KzDlHZ']"));

                String offerStr = offerElement.getText().replaceAll("[^0-9]", "");
                int offerPercentage = Integer.parseInt(offerStr);

                if (offerPercentage >= 17) {
                    String productName = titleELement.getText();
                    System.out.println("Product iwth more than 17% offer " + productName + " | Discount: " + offerPercentage + "%");
                } 
            } catch (Exception e) {
                System.out.println("Element not found exception");
            }

        }
    }

    @Test (description = "Coffee Mug\", select 4 stars and above, and print the Title and image URL of the 5 items with highest number of reviews ")
    public void testCase03() {
        driver.get("https://www.flipkart.com");
        wrapper.handleLoginPopup(driver);
        WebElement searchProduct = driver
                .findElement(By.xpath("//input[@title='Search for Products, Brands and More']"));
                wrapper.flipkartSearchactions(driver, searchProduct,"Coffee Mug");
        driver.findElement(By.xpath(".//div[text()='4★ & above']")).click();

        List<WebElement> mugElementList = driver.findElements(By.xpath(".//div[@class='slAVV4']"));
        List<WebElement> mugReview = driver.findElements(By.xpath("//span[@class='Wphh3N']"));

        for (int i = 0; i < mugElementList.size() && i < 5; i++) {
            WebElement mugElement = mugElementList.get(i);
            WebElement mugLink = mugElement.findElement(By.xpath(".//a"));
            String mugUrl = mugLink.getAttribute("href");
            String reviews = "N/A"; // Default value if review is not found
                if (i < mugReview.size()) {
                    reviews = mugReview.get(i).getText();
            String mugString = mugElement.getText();
                
            System.out.println("The mug title is :   "+ mugString + " and the reviews &  URL is :  " + mugUrl + reviews);
        }
    }
    }
    

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}