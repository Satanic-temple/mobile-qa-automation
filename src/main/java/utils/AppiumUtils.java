package utils;

import java.io.File;

import config.ConfigReader;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

public class AppiumUtils {

    private static AppiumDriverLocalService service = null;
    private static AppiumUtils appiumUtils;
    private static Logger LOG = LoggerFactory.getLogger(AppiumUtils.class);

    private AppiumUtils() {
    }

    public static void startAppiumService() {
        if (appiumUtils == null) {
            appiumUtils = new AppiumUtils();
        }
        appiumUtils.startAppiumServer();
    }

    private void startAppiumServer() {
        // automatically starts appium server
        if (service == null) {
            try {
                service = new AppiumServiceBuilder()
                        .withAppiumJS(new File(ConfigReader.getConfigProperty("main.js.path")))
                        .withIPAddress(ConfigReader.getConfigProperty("ip.address"))
                        .usingPort(Integer.parseInt(ConfigReader.getConfigProperty("port"))).build();
                service.start();
                LOG.info("Appium Server started");
            } catch (Exception e) {
                LOG.error(e.getMessage(), e);
                Assert.fail("Could not start appium server", e);
            }
        }

    }

    public static void stopAppiumService() {
        try {
            if (service != null) {
                System.out.print("Stopping appium server.........");
                service.stop();
            }
        } catch (Exception e) {
            LOG.error("appium service stop failed with exception, {}", e.getMessage(), e);
        }
    }

}