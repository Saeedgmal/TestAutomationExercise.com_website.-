package Tests;

import Base.TestBase;
import Pages.CartPage;
import Pages.HomePage;
//import Pages.ProductDetailsPage;
import Pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends TestBase {
    @Test (groups= {"smoke", "cart", "products"})
    public void Adding2ProductsToCart(){
        HomePage ClickingProductsButton= new HomePage(frameWork);
        ProductsPage Products= ClickingProductsButton.ClickingOnProductsButton();
        CartPage cart= Products.AddingProduct_1And2_InCart(2);
        assert cart.isCartProduct1SectionDisplayed();
        assert cart.isCartProduct2SectionDisplayed();
        assert cart.isCartProduct1PriceDisplayed();
        assert cart.isCartProduct2PriceDisplayed();
        assert cart.isCartProduct1QuantityDisplayed();
        assert cart.isCartProduct2QuantityDisplayed();
        assert cart.isCartProduct1TotalPriceDisplayed();
        assert cart.isCartProduct2TotalPriceDisplayed();
    }

    @Test  (groups= {"cart", "products"})
    public void AddingProduct1ToCartAndRemovingIt(){
        HomePage ClickingProductsButton= new HomePage(frameWork);
        ProductsPage Products= ClickingProductsButton.ClickingOnProductsButton();
        CartPage cart= Products.AddingProduct_1And2_InCart(2);
        cart.ClickingRemoveProduct1Button();
        Assert.assertTrue(cart. isCartProduct1SectionRemoved(2));
        }

}
