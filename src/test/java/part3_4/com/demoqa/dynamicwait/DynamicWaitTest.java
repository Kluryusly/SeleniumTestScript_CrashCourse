package part3_4.com.demoqa.dynamicwait;

import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class DynamicWaitTest extends BaseTest {
    @Test
    public void testVisibleAfterButtonText()
    {
        var dynamicPage = homepage.goToElements().clickDynamicProperties();
        String actualText = dynamicPage.getVisibleAfterButtonText();
        String expectedText = "Visible After 5 Seconds";
        Assert.assertEquals(actualText,expectedText, "do not match");
    }
    @Test
    public void testProgressBar()
    {
        var progressBarPage = homepage.gotoWidget().clickProgressBar();
        progressBarPage.clickStartButton();
        progressBarPage.getProgressValue();
        String actualValue = progressBarPage.getProgressValue();
        String expectedValue = "100%";
        Assert.assertEquals(actualValue,expectedValue,"100%");
    }




}
