package testUtils;

import java.io.IOException;
import org.testng.TestListenerAdapter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.ITestContext;

import org.testng.ITestListener;

import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;

import com.aventstack.extentreports.ExtentTest;

import com.aventstack.extentreports.Status;

import com.aventstack.extentreports.markuputils.Markup;

import io.appium.java_client.AppiumDriver;
import utils.AppiumUtils;

import static utils.Reporter.getScreenshotPath;


public class Listeners implements ITestListener {

    ExtentTest test;

    ExtentReports extent = ExtentManager.getReporterObject();

    AppiumDriver driver;

    private static final Logger logger = LogManager.getLogger(Listeners.class);

    @Override

    public void onTestStart(ITestResult result) {

        test = extent.createTest(result.getMethod().getMethodName());
        //logger.info(result.getMethod().getMethodName() + " ======started");

    }
    public static  void logInfo(String message) {
        // test.info(message);
    }


    @Override

    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, "Test Passed");
        logger.info(result.getMethod().getMethodName() + " =====passed");


    }

    @Override

    public void onTestFailure(ITestResult result) {

        logger.error(result.getMethod().getMethodName() + " failed");
//screenshot code

        test.fail(result.getThrowable());

        try {

            driver = (AppiumDriver) result.getTestClass().getRealClass().getField("driver")

                    .get(result.getInstance());

        } catch (Exception e1) {

// TODO Auto-generated catch block

            e1.printStackTrace();

        }

        try {

            test.addScreenCaptureFromPath(getScreenshotPath(result.getMethod().getMethodName(), driver),
                    result.getMethod().getMethodName());

        } catch (IOException e) {

// TODO Auto-generated catch block

            e.printStackTrace();

        }

    }

    @Override

    public void onTestSkipped(ITestResult result) {

        logger.warn("Test skipped: " + result.getThrowable());

    }

    @Override

    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

// TODO Auto-generated method stub

    }

    @Override

    public void onStart(ITestContext context) {

// TODO Auto-generated method stub

    }

    @Override

    public void onFinish(ITestContext context) {

        int passedTests = context.getPassedTests().size();
        int failedTest = context.getFailedTests().size();
        int skippedTest = context.getSkippedTests().size();

        ExtentManager.getReporterObject().createTest("Test Execution Summary").info("Passed: " + passedTests)
                .info("Failed: " + failedTest).info("Skipped: " + skippedTest);

        extent.flush();

    }

//

}