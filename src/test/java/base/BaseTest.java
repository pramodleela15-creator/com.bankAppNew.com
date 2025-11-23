package base;

import com.aventstack.extentreports.Status;
import factory.DriverFactory;
import io.qameta.allure.Attachment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.*;

public class BaseTest {

    protected Logger logger = LogManager.getLogger(BaseTest.class);

    @BeforeMethod
    public void setup() {
        DriverFactory.initDriver();
        logger.info("Driver initialized");
    }

    @AfterMethod
    public void teardown(ITestResult result) {

        if (!result.isSuccess()) {
            logger.error("Test Failed: " + result.getName());
            saveScreenshot();
        }

        DriverFactory.quitDriver();
        logger.info("Driver closed");
    }

    @Attachment(value = "Failure Screenshot", type = "image/png")
    public byte[] saveScreenshot() {
        return ((TakesScreenshot) DriverFactory.getDriver())
                .getScreenshotAs(OutputType.BYTES);
    }
}
