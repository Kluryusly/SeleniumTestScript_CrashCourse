package part3_4.com.demoqa.modal;

import com.demoqa.page.alertsframewindow.Alert_Frame_WindowsPage;
import com.demoqa.page.alertsframewindow.ModalDialogsPage;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class ModalTest extends BaseTest {

    @Test
    public void testModalDialog()
    {
        ModalDialogsPage modalDialogsPage = homepage.GoToAlertsFramesWindowsCard().clickModalDialog();

        modalDialogsPage.clickSmallModalButton();
        String actualText = modalDialogsPage.getSmallModalText();
        Assert.assertTrue(actualText.contains("small modal"));
        modalDialogsPage.clickCloseButton();

    }


}
