package Pages;

import PageLocators.OrderPlacedPageLocators;
import Utils.MyFrameWork;
//import org.openqa.selenium.By;

public class PlacedOrede_Page {
    MyFrameWork frameWork;
    public PlacedOrede_Page(MyFrameWork fw){
        this.frameWork=fw;
    }
    public AccountDeletedPage ClickingDeleteAccountButton(){
        frameWork.clickButton(OrderPlacedPageLocators.OrderPlacementPageDeleteAccountButton);
        return new AccountDeletedPage(frameWork);
    }
    public void DownloadingInvoice(){
        frameWork.clickButton(OrderPlacedPageLocators.DownloadInvoiceButton);

    }
    public boolean isCongratulationsMessageDisplayed(String message){
        return frameWork.getText(OrderPlacedPageLocators.CongratulationsMessage).equals(message);
    }
}
