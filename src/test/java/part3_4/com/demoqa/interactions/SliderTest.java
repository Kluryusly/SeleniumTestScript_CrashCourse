package part3_4.com.demoqa.interactions;

import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class SliderTest extends BaseTest {
    @Test
    public void testSliderResult()
    {
        int x = 190;
        int y = 0;
        var sliderpage = homepage.gotoWidget().clickSlider();
        sliderpage.moveSlider(x,y);
    }

}
