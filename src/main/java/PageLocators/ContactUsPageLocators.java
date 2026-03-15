package PageLocators;

import org.openqa.selenium.By;

public class ContactUsPageLocators {

    public static final By ContactUsNameField =
            By.xpath("//input[@name='name']");

    public static final By ContactUsEmailField =
            By.xpath("//input[@name='email']");

    public static final By ContactUsSubjectField =
            By.xpath("//input[@name='subject']");

    public static final By ContactUsMessageField =
            By.xpath("//textarea[@name='message']");

    public static final By ContactUsSubmitButton =
            By.xpath("//input[@type='submit']");

    public static final By ContactUsSuccessfulMessage =
            By.xpath("//div[@class='status alert alert-success']");
}
