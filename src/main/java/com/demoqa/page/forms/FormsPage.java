package com.demoqa.page.forms;

import com.base.BasePage;
//import com.demoqa.page.element.ElementPage;
import com.demoqa.page.home.HomePage;
import org.openqa.selenium.By;

import javax.print.attribute.standard.PageRanges;

import static utilities.JavaScriptUtilities.scrollToElementJS;

public class FormsPage extends HomePage {
    private By practiceFormMenuItem = By.xpath("//li[@id='item-0']//span[text()='Practice Form']");


    public PracticeFormPage clickPracticeForm()
    {
        scrollToElementJS(practiceFormMenuItem);
        click(practiceFormMenuItem);
        return new PracticeFormPage();

    }

}
