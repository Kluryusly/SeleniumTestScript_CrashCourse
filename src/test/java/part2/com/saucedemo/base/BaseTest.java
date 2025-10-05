package part2.com.saucedemo.base;
import com.base.BasePage;
import com.saucedemo.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

//BASE TEST DESCRIPTION
///THIS FILE CONTAIN ALL BASE ELEMENTS OF A TEST SCRIPT
///BEFORE TEST + AFTER TEST STATEMENTS
///SETUP + TEARDOWN ONLY OPERATIONS!

public class BaseTest {
    protected WebDriver driver;
    protected BasePage basepage;
    protected LoginPage loginPage;
    private String url = "https://www.saucedemo.com";

    @BeforeClass
    public void setUp()
    {
       driver = new ChromeDriver();
       driver.get(url);
       driver.manage().window().maximize();
       basepage = new BasePage();
       //u wanna set a driver here
       basepage.setDriver(driver);
       loginPage = new LoginPage();

    }

    @AfterClass
    public void teardown()
    {
        driver.quit();
        //driver.close();
    }


}
