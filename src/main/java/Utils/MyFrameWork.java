package Utils;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MyFrameWork {
    WebDriver Browser;

    public MyFrameWork(WebDriver browserType){
        this.Browser=browserType;
    }

    public void navigateTo(String UrL){
        Browser.get(UrL);
    }

    // ✅ معدل: إضافة انتظار صريح
    public WebElement getElement(By locator){
        WebDriverWait wait = new WebDriverWait(Browser, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public List<WebElement> getElements(By locator){
        return Browser.findElements(locator);
    }

    // ✅ معدل: إضافة انتظار صريح
    public void sendKeys(By locator, String data){
        WebDriverWait wait = new WebDriverWait(Browser, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.clear();
        element.sendKeys(data);
    }

    public void clickButton(By locator){
        getElement(locator).click();
    }

    public void waitAndClick(By locator, int timeoutSeconds){
        WebDriverWait wait = new WebDriverWait(Browser, Duration.ofSeconds(timeoutSeconds));
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
        element.click();
    }

    // ✅ معدل: إضافة انتظار صريح
    public void scrollToElementAndClick(By locator){
        WebDriverWait wait = new WebDriverWait(Browser, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));

        Actions actions = new Actions(Browser);
        actions.moveToElement(element).click().perform();
    }

    public void scrollToElement(By locator){
        WebElement element = getElement(locator);
        Actions actions = new Actions(Browser);
        actions.moveToElement(element).perform();
    }

    public void scrollToElementAndSendKeys(By locator, String data){
        WebElement element = getElement(locator);
        Actions actions = new Actions(Browser);
        actions.moveToElement(element).sendKeys(data).perform();
    }

    public void scrollDownUsingKeyboard(){
        Actions actions = new Actions(Browser);
        actions.sendKeys(Keys.END).perform();
    }

    public void scrollUpUsingKeyboard(){
        Actions actions = new Actions(Browser);
        actions.sendKeys(Keys.HOME).perform();
    }

    public void selectByVisibleText(By locator, String visibleText) {
        WebElement element = Browser.findElement(locator);
        Select select = new Select(element);
        select.selectByVisibleText(visibleText);
    }

    public String getText(By locator){
        return getElement(locator).getText();
    }

    public String getCurrentUrL(){
        return Browser.getCurrentUrl();
    }

    public String getTitle(){
        return Browser.getTitle();
    }

    public void acceptAlert() {
        Browser.switchTo().alert().accept();
    }

    public void dismissAlert() {
        Browser.switchTo().alert().dismiss();
    }

    public String getAlertText() {
        return Browser.switchTo().alert().getText();
    }

    public void sendKeysToAlert(String text) {
        Alert alert = Browser.switchTo().alert();
        alert.sendKeys(text);
        alert.accept();
    }

    public WebElement waitForVisibility(By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(Browser, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickability(By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(Browser, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForPresence(By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(Browser, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public boolean waitForElementToDisappear(By locator, int timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(Browser, Duration.ofSeconds(timeoutSeconds));
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public boolean assertTemporaryMessage(By locator, String expectedText, int timeoutSeconds) {
        try {
            WebElement element = waitForVisibility(locator, timeoutSeconds);
            return element.getText().contains(expectedText) ||
                    element.getAttribute("value").contains(expectedText);
        } catch (Exception e) {
            return false;
        }
    }
}