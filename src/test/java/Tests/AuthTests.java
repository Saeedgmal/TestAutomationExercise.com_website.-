package Tests;

import Base.TestBase;
import Models.User;
import Pages.*;
import Utils.JsonDataReader;
import static org.testng.Assert.*;
import org.testng.annotations.Test;

public class AuthTests extends TestBase {

    @Test(groups = {"smoke", "signIn"})
    public void incorrectLogin() {
        LoginPage loginPage = new LoginPage(frameWork);
        User user = JsonDataReader.getObject("authData.json", "invalidLoginUser", User.class);
        loginPage.LoginProcess(user.email, user.password);
        assertTrue(loginPage.EmailDoesNotExistMessage());
    }

    @Test(groups = {"smoke", "signUp"}, dependsOnMethods = "incorrectLogin")
    public void correctSignUp() {
        SignUpPage signUpPage = new SignUpPage(frameWork);
        User user = JsonDataReader.getObject("authData.json", "signupUser", User.class);

        AccountCreatedPage accountCreatedPage = signUpPage.SignUpProcess(
                user.email, user.name, user.gender, user.password,
                user.day, user.month, user.year,
                user.firstName, user.secondName, user.address,
                user.country, user.state, user.city,
                user.zipcode, user.mobile
        );

        assertTrue(accountCreatedPage.isAccountCreatedTextDisplayed());
        HomePage homePage = accountCreatedPage.clickingContinueButtonAtAccountCreatedPage();
        LoginPage loginPage = homePage.ClickingLogOutButton();
        assertTrue(loginPage.isLoginEmailFieldDisplayed());
    }

    @Test(groups = {"smoke", "signIn"}, dependsOnMethods = "correctSignUp")
    public void correctLoginAndLoggingOut() {
        LoginPage loginPage = new LoginPage(frameWork);
        User user = JsonDataReader.getObject("authData.json", "validLoginUser", User.class);

        HomePage homePage = loginPage.LoginProcess(user.email, user.password);
        LoginPage loginPageAfterLogout = homePage.ClickingLogOutButton();
        assertTrue(loginPageAfterLogout.isLoginEmailFieldDisplayed());
    }

    // 🔥
    @Test(groups = {"smoke", "signIn", "deleteAccount"}, dependsOnMethods = "correctLoginAndLoggingOut")
    public void correctLoginAndDeleteAccount() {
        // Login
        LoginPage loginPage = new LoginPage(frameWork);
        User user = JsonDataReader.getObject("authData.json", "validLoginUser", User.class);

        HomePage homePage = loginPage.LoginProcess(user.email, user.password);

        // Verify login
        assertTrue(homePage.isLogoutButtonDisplayed(), "Login failed");

        // Delete Account
        AccountDeletedPage accountDeletedPage = homePage.ClickingDeleteAccountAtHomePage();

        // Verify deletion
        assertTrue(accountDeletedPage.isAccountDeletedTextDisplayed("ACCOUNT DELETED!"));
    }
}