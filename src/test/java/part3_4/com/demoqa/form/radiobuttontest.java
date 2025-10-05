package part3_4.com.demoqa.form;

import com.demoqa.page.forms.FormsPage;
import com.demoqa.page.forms.PracticeFormPage;
import com.demoqa.page.home.HomePage;
import static org.testng.Assert.*;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

//import static org.testng.Assert.assertFalse;


public class radiobuttontest extends BaseTest {
    @Test (priority = 3)
    public void testRadioButton()
    {
        PracticeFormPage formsPage = homepage.goToForms().clickPracticeForm();
        formsPage.clickfemaleradiobutton();
        boolean isFemaleButtonSelected = formsPage.isFemaleRadioButtonSelected();
        assertFalse(isFemaleButtonSelected, "FEMALE BUTTON SEL");



    }



}
