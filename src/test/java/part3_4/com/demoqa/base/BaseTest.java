package part3_4.com.demoqa.base;

import com.base.BasePage;
import com.demoqa.page.home.HomePage;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;

import static com.base.BasePage.delay;
import static utilities.Utilities.setUtilityDriver;

public class BaseTest {
    private WebDriver driver;
    protected BasePage basepage;
    protected HomePage homepage;
    private String demoqa_url = "https://demoqa.com/";

    @BeforeClass
    public void setUp()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        //driver.manage().timeouts().implicitlyWait();
        /// there are wait for pageload, script load and other type of implicit wait however unsafe....


        /// driver finds element, it will take implicit wait automatically, however it can be infinite duration until html fully load
        /// but implicit wait must have a duration because u cant wait infinity time if it never fully load.
        /// if we have set explicit wait before, do not mix up otw unknown behaviors


    }
    @BeforeMethod
    //that runs before every @test!~
    public void loadApplication()
    {
        driver.get(demoqa_url);
        basepage = new BasePage();
        basepage.setDriver(driver);
        /// after setting basepage driver setutilitydriver will auto select driver based on basepage... so no shit it works
        setUtilityDriver();
        /// =========================
        ///now everything makes sense...
        /// u start homepage...
        homepage = new HomePage();

    }
    @AfterMethod
    public void takeFailedResultScreenShot(ITestResult testResult) throws RuntimeException {
        if (ITestResult.FAILURE == testResult.getStatus())
        {
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            screenshot.getScreenshotAs(OutputType.FILE);
            File source = screenshot.getScreenshotAs(OutputType.FILE);
            /// TESTRESULT get name method from TestRailNG
            File destination = new File(System.getProperty("user.dir")+ "/resources/screenshots/success_screenshots/" + java.time.LocalDate.now() + "_" + testResult.getName() + ".png");
            destination.getParentFile().mkdirs();
            try {
                FileHandler.copy(source,destination);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            System.out.println("FAILURE TEST - screenshot Located at" + destination);

        }
        else if (ITestResult.SUCCESS == testResult.getStatus())
        {
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            screenshot.getScreenshotAs(OutputType.FILE);
            File source = screenshot.getScreenshotAs(OutputType.FILE);
            /// TESTRESULT get name method from TestRailNG
            File destination = new File(System.getProperty("user.dir")+ "/resources/screenshots/failure_screenshots/" + java.time.LocalDate.now() + testResult.getName() + ".png");
            destination.getParentFile().mkdirs();
            try {
                FileHandler.copy(source,destination);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            System.out.println("SUCCESS TEST - screenshot Located at" + destination);

        }


    }


    @AfterClass
    public void tearDown()
    {
        delay(3000);
        driver.quit();
    }

}
