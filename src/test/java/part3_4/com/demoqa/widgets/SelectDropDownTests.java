package part3_4.com.demoqa.widgets;

import com.demoqa.page.widget.SelectMenuPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

import java.util.List;

public class SelectDropDownTests extends BaseTest {

    @Test
    public void testMultiSelectDropDown()
    {
        SelectMenuPage selectMenuPage= homepage.gotoWidget().clickSelectMenu();
        selectMenuPage.selectStandardMulti("Volvo");
        /// 2rd option!~
        selectMenuPage.selectStandardMulti(1);
        selectMenuPage.selectStandardMulti("Audi");
        /// 3rd option!~
        selectMenuPage.selectStandardMulti(2);

        /// =-==============
        selectMenuPage.deselectStandardMulti("saab");
        selectMenuPage.deselectStandardMulti(2);
        /// ==================
        List<String> actualSelectedOptions = selectMenuPage.getAllSelectedStandardMultiOptions();
        Assert.assertTrue(actualSelectedOptions.contains("Volvo"));
        Assert.assertTrue(actualSelectedOptions.contains("Opel"));

    }





}
