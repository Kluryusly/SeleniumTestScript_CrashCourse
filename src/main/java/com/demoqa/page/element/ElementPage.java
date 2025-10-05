package com.demoqa.page.element;

import com.demoqa.page.home.HomePage;
import io.qameta.allure.Links;
import org.openqa.selenium.By;

import static utilities.JavaScriptUtilities.scrollToElementJS;

public class ElementPage extends HomePage {
    private By webtablemenuitem = By.xpath("//div[@class='element-list collapse show']//li[@id='item-3']");
    private By LinksMenuItem = By.xpath("//li[@id='item-5']//span[@class ='text' and text()='Links']");
    private By dynamicPropertiesMenuItem = By.xpath("//li[@id = 'item-8']//span[text()='Dynamic Properties']");
    private By textBoxMenuItem = By.xpath("");
    public WebTablePage clickWebTable()
    {
        scrollToElementJS(webtablemenuitem);
        click(webtablemenuitem);
        return new WebTablePage();

    }

    public LinksPage clickLinkPage()
    {
        scrollToElementJS(LinksMenuItem);
        click(LinksMenuItem);
        return new LinksPage();


    }
    public DynamicPropertiesPage clickDynamicProperties()
    {
        scrollToElementJS(dynamicPropertiesMenuItem);
        click(dynamicPropertiesMenuItem);
        return new DynamicPropertiesPage();
    }
    public TextBoxPage clickTextBox()
    {
        scrollToElementJS(textBoxMenuItem);
        click(textBoxMenuItem);
        return new TextBoxPage();

    }




}
