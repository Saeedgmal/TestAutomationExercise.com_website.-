package Pages;

import PageLocators.AccountDeletedPageLocators;
import Utils.MyFrameWork;

public class AccountDeletedPage {

    private final MyFrameWork frameWork;

    public AccountDeletedPage(MyFrameWork fw){
        this.frameWork = fw;
    }

    // تحقق من ظهور نص الحذف
    public boolean isAccountDeletedTextDisplayed(String message){
        return frameWork.getText(AccountDeletedPageLocators.AccountDeletedTextDisplay)
                .contains(message);
    }

    // اضغط على زر Continue بعد الحذف، مع scroll و retry
    public HomePage clickingContinueButtonAtAccountDeletedPage(){
        frameWork.clickButton(AccountDeletedPageLocators.AccountDeletedContinueButton);
        return new HomePage(frameWork);
    }
}