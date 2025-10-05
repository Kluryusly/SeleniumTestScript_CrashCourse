package com.demoqa.page.alertsframewindow;

import org.openqa.selenium.By;

import java.util.Set;

public class BrowserWindowPage extends Alert_Frame_WindowsPage{
    private By newWindowButton = By.id("windowButton");

    public void clicknewWindowButton()
    {
        click(newWindowButton);
    }

    public void switchToNewWindow()
    {
        String currentHandle = driver.getWindowHandle();
        System.out.println("changing window: " + currentHandle);
        /// iterate over all active windows atm

        /// set has no indexing, its hash
        Set<String> allHandle = driver.getWindowHandles();
        System.out.println("all window: " + allHandle.size());

        for (String handle: allHandle)
        {
            if (currentHandle.equals(handle))
                System.out.println("1st window id");
            else
            {
                driver.switchTo().window(handle);
                System.out.println("2nd window id" + handle);
            }
        }



    }


}
