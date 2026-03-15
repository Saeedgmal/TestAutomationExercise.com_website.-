package PageLocators;

import org.openqa.selenium.By;

public class CartPageLocators {
    public static final By HomePageSubscriptionEmailField= new By.ByXPath("/html/body/footer/div[1]/div/div/div[2]/div/form/input[2]");
    public static final By HomePageSubscriptionButton= new By.ByXPath("/html/body/footer/div[1]/div/div/div[2]/div/form/button");
    public static final By HomePageSubscriptionTitle= new By.ByXPath("/html/body/footer/div[1]/div/div/div[2]/div/h2");
    public static final By HomePageSuccessfulSubscription= new By.ByXPath("/html/body/footer/div[1]/div/div/div[1]/div");
    public static final By Product1Section= new By.ByCssSelector("#product-1");
    public static final By Product2Section= new By.ByXPath("/html/body/section/div/div[2]/table/tbody/tr[2]");
    public static final By Product1Price= new By.ByXPath("/html/body/section/div/div[2]/table/tbody/tr[1]/td[3]/p");
    public static final By Product2Price= new By.ByXPath("/html/body/section/div/div[2]/table/tbody/tr[2]/td[3]/p");
    public static final By Product1Quantity= new By.ByXPath("/html/body/section/div/div[2]/table/tbody/tr[1]/td[4]/button");
    public static final By Product2Quantity= new By.ByXPath("/html/body/section/div/div[2]/table/tbody/tr[2]/td[4]/button");
    public static final By Product1TotalPrice= new By.ByXPath("/html/body/section/div/div[2]/table/tbody/tr[1]/td[5]/p");
    public static final By Product2TotalPrice= new By.ByXPath("/html/body/section/div/div[2]/table/tbody/tr[2]/td[5]/p");
    public static final By ProductNameInCart= new By.ByXPath("/html/body/section/div/div[2]/table/tbody/tr/td[2]/h4/a");
    public static final By ProceedToCheckOutButton = new By.ByXPath("/html/body/section/div/section/div[1]/div/div/a");
    public static final By RegisterAndLoginButton = new By.ByXPath("/html/body/section/div/section/div[2]/div/div/div[2]/p[2]/a/u");
    public static final By RemoveProduct1= new By.ByXPath("/html/body/section/div/div[2]/table/tbody/tr/td[6]/a");


}
