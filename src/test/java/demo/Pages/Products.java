package demo.Pages;

import org.openqa.selenium.WebDriver;

public class Products {

    WebDriver driver;

    String title;
    String URL;
    int revieCount;

    Products(String title, String URL, int reviewCount) {

        this.title = title;
        this.URL = URL;
        this.revieCount = reviewCount;

    } 
    
}
