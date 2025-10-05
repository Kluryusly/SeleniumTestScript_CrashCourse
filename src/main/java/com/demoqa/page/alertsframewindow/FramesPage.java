package com.demoqa.page.alertsframewindow;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static utilities.SwitchToUtility.*;

public class FramesPage extends Alert_Frame_WindowsPage{
    private By textInFrame = By.id("sampleHeading");
    /// iframe id~!
    private String iFrameBigBox = "frame1";
    private By headerFramesText = By.xpath("//div[@id ='app']//h1[text()='Frames']");
    private By iFrameSmallBox = By.xpath("//div[@id='frame2Wrapper']//iframe[@id='frame2']");

    public String getHeaderFramesText()
    {
        return find(headerFramesText).getText();
    }
    private void switchToBigBox()
    {
        /// switch to frame
        driver.switchTo().frame(iFrameBigBox);


    }

    private void switchToSmallBox()
    {
        //brute force wait~
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        ///swithc by index, its the 4th iframe basically
        //switchToFrameIndex();
        switchToFrameElement(find(iFrameSmallBox));


    }


    public String getTextInBigFrame()
    {
        switchToBigBox();
        String bigFrameText = find(textInFrame).getText();
        System.out.println("Big Frame Text: " + bigFrameText);
        /// return back to parent
        //driver.switchTo().parentFrame();
        switchToDefaultContent();
        return bigFrameText;
    }

    public String getTextInSmallFrame()
    {
        switchToSmallBox();
        String smallFrameText = find(textInFrame).getText();
        System.out.println("smallframe text " + smallFrameText);
        switchToDefaultContent();
        return smallFrameText;

    }

}
