package Tests;

import Base.TestBase;
import Models.ContactUsData;
import Pages.ContactUsPage;
import Pages.HomePage;
import Utils.JsonDataReader;
import org.testng.annotations.Test;

public class ContactUsTests extends TestBase {
    @Test (groups= {"smoke", "contactUs"})
    public void FillingContactUsForm() {
       HomePage HomePageContactUsButton= new HomePage(frameWork);
       ContactUsPage contactus=HomePageContactUsButton.ClickingOnContactUsButton();
       ContactUsData data = JsonDataReader.getObject("contactUsData.json", "validContact", ContactUsData.class);
       contactus.SubmittingContactUsForm(data.name, data.email, data.subject, data.message);
       assert contactus.isContactUsSuccessfulMessageDisplayed();

    }
}
