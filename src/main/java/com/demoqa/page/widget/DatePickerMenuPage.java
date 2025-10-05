package com.demoqa.page.widget;

import org.openqa.selenium.By;

import static utilities.DropDownUtilities.selectByVisibleText;

public class DatePickerMenuPage extends WidgetsPage{
    private By selectDateField= By.id("datePickerMonthYearInput");
    /// CSS is .adwwadawdwad but by.class~
    /// ///its class
    private By monthDropDown = By.className("react-datepicker__month-select");
    /// selector thus css~
    private By yearDropDown = By.className("react-datepicker__year-select");
    /// private method to basically have a value out of it ofc
    ///
    private By dayValue(String day) {
        return By.xpath("(//div[contains(@class,'react-datepicker__day') and text()='"+ day +"'])[1]");
    }
    public void clickDay (String day)
    {
       click(dayValue(day));

    }

    public void clickSelectDate()
    {
        click(selectDateField);
    }
    /// method to check if the day is actually in the month~!
    public boolean isDayInMonth (String day)
    {

        return find(dayValue(day)).isDisplayed();

    }

    public String getDate()
    {
        /// gives back value from JS data
        /// type of data is value
        return find(selectDateField).getAttribute("value");

    }
    public void selectMonth(String month)
    {
        selectByVisibleText(monthDropDown, month);
    }
    public void selectYear(String year)
    {
        selectByVisibleText(yearDropDown, year);
    }

}
