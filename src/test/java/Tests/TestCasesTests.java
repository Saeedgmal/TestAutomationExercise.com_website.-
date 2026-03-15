package Tests;

import Base.TestBase;
import Pages.HomePage;
import Pages.TestCasesPage;
import org.testng.annotations.Test;

public class TestCasesTests extends TestBase {
    @Test (groups= {"smoke","testCases"})
    public void CheckingTestCasesPage(){
        HomePage HomePageTestCasesButton = new HomePage(frameWork);
        TestCasesPage TestCases= HomePageTestCasesButton.ClickingOnTestCasesButton();
        assert TestCases.isTestCasesTitleDisplayed();
    }

}
