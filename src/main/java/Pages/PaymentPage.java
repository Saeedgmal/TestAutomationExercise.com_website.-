package Pages;

import PageLocators.PaymentPageLocators;
import Utils.MyFrameWork;
//import org.openqa.selenium.By;

public class PaymentPage {
    MyFrameWork frameWork;
    public PaymentPage(MyFrameWork fw){
        this.frameWork=fw;
    }
    public void PaymentNameOnCardFieldSendKeys(String nameOnCard){
        frameWork.sendKeys(PaymentPageLocators.PaymentNameOnCardField,nameOnCard);
    }
    public void PaymentCardNumberFieldSendKeys(String cardNo){
        frameWork.sendKeys(PaymentPageLocators.PaymentCardNumberField,cardNo);
    }
    public void PaymentCVCFieldSendKeys(String cvcNo){
        frameWork.sendKeys(PaymentPageLocators.PaymentCVCField,cvcNo);
    }
    public void PaymentExpirationMonthFieldSendKeys(String month){
        frameWork.sendKeys(PaymentPageLocators.PaymentExpirationMonthField,month);
    }
    public void PaymentExpirationYearFieldSendKeys(String year){
        frameWork.sendKeys(PaymentPageLocators.PaymentExpirationYearField,year);
    }
    public void ClickingOnPayAndConfirmButton(){
        frameWork.scrollToElementAndClick(PaymentPageLocators.PayAndConfirmButton);
    }
    public PlacedOrede_Page PaymentProcess(String NameOnCard, String CardNo, String cvcNo, String Month, String Year){
        PaymentNameOnCardFieldSendKeys(NameOnCard);
        PaymentCardNumberFieldSendKeys(CardNo);
        PaymentCVCFieldSendKeys(cvcNo);
        PaymentExpirationMonthFieldSendKeys(Month);
        PaymentExpirationYearFieldSendKeys(Year);
        ClickingOnPayAndConfirmButton();
        return new PlacedOrede_Page(frameWork);
    }
}
