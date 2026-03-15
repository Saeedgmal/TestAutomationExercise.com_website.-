package Pages;

import PageLocators.ContactUsPageLocators;
import Utils.MyFrameWork;
import org.openqa.selenium.By;

public class ContactUsPage {
    MyFrameWork frameWork;
    public  ContactUsPage(MyFrameWork fw){
        this.frameWork=fw;
    }
    public void ContactUdNameFieldSendKeys(String name){
        frameWork.sendKeys(ContactUsPageLocators.ContactUsNameField,name);
    }
    public void ContactUdEmailFieldSendKeys(String email){
        frameWork.sendKeys(ContactUsPageLocators.ContactUsEmailField,email);
    }
    public void ContactUdSubjectFieldSendKeys(String subject){
        frameWork.sendKeys(ContactUsPageLocators.ContactUsSubjectField,subject);
    }
    public void ContactUdMessageFieldSendKeys(String message){
        frameWork.sendKeys(ContactUsPageLocators.ContactUsMessageField,message);
    }

    public void SubmittingContactUsForm(String Name,String Email, String Subject, String Message){
        ContactUdNameFieldSendKeys(Name);
        ContactUdEmailFieldSendKeys(Email);
        ContactUdSubjectFieldSendKeys(Subject);
        ContactUdMessageFieldSendKeys(Message);
        frameWork.clickButton(ContactUsPageLocators.ContactUsSubmitButton);
        frameWork.acceptAlert();
    }
    public boolean isContactUsSuccessfulMessageDisplayed(){
        return frameWork.getText(ContactUsPageLocators.ContactUsSuccessfulMessage).contains("Success! Your details have been submitted successfully.");
    }

}
