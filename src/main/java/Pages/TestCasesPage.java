package Pages;

import PageLocators.TestCasesPageLocators;
import Utils.MyFrameWork;
import org.openqa.selenium.By;

public class TestCasesPage {
    MyFrameWork frameWork;
    public TestCasesPage(MyFrameWork fw){
        this.frameWork=fw;
    }
    public boolean isTestCasesTitleDisplayed(){
        return frameWork.getText(TestCasesPageLocators.testCasesTitleElement).contains("TEST CASES");
    }
}
