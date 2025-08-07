package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import demo.Pages.Products;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

import javax.naming.directory.SearchResult;

import demo.Pages.Homepage;
import demo.Pages.SearchResults;
import demo.wrappers.Wrappers;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers wrap = new Wrappers();
    Homepage hp;
    SearchResults sr;

  
    

    @BeforeTest
    public void startBrowser()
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

    
    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

    @Test
    public void testCase01() throws InterruptedException{

        //Navigate to URL
        driver.get("https://www.flipkart.com/");

        hp = new Homepage(driver);
        sr = new SearchResults(driver);

        hp.searchBar("Washing Machine");
        sr.simpleAlertClick();

        sr.sortByPopularity();

        Thread.sleep(4000);
        List<String> filteredRatings = sr.countofRatings();
        System.out.println("Filtered Ratings: " + filteredRatings);


        //End of test
        System.out.println("End of testcase02");

    }

    @Test
    public void testCase02(){
        
        
        //Navigate to URL
        driver.get("https://www.flipkart.com/");

        hp = new Homepage(driver);
        sr = new SearchResults(driver);

        hp.searchBar("iPhone");
        sr.simpleAlertClick();

        Map<String, Integer> offers = sr.offersOnProducts();
        System.out.println("List of products on offers: " + offers);

        System.out.println("End of testcase02");
    }

    
    @Test
    
    public void testCase03() throws InterruptedException {
        driver.get("https://www.flipkart.com/");

        hp = new Homepage(driver);
        sr = new SearchResults(driver);

        hp.searchBar("Coffee Mug");
        sr.simpleAlertClick();
        sr.clickAboveFour();

        Thread.sleep(2000); 

        List<Products> pp = sr.getTopFiveReviews();
        

        
      

       

        
    }

    
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}