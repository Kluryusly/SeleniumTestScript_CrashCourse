package com.demoqa.page.alertsframewindow;

import com.demoqa.page.home.HomePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

import static utilities.JavaScriptUtilities.scrollToElementJS;

public class Alert_Frame_WindowsPage extends HomePage {
    private By modalDialogMenuItem = By.xpath("//li[@id='item-4']//span[text()='Modal Dialogs']");
    private By alertMenuItem = By.xpath("//li[@id='item-1']//span[text()='Alerts']");
    private By framesMenuItem = By.xpath("//li[@id='item-2']//span[text()='Frames']");
    private By browserWindowsMenuItem = By.xpath("//li[@id='item-0']//span[text()='Browser Windows']");

    public BrowserWindowPage clickBrowserWindows()
    {
        scrollToElementJS(browserWindowsMenuItem);
        click(browserWindowsMenuItem);
        return new BrowserWindowPage();
    }
    public ModalDialogsPage clickModalDialog()
    {
        scrollToElementJS(modalDialogMenuItem);
        click(modalDialogMenuItem);
        return new ModalDialogsPage();
    }
    public AlertsPage clickAlerts()
    {
        scrollToElementJS(alertMenuItem);
        click(alertMenuItem);
        return new AlertsPage();

    }
    public FramesPage clickFrames()
    {
        scrollToElementJS(framesMenuItem);
        click(framesMenuItem);
        return new FramesPage();

    }

}
