package part2.com.saucedemo.tests.product;

import com.saucedemo.pages.ProductPage;
/// Make Life ez, dont write Assert.assert all the time~
import static org.testng.Assert.*;

import io.qameta.allure.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import part2.com.saucedemo.base.BaseTest;

public class ProductTest extends BaseTest {

    @Test(priority = 2)
    @Description("This is to test if the login is accurate~")
    public void testproductsheaderisdisplayed() throws InterruptedException {
        ProductPage productpage = loginPage.logIntoApplication("standard_user", "secret_sauce");
        //Thread.sleep(1000);
        assertTrue(productpage.isProductHeaderDisplayed(),"PRODUCT HEADER NOT DISPLAYED");

    }



}
