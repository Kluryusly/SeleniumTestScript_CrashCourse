package com.demoqa.page.element;

import org.openqa.selenium.By;

import static utilities.JavaScriptUtilities.scrollToElementJS;

public class LinksPage extends ElementPage {
    private By badrequestlink = By.id("bad-request");
    private By responselink = By.id("linkResponse");


    public void clickBadRequestLink()
    {
        scrollToElementJS(badrequestlink);
        click(badrequestlink);
    }

    public String getresponse()
    {
        delay (2000);
        return find(responselink).getText();

    }



}
