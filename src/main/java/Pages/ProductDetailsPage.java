package Pages;

import PageLocators.ProductDetailsPageLocators;
import Utils.MyFrameWork;


public class ProductDetailsPage {
    MyFrameWork frameWork;
    public ProductDetailsPage(MyFrameWork fw){
        this.frameWork=fw;
    }


    public void IncreasingQuantitySendKeys(String productQuantity){
      //  frameWork.clearField(ProductDetailsPageLocators.ProductDetailsQuantityField);
        frameWork.sendKeys(ProductDetailsPageLocators.ProductDetailsQuantityField,productQuantity);
    }


    public CartPage IncreasingQuantityThenViewCart(String productQuantity, int Timeout){
        IncreasingQuantitySendKeys(productQuantity);
        frameWork.clickButton(ProductDetailsPageLocators.ProductDetailsAddToCartButton);
       // frameWork.sleep(1000);
        frameWork.waitAndClick(ProductDetailsPageLocators.AfterAddingToCartViewCartButton,Timeout);
        return new CartPage(frameWork);
    }


    public void ReviewNameSendKeys(String name){
        frameWork.sendKeys(ProductDetailsPageLocators.ReviewNameField,name);
    }
    public void ReviewEmailSendKeys(String email){
        frameWork.sendKeys(ProductDetailsPageLocators.ReviewEmailField,email);
    }


    public void ReviewDescriptionSendKeys(String description){
        frameWork.sendKeys(ProductDetailsPageLocators.ReviewDescriptionField,description);
    }


    public void ProductReviewProcess(String Name, String Email, String Description){
        ReviewNameSendKeys(Name);
        ReviewEmailSendKeys(Email);
        ReviewDescriptionSendKeys(Description);
        frameWork.clickButton(ProductDetailsPageLocators.ReviewSubmitButton);
    }


    public boolean isProductNameVisible(){
        return frameWork.getElement(ProductDetailsPageLocators.ProductDetailsProductName).isDisplayed();
    }


    public boolean isCategoryVisible(){
        return frameWork.getElement(ProductDetailsPageLocators.ProductDetailsCategory).isDisplayed();
    }


    public boolean isPriceVisible(){
        return frameWork.getElement(ProductDetailsPageLocators.ProductDetailsPrice).isDisplayed();
    }


    public boolean isAvailabilityVisible(){
        return frameWork.getElement(ProductDetailsPageLocators.ProductDetailsAvailability).isDisplayed();
    }


    public boolean isConditionVisible(){
        return frameWork.getElement(ProductDetailsPageLocators.ProductDetailsCondition).isDisplayed();
    }


    public boolean isBrandVisible(){
        return frameWork.getElement(ProductDetailsPageLocators.ProductDetailsBrand).isDisplayed();
    }


    public boolean isSuccessfulReviewMessageDisplayed(String expectedText,int timeout){
        return frameWork.assertTemporaryMessage(ProductDetailsPageLocators.SuccessfulReviewMessage, expectedText, timeout);
    }
}
