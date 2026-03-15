package test.java.demo.wrappers;

public class Locators {
    public String searchBar = "//*[@placeholder='Search for Products, Brands and More' and not(@readonly)]";
    public String searchButton = "//button[@title='Search for Products, Brands and More' and @type='submit']";
    public String popularity = "//div[text()='Popularity']";
    public String ratingsCountLessOrEqual = "//span[contains(@id,'productRating')]//div[text()<=$rating]";
    public String ratings = "//span[contains(@id,'productRating')]";
    public String popUpClose = "//span[@role='button']";
    public String discountCheck = "//div[text()='$title']//parent::div//following-sibling::div//span[contains(text(),'off')]";
    public String titleOfItems = "//span[contains(@id,'productRating')]//parent::div//preceding-sibling::div";

    public String ratingFilterSelection = "//div[@title='4★ & above']";
    public String customerRatings = "//div[text()='Customer Ratings']";
    public String reviewsCheck = "//span[contains(@id,'productRating')]//following-sibling::span";
    public String imgAndTitleUsingReview = "//span[contains(text(),'$review')]//parent::div//preceding-sibling::a";
}
