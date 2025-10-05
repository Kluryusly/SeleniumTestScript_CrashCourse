package com.saucedemo.pages;

import com.base.BasePage;
import org.openqa.selenium.By;

public class ProductPage extends LoginPage {
        //css selectior is #something something only select by iD!!!
        //HTML selector is //div[text()='']
    private By productsHeader = By.xpath("//span[text()='Products']");


    public boolean isProductHeaderDisplayed()
    {
        return find(productsHeader).isDisplayed();

    }


}
