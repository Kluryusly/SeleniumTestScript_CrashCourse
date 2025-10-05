package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtility extends Utilities{
    public static void explicitWaitUntilVisible(int seconds, By locator)
    {
        //ignore instance of not found exception for example
        /// wait until u dont wanna wait, throw error
        /// duration here is very important
        ///
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)) ;
    }
    public static void fluentWaitUntilVisible(int seconds, By locator)
    {
        /// what is happening is that fluentwait has timeout, polling and ignore no element basically
        /// poll every 500ms
        /// timeout exists
        /// ignore some exceptions
        FluentWait fluentwait= new FluentWait(driver)
                .withTimeout(Duration.ofSeconds(seconds))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class,
                        StaleElementReferenceException.class);
        fluentwait.until(ExpectedConditions.visibilityOfElementLocated(locator));

    }
}
