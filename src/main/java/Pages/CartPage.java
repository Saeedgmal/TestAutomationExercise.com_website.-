package Pages;

import PageLocators.CartPageLocators;
import Utils.MyFrameWork;


public class CartPage {
    MyFrameWork frameWork;
    public CartPage(MyFrameWork fw){
        this.frameWork=fw;
    }
    public void SubscriptionEmailFieldSendKeys(String email){
        frameWork.scrollToElement(CartPageLocators.HomePageSubscriptionEmailField);
        frameWork.sendKeys(CartPageLocators.HomePageSubscriptionEmailField,email);

    }
    public void SubmittingSubscriptionEmail(String Email){
        SubscriptionEmailFieldSendKeys(Email);
        frameWork.clickButton(CartPageLocators.HomePageSubscriptionButton);
    }
    public CheckOutPage ClickingOnProceedToCheckOutButton(){
        frameWork.clickButton(CartPageLocators.ProceedToCheckOutButton);
        return new CheckOutPage(frameWork);

    }
    public SignUpPage PlacingOrderProcess(int Timeout){
        ClickingOnProceedToCheckOutButton();
        frameWork.waitAndClick(CartPageLocators.RegisterAndLoginButton,Timeout);
        return new SignUpPage(frameWork);
    }
    public LoginPage LoginAfterProceedToCheckout(int Timeout){
        ClickingOnProceedToCheckOutButton();
        frameWork.waitAndClick(CartPageLocators.RegisterAndLoginButton,Timeout);
        return new LoginPage(frameWork);
    }
    public void ClickingRemoveProduct1Button(){
        frameWork.clickButton(CartPageLocators.RemoveProduct1);

    }    public boolean isSubscriptionMessageDisplayed(String expectedText,int timeout){
        return frameWork.assertTemporaryMessage(CartPageLocators.HomePageSuccessfulSubscription, expectedText, timeout);
    }
    public boolean isSubscriptionTitleDisplayed(){
        return frameWork.getElement(CartPageLocators.HomePageSubscriptionTitle).isDisplayed();
    }
    public boolean isCartProduct1SectionRemoved(int Timeout){
        return frameWork.waitForElementToDisappear(CartPageLocators.Product1Section, Timeout);
    }
    public boolean isCartProduct1SectionDisplayed(){
        return frameWork.getElement(CartPageLocators.Product1Section).isDisplayed();
    }
    public boolean isCartProduct2SectionDisplayed(){
        return frameWork.getElement(CartPageLocators.Product2Section).isDisplayed();
    }
    public boolean isCartProduct1PriceDisplayed(){
        return frameWork.getElement(CartPageLocators.Product1Price).isDisplayed();
    }
    public boolean isCartProduct2PriceDisplayed(){
        return frameWork.getElement(CartPageLocators.Product2Price).isDisplayed();
    }
    public boolean isCartProduct1QuantityDisplayed(){
        return frameWork.getElement(CartPageLocators.Product1Quantity).isDisplayed();
    }
    public boolean isCartProduct2QuantityDisplayed(){
        return frameWork.getElement(CartPageLocators.Product2Quantity).isDisplayed();
    }
    public boolean isCartProduct1TotalPriceDisplayed(){
        return frameWork.getElement(CartPageLocators.Product1TotalPrice).isDisplayed();
    }
    public boolean isCartProduct2TotalPriceDisplayed(){
        return frameWork.getElement(CartPageLocators.Product2TotalPrice).isDisplayed();
    }
    public boolean CheckingQuantityNo_SameAndDisplayed(String No){
        return frameWork.getText(CartPageLocators.Product1Quantity).equals(No);
    }
    public boolean isProductNameDisplayed(String productName){

        return frameWork.getText(CartPageLocators.ProductNameInCart).contains(productName);
    }

}
