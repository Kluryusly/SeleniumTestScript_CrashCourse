package com.demoqa.page.element;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import static utilities.ActionUtility.sendKeys;
import static utilities.JavaScriptUtilities.scrollToElementJS;

public class TextBoxPage extends ElementPage{
    private By fullNameField = By.id("userName");
    private By currentAddressField = By.id("//textarea[@id='currentAddress']");
    public void setCurrentAddress(String address)
    {
        //did not use
        find(currentAddressField).sendKeys(address + Keys.ENTER);
        /// no set because it clears all data in field then write...
        /// its not genuine testing behavior, we need to find user bhvr...
        //set(currentAddressField, address + Keys.ENTER);
    }

    public void setFullName(String name)
    {
        scrollToElementJS(fullNameField);
        sendKeys(find(fullNameField), Keys.chord(name));

    }

    public void setEmail(String email)
    {
        setFullName(Keys.chord(Keys.TAB), email);

    }

}
