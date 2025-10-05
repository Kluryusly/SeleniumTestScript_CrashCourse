package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class SwitchToUtility extends Utilities{
    private static int timer = 30;

    private static WebDriver.TargetLocator switchTo()
    {
        return driver.switchTo();
    }
    //----------------------------------------
    //test can access FOLLOWING CLASS FUNCTION:


    public static String getAlertText()
    {
        //switch to alerts~
        //-ALERT is different from browser to browser, therefore there is no such thing as HTML elemetnt interaction,
        //use selenium inbuilt functions to operate it per browser
        return switchTo().alert().getText();

    }
    public static void acceptAlert()
    {
        switchTo().alert().accept();
    }
    public static void dismissAlert()
    {
        switchTo().alert().dismiss();
    }
    public static void setAlertText(String text)
    {
        switchTo().alert().sendKeys(text);
    }
    public static void switchToFrameString(String value)
    {
        switchTo().frame(value);

    }
    public static void switchToDefaultContent()
    {
        switchTo().defaultContent();
        ///return backto default frame,..everything is of parentframe~
    }
    public static void switchToFrameIndex(int index)
    {
        switchTo().frame(index);
        //index starts at 0~... iframe can be multilayered...
    }
    public static void switchToFrameElementWaited(WebElement element)
    {
        /// MAX 30 SEC WAIT
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timer));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(element));
        //switchTo().frame(element);
    }
    public static void switchToFrameElement(WebElement element)
    {
        /// UNSAFE
        switchTo().frame(element);
    }
    public static void BySwitchToFrameElementWaited(By locator)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timer));
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
    }

    public static void switchToWindow(String handle)
    {
        switchTo().window(handle);

    }
    public static Set<String> getWindowHandles()
    {
        return driver.getWindowHandles();

    }
    public static String getText(By locator)
    {
        return driver.findElement(locator).getText();

    }
    public static String getAttribute(By locator, String attirbute)
    {
        return driver.findElement(locator).getAttribute(attirbute);

    }
    public static String getURL()
    {
        return driver.getCurrentUrl();
    }




}
