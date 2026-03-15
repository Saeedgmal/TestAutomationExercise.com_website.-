package PageLocators;

import org.openqa.selenium.By;

public class PaymentPageLocators {

    public static final By PaymentNameOnCardField =
            By.name("name_on_card");

    public static final By PaymentCardNumberField =
            By.name("card_number");

    public static final By PaymentCVCField =
            By.name("cvc");

    public static final By PaymentExpirationMonthField =
            By.name("expiry_month");

    public static final By PaymentExpirationYearField =
            By.name("expiry_year");

    public static final By PayAndConfirmButton =
            By.id("submit");

}
