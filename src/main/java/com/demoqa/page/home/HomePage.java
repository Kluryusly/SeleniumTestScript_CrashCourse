package com.demoqa.page.home;

import com.base.BasePage;
import com.demoqa.page.alertsframewindow.Alert_Frame_WindowsPage;
import com.demoqa.page.element.ElementPage;
import com.demoqa.page.forms.FormsPage;
import com.demoqa.page.widget.WidgetsPage;
import org.openqa.selenium.By;

import static utilities.JavaScriptUtilities.scrollToElementJS;

public class HomePage extends BasePage {
    private By formscard = By.xpath("//div[@id='app']//h5[text() ='Forms']");
    private By elementCard = By.xpath("//div[@id='app']//h5[text()='Elements']");
    private By widgetsCard = By.xpath("//div[@class= 'card-body']//h5[text()='Widgets']");
    private By AlertFrameWindow = By.xpath("(//div[@id='app']//h5[contains(text(), 'Alerts')])[1]");


    public FormsPage goToForms()
    {
        scrollToElementJS(formscard);
        click(formscard);
        return new FormsPage();

    }
    public ElementPage goToElements()
    {
        scrollToElementJS(elementCard);
        click(elementCard);
        return new ElementPage();
    }

    public WidgetsPage gotoWidget()
    {
        scrollToElementJS(widgetsCard);
        click(widgetsCard);
        return new WidgetsPage();
    }

    public Alert_Frame_WindowsPage GoToAlertsFramesWindowsCard()
    {
    scrollToElementJS(AlertFrameWindow);
    click(AlertFrameWindow);
    return new Alert_Frame_WindowsPage();
    }





}
