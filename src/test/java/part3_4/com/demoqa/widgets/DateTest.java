package part3_4.com.demoqa.widgets;

import com.demoqa.page.widget.DatePickerMenuPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class DateTest extends BaseTest {

    @Test
    public void testSelectingDate()
    {
        String month = "December";
        String day = "20";
        String year = "2034";

        DatePickerMenuPage datePickerPage = homepage.gotoWidget().clickDatePicker();
        datePickerPage.clickSelectDate();
        datePickerPage.selectMonth(month);
        datePickerPage.selectYear(year);
        datePickerPage.clickDay(day);

        String actualDate = datePickerPage.getDate();
        String expectedDate = "12" + "/" + day + "/" + year;
        Assert.assertEquals(actualDate, expectedDate, "actual and expected dates do not match");

    }

}
