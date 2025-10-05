package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class JavaScriptUtilities extends Utilities{

    public static void scrollToElementJS(By locator)
    {
        /// STATIC Methods can be called without instances
        WebElement element = driver.findElement(locator);
        String jsScript = "arguments[0].scrollIntoView();";
        /// casting ....
        ((JavascriptExecutor)driver).executeScript(jsScript,element);

    }
    public static void clickJS(By locator)
    {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click();",element);
    }

}
