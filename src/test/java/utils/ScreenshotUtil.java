package utils;

import factory.DriverFactory;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;

public class ScreenshotUtil {

    public static String captureScreenshot(String testName) {
        try {
            // Take screenshot as file
            File src = ((TakesScreenshot) DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.FILE);

            // Create screenshot folder path
            String screenshotDir = System.getProperty("user.dir") + "/reports/screenshots";

            // Create folder if missing
            File folder = new File(screenshotDir);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Final screenshot path
            String dest = screenshotDir + "/" + testName + ".png";

            FileUtils.copyFile(src, new File(dest));

            return dest;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
