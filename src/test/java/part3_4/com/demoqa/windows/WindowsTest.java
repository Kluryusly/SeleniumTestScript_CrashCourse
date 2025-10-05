package part3_4.com.demoqa.windows;

import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

import static utilities.SwitchToUtility.getURL;

public class WindowsTest extends BaseTest {
    @Test
    public void testNewWindowURL()
    {
        var windowsPage = homepage.GoToAlertsFramesWindowsCard().clickBrowserWindows();
        windowsPage.clicknewWindowButton();
        windowsPage.switchToNewWindow();
        String actualURL = getURL();
        String expectedURL = "https://demoqa.com/sample";
        Assert.assertEquals(actualURL, expectedURL, "actual and expected URL" );



    }





}
