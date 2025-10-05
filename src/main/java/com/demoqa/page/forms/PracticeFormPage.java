package com.demoqa.page.forms;

import org.openqa.selenium.By;
import org.openqa.selenium.ScreenOrientation;

import static utilities.JavaScriptUtilities.clickJS;
import static utilities.JavaScriptUtilities.scrollToElementJS;

public class PracticeFormPage extends FormsPage{
    private By femaleRadioButton = By.id("gender-radio-2");
    private By sporthobbycheckbox = By.id("hobbies-checkbox-1");
    private By musichobbycheckbox = By.id("hobbies-checkbox-3");
    private By Readingcheckbox = By.id("hobbies-checkbox-2");
    private By submitButton = By.id("submit");
    public void clickfemaleradiobutton()
    {
        scrollToElementJS(femaleRadioButton);
        clickJS(femaleRadioButton);
    }
    public boolean isFemaleRadioButtonSelected()
    {
        return find(femaleRadioButton).isSelected();
    }
    public void clicktosporthobbycheckbox()
    {
        if(!find(sporthobbycheckbox).isSelected())
        {
            /// obv if its not selected...
            scrollToElementJS(sporthobbycheckbox);
            clickJS(sporthobbycheckbox);
        }

    }
    public void clickMusicCheckBox()
    {
        if(!find(musichobbycheckbox).isSelected())
        {
            /// obv if its not selected...
            scrollToElementJS(musichobbycheckbox);
            clickJS(musichobbycheckbox);
        }

    }
    public void clickReadingButton()
    {
        if(!find(Readingcheckbox).isSelected())
        {
            /// obv if its not selected...
            scrollToElementJS(Readingcheckbox);
            clickJS(Readingcheckbox);
        }

    }
    public void unclickReadingButton()
    {
        if(find(Readingcheckbox).isSelected())
        {
            /// obv if its not selected...
            scrollToElementJS(Readingcheckbox);
            clickJS(Readingcheckbox);
        }

    }

    public boolean isReadingSelected()
    {
        return find(Readingcheckbox).isSelected();
    }
    public void clickSubmitButton()
    {
        click(submitButton);
    }


}