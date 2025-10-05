package com.demoqa.page.alertsframewindow;

import com.base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

public class AlertsPage extends Alert_Frame_WindowsPage {
    private By informationAlertButton = By.id("alertButton");
    private By confirmationAlertButton = By.id("confirmButton");
    private By confirmationResult = By.id("confirmResult");
    private By promptAlertButton = By.id("promtButton");
    private By promptResult = By.id("promptResult");


    public String getPromptAlertResults()
    {
        return find(promptResult).getText();
    }

    public void clickPromptAlertButton()
    {
        click(promptAlertButton);

    }

    public void clickinformationAlertButton()
    {
        click(informationAlertButton);
    }
    public void clickConfirmationAlertButton()
    {
        click(confirmationAlertButton);

    }
    public String getConfirmationResult()
    {
        return find(confirmationResult).getText();
    }






}
