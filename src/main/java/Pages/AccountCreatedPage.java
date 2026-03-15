package Pages;

import PageLocators.AccountCreatedPageLocators;
import Utils.MyFrameWork;
import org.openqa.selenium.By;

public class AccountCreatedPage {
    MyFrameWork frameWork;
    public AccountCreatedPage(MyFrameWork fw){
        this.frameWork=fw;

    }
    public  boolean isAccountCreatedTextDisplayed(){
        return frameWork.getText(AccountCreatedPageLocators.AccountCreatedTextDisplay).contains("ACCOUNT CREATED!");

    }
    public HomePage clickingContinueButtonAtAccountCreatedPage(){

        frameWork.clickButton(AccountCreatedPageLocators.AccountCreatedContinueButton);
        return new HomePage(frameWork);
    }
}
