package Tests;

import Base.TestBase;
import Models.ProductReviewData;
import Models.User;
import Pages.*;
import Utils.JsonDataReader;
//import Utils.MyFrameWork;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTests extends TestBase {
    @Test (groups= {"products"})
    public void CheckingAllProductsVisibleAndFirstProductDetailsPage(){
        HomePage ClickingProductsButton= new HomePage(frameWork);
        ProductsPage Products= ClickingProductsButton.ClickingOnProductsButton();
        Assert.assertTrue(Products.getAllProductsList().size()>0);
        ProductDetailsPage FirstProductsDetails= Products.ClickingOnFirstProductDetailsButton();
        assert FirstProductsDetails.isProductNameVisible();
        assert FirstProductsDetails.isCategoryVisible();
        assert FirstProductsDetails.isPriceVisible();
        assert FirstProductsDetails.isAvailabilityVisible();
        assert FirstProductsDetails.isConditionVisible();
        assert FirstProductsDetails.isBrandVisible();

    }
    @Test (groups= {"products"})
    public void SearchingOnProduct(){
        HomePage ClickingProductsButton= new HomePage(frameWork);
        ProductsPage Products= ClickingProductsButton.ClickingOnProductsButton();
        Products.ProductSearch("Lace Top For Women");
        assert Products.isSearchResultDisplayed();
    }
    @Test (groups= {"products"})
    public void ViewCategoryProducts(){
        HomePage homePage= new HomePage(frameWork);
        assert homePage.isCategorySectionDisplayed();
        ProductsPage productPage= homePage.ClickingWomanCategoryDressSubCategory(2);
        assert productPage.isPageTitleDisplayed("WOMEN");
        productPage.NavigatingToMenProducts(2);
        assert productPage.isPageTitleDisplayed("MEN");

    }
    @Test (groups= {"products"})
    void NavigatingBetween2Brands(){
        HomePage ClickingProductsButton= new HomePage(frameWork);
        ProductsPage Products= ClickingProductsButton.ClickingOnProductsButton();
        assert Products.isBrandSectionDisplayed();
        Products.ClickingOnPoloBrand();
        assert Products.isPageTitleDisplayed("POLO PRODUCTS");
        Products.ClickOnBibaBrand(2);
        assert Products.isPageTitleDisplayed("BIBA PRODUCTS");

    }
    @Test (groups= {"products"})
    public void SearchingOnProductThenVerifyCartAfterLogin(){
        HomePage ClickingProductsButton= new HomePage(frameWork);
        ProductsPage Products= ClickingProductsButton.ClickingOnProductsButton();
        Products.ProductSearch("Lace Top For Women");
        assert Products.isSearchResultDisplayed();
        CartPage cart= Products.AddingProduct1ToCart(3);
        assert cart.isProductNameDisplayed("Lace Top For Women");
        LoginPage loginPage= cart.LoginAfterProceedToCheckout(2);
        User user = JsonDataReader.getObject("authData.json", "validLoginUser", User.class);
        HomePage homePage=loginPage.LoginProcess(user.email,user.password);
        CartPage cartAgain= homePage.ClickingOnCartButton();
        assert cartAgain.isProductNameDisplayed("Lace Top For Women");

    }
    @Test (groups= {"products"})
    public void ReviewingOnProduct(){
        HomePage ClickingProductsButton= new HomePage(frameWork);
        ProductsPage Products= ClickingProductsButton.ClickingOnProductsButton();
        ProductDetailsPage FirstProductsDetails= Products.ClickingOnFirstProductDetailsButton();
        ProductReviewData reviewData = JsonDataReader.getObject("productReviewData.json"
                , "validReview", ProductReviewData.class);
        FirstProductsDetails.ProductReviewProcess(reviewData.name, reviewData.email, reviewData.description);
        assert FirstProductsDetails.isSuccessfulReviewMessageDisplayed("Thank you for your review",2);


    }
    @Test (groups= {"products","cart"})
    public void RecommendedItemAddToCart(){
        HomePage homePage= new HomePage(frameWork);
        assert homePage.isRecommendedItemSectionDisplayed();
        CartPage cart =homePage.RecommendedItem1AddToCartThenViewCart(2);
        assert cart.isProductNameDisplayed("Stylish Dress");
    }}
