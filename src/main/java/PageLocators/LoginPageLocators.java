package PageLocators;

import org.openqa.selenium.By;

public class LoginPageLocators {
    public static final By LoginAndSignUpButton = new By.ByXPath("/html/body/header/div/div/div/div[2]/div/ul/li[4]/a");
    public static final By LoginEmailField= new By.ByXPath("/html/body/section/div/div/div[1]/div/form/input[2]");
    public static final By LoginPasswordField= new By.ByXPath("/html/body/section/div/div/div[1]/div/form/input[3]");
    public static final By LoginButton = new By.ByXPath("/html/body/section/div/div/div[1]/div/form/button");
    public static final By EmailDoesNotExistMessageElement= new By.ByXPath("/html/body/section/div/div/div[1]/div/form/p");
}
