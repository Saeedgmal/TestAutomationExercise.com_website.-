package Tests;

import Base.TestBase;
import Models.PaymentData;
import Models.User;
import Pages.*;
import Utils.JsonDataReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PlaceOrderTests extends TestBase {
    @Test (groups= {"smoke", "cart", "products", "placingOrder"})
    public void RegisteringWhileProceedingToCheckout() {
        HomePage ClickingProductsButton = new HomePage(frameWork);
        ProductsPage Products = ClickingProductsButton.ClickingOnProductsButton();
        CartPage cart = Products.AddingProduct_1And2_InCart(2);
        SignUpPage SignUp=cart.PlacingOrderProcess(2);
        User user = JsonDataReader.getObject("authData.json", "signupUser", User.class);
        AccountCreatedPage CreatingNewAccount=SignUp.SignUpProcess(user.email, user.name, user.gender, user.password
                , user.day, user.month, user.year,
                user.firstName, user.secondName,
                user.address, user.country, user.state, user.city, user.zipcode, user.mobile);
        HomePage HomePage= CreatingNewAccount.clickingContinueButtonAtAccountCreatedPage();
        CartPage cartAgain=HomePage.ClickingOnCartButton();
        CheckOutPage checkout=cartAgain.ClickingOnProceedToCheckOutButton();
        PaymentPage payment=checkout.PlacingOrderProcess("Message");
        PaymentData paymentData = JsonDataReader.getObject("paymentData.json", "validPayment", PaymentData.class);
        PlacedOrede_Page orderPlaced= payment.PaymentProcess(paymentData.nameOnCard, paymentData.cardNumber,
                paymentData.cvc, paymentData.month, paymentData.year);
        assert orderPlaced.isCongratulationsMessageDisplayed("Congratulations! Your order has been confirmed!");
        AccountDeletedPage deletedAccPage=orderPlaced.ClickingDeleteAccountButton();
        assert deletedAccPage.isAccountDeletedTextDisplayed("ACCOUNT DELETED!");

    }
    @Test (groups= {"smoke", "cart", "products", "placingOrder"})
    public void RegisteringBeforeProceedingToCheckout(){
        SignUpPage SignUp= new SignUpPage(frameWork);
        User user = JsonDataReader.getObject("authData.json", "signupUser", User.class);
        AccountCreatedPage CreatingNewAccount=SignUp.SignUpProcess(user.email, user.name, user.gender, user.password
                , user.day, user.month, user.year,
                user.firstName, user.secondName,
                user.address, user.country, user.state, user.city, user.zipcode, user.mobile);
        HomePage homePage =CreatingNewAccount.clickingContinueButtonAtAccountCreatedPage();
        ProductsPage Products = homePage.ClickingOnProductsButton();
        CartPage cart = Products.AddingProduct_1And2_InCart(2);
        CheckOutPage checkout=cart.ClickingOnProceedToCheckOutButton();
        PaymentPage payment=checkout.PlacingOrderProcess("Message");
        PaymentData paymentData = JsonDataReader.getObject("paymentData.json", "validPayment", PaymentData.class);
        PlacedOrede_Page orderPlaced= payment.PaymentProcess(paymentData.nameOnCard, paymentData.cardNumber,
                paymentData.cvc, paymentData.month, paymentData.year);
        assert orderPlaced.isCongratulationsMessageDisplayed("Congratulations! Your order has been confirmed!");
        AccountDeletedPage deletedAccPage=orderPlaced.ClickingDeleteAccountButton();
        assert deletedAccPage.isAccountDeletedTextDisplayed("ACCOUNT DELETED!");
    }
    @Test (groups= {"smoke", "cart", "products", "placingOrder"})
    public void LoginBeforeProceedingToCheckout(){
        LoginPage Login= new LoginPage(frameWork);
        User user = JsonDataReader.getObject("authData.json", "validLoginUser", User.class);
        HomePage homePage= Login.LoginProcess(user.email,user.password);
        ProductsPage Products = homePage.ClickingOnProductsButton();
        CartPage cart = Products.AddingProduct_1And2_InCart(5);
        CheckOutPage checkout=cart.ClickingOnProceedToCheckOutButton();
        PaymentPage payment=checkout.PlacingOrderProcess("Message");
        PaymentData paymentData = JsonDataReader.getObject("paymentData.json", "validPayment", PaymentData.class);
        PlacedOrede_Page orderPlaced= payment.PaymentProcess(paymentData.nameOnCard, paymentData.cardNumber,
                paymentData.cvc, paymentData.month, paymentData.year);
        assert orderPlaced.isCongratulationsMessageDisplayed("Congratulations! Your order has been confirmed!");

    }
    @Test (groups= {"cart", "products", "placingOrder"})
    public void RegisteringBeforeProceedingToCheckoutAndCheckingAddress(){
        SignUpPage SignUp= new SignUpPage(frameWork);
        User user = JsonDataReader.getObject("authData.json", "signupUser", User.class);
        AccountCreatedPage CreatingNewAccount=SignUp.SignUpProcess(user.email, user.name, user.gender, user.password
                , user.day, user.month, user.year,
                user.firstName, user.secondName,
                user.address, user.country, user.state, user.city, user.zipcode, user.mobile);
        HomePage homePage =CreatingNewAccount.clickingContinueButtonAtAccountCreatedPage();
        ProductsPage Products = homePage.ClickingOnProductsButton();
        CartPage cart = Products.AddingProduct_1And2_InCart(2);
        CheckOutPage checkout=cart.ClickingOnProceedToCheckOutButton();
        Assert.assertTrue(checkout.isDeliveryNameDisplayed("Emaill Emaill"));
        Assert.assertTrue(checkout.isDeliveryAddressDisplayed("6th October"));
        Assert.assertTrue(checkout.isDeliveryCityStateZipDisplayed("Canada City Canada State 010101"));
        Assert.assertTrue(checkout.isDeliveryCountryDisplayed("Canada"));
        Assert.assertTrue(checkout.isDeliveryPhoneDisplayed("01111110111"));

        Assert.assertTrue(checkout.isBillingNameDisplayed("Emaill Emaill"));
        Assert.assertTrue(checkout.isBillingAddressDisplayed("6th October"));
        Assert.assertTrue(checkout.isBillingCityStateZipDisplayed("Canada City Canada State 010101"));
        Assert.assertTrue(checkout.isBillingCountryDisplayed("Canada"));
        Assert.assertTrue(checkout.isBillingPhoneDisplayed("01111110111"));
        AccountDeletedPage AccountDeleted=checkout.ClickingDeleteAccountAtHomePage();
        assert AccountDeleted.isAccountDeletedTextDisplayed("ACCOUNT DELETED!");
    }
    @Test (groups= {"cart", "products", "placingOrder"})
    public void RegisteringBeforeProceedingToCheckoutAndDownloadingInvoice(){
        SignUpPage SignUp= new SignUpPage(frameWork);
        User user = JsonDataReader.getObject("authData.json", "signupUser", User.class);
        AccountCreatedPage CreatingNewAccount=SignUp.SignUpProcess(user.email, user.name, user.gender, user.password
                , user.day, user.month, user.year,
                user.firstName, user.secondName,
                user.address, user.country, user.state, user.city, user.zipcode, user.mobile);
        HomePage homePage =CreatingNewAccount.clickingContinueButtonAtAccountCreatedPage();
        ProductsPage Products = homePage.ClickingOnProductsButton();
        CartPage cart = Products.AddingProduct_1And2_InCart(2);
        CheckOutPage checkout=cart.ClickingOnProceedToCheckOutButton();
        PaymentPage payment=checkout.PlacingOrderProcess("Message");
        PaymentData paymentData = JsonDataReader.getObject("paymentData.json", "validPayment", PaymentData.class);
        PlacedOrede_Page orderPlaced= payment.PaymentProcess(paymentData.nameOnCard, paymentData.cardNumber,
                paymentData.cvc, paymentData.month, paymentData.year);
        assert orderPlaced.isCongratulationsMessageDisplayed("Congratulations! Your order has been confirmed!");
        orderPlaced.DownloadingInvoice();
        AccountDeletedPage AccountDeleted=checkout.ClickingDeleteAccountAtHomePage();
        assert AccountDeleted.isAccountDeletedTextDisplayed("ACCOUNT DELETED!");

    }


}
