package com.demoqa.page.widget;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import static utilities.ActionUtility.dragAndDropBy;
import static utilities.JavaScriptUtilities.scrollToElementJS;
import static utilities.SwitchToUtility.getAttribute;

public class SliderPage extends WidgetsPage{
    private By slider = By.xpath("//div[@id='sliderContainer' ]//input[@type='range']");
    private By slidervalue = By.id("sliderValue");
    public void moveSlider(int x, int y)
    {
        //Actions act = new Actions(driver);
        //act.dragAndDropBy(find(slider), x, y).perform();
        scrollToElementJS(slider);
        dragAndDropBy(find(slider),x,y);

    }
    public String getSlidervalue()
    {
        //selenium library functions
        return getAttribute(slidervalue, "value");

    }
}
