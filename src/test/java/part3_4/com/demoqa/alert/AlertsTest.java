package part3_4.com.demoqa.alert;

import com.demoqa.page.alertsframewindow.AlertsPage;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

import static utilities.SwitchToUtility.*;
/// putting test here is due to the conveninence of using multiple classes under this file to be tested~
@Test
public class AlertsTest extends BaseTest {
    /// can setup priority of tests
    public void testInformationAlert()
    {
        String expectedAlertText = "You clicked a button";
        AlertsPage alertpage =  homepage.GoToAlertsFramesWindowsCard().clickAlerts();
        alertpage.clickinformationAlertButton();
        Assert.assertEquals(getAlertText(), expectedAlertText, "actual result & expected result do not match");
        //quitting alert~
        acceptAlert();



    }
    /// can setup priority of tests
    public void testConfirmationAlert()
    {
        AlertsPage alertPage = homepage.GoToAlertsFramesWindowsCard().clickAlerts();
        alertPage.clickConfirmationAlertButton();
        dismissAlert();
        String actualConfirmationResult = alertPage.getConfirmationResult();
        String expectedConfirmationResult = "You selected Cancel";
        Assert.assertEquals(actualConfirmationResult, expectedConfirmationResult, "you did not select cancel");

    }
    public void testPromptAlert()
    {
        String alertText= "Selenium With Java";
        String expectedResult = "You entered " + alertText;
        var alertsPage = homepage.GoToAlertsFramesWindowsCard().clickAlerts();
        alertsPage.clickPromptAlertButton();
        setAlertText(alertText);
        acceptAlert();
        String actualResult = alertsPage.getPromptAlertResults();
        Assert.assertEquals(actualResult, expectedResult, "\n actual and expected \n ");

    }
}
