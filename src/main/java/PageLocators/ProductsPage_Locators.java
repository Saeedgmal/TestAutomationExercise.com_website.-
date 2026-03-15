package PageLocators;

import org.openqa.selenium.By;

public class ProductsPage_Locators {
    public static final By AllProductsSectionList = new By.ByXPath("/html/body/section[2]/div/div/div[2]/div");
    public static final By FirstViewProductDetailsButton= new By.ByCssSelector("body > section:nth-child(3) > div > div > div.col-sm-9.padding-right > div > div:nth-child(3) > div > div.choose > ul > li > a");
    public static final By ProductsPageSearchField= new By.ByXPath("/html/body/section[1]/div/input");
    public static final By ProductsPageSearchButton = new By.ByXPath("/html/body/section[1]/div/button");
    public static final By ProductPageSearchResult= new By.ByXPath("/html/body/section[2]/div/div/div[2]/div/div[2]/div/div[1]/div[1]/p");
    public static final By Product1AddToCart= new By.ByXPath("/html/body/section[2]/div/div/div[2]/div/div[2]/div/div[1]/div[1]/a");
    public static final By Product2AddToCart= new By.ByXPath("/html/body/section[2]/div/div/div[2]/div/div[3]/div/div[1]/div[1]/a");
    public static final By AfterAddingToCartContinueShoppingButton= new By.ByXPath("/html/body/section[2]/div/div/div[2]/div/div[1]/div/div/div[3]/button");
    public static final By AfterAddingToCartViewCartButton= new By.ByXPath("/html/body/section[2]/div/div/div[2]/div/div[1]/div/div/div[2]/p[2]/a/u");
    public static final By PageTitle= new By.ByXPath("/html/body/section/div/div[2]/div[2]/div/h2");
    public static final By MenCategoryButton= new By.ByXPath("/html/body/section/div/div[2]/div[1]/div/div[1]/div[2]/div[1]/h4/a");
    public static final By MenCategoryJeansButton= new By.ByCssSelector("#Men > div > ul > li:nth-child(2) > a");
    public static By BrandSection = By.cssSelector("section.brands_products");
    public static final By BibaBrandButton= new By.ByXPath("/html/body/section/div/div[2]/div[1]/div/div[2]/div/ul/li[8]/a");


}
