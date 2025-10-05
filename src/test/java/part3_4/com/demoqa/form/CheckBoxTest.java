package part3_4.com.demoqa.form;

import com.demoqa.page.forms.FormsPage;
import com.demoqa.page.forms.PracticeFormPage;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;
import static org.testng.Assert.*;


import java.text.Normalizer;

public class CheckBoxTest extends BaseTest {

    @Test
    public void testcheckbox()
    {
        /// u either do the following which means an instance of formpage (kind of like brand new object that can be there and called one or u can use var to infer the instance objects, like where in tree it is situated...)
        ///PracticeFormPage formpage = homepage.goToForms().clickPracticeForm();
        PracticeFormPage formpage = homepage.goToForms().clickPracticeForm();
        formpage.clickfemaleradiobutton();
        formpage.clicktosporthobbycheckbox();
        formpage.clickReadingButton();
        formpage.clickMusicCheckBox();
        formpage.unclickReadingButton();

        boolean isreadingcheckboxselectedfromformpage = formpage.isReadingSelected();
        assertTrue(isreadingcheckboxselectedfromformpage, "Reading checkbox is selected");

    }
}
