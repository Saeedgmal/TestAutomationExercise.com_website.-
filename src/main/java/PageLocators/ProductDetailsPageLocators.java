package PageLocators;

import org.openqa.selenium.By;

public class ProductDetailsPageLocators {
    public static final By ProductDetailsProductName= new By.ByXPath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/h2");
    public static final By ProductDetailsCategory= new By.ByXPath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/p[1]");
    public static final By ProductDetailsPrice= new By.ByXPath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/span/span");
    public static final By ProductDetailsAvailability= new By.ByXPath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/p[2]");
    public static final By ProductDetailsCondition= new By.ByXPath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/p[3]");
    public static final By ProductDetailsBrand= new By.ByXPath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/p[4]");

    public static final By ProductDetailsQuantityField = By.xpath("//div[contains(@class,'productinfo')]//span/input | //div[@class='productinfo']//input | //span/input");

    public static final By ProductDetailsAddToCartButton= new By.ByXPath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/span/button");

    public static final By AfterAddingToCartViewCartButton =
            By.xpath("//a[contains(@href,'view_cart')]");


    public static final By ReviewNameField= new By.ByXPath("/html/body/section/div/div/div[2]/div[3]/div[2]/div/div/form/span/input[1]");
    public static final By ReviewEmailField= new By.ByXPath("/html/body/section/div/div/div[2]/div[3]/div[2]/div/div/form/span/input[2]");
    public static final By ReviewDescriptionField= new By.ByXPath("/html/body/section/div/div/div[2]/div[3]/div[2]/div/div/form/textarea");
    public static final By ReviewSubmitButton= new By.ByXPath("/html/body/section/div/div/div[2]/div[3]/div[2]/div/div/form/button");
    public static final By SuccessfulReviewMessage= new By.ByXPath("/html/body/section/div/div/div[2]/div[3]/div[2]/div/div/form/div");

}
