package demo.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import demo.wrappers.Wrappers;

public class Homepage {

    WebDriver driver;

    public Homepage(WebDriver driver){
        this.driver = driver;
    }

    Wrappers wrap = new Wrappers();

    
    public void searchBar(String text){

        WebElement search =  driver.findElement(By.xpath("//input[@class = 'Pke_EE']"));
        wrap.clickElement(search);
        wrap.sendData(search, text);
        search.sendKeys(Keys.ENTER);
    

    }
    

    
}
