package part3_4.com.demoqa.element;

import com.demoqa.page.element.LinksPage;
import static org.testng.Assert.*;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class LinkTest extends BaseTest {
    @Test
    public void testlink()
    {
        LinksPage linksPage = homepage.goToElements().clickLinkPage();
        linksPage.clickBadRequestLink();
        String actualResponse = linksPage.getresponse();
        assertFalse(actualResponse.contains("400") && actualResponse.contains("Bad Request"), "actual response"+actualResponse);

    }
}
