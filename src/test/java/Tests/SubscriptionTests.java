package Tests;

import Base.TestBase;
import Models.SubscriptionData;
import Pages.CartPage;
import Pages.HomePage;
import Utils.JsonDataReader;
import org.testng.annotations.Test;

public class SubscriptionTests extends TestBase {
    @Test (groups= {"smoke","subscription"})
    public void HomePageSubscription(){
        HomePage Subscribing= new HomePage(frameWork);
        Subscribing.SubmittingSubscriptionEmail("saeedgamal22@test.comm");
        assert Subscribing.isSubscriptionTitleDisplayed();
        assert Subscribing.isSubscriptionMessageDisplayed("You have been successfully subscribed!",3);

    }
    @Test (groups= {"subscription","cart"})
    public void CartPageSubscription(){
        HomePage Subscribing= new HomePage(frameWork);
        CartPage cartSubscription=Subscribing.ClickingOnCartButton();
        SubscriptionData subscriptionData = JsonDataReader.getObject("subscriptionData.json"
                , "validSubscription", SubscriptionData.class);
        cartSubscription.SubmittingSubscriptionEmail(subscriptionData.email);
        assert cartSubscription.isSubscriptionTitleDisplayed();
        assert cartSubscription.isSubscriptionMessageDisplayed("You have been successfully subscribed!",3);

    }

}
