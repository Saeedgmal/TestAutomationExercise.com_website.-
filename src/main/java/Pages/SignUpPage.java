package Pages;

import PageLocators.SignUpPage_Locators;
import Utils.MyFrameWork;

public class SignUpPage {
    MyFrameWork frameWork;
    public SignUpPage(MyFrameWork fw){
        this.frameWork=fw;

    }
    public void SignUpNameSendKeys(String name){
        frameWork.clickButton(SignUpPage_Locators.LoginAndSignUpButton);
        frameWork.sendKeys(SignUpPage_Locators.SignUpNameField,name);
    }
    public void SignUpEmailSendKeys(String email){
        frameWork.sendKeys(SignUpPage_Locators.SignUpEmailField,email);
    }
    public void PressingSignUpButton(){
        frameWork.clickButton(SignUpPage_Locators.SignUpButton);
    }
    public void SelectingGender(String GenderTitle){
        if (GenderTitle.equals("Mr")){
            frameWork.clickButton(SignUpPage_Locators.GenderMrSelection);
        }
        else{
            frameWork.clickButton(SignUpPage_Locators.GenderMrsSelection);
        }
    }
    public void SignUpPasswordSendKeys(String pass){
        frameWork.sendKeys(SignUpPage_Locators.SignUpPasswordField,pass);
    }
    public void setDayOfDateOfBirth(String day){
        frameWork.selectByVisibleText(SignUpPage_Locators.DayOfDateOfBirth,day);
    }
    public void setMonthOfDateOfBirth(String month){
        frameWork.selectByVisibleText(SignUpPage_Locators.MonthOfDateOfBirth,month);
    }
    public void setYearOfDateOfBirth(String year){
        frameWork.selectByVisibleText(SignUpPage_Locators.YearOfDateOfBirth,year);
    }
    public void setSignUpFirstNameField(String firstName){
        frameWork.sendKeys(SignUpPage_Locators.SignUpFirstNameField,firstName);
    }
    public void setSignUpLastNameField(String lastName){
        frameWork.sendKeys(SignUpPage_Locators.SignUpLastNameField,lastName);
    }
    public void setSignUpAddressField(String address){
        frameWork.sendKeys(SignUpPage_Locators.SignUpAddressField,address);
    }
    public void setSignUpCountrySelection(String country){
        frameWork.selectByVisibleText(SignUpPage_Locators.SignUpCountrySelection,country);
    }
    public void setSignUpStateField(String state){
        frameWork.sendKeys(SignUpPage_Locators.SignUpStateField,state);
    }
    public void setSignUpCityField(String city){
        frameWork.sendKeys(SignUpPage_Locators.SignUpCityField,city);
    }
    public void setSignUpZipCodeField(String zipcode){
        frameWork.sendKeys(SignUpPage_Locators.SignUpZipCodeField,zipcode);
    }
    public void setSignUpMobileNumberField(String mobileNumber){
        frameWork.sendKeys(SignUpPage_Locators.SignUpMobileNumberField,mobileNumber);
    }
    public void SignUpNameAndEmailFields(String Email , String Name){
        SignUpNameSendKeys(Name);
        SignUpEmailSendKeys(Email);
        PressingSignUpButton();
    }
    public void SetDateOfBirth(String Day,String Month,String Year){
        setDayOfDateOfBirth(Day);
        setMonthOfDateOfBirth(Month);
        setYearOfDateOfBirth(Year);

    }
    public void setFirstAndLastName(String FirstName, String SecondName){
        setSignUpFirstNameField(FirstName);
        setSignUpLastNameField(SecondName);
    }
    public void setUserAddressFields(String Address,String Country,String State,String City){
        setSignUpAddressField(Address);
        setSignUpCountrySelection(Country);
        setSignUpStateField(State);
        setSignUpCityField(City);
    }


    public AccountCreatedPage SignUpProcess(String Email , String Name
            ,String Gender,String Pass
            , String Day,String Month,String Year
            ,String FirstName, String SecondName
            ,String Address,String Country,String State,String City
            ,String Zipcode,String MobileNumber ){
        SignUpNameAndEmailFields(Email ,Name);
        SelectingGender(Gender);
        SignUpPasswordSendKeys(Pass);
        SetDateOfBirth(Day,Month, Year);
        setFirstAndLastName(FirstName,SecondName);
        setUserAddressFields(Address,Country,State,City);
        setSignUpZipCodeField(Zipcode);
        setSignUpMobileNumberField(MobileNumber);
        frameWork.clickButton(SignUpPage_Locators.CreateAccountButton);
        return new AccountCreatedPage(frameWork);

    }
    public boolean EmailExistsMessageIsDisplayed(){
        return frameWork.getText(SignUpPage_Locators.SignUpEmailExistsMessage).contains("Email Address already exist!");
    }
}
