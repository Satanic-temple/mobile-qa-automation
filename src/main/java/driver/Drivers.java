package driver;

import config.Configuration;
import io.appium.java_client.AppiumClientConfig;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.*;
import org.openqa.selenium.remote.http.HttpClient;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.Reporter;

import java.net.URI;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import java.util.Objects;

import static driver.DriverManager.setIosDriver;
import static stepDefinitions.android.HookManager.LocationTag;
import static utils.WaitUtils.waitForSeconds;

public class Drivers {
    static final ThreadLocal<Configuration> config = new ThreadLocal<>();
    static final ThreadLocal<AppiumClientConfig> clientConfig = new ThreadLocal<>();

    public static void createAndroidDriver(String appName, String appPath, String deviceName, String appPackage, String appActivity, String uri, String bundleId) {
        try {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setDeviceName(deviceName);
            options.setCapability("newCommandTimeout", 200000); // 300 seconds
            //options.setApp(appPath);
            options.setAppPackage(appPackage);
            options.setAppActivity(appActivity);
            options.setCapability("noReset", false);
            options.setCapability("autoGrantPermissions", false);
            // 💡 This disables the device's location services
            options.setCapability("locationServicesEnabled", false);
            AndroidDriver driver = new AndroidDriver(new URI(uri).toURL(), options);
            DriverManager.setAndroidDriver(driver);
            acceptAndroidAllowPopup(driver);
            driver.activateApp(bundleId);
        } catch (Exception e) {
            Assert.fail("failed to launch android driver", e);
        }
    }

    public static void createIOSDriver(String appName, String appPath, String deviceName, String appPackage, String appActivity, String uri, String bundleId, String popupOption) {
        try {
            XCUITestOptions options = new XCUITestOptions();
            options.setDeviceName(deviceName);
            options.setCapability("newCommandTimeout", 600000); // 300 seconds
            options.setWdaLaunchTimeout(Duration.ofSeconds(20));
//            if(config.get().getPlatform().equalsIgnoreCase("ios") && LocationTag.equalsIgnoreCase("location")){
//                if(popupOption.equals("Allow While Using App")) {
//                    options.setCapability("permissions", "{\"" + bundleId + "\": {\"location\": \"always\"}}");
//                }else if(popupOption.equals("Allow Once")){
//                    options.setCapability("permissions", "{\"" + bundleId + "\": {\"location\": \"inuse\"}}");
//                }else{
//                    options.setCapability("permissions", "{\"" + bundleId + "\": {\"location\": \"never\"}}");
//                }
//            }
            options.setCapability("autoAcceptAlerts", true); // Automatically accepts alerts
//            options.setApp(appPath);
            options.setPlatformVersion("18.2");
            options.setPlatformName("iOS");
            options.setAutomationName("XCUITest");
            options.setBundleId(bundleId);
            options.setUdid("F84CDAA1-9318-442C-A81D-69F946B75DB3");
            options.setCapability("noReset", false);

            // For real device update below capabilities
//            options.setDeviceName("iPhone");
//            //options.setApp(System.getProperty("user.dir") +"/apps/realDeviceIos/SevenNowStage.app");
//            options.setPlatformVersion("18.4");
//            options.setUdid("00008120-000E4DC63412601E");
//            options.setBundleId(bundleId);
//            options.setCapability("xcodeOrgId","Akshay Lakhara (Personal Team)");
//            options.setCapability("appium:showXcodeLog", true);
//            options.setCapability("appium:xcodeSigningId", "iPhone Developer");
//            options.setCapability("appium:updatedWDABundleId", "com.alak3009.WebDriverAgentRunner");
//            options.setCapability("appium:agentPath", "/Users/alak3009/Documents/WebDriverAgent/WebDriverAgent.xcodeproj");
//            options.setCapability("appium:bootstrapPath", "/Users/alak3009/Documents/WebDriverAgent");
//            options.setCapability("appium:useNewWDA", false);
//            options.setCapability("newCommandTimeout", 600000);
//            options.setCapability("appium:logLevel", "debug");
//            options.setCapability("appium:wdaStartupRetries", 2);
//            options.setCapability("appium:noReset", false);  // Set to true to avoid reinstalling
//            options.setCapability("appium:autoAcceptAlerts", true);
//            options.setCapability("appium:dismissAlertButtonSelector", "**/XCUIElementTypeButton[`label == 'Don't Allow'`]");
//

            IOSDriver driver = new IOSDriver(new URI(uri).toURL(), options);

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            waitForSeconds(3);
            driver.activateApp(bundleId);
            setIosDriver(driver);
        } catch (Exception e) {
            Assert.fail("failed to launch IOS driver", e);
        }
    }

