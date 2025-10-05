package part3_4.com.demoqa.element;

import com.demoqa.page.element.WebTablePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class WebTableTest extends BaseTest {

    @Test
    public void testWebTable()
    {
        /// VARs
        String email = "alden@example.com";
        /// ASSERTION VALs

        /// can also use var...
        WebTablePage webTablePage = homepage.goToElements().clickWebTable();
        webTablePage.clickEdit(email);
        webTablePage.setAge("42");
        webTablePage.clickSubmitButton();
        String actualAgeverification = webTablePage.getTableAge(email);
        String expectedAge = "42";
        Assert.assertEquals(actualAgeverification, expectedAge, "both dosent match");


    }







}
