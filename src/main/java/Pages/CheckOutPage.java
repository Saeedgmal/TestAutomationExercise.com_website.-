package Pages;

import PageLocators.CheckOutPageLocators;
import Utils.MyFrameWork;
import org.openqa.selenium.By;

public class CheckOutPage {
    MyFrameWork frameWork;
    public CheckOutPage(MyFrameWork fw){
        this.frameWork=fw;
    }
    public void CheckOutDescriptionSendKeys(String description){
        frameWork.scrollToElementAndSendKeys(CheckOutPageLocators.CheckoutDescription,description);
    }
    public void ClickingPlaceOrderButton(){
        frameWork.clickButton(CheckOutPageLocators.PlaceOrderButton);
    }
    public PaymentPage PlacingOrderProcess(String Description){
        CheckOutDescriptionSendKeys(Description);
        ClickingPlaceOrderButton();
        return new PaymentPage(frameWork);
    }
    public AccountDeletedPage ClickingDeleteAccountAtHomePage(){
        frameWork.clickButton(CheckOutPageLocators.CheckOutPageDeleteAccountButton);
        return new AccountDeletedPage(frameWork);
    }
    public boolean isDeliveryNameDisplayed(String expected){
        return  frameWork.getText(CheckOutPageLocators.deliveryAddressBoxName).contains(expected);
    }

    public boolean isDeliveryAddressDisplayed(String expected){
        return  frameWork.getText(CheckOutPageLocators.deliveryAddressBoxAddress).contains(expected);
    }

    public boolean isDeliveryCityStateZipDisplayed(String expected){
        return frameWork.getText(CheckOutPageLocators.deliveryAddressBoxAddressCity).contains(expected);
    }

    public boolean isDeliveryCountryDisplayed(String expected){
        return  frameWork.getText(CheckOutPageLocators.deliveryAddressBoxCountry).contains(expected);
    }

    public boolean isDeliveryPhoneDisplayed(String expected){
        return  frameWork.getText(CheckOutPageLocators.deliveryAddressBoxPhone).contains(expected);
    }

    public boolean isBillingNameDisplayed(String expected){
        return  frameWork.getText(CheckOutPageLocators.billingAddressBoxName).contains(expected);
    }

    public boolean isBillingAddressDisplayed(String expected){
        return  frameWork.getText(CheckOutPageLocators.billingAddressBoxAddress).contains(expected);
    }

    public boolean isBillingCityStateZipDisplayed(String expected){
        return frameWork.getText(CheckOutPageLocators.billingAddressBoxAddressCity).contains(expected);
    }

    public boolean isBillingCountryDisplayed(String expected){
        return frameWork.getText(CheckOutPageLocators.billingAddressBoxCountry).contains(expected);
    }

    public boolean isBillingPhoneDisplayed(String expected){
        return frameWork.getText(CheckOutPageLocators.billingAddressBoxPhone).contains(expected);
    }

}
