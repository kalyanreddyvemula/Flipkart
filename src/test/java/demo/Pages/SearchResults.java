package demo.Pages;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import demo.Pages.Products;
import javax.naming.directory.SearchResult;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



import demo.wrappers.Wrappers;

public class SearchResults {

    WebDriver driver;

    Wrappers wrap = new Wrappers();

    public SearchResults(WebDriver driver){
        this.driver = driver;
    }

    public void simpleAlertClick(){

        driver.findElement(By.xpath("//div[@class = 'WOvzF4']")).click();
    }

    public void clickAboveFour(){
        WebElement clickAvove4 = driver.findElement(By.xpath("(//div[@class = 'XqNaEv'])[1]"));
        wrap.clickElement(clickAvove4);
    }

    public void sortByPopularity(){
        WebElement sortByOption = driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[3]/div[1]/div[2]/div[1]/div/div/div[2]/div[2]"));
        wrap.clickElement(sortByOption);
    }

    public List<String> countofRatings() {
    List<WebElement> ratingElements = driver.findElements(By.xpath("//div[@class='XQDdHH']"));
    System.out.println("Total ratings found: " + ratingElements.size());

    List<String> validRatings = new ArrayList<>();
    int count = 0;

    for (WebElement element : ratingElements) {
        String ratingText = element.getText().trim();

        try {
            double rating = Double.parseDouble(ratingText);

            if (rating <= 4) {
                validRatings.add(ratingText);
                count++;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid rating found: " + ratingText);
        }
    }

    System.out.println("Number of ratings lessthan or equal to 4: " + count);
    return validRatings;
}


    public Map<String, Integer> offersOnProducts(){

        List<WebElement> produtNames = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
        List<WebElement> offers = driver.findElements(By.xpath("//div[@class='UkUFwK']"));

        Map<String, Integer> products = new HashMap<String, Integer>();
        
        for(int i=0; i<offers.size();i++){
            String offerText = offers.get(i).getText().trim();
            String numbersOnly = offerText.replaceAll("[^0-9]", "");
            int offerRate = Integer.parseInt(numbersOnly);
            if(offerRate > 17){
                String productName = produtNames.get(i).getText().trim();
                products.put(productName, offerRate);
            }

           
        }

         if(products.isEmpty()){
                System.out.println("There are no product with discount more than 17");
            }
        return products;

    }

        public List<Products> getTopFiveReviews(){
            List<WebElement> titles = driver.findElements(By.xpath("//a[@class='wjcEIp']"));
            List<WebElement> reviews = driver.findElements(By.xpath("//span[@class='Wphh3N']"));

            List<Products> products = new ArrayList<>();

            int count = (Math.min(titles.size(), reviews.size()));

            for(int i=0; i<count; i++){
                String title = titles.get(i).getText().trim();
                String URL = titles.get(i).getAttribute("href");
                String reviewCount = reviews.get(i).getText().trim().replaceAll("[^0-9]", "");

                int reviewsC = Integer.parseInt(reviewCount);

                products.add(new Products(title, URL, reviewsC));

            }

            products.sort((a,b) -> Integer.compare(b.revieCount, a.revieCount));

            for(int i=0; i<Math.min(5, products.size()); i++){

                Products p = products.get(i);

                System.out.println((i+1)+". "+ p.title + " " + "[" + p.revieCount  + "]");
                System.err.println("URL: " + p.URL);

            }
            return products;
        }

    
    
}