    public static void createDeviceFarmAndroidDriver(String uri,String appPackage)  {
        UiAutomator2Options options = new UiAutomator2Options();
        try {
            config.set(Configuration.getInstance().loadConfiguration());
            options.setCapability("appium:automationName", "UiAutomator2");
            options.setCapability("appium:report.disable", true);
            options.setCapability("appium:waitForAppScript", true);
            options.setCapability("appium:autoAcceptAlerts", true);
            options.setCapability("appium:autoGrantPermissions", true);
            options.setCapability("appium:appWaitPackage", config.get().getAppPackage());
            options.setCapability("appium:uiautomator2ServerLaunchTimeout", 50000);
            options.setCapability("appium:newCommandTimeout", 500000);
            AndroidDriver androidDriver = new AndroidDriver(new URL(uri+"/wd/hub"), options);
            androidDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
            DriverManager.setAndroidDriver(androidDriver);
        } catch (Exception e) {
            Assert.fail("failed to launch Android driver", e);
        }
    }

    public static void createDeviceFarmIOSDriver(String uri,String appPackage)  {
        XCUITestOptions options = new XCUITestOptions();
        try {
            config.set(Configuration.getInstance().loadConfiguration());
            options.setCapability("appium:automationName", "XCUITest");
            options.setCapability("appium:report.disable", true);
            options.setCapability("appium:waitForAppScript", true);
            options.setCapability("appium:autoAcceptAlerts", true);
            options.setCapability("appium:autoGrantPermissions", true);
            options.setCapability("platformName", "IOS");
            // options.setCapability("appium:appPackage", "com.7ElevenNow.uat.PhoenixiOS");
            options.setCapability("appium:appPackage",config.get().getAppPackage());
            options.setCapability("appium:XCUITestServerLaunchTimeout", 50000);
            options.setCapability("appium:newCommandTimeout", 500000);
            options.setCapability("appium:fullReset", false);
            IOSDriver driver = new IOSDriver(new URL(uri+"/wd/hub"), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
            waitForSeconds(3);
            setIosDriver(driver);
        } catch (Exception e) {
            Assert.fail("failed to launch IOS driver", e);
        }

    }

    public static void quitIosDriver() {
        try {
            if (DriverManager.getIOSdDriver() != null && DriverManager.getIOSdDriver().getSessionId() != null) {
                System.out.println("Quitting iOS Driver with Session ID: " + DriverManager.getIOSdDriver().getSessionId());
                DriverManager.getIOSdDriver().quit();
                DriverManager.unloadIosDriver();
            } else {
                System.out.println("No active iOS Driver session to quit.");
            }
        } catch (Exception e) {
            System.err.println("Error while quitting iOS Driver: " + e.getMessage());
        }
    }

    public static void quitAndroidDriver() {
        try {
            if (Objects.nonNull(DriverManager.getAndroidDriver())) {
                DriverManager.getAndroidDriver().quit();
                DriverManager.unloadAndroid();
            }
        } catch (Exception e) {
            System.err.println("failed to quit android driver with exception : " + e.getMessage());
        }
    }

    public static void acceptAndroidAllowPopup(AndroidDriver driver) {
        Configuration config;
        config = Configuration.getInstance().loadConfiguration();
        // WebDriverWait wait = new WebDriverWait(DriverManager.getAndroidDriver(),Duration.ofSeconds(10));
        //List<WebElement> allow=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]")));

        List<WebElement> allow=driver.findElements(By.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]"));
        if(!allow.isEmpty())
        {
            if(config.getAppName().equalsIgnoreCase("7Now")){
                allow.get(0).click();
            }
           else{
                allow.get(0).click();
                waitForSeconds(1);
               List<WebElement> allow2 = driver.findElements(By.xpath("//android.widget.Button[@text='Allow']"));
               if(!allow2.isEmpty()){
                   allow2.get(0).click();
               }
           }
        }
    }

    /**
     * Handles the iOS location permission popup by dismissing the alert if it is present.
     * @param driver The IOSDriver instance used to interact with the app.
     */
    public static void acceptIOSAllowPopup(IOSDriver driver) {
        try {
            // Check if an alert is present (iOS location popup)
            if (isAlertPresent(driver)) {
                Alert alert = driver.switchTo().alert();
                alert.dismiss(); // Dismiss the alert (use alert.accept() if you want to allow)
            }
        } catch (NoAlertPresentException e) {
            // Alert not found or already handled
            System.out.println("Location popup already handled or not found.");
        } catch (Exception e) {
            // Catch-all for any other unexpected issues during popup handling
            System.err.println("Unexpected error while handling iOS popup: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static boolean handleLocationPopupIfPresent(IOSDriver driver) {
        try {
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            System.out.println("Alert detected with text: " + alertText);

            // You can customize this check based on actual iOS alert text on your app
            if (alertText != null && alertText.toLowerCase().contains("use your location")) {
                // Location popup detected
                alert.accept(); // or dismiss() based on your test logic
                System.out.println("Location popup handled.");
                return true;
            } else {
                System.out.println("Non-location alert detected. Skipping...");
                return false;
            }

        } catch (NoAlertPresentException e) {
            // No alert found
            return false;
        } catch (Exception e) {
            System.err.println("Error handling location popup: " + e.getMessage());
            return false;
        }
    }

    public static boolean isAlertPresent(IOSDriver driver) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); // short wait
            wait.until(ExpectedConditions.alertIsPresent());
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
    public static void createBSAndroidDriver(boolean flag) {
        final ThreadLocal<AndroidDriver> driver = new ThreadLocal<>();
        int MAX_RETRIES = 2;
        int attempts = 0;
        UiAutomator2Options options = null;
        try {
            options = new UiAutomator2Options();
            options.setCapability("newCommandTimeout", 300);
            options.setCapability("geoLocation","US");
            options.setCapability("locale","US");
            options.setCapability("language","US");
            options.setCapability("appium:disableIdLocatorAutocompletion", true);
            String buildname=System.getenv("CUCUMBER_TAGS");
            String buildIdentifier=System.getenv("CI_JOB_ID");
            if (buildname==null || buildname.isEmpty()) {
                System.out.println("Continuing with by default build name");
            }else {
                options.setCapability("buildName",buildname.replace("@","")+ " CI #"+buildIdentifier);
            }

            HttpClient.Factory factory = new CustomHttpClientFactory();
            AppiumClientConfig clientConfig = AppiumClientConfig.defaultConfig().baseUrl(new URL("http://swetha_7T3ljV:1xWHGMYfHuh7myydxDgi@hub.browserstack.com/wd/hub"))
                    // Set connection timeout (time to establish the connection)
                    .connectionTimeout(Duration.ofSeconds(180))
                    // Set read timeout (time to wait for data after connection is established)
                    .readTimeout(Duration.ofSeconds(300)); // Example: 300 seconds
            driver.set(new AndroidDriver(new URL("http://swetha_7T3ljV:1xWHGMYfHuh7myydxDgi@hub.browserstack.com/wd/hub"),factory, options));

            driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            acceptAndroidAllowPopup(driver.get());
            DriverManager.setAndroidDriver(driver.get());
        } catch (Exception e) {
            while(driver.get() == null && attempts < MAX_RETRIES) {
                try {
                    driver.set(new AndroidDriver(clientConfig.get(), options));
                    System.out.println("Driver Initialized Successfully After Retry");
                    DriverManager.setAndroidDriver(driver.get());
                } catch (Exception retryDriver) {
                    attempts++;
                    System.err.println("Driver initialization failed. Attempt " + attempts + " of " + MAX_RETRIES);
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
            if (driver.get() == null) {
                throw new RuntimeException("Failed to initialize Appium driver after " + MAX_RETRIES + " attempts.");
            }
        }
    }

    public static void createBSIOSDriver(String popupOption) {
        final ThreadLocal<IOSDriver> driver = new ThreadLocal<>();
        int MAX_RETRIES = 2;
        int attempts = 0;
        XCUITestOptions options = null;
        try {
            options = new XCUITestOptions();
            options.setCapability("newCommandTimeout", 500); // 300 seconds
            options.setWdaLaunchTimeout(Duration.ofSeconds(20));
            options.setCapability("geoLocation","en_US");
            options.setCapability("locale","en_US");
            options.setCapability("language","en_US");
            try {
                if (LocationTag!=null ) {
                    if (LocationTag.equalsIgnoreCase("USAlocation")) {
                        options.setCapability("browserstack.timezone", "Chicago");
                        options.setCapability("browserstack.gpsLocation", "39.17535136680418,-76.64784584492185");
                    } else if (LocationTag.equalsIgnoreCase("CANlocation")) {
                        options.setCapability("browserstack.timezone", "Vancouver");
                        options.setCapability("browserstack.gpsLocation", "49.2106293,-123.0920701");
                    }else if (LocationTag.equalsIgnoreCase("StoreLocator")) {
                        options.setCapability("browserstack.timezone", "Chicago");
                        options.setCapability("browserstack.gpsLocation", "39.17535136680418,-76.64784584492185");
                    } else if (LocationTag.equalsIgnoreCase("DealsAndRewards")) {
                        options.setCapability("browserstack.timezone", "Chicago");
                        options.setCapability("browserstack.gpsLocation", "40.7358601,-74.0566564");
                    }else if (LocationTag.equalsIgnoreCase("DealsAndRewardsSpeedway")) {
                        options.setCapability("browserstack.timezone", "Vancouver");
                        options.setCapability("browserstack.gpsLocation", "42.308231,-83.01641529999999");
                    }else if (LocationTag.equalsIgnoreCase("DealsAndRewardsCA")) {
                        options.setCapability("browserstack.timezone", "Vancouver");
                        options.setCapability("browserstack.gpsLocation", "53.6037048,-113.5422232");
                    }else if (LocationTag.equalsIgnoreCase("sparkleLocation")) {
                        options.setCapability("browserstack.timezone", "Chicago");
                        options.setCapability("browserstack.gpsLocation", "32.92002, -96.99430");
                    } else if (LocationTag.equalsIgnoreCase("Fuel")||LocationTag.equalsIgnoreCase("FuelSpeedWay")) {
                        options.setCapability("geoLocation","US-TX");
                        options.setCapability("browserstack.timezone", "Chicago");
                        options.setCapability("browserstack.gpsLocation", "32.92001,-96.99454");
                    }
                }
            }
            catch (Exception e) {
                System.err.println("error in code" );
                e.printStackTrace();
                throw e;
            }

            String buildname=System.getenv("CUCUMBER_TAGS");
            String buildIdentifier=System.getenv("CI_JOB_ID");
            if (buildname==null || buildname.isEmpty()) {
                System.out.println("Continuing with by default build name");
            }else {
                options.setCapability("buildName",buildname.replace("@","")+ " CI #"+buildIdentifier);
            }

            HttpClient.Factory factory = new CustomHttpClientFactory();

            // 💡 This disables the device's location services
//            options.setCapability("locationServicesEnabled", false);
            // options.setApp(appPath);
            clientConfig.set(AppiumClientConfig.defaultConfig().baseUrl(new URL("http://swetha_7T3ljV:1xWHGMYfHuh7myydxDgi@hub.browserstack.com/wd/hub"))
                    // Set connection timeout (time to establish the connection)
                    .connectionTimeout(Duration.ofSeconds(180))
                    // Set read timeout (time to wait for data after connection is established)
                    .readTimeout(Duration.ofSeconds(300))); // Example: 300 seconds
            driver.set(new IOSDriver(new URL("http://swetha_7T3ljV:1xWHGMYfHuh7myydxDgi@hub.browserstack.com/wd/hub"),factory,options));
            waitForSeconds(2);
            DriverManager.setIosDriver(driver.get());
            driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

            if(config.get().getPlatform().equalsIgnoreCase("ios") && (LocationTag.equalsIgnoreCase("location") || LocationTag.equalsIgnoreCase("PLPLocation"))){
                String bundleId = "com.sevennowuat.PhoenixiOS";
                if(popupOption.equals("Allow While Using App")) {
                    waitForSeconds(2);
                    options.setCapability("permissions", "{\"" + bundleId + "\": {\"location\": \"always\"}}");
                }else if(popupOption.equals("Allow Once")){
                    waitForSeconds(2);
                    options.setCapability("permissions", "{\"" + bundleId + "\": {\"location\": \"inuse\"}}");
                }else{
                    waitForSeconds(2);
                    options.setCapability("permissions", "{\"" + bundleId + "\": {\"location\": \"never\"}}");
                }
                Reporter.writeLog("Accepted option: " + popupOption);
            }

        } catch (Exception newDriver) {
            while(driver.get() == null && attempts < MAX_RETRIES) {
                try {
                    driver.set(new IOSDriver(clientConfig.get(), options));
                    System.out.println("Driver Initialized Successfully After Retry");
                    DriverManager.setIosDriver(driver.get());
                } catch (Exception retryDriver) {
                    attempts++;
                    System.err.println("Driver initialization failed. Attempt " + attempts + " of " + MAX_RETRIES);
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
            if (driver.get() == null) {
                throw new RuntimeException("Failed to initialize Appium driver after " + MAX_RETRIES + " attempts.");
            }
        }
    }
}

