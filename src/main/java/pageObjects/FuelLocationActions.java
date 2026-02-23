package pageObjects;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.Location;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.Reporter;

import static utils.WaitUtils.waitForSeconds;

public class FuelLocationActions extends CommonActions {
    private static final Logger log = LoggerFactory.getLogger(FuelLocationActions.class);

    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private final Configuration config;

    PageManager pages = PageManager.getInstance();
    HomePage homePage = pages.getHomePage();
    UserProfile userProfile = new UserProfile();

    FuelLocationActions() {
        config = Configuration.getInstance().loadConfiguration();
    }

    public void setIOSGpsLocation(String lat, String lon) {
        iosDriver = DriverManager.getIOSdDriver();
        try {
            if (iosDriver == null) {
                throw new IllegalStateException("Driver is not initialized");
            }
            Reporter.writeLog("Set Location GPS Working.....");
            Location location = new Location(Double.parseDouble(lat), Double.parseDouble(lon), 0.0);
            iosDriver.setLocation(location);
        } catch (Exception e) {
            Reporter.writeLog("Set Location IOS GPS Not Working..... " + e.getMessage());
            log.error("Set Location IOS GPS Not Working.....", e);
        }

    }

    public void setAndroidGpsLocation(String lat, String lon) {
        androidDriver = DriverManager.getAndroidDriver();
        try {
            if (androidDriver == null) {
                throw new IllegalStateException("Driver is not initialized");
            }
            Reporter.writeLog("Set Location GPS Working.....");
            Location location = new Location(Double.parseDouble(lat), Double.parseDouble(lon), 0.0);
            androidDriver.setLocation(location);
        } catch (Exception e) {
            Reporter.writeLog("Set Location Android GPS Not Working..... " + e.getMessage());
            log.error("Set Location Android GPS Not Working.....", e);
        }

    }

    public void setGPSLocation(String latitude, String longitude) {
        try {
            Reporter.writeLog("App detected:" + config.getAppName());
            System.out.println("Platform: " + config.getPlatform());
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                Reporter.writeLog("Platform detected: ios");
                homePage.navigateToUserProfile();
                userProfile.clickPresentLocationTestlink();
                userProfile.setLatLon(latitude, longitude);
                waitForSeconds(10);
                userProfile.clickoncloseinuserprofile();
                setIOSGpsLocation(latitude, longitude);
            } else {
                setAndroidGpsLocation(latitude, longitude);
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
