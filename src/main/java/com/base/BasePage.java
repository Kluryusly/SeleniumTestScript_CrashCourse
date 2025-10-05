package com.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.sql.Driver;
import java.util.ArrayList;
import java.util.List;

///BASEPAGE MEANS ALL BASIC OPERATIONS STEM FROM HERE. THIS IS GENERALLY ABSTRACTED!
///

public class BasePage {
    //abstract class cannot be instantiated!
    //u cant make this instance of this class from its child classes
    //parent to all page object class
    //also known as superclass
    //subclass inherit superclass
    //basepage is parent class it should contain all pages
    public static WebDriver driver;
    public void setDriver(WebDriver driver)
    {
        //static not dynamic like this.~!~~
        BasePage.driver = driver;
    }
    protected  WebElement find(By locator)
    {
        return  driver.findElement(locator);
        //protected means that subclass can use this

    }

    protected  void set(By locator, String text)
    {
        //reduce duplicate...
        find(locator).clear();
        find(locator).sendKeys(text);
    }

    protected void click(By locator)
    {
        find(locator).click();

    }

    /// not necessary
    public static void delay(int miliseconds)
    {
        try {
            Thread.sleep(miliseconds);

        }catch (InterruptedException exception)
        {
            exception.printStackTrace();
        }
    }

}
