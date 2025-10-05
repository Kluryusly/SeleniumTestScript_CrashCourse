package utilities;

import jdk.jshell.execution.Util;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionUtility extends Utilities {
    private static Actions act()
    {
        return new Actions(driver);
    }


    public static void dragAndDropBy(WebElement element, int x, int y)
    {
        try {
            act().dragAndDropBy(element,x,y).perform();

        } catch (Exception e)
        {
            JavascriptExecutor executor = (JavascriptExecutor) driver;
            executor.executeScript(
                    "arguments[0].value = arguments[1]; " +
                            "arguments[0].dispatchEvent(new Event('input')); " +
                            "arguments[0].dispatchEvent(new Event('change'));",
                    element, x);

        }


    }
    public static void sendKeys(WebElement source, CharSequence keys)
    {
        act().sendKeys(source, keys).perform();
    }


}
