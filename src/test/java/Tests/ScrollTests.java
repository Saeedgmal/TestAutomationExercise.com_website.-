package Tests;

import Base.TestBase;
import Pages.HomePage;
import org.testng.annotations.Test;

public class ScrollTests extends TestBase {
    @Test (groups= {"smoke","scroll"})
    public void VerifyScrollUpUsingArrowButton(){
        HomePage homePage = new HomePage(frameWork);
        homePage.scrollDownUsingKeyboard();
        assert homePage.isSubscriptionTextDisplayed();
        homePage.clickScrollUpArrow();
        assert homePage.isTopBannerTextDisplayed("Full-Fledged practice website for Automation Engineers",3);
    }
    @Test (groups= {"smoke","scroll"})
    public void VerifyScrollUpWithoutArrowButton(){
        HomePage homePage = new HomePage(frameWork);
        homePage.scrollDownUsingKeyboard();
        assert homePage.isSubscriptionTextDisplayed();
        homePage.scrollUpUsingKeyboard();
        assert homePage.isTopBannerTextDisplayed("Full-Fledged practice website for Automation Engineers",5);
    }


}
