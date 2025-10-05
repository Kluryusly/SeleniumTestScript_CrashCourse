package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.WebElement;

public class DropDownUtilities extends Utilities{
    private static Select findDropDown(By locator)
    {
        return new Select(driver.findElement(locator));
    }

    public static void selectByVisibleText(By locator, String text)
    {
        findDropDown(locator).selectByVisibleText(text);
    }
    public static void selectByIndex(By locator, String value)
    {
        findDropDown(locator).selectByValue(value);
    }
    public static void selectByValue(By locator, int index)
    {
        findDropDown(locator).selectByIndex(index);
    }
    public static void deselectByValue (By locator, String value)
    {
        findDropDown(locator).deselectByValue(value);
    }
    public static void deselectByIndex (By locator, int index)
    {
        findDropDown(locator).deselectByIndex(index);
    }
    public static List<String> getAllSelectedOptions(By locator)
    {
        List<WebElement> allselectedoptions = findDropDown(locator).getAllSelectedOptions();
        return allselectedoptions.stream().map(WebElement::getText).collect(Collectors.toList());
    }


}
