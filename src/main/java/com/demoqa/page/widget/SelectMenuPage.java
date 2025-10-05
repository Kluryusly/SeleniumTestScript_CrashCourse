package com.demoqa.page.widget;

import com.demoqa.page.home.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

import static utilities.DropDownUtilities.*;
import static utilities.JavaScriptUtilities.scrollToElementJS;

public class SelectMenuPage extends WidgetsPage {
    private By standardMultiSelect = By.id("cars");

    public void selectStandardMulti(String text)
    {
        ///bystringvalue
        scrollToElementJS(standardMultiSelect);
        selectByVisibleText(standardMultiSelect,text);

    }
    public void selectStandardMulti(int index)
    {
        ///byindex
        scrollToElementJS(standardMultiSelect);
        selectByValue(standardMultiSelect,index);

    }
    public void deselectStandardMulti(String value)
    {
        scrollToElementJS(standardMultiSelect);
        deselectByValue(standardMultiSelect,value);
    }
    public void deselectStandardMulti(int index)
    {
        scrollToElementJS(standardMultiSelect);
        deselectByIndex(standardMultiSelect, index);
    }

    public List<String> getAllSelectedStandardMultiOptions()
    {
        return getAllSelectedOptions(standardMultiSelect);

    }



}
