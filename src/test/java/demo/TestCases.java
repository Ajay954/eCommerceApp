package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Map;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;
import test.java.demo.wrappers.Locators;

public class TestCases {
    ChromeDriver driver;
    Locators loc = new Locators();
    Wrappers wrap = new Wrappers();

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeClass
    public void startBrowser() throws InterruptedException
    {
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
    }


    @Test(enabled = true)
    public void testCase01()throws InterruptedException{
        driver.get("https://www.flipkart.com/");
        Thread.sleep(7000);
        wrap.clickingElementIfExists(driver, loc.popUpClose);
        wrap.enterData(driver, loc.searchBar, "Washing Machine");
        // wrap.clickingActionEvent(driver, loc.searchButton);
        wrap.clickingActionEvent(driver, loc.popularity);

        int countOfItemsLessThanOrEqualTo4 = wrap.countOfItemsAsPerRating(driver, loc.ratingsCountLessOrEqual, "4.0");
        System.out.println("Total items whose rating less than or euqal to "+ 4.0 +" = "+countOfItemsLessThanOrEqualTo4);
    }

    @Test(enabled = true)
    public void testCase02()throws InterruptedException{
        driver.get("https://www.flipkart.com/");
        Thread.sleep(7000);
        wrap.clickingElementIfExists(driver, loc.popUpClose);
        wrap.enterData(driver, loc.searchBar, "iPhone");
        // wrap.clickingActionEvent(driver, loc.searchButton);


        HashMap<String, String> listOfItemsWithDiscount = wrap.titleAndDiscountOfItems(driver, loc.titleOfItems, loc.discountCheck, 17);

        for(Map.Entry<String, String> entry : listOfItemsWithDiscount.entrySet()){
            System.out.println("iPhone Title = "+entry.getKey()+" with 17% Discount = "+entry.getValue());
        }
    }

    @Test(enabled = true)
    public void testCase03()throws InterruptedException{
        driver.get("https://www.flipkart.com/");
        Thread.sleep(7000);
        wrap.clickingElementIfExists(driver, loc.popUpClose);
        wrap.enterData(driver, loc.searchBar, "Coffee Mug");
        // wrap.clickingActionEvent(driver, loc.searchButton);

        List<WebElement> customerRatingCheck = driver.findElements(By.xpath(loc.ratingFilterSelection));
        if(customerRatingCheck.size() == 0)
            wrap.clickingActionEvent(driver, loc.customerRatings);
        wrap.clickingActionEvent(driver, loc.ratingFilterSelection);
        Thread.sleep(7000);

        String[] reviews = wrap.getReviewsOfListOfItems(driver, loc.reviewsCheck);
        reviews = wrap.reviewsSort(reviews);

        wrap.printItemsImageLinkAndTitle(driver, loc.imgAndTitleUsingReview, reviews, 5);
    }


    @AfterSuite
    public void endTest()
    {
        driver.close();
        driver.quit();
    }
}