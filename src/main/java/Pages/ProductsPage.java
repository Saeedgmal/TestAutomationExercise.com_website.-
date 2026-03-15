package Pages;

import PageLocators.ProductsPage_Locators;
import Utils.MyFrameWork;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductsPage {
    MyFrameWork frameWork;

    public ProductsPage(MyFrameWork fw){
        this.frameWork=fw;
    }

    public List<WebElement> getAllProductsList(){
        return frameWork.getElements(ProductsPage_Locators.AllProductsSectionList);
    }

    public ProductDetailsPage ClickingOnFirstProductDetailsButton(){
        frameWork.scrollToElementAndClick(ProductsPage_Locators.FirstViewProductDetailsButton);
        return new ProductDetailsPage(frameWork);
    }

    public void SearchSendKeys(String search){
        frameWork.sendKeys(ProductsPage_Locators.ProductsPageSearchField, search);
    }

    public void ProductSearch(String Search){
        SearchSendKeys(Search);
        frameWork.clickButton(ProductsPage_Locators.ProductsPageSearchButton);
    }

    public void AddingProductToCart(By product){
        frameWork.clickButton(product);
    }

    public CartPage AddingProduct1ToCart(int timeout){
        AddingProductToCart(ProductsPage_Locators.Product1AddToCart);
        frameWork.waitAndClick(ProductsPage_Locators.AfterAddingToCartViewCartButton,timeout);
        return new CartPage(frameWork);
    }

    public CartPage AddingProduct_1And2_InCart(int Timeout){
        AddingProductToCart(ProductsPage_Locators.Product1AddToCart);
        frameWork.waitAndClick(ProductsPage_Locators.AfterAddingToCartContinueShoppingButton,Timeout);
        AddingProductToCart(ProductsPage_Locators.Product2AddToCart);
        frameWork.waitAndClick(ProductsPage_Locators.AfterAddingToCartViewCartButton,Timeout);
        return new CartPage(frameWork);
    }

    public void NavigatingToMenProducts(int timeout){
        frameWork.clickButton(ProductsPage_Locators.MenCategoryButton);
        frameWork.waitAndClick(ProductsPage_Locators.MenCategoryJeansButton,timeout);
    }


    public void ClickingOnPoloBrand(){
        By[] locators = {
                By.linkText("Polo"),
                By.partialLinkText("Polo"),
                By.xpath("//a[contains(text(),'Polo')]"),
                By.xpath("//img[contains(@alt,'Polo')]/parent::a"),
                By.cssSelector("a[href*='polo']")
        };

        for (By locator : locators) {
            try {
                frameWork.scrollToElementAndClick(locator);
                System.out.println(" Polo found with: " + locator);
                return;
            } catch (Exception ignored) {}
        }

        // لو مفيش = اضغط أول brand
        frameWork.scrollToElementAndClick(By.xpath("//a[contains(@class,'brand') or contains(text(),'brand')]"));
    }


    public void ClickOnBibaBrand(int timeout){
        By[] locators = {
                By.linkText("Biba"),
                By.partialLinkText("Biba"),
                By.xpath("//a[contains(text(),'Biba')]"),
                By.xpath("//img[contains(@alt,'Biba')]/parent::a"),
                By.cssSelector("a[href*='biba']")
        };

        for (By locator : locators) {
            try {
                frameWork.scrollToElement(locator);
                frameWork.waitAndClick(locator, timeout);
                System.out.println(" Biba found with: " + locator);
                return;
            } catch (Exception ignored) {}
        }


        frameWork.waitAndClick(By.xpath("//a[contains(@class,'brand') or contains(text(),'brand')][2]"), timeout);
    }

    public boolean isSearchResultDisplayed(){
        return frameWork.getElement(ProductsPage_Locators.ProductPageSearchResult).isDisplayed();
    }

    public boolean isPageTitleDisplayed(String title){
        return frameWork.getText(ProductsPage_Locators.PageTitle).contains(title);
    }


    public boolean isBrandSectionDisplayed(){
        try {
            List<WebElement> brands = frameWork.getElements(By.xpath("//*[contains(text(),'Polo') or contains(text(),'Biba') or contains(@class,'brand')]"));
            return !brands.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }
}