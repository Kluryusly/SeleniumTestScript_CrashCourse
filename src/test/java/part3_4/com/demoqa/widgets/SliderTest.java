package part3_4.com.demoqa.widgets;

import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class SliderTest extends BaseTest {
    @Test
    public void testSliderResult()
    {
        var sliderPage = homepage.gotoWidget().clickSlider();
        sliderPage.moveSlider(10, 0 );
        String actualValue = sliderPage.getSlidervalue();
        String expectedValue = "95";
        Assert.assertEquals(actualValue,expectedValue, "95 is ok");
    }



}
