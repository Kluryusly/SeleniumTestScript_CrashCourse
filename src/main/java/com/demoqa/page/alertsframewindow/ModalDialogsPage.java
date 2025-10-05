package com.demoqa.page.alertsframewindow;

import org.openqa.selenium.By;

public class ModalDialogsPage extends Alert_Frame_WindowsPage{
    private By smallModalButton = By.id("showSmallModal");
    private By smallModalText = By.xpath("//div[@class='modal-body' and contains(text(),'small modal')]");
    private By closeButton = By.id("closeSmallModal");

    public void clickSmallModalButton()
    {
        click(smallModalButton);

    }
    public String getSmallModalText()
    {
        return find(smallModalText).getText();
    }

    public void clickCloseButton()
    {
        click(closeButton);

    }


}
