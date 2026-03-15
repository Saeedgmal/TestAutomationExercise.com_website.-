package Pages;

import PageLocators.LoginPageLocators;
import Utils.MyFrameWork;
import org.openqa.selenium.By;

public class LoginPage {
    MyFrameWork frameWork;
    public LoginPage(MyFrameWork fw){
        this.frameWork=fw;

    }

    public void LoginEmailSendKeys(String email){
        frameWork.clickButton(LoginPageLocators.LoginAndSignUpButton);
        frameWork.sendKeys(LoginPageLocators.LoginEmailField,email);
    }
    public void LoginPasswordSendKeys(String pass){
        frameWork.sendKeys(LoginPageLocators.LoginPasswordField,pass);
    }
    public void PressingLoginButton(){
        frameWork.clickButton(LoginPageLocators.LoginButton);
    }
    public HomePage LoginProcess(String Email , String Pass){
       LoginEmailSendKeys(Email);
       LoginPasswordSendKeys(Pass);
        PressingLoginButton();
        return new HomePage(frameWork);
    }
    public boolean EmailDoesNotExistMessage(){
        return frameWork.getText(LoginPageLocators.EmailDoesNotExistMessageElement).contains("Your email or password is incorrect!");
    }
    public boolean isLoginEmailFieldDisplayed(){
        return frameWork.getElement(LoginPageLocators.LoginEmailField).isDisplayed();
    }

}
