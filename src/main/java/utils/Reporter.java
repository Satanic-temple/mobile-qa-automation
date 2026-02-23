package utils;

import io.appium.java_client.AppiumDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import stepDefinitions.android.HookManager;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.io.IOException;

public class Reporter {
private static final Logger log = LoggerFactory.getLogger(Reporter.class);

    public static void writeLog(String logTxt) {
        log.info("Starting Scenario: {}", logTxt);
        HookManager.getScenario().log(logTxt);
    }

    public static String getScreenshotPath(String testCaseName, AppiumDriver driver) throws IOException {
        File source = driver.getScreenshotAs(OutputType.FILE);
       // String destinationFile = System.getProperty("user.dir") + File.separator + "reports" + File.separator + testCaseName + ".png";
        String destinationFile = System.getProperty("user.dir") + File.separator + "target/reports" + File.separator + testCaseName + ".png";
        FileUtils.copyFile(source, new File(destinationFile));
        return destinationFile;
    }
}
