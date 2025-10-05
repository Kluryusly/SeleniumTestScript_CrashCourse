package part3_4.com.demoqa.Frames;

import com.demoqa.page.alertsframewindow.FramesPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class FramesTest extends BaseTest {
    @Test
    public void testFramesBigBox()
    {
        /// always click the frame my firends~
        FramesPage framesPage =  homepage.GoToAlertsFramesWindowsCard().clickFrames();
        String actualBigBoxText = framesPage.getTextInBigFrame();
        String expectedBigBoxText = "This is a sample page";
        Assert.assertEquals(actualBigBoxText, expectedBigBoxText, "Actual & Expected Text Do Not Match");
        String actualHeaderText = framesPage.getHeaderFramesText();
        String expectedHeaderText = "Frames";
        Assert.assertEquals(actualHeaderText, expectedHeaderText, " Actual & Expected header Text Do Not Match");

    }
    @Test
    public void testFramesSmallBox()
    {
        /// testing using
        FramesPage framesPage = homepage.GoToAlertsFramesWindowsCard().clickFrames();
        //broken but anyway no good practice to use indexes as they are dynamic
        String actualSmallBoxText = framesPage.getTextInSmallFrame();
        //verify if the data in frame is ok
        String expectedSmallBoxText = "This is a sample page";
        /// if both are not matching, the message appears
        Assert.assertEquals(actualSmallBoxText, expectedSmallBoxText, "message are both mdo not match");
        String actualHeaderText= framesPage.getHeaderFramesText();
        String expectedheaderText = "Frames";
        Assert.assertEquals(actualHeaderText, expectedheaderText, "Actual and expected text header do not match");
        System.out.println("its here");
    }
}
