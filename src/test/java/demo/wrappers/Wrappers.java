package demo.wrappers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    public void clickingActionEvent(WebDriver driver, String ele) throws InterruptedException{
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(ele)));
        WebElement element = driver.findElement(By.xpath(ele));
        element.click();
        Thread.sleep(2000);
    }

    public void clickingElementIfExists(WebDriver driver, String ele) throws InterruptedException{
        List<WebElement> element = driver.findElements(By.xpath(ele));
        if(element.size() != 0)
            element.get(0).click();
        Thread.sleep(2000);
    }

    public void clickingActionEventWithText(WebDriver driver, String ele, String text) throws InterruptedException{
        String finalEle = ele.replace("replace", text);
        WebElement element = driver.findElement(By.xpath(finalEle));
        element.click();
        Thread.sleep(2000);
    }

    public void enterData(WebDriver driver, String ele, String text)throws InterruptedException{
        WebElement element = driver.findElement(By.xpath(ele));
        element.clear();
        element.sendKeys(text);
        element.sendKeys(Keys.ENTER);
        Thread.sleep(4000);
    }

    public int countOfItemsAsPerRating(WebDriver driver, String loc, String rating){
        String ratingPath = loc.replace("$rating", rating);
        List<WebElement> elements = driver.findElements(By.xpath(ratingPath));
        return elements.size();
    }

    public HashMap<String, String> titleAndDiscountOfItems(WebDriver driver, String titleElement, String discountElement, int discount){
        HashMap<String, String> output = new HashMap<>();
        List<WebElement> elements = driver.findElements(By.xpath(titleElement));
        for(WebElement element : elements){
            List<WebElement> discountEle = driver.findElements(By.xpath(discountElement.replace("$title", element.getText())));
            if(discountEle.size() != 0){
                String discountPercent = discountEle.get(0).getText();
                int discountRetrieved = Integer.parseInt(discountPercent.replaceAll("[^\\d]",""));
                if(discountRetrieved >= discount)
                    output.put(element.getText(), discountPercent);
            }
        }
        return output;
    }

    public String[] getReviewsOfListOfItems(WebDriver driver, String reviewsLoc){
        List<WebElement> elements = driver.findElements(By.xpath(reviewsLoc));
        int elementsSize = elements.size();
        String[] reviews = new String[elementsSize];
        for(int i = 0; i < elementsSize; i++){
            String val = elements.get(i).getText();
            reviews[i] = val.substring(1,val.length()-1);
        }
        return reviews;
    }

    public String[] reviewsSort(String[] input){

        Arrays.sort(input, (a, b) -> {
            int num1 = Integer.parseInt(a.replace(",",""));
            int num2 = Integer.parseInt(b.replace(",",""));
            return Integer.compare(num2, num1);
        });
        return input;
    }

    public void printItemsImageLinkAndTitle(WebDriver driver, String path, String[] reviews, int numberOfItemsNeedToPrint){
        for(int i = 0; i < numberOfItemsNeedToPrint; i++){
            List<WebElement> itemsInfo = driver.findElements(By.xpath(path.replace("$review", reviews[i])));
            System.out.println("-----------------------------------------------------------------");
            System.out.println("Item No : "+(i+1)+" with highest reviews");
            System.out.println("Image Link = "+itemsInfo.get(0).getAttribute("href"));
            System.out.println("Title = "+itemsInfo.get(1).getText());
            System.out.println("-----------------------------------------------------------------");
        }
    }
    
}
