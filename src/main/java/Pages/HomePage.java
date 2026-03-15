package Pages;

import PageLocators.HomePageLocators;
import Utils.MyFrameWork;
//import org.openqa.selenium.By;

public class HomePage {
    MyFrameWork frameWork;

    public HomePage(MyFrameWork fw){
        this.frameWork= fw;
    }

    public AccountDeletedPage ClickingDeleteAccountAtHomePage(){
        frameWork.clickButton(HomePageLocators.HomePageDeleteAccountButton);
        return new AccountDeletedPage(frameWork);
    }

    public LoginPage ClickingLogOutButton(){
        frameWork.clickButton(HomePageLocators.HomePageLogoutButton);
        return new LoginPage(frameWork);
    }

    public ContactUsPage ClickingOnContactUsButton(){
        frameWork.clickButton(HomePageLocators.HomePageContactUsButton);
        return new ContactUsPage(frameWork);
    }

    public TestCasesPage ClickingOnTestCasesButton(){
        frameWork.clickButton(HomePageLocators.HomePageTestCasesButton);
        return new TestCasesPage(frameWork);
    }

    // ✅ التغيير الوحيد هنا
    public ProductsPage ClickingOnProductsButton(){
        frameWork.waitAndClick(HomePageLocators.HomePageProductsButton, 10);
        return new ProductsPage(frameWork);
    }

    public CartPage ClickingOnCartButton(){
        frameWork.clickButton(HomePageLocators.HomePageCartButton);
        return new CartPage(frameWork);
    }

    public ProductsPage ClickingWomanCategoryDressSubCategory(int timeout){
        frameWork.clickButton(HomePageLocators.WomenCategoryButton);
        frameWork.waitAndClick(HomePageLocators.WomanCategoryDressButton,timeout);
        return new ProductsPage(frameWork);
    }

    public void SubscriptionEmailFieldSendKeys(String email){
        frameWork.scrollToElement(HomePageLocators.HomePageSubscriptionEmailField);
        frameWork.sendKeys(HomePageLocators.HomePageSubscriptionEmailField,email);
    }

    public void SubmittingSubscriptionEmail(String Email){
        SubscriptionEmailFieldSendKeys(Email);
        frameWork.clickButton(HomePageLocators.HomePageSubscriptionButton);
    }

    public CartPage RecommendedItem1AddToCartThenViewCart(int timeout){
        frameWork.scrollToElement(HomePageLocators.RecommendedItemsSection);
        frameWork.clickButton(HomePageLocators.RecommendedItem1AddToCart);
        frameWork.waitAndClick(HomePageLocators.AfterAddingToCartViewCartButton,timeout);
        return new CartPage(frameWork);
    }

    public void scrollDownUsingKeyboard(){
        frameWork.scrollDownUsingKeyboard();
    }

    public void scrollUpUsingKeyboard(){
        frameWork.scrollUpUsingKeyboard();
    }

    public void clickScrollUpArrow(){
        frameWork.waitAndClick(HomePageLocators.scrollUpArrow, 5);
    }

    public boolean isRecommendedItemSectionDisplayed() {
        return frameWork.getElement(HomePageLocators.RecommendedItemsSection).isDisplayed();
    }

    public boolean isSubscriptionMessageDisplayed(String expectedText,int timeout){
        return frameWork.assertTemporaryMessage(HomePageLocators.HomePageSuccessfulSubscription, expectedText, timeout);
    }

    public boolean isSubscriptionTitleDisplayed(){
        return frameWork.getElement(HomePageLocators.HomePageSubscriptionTitle).isDisplayed();
    }

    public boolean isLogoutButtonDisplayed(){
        return frameWork.getText(HomePageLocators.HomePageLogoutButton).contains("Logout");
    }

    public boolean isCategorySectionDisplayed(){
        return frameWork.getElement(HomePageLocators.CategorySection).isDisplayed();
    }

    public boolean isTopBannerTextDisplayed(String expected,int timeout){
        return frameWork.waitForVisibility(HomePageLocators.topBannerText, timeout).getText().contains(expected);
    }

    public boolean isSubscriptionTextDisplayed(){
        return frameWork.waitForVisibility(HomePageLocators.HomePageSubscriptionTitle, 5).isDisplayed();
    }
}