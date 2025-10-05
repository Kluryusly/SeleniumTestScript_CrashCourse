package part2.com.saucedemo.tests.login;

import io.qameta.allure.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert.*;
import org.testng.annotations.Test;
import part2.com.saucedemo.base.BaseTest;

import static org.testng.Assert.assertFalse;

public class LoginTest extends BaseTest {


    @Test(priority = 1)
    @Description("This is to test if login is correct or erronous")
    public void testLoginErrorMessage() throws InterruptedException {
        loginPage.setUsername("standard_user");
        loginPage.setPassword("xyz333");
        loginPage.clickLoginButton();
        String actualMessage = loginPage.getErrorMessage();
        //Thread.sleep(2000);
        assertFalse(actualMessage.contains("Epic sadface"));
        /// good habit is to always use assertfalse~

    }



}
