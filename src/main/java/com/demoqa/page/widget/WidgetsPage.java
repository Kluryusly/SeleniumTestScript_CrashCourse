package com.demoqa.page.widget;

import com.demoqa.page.home.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import static utilities.JavaScriptUtilities.clickJS;
import static utilities.JavaScriptUtilities.scrollToElementJS;

public class WidgetsPage extends HomePage {
    private By selectMenuItem = By.xpath("//div[@class ='element-list collapse show']//li[@id='item-8']");
    private By datePickerMenuItem = By.xpath("//li[@id='item-2']//span[text()='Date Picker']");
    private By progressBarMenuItem = By.xpath("//li[@id='item-4']//span[text()='Progress Bar']");
    private By sliderMenuItem = By.xpath("//li[@id='item-3']//span[text()='Slider']");

    public SliderPage clickSlider()
    {
        scrollToElementJS(sliderMenuItem);
        click(sliderMenuItem);
        return new SliderPage();

    }

    public SelectMenuPage clickSelectMenu()
    {
        scrollToElementJS(selectMenuItem);
        click(selectMenuItem);
        return new SelectMenuPage();

    }
    public DatePickerMenuPage clickDatePicker()
    {
        scrollToElementJS(datePickerMenuItem);
        clickJS(datePickerMenuItem);
        return new DatePickerMenuPage();
    }
    public ProgressBarPage clickProgressBar()
    {
        scrollToElementJS(progressBarMenuItem);
        click(progressBarMenuItem);
        return new ProgressBarPage();

    }



}
