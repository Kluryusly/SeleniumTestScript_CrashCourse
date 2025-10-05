package com.demoqa.page.element;

import com.sun.source.tree.BreakTree;
import org.openqa.selenium.By;

public class WebTablePage extends ElementPage{
    private By registrationAgeField = By.id("age");
    private By submitButton = By.id("submit");
    /// by id usually is safe when we know its single elements
    /// do not use by id when we know theres multiple elements with same ids such as tables buttons

    public void clickEdit(String email)
    {
        /// (FIND ALL ELEMENTS of this)
        /// //following -> FIND ALL NODES THAT FOLLOW THE PREVIOUS NODE
        ///  [1] select FIRST ELEMENT THAT SELENIUM FOUND
        By edit = By.xpath("//div[normalize-space(text())='"+ email +"']//following::span[@title='Edit'][1]");
        click(edit);
    }
    public void setAge (String Age)
    {
        set(registrationAgeField, Age);
    }
    public void clickSubmitButton()
    {
        click(submitButton);
    }
    public String getTableAge (String email)
    {
        ///dynamic CHANGING value cannot be initialized above since they always change, best use By here as we can assess value
        /// at anytime!!~~
        By tableAge = By.xpath("//div[normalize-space(text())='"+ email +"']//preceding::div[1]");
        return find(tableAge).getText();
    }







}
