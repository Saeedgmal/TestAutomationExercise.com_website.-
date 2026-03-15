package PageLocators;

import org.openqa.selenium.By;

public class SignUpPage_Locators {
    public static final By LoginAndSignUpButton = new By.ByXPath("/html/body/header/div/div/div/div[2]/div/ul/li[4]/a");
    public static final By SignUpNameField= new By.ByXPath("/html/body/section/div/div/div[3]/div/form/input[2]");
    public static final By SignUpEmailField= new By.ByXPath("//*[@id=\"form\"]/div/div/div[3]/div/form/input[3]");
    public static final By SignUpButton = new By.ByXPath("/html/body/section/div/div/div[3]/div/form/button");
    public static final By GenderMrSelection =
            By.id("id_gender1");

    public static final By GenderMrsSelection =
            By.id("id_gender2");

    public static final By SignUpPasswordField= new By.ByXPath("/html/body/section/div/div/div/div[1]/form/div[4]/input");
    public static final By DayOfDateOfBirth = new By.ByXPath("/html/body/section/div/div/div/div[1]/form/div[5]/div/div[1]/div/select");
    public static final By MonthOfDateOfBirth = new By.ByXPath("/html/body/section/div/div/div/div[1]/form/div[5]/div/div[2]/div/select");
    public static final By YearOfDateOfBirth = new By.ByXPath("/html/body/section/div/div/div/div[1]/form/div[5]/div/div[3]/div/select");
    public static final By SignUpFirstNameField= new By.ByXPath("/html/body/section/div/div/div/div[1]/form/p[1]/input");
    public static final By SignUpLastNameField= new By.ByXPath("/html/body/section/div/div/div/div[1]/form/p[2]/input");
    public static final By SignUpAddressField= new By.ByXPath("/html/body/section/div/div/div/div[1]/form/p[4]/input");
    public static final By SignUpCountrySelection= new By.ByXPath("/html/body/section/div/div/div/div[1]/form/p[6]/select");
    public static final By SignUpStateField =new By.ByXPath("/html/body/section/div/div/div/div[1]/form/p[7]/input");
    public static final By SignUpCityField= new By.ByXPath("/html/body/section/div/div/div/div[1]/form/p[8]/input");
    public static final By SignUpZipCodeField= new By.ByXPath("/html/body/section/div/div/div/div[1]/form/p[9]/input");
    public static final By SignUpMobileNumberField= new By.ByXPath("/html/body/section/div/div/div/div[1]/form/p[10]/input");
    public static final By CreateAccountButton= new By.ByXPath("/html/body/section/div/div/div/div[1]/form/button");
    public static final By SignUpEmailExistsMessage= new By.ByXPath("/html/body/section/div/div/div[3]/div/form/p");
}
