package part3_4.com.demoqa.interactions;

import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class KeyboardTest extends BaseTest {
    @Test
    public void testApplicationUsingKeyboard()
    {
       var textBoxPage =  homepage.goToElements().clickTextBox();
       textBoxPage.setFullName("Alll");
       textBoxPage.setEmail("adwadawd@gmail.com");
       textBoxPage.setCurrentAddress("12312312");
       textBoxPage.setCurrentAddress("Dallas, Texas");


    }



}
