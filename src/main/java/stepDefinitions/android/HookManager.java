package stepDefinitions.android;

import APIUtils.AuthApiHandler;
import APIUtils.BackOfficeAPIHandler;
import APIUtils.HeaderUtils;
import config.ConfigReader;
import config.Configuration;
import driver.Drivers;
import enums.APPS;
import enums.PLATFORMS;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.restassured.response.Response;
import org.openqa.selenium.*;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import driver.DriverManager;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import utils.*;

import java.io.IOException;
import java.net.URISyntaxException;
import java.time.Instant;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;


public class HookManager {

    private final Logger log = LoggerFactory.getLogger(HookManager.class);
    static final ThreadLocal<Configuration> config = new ThreadLocal<>();
    public static String LocationTag;
    private IOSDriver iosDriver;
    private AndroidDriver androidDriver;
    WebDriver driver;
    //Scenario scenario;
    private static final ThreadLocal<Scenario> scenario = new ThreadLocal<>();
    private static final ThreadLocal<SoftAssert> softAssert = new ThreadLocal<>();

    // --- Keep Alive Mechanism ---
    AtomicBoolean isMainThreadRunning = new AtomicBoolean(true);
    ScheduledExecutorService keepAliveExecutor;
    private static boolean beforeExecuted = false;
    private static boolean afterExecuted = false;
    private static boolean storeScenariosExecuted = false;
    private static final String STORE_ID = "26369";


    @Before
    public void before(Scenario scenario) throws URISyntaxException, IOException, InterruptedException {
        System.out.println("Thread Timestamp: "+Thread.currentThread().getName()+ Instant.now());
        beforeEachScenarioSetProductAndStore(scenario);
        setScenario(scenario);
        softAssert.set(new SoftAssert());
        ConfigReader.setAppNameProperty(getAppName());
        Reporter.writeLog("started ->" + scenario.getName());
        config.set(Configuration.getInstance().loadConfiguration());

        String locationPopup;
        Collection<String> tags = scenario.getSourceTagNames();

        if (scenario.getSourceTagNames().contains("@location")) {
            LocationTag = "location";
        } else if (scenario.getSourceTagNames().contains("@Walletlocation")) {
            LocationTag = "Walletlocation";
        } else if (scenario.getSourceTagNames().contains("@DIGIX-T3323-canadalocation") || scenario.getSourceTagNames().contains("@DIGIX-T3315-canadalocation") || scenario.getSourceTagNames().contains("@DIGIX-T3325-canadalocation") || scenario.getSourceTagNames().contains("@DIGIX-T3417-canadalocation") || scenario.getSourceTagNames().contains("@DIGIX-T3410-canadalocation") || scenario.getSourceTagNames().contains("@DIGIX-T3350-canadalocation") || scenario.getSourceTagNames().contains("@DIGIX-T3321-canadalocation") || scenario.getSourceTagNames().contains("@DIGIX-T3322-canadalocation")) {
            LocationTag = "CANlocation";
        }
        else if (scenario.getSourceTagNames().contains("@DIGIX-T3324-uslocation") || scenario.getSourceTagNames().contains("@DIGIX-T3412-uslocation") || scenario.getSourceTagNames().contains("@DIGIX-T3328-uslocation ") || scenario.getSourceTagNames().contains("@DIGIX-T3424-uslocation") || scenario.getSourceTagNames().contains("@DIGIX-T3411")) {
            LocationTag = "USAlocation";
        }
        else if (scenario.getSourceTagNames().contains("@DIGIX-T3352-sparkleLocUS") || scenario.getSourceTagNames().contains("@DIGIX-T3353-sparkleLocUS")) {
            LocationTag = "sparkleLocation";
        }
        else if (scenario.getSourceTagNames().contains("@PLPLocation")) {
            LocationTag = "PLPLocation";
        }else if (scenario.getSourceTagNames().contains("@DIGIX-T2773") || scenario.getSourceTagNames().contains("@DIGIX-T2461") || scenario.getSourceTagNames().contains("@DIGIX-T2904") || scenario.getSourceTagNames().contains("@DIGIX-T2464") || scenario.getSourceTagNames().contains("@DIGIX-T3477") || scenario.getSourceTagNames().contains("@DIGIX-T3365") || scenario.getSourceTagNames().contains("DIGIX-T3470")||scenario.getSourceTagNames().contains("DIGIX-T3864") || scenario.getSourceTagNames().contains("@StoreLocator")) {
            LocationTag = "StoreLocator";
        }else if (scenario.getSourceTagNames().contains("@DIGIX-T3855") || scenario.getSourceTagNames().contains("DIGIX-T3356") || scenario.getSourceTagNames().contains("@DealsAndRewards")) {
            LocationTag = "DealsAndRewards";
        }else if (scenario.getSourceTagNames().contains("@DIGIX-T3469") || scenario.getSourceTagNames().contains("@DealsAndRewardsSpeedway")) {
            LocationTag = "DealsAndRewardsSpeedway";
        }else if (scenario.getSourceTagNames().contains("DIGIX-T3355") || scenario.getSourceTagNames().contains("@DealsAndRewardsCA")) {
            LocationTag = "DealsAndRewardsCA";
        }
        else if ( scenario.getSourceTagNames().contains("@Barcode")) {
            LocationTag = "Barcode";
        }
        else if(scenario.getSourceTagNames().contains("@Barcode") && scenario.getSourceTagNames().contains("@DIGIX-T3505") )
        {
            LocationTag="BarcodeDiff";
        }

        else if ( scenario.getSourceTagNames().contains("@DIGIX-T3354") || scenario.getSourceTagNames().contains("@BarcodeCanada")){
            LocationTag = "CanadaHomeScreen";
        }
        else if(scenario.getSourceTagNames().contains("@Fuel") || scenario.getSourceTagNames().contains("@FuelSpeedWay") || scenario.getSourceTagNames().contains("@FuelFinserv") )
        {
            LocationTag="Fuel";
        }
        else{

        }

        if (tags.stream().anyMatch(tag -> tag.contains("allowOnce"))) {
            locationPopup = "Allow Once";
        } else if (tags.stream().anyMatch(tag -> tag.contains("allowWhileUsingApp"))) {
            locationPopup = "Allow While Using App";
        } else {
            locationPopup = "Don't Allow";
        }
        Reporter.writeLog("Location Popup option selected: \"" + locationPopup + "\"");
//        revokeLocationPermission(scenario);

        // Initialise Driver
        if (config.get().getPlatform().equalsIgnoreCase(PLATFORMS.ANDROID.name())) {
            if (config.get().getDeviceFarm().equalsIgnoreCase("true")) {
                Drivers.createDeviceFarmAndroidDriver(config.get().getUri(), config.get().getAppPackage());
            } else if (config.get().getBrowserStack().equalsIgnoreCase("true")) {
                Drivers.createBSAndroidDriver(false);
            } else {
                Drivers.createAndroidDriver(config.get().getAppName(), config.get().getAppPath(), config.get().getDeviceName(), config.get().getAppPackage(), config.get().getAppActivity(), config.get().getUri(), config.get().getBundleId());
            }
        } else if (config.get().getPlatform().equalsIgnoreCase(PLATFORMS.IOS.name())) {
            Thread.sleep(500);
            if (config.get().getDeviceFarm().equalsIgnoreCase("true")) {
                Drivers.createDeviceFarmIOSDriver(config.get().getUri(), config.get().getAppPackage());
            } else if (config.get().getBrowserStack().equalsIgnoreCase("true")) {
                Drivers.createBSIOSDriver(locationPopup);
            } else {
                Drivers.createIOSDriver(config.get().getAppName(), config.get().getAppPath(), config.get().getDeviceName(), config.get().getAppPackage(), config.get().getAppActivity(), config.get().getUri(), config.get().getBundleId(), locationPopup);
            }
        } else {
            Assert.fail("Unsupported platform: " + config.get().getPlatform());
        }

        // ---- Start Keep Alive AsyncTask ----
        if (config.get().getBrowserStack().equalsIgnoreCase("true")) {
            startKeepAliveTask();
        }
    }


    @After
    public void after(Scenario scenario) {
        AssertionError softAssertionError = null;
        String sessionId = null;
        try {
            log.info("Scenario Finished: {}, Thread ID: {}", scenario.getName(), Thread.currentThread().getId());

            SoftAssert sa = softAssert.get();
            if (sa != null) {
                try {
                    sa.assertAll();
                } catch (AssertionError e) {
                    softAssertionError = e;
                }
            }

            if (!scenario.getName().contains("API-")) {
                if (scenario.isFailed() || softAssertionError != null) {
                    if (DriverManager.getAndroidDriver() != null) {
                        byte[] screenshot = ((TakesScreenshot) DriverManager.getAndroidDriver()).getScreenshotAs(OutputType.BYTES);
                        scenario.attach(screenshot, "image/png", "Failure Screenshot");
                    }
                    if (DriverManager.getIOSdDriver() != null) {
                        byte[] screenshot = ((TakesScreenshot) DriverManager.getIOSdDriver()).getScreenshotAs(OutputType.BYTES);
                        scenario.attach(screenshot, "image/png", "Failure Screenshot");
                    }
                    log.info("Scenario failed: {}", scenario.getName());
                }
            }

            if (config.get().getPlatform().equalsIgnoreCase("ios") && DriverManager.getIOSdDriver() != null) {
                sessionId = DriverManager.getIOSdDriver().getSessionId().toString();
            } else if (config.get().getPlatform().equalsIgnoreCase("android") && DriverManager.getAndroidDriver() != null) {
                sessionId = DriverManager.getAndroidDriver().getSessionId().toString();
            }
            // ---- CRITICAL: Mark test status on BrowserStack BEFORE quitting driver ----
//            if (config.get().getBrowserStack().equalsIgnoreCase("true")) {
//                markBrowserStackSessionStatus(scenario);
//            }


            RunTimeData.clearData();
            // ---- Stop keep-alive before quitting driver ----
            stopKeepAliveTask();


            if (config.get().getPlatform().equalsIgnoreCase("android")) {
                Drivers.quitAndroidDriver();
            } else if (config.get().getPlatform().equalsIgnoreCase("ios")) {
                Drivers.quitIosDriver();
            }
            log.info("Scenario Finished: {}", scenario.getName());
            String testCaseKey = scenario.getSourceTagNames().stream().filter(tag -> tag.startsWith("@DIGIX-")).findFirst().orElse(null);
            if (testCaseKey != null && sessionId != null) {
                testCaseKey = testCaseKey.substring(1); // remove '@'
                // Extract just the DIGIX-T#### part, ignore everything else
                // e.g., DIGIX-T1809Actual -> DIGIX-T1809, SomeDIGIX-T1809Other -> DIGIX-T1809
                java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("DIGIX-T\\d{4}");
                java.util.regex.Matcher matcher = pattern.matcher(testCaseKey);
                if (matcher.find()) {
                    testCaseKey = matcher.group();
                }
                try {
                    BrowserStackSessionDetails sessionDetails = BrowserStackUtils.getSessionDetails(sessionId, "swetha_7T3ljV", "1xWHGMYfHuh7myydxDgi");
                    String comment = String.format("App: %s\nBrowser URL: %s",
                            sessionDetails.getAppFilename(),
                            sessionDetails.getBrowserUrl());

                    ZephyrUpdater.addResult(testCaseKey, sessionDetails.getStatus(), comment, sessionDetails);
                } catch (Exception e) {
                    System.err.println("Failed to get BrowserStack status for session: " + sessionId);
                    e.printStackTrace();
                }
            }

        } catch(Exception e){
            System.out.println(e.getMessage());
        }finally{
            if (config.get().getPlatform().equalsIgnoreCase("android")) {
                Drivers.quitAndroidDriver();
            } else if (config.get().getPlatform().equalsIgnoreCase("ios")) {
                Drivers.quitIosDriver();
            }
            HeaderUtils.clearThreadHeaders();
            AuthApiHandler.clear();
            softAssert.remove();
        }

        if (softAssertionError != null) {
            throw softAssertionError;
        }
    }
    /**
     * Marks the BrowserStack session status as passed or failed.
     * This MUST be called BEFORE driver.quit() to ensure BrowserStack receives the test result.
     * Without this, tests remain in "Pending" state on BrowserStack dashboard.
     */
    private void markBrowserStackSessionStatus(Scenario scenario) {
        try {
            WebDriver currentDriver = null;
            if (config.get().getPlatform().equalsIgnoreCase("android") && DriverManager.getAndroidDriver() != null) {
                currentDriver = DriverManager.getAndroidDriver();
            } else if (config.get().getPlatform().equalsIgnoreCase("ios") && DriverManager.getIOSdDriver() != null) {
                currentDriver = DriverManager.getIOSdDriver();
            }

            if (currentDriver == null) {
                log.warn("Cannot mark BrowserStack status - driver is null");
                return;
            }

            String status = scenario.isFailed() ? "failed" : "passed";
            String reason = scenario.getName();
            if (scenario.isFailed()) {
                reason = "Test failed: " + scenario.getName();
            }

            // Escape special characters in reason for JSON
            reason = reason.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", " ").replace("\r", "");

            String script = String.format(
                    "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\": \"%s\", \"reason\": \"%s\"}}",
                    status, reason
            );

            ((JavascriptExecutor) currentDriver).executeScript(script);
            log.info("BrowserStack session marked as: {} for scenario: {}", status, scenario.getName());
            System.out.println("[BrowserStack] Session marked as: " + status + " for scenario: " + scenario.getName());

        } catch (Exception e) {
            log.error("Failed to mark BrowserStack session status: {}", e.getMessage());
            System.err.println("[BrowserStack] Failed to mark session status: " + e.getMessage());
        }
    }

    public static void setScenario(Scenario scenario) {
        HookManager.scenario.set(scenario);
    }

    public static Scenario getScenario() {
        return HookManager.scenario.get();
    }

    public static SoftAssert getSoftAssert() {
        SoftAssert sa = softAssert.get();
        if (sa == null) {
            sa = new SoftAssert();
            softAssert.set(sa);
        }
        return sa;
    }

    public static void softAssertTrue(boolean condition, String message) {
        StackTraceElement caller = Thread.currentThread().getStackTrace()[2];
        String location = caller.getClassName() + "." + caller.getMethodName() + "(" + caller.getFileName() + ":" + caller.getLineNumber() + ")";
        getSoftAssert().assertTrue(condition, message + "  [at " + location + "]");
    }

    public static void softAssertEquals(Object actual, Object expected, String message) {
        StackTraceElement caller = Thread.currentThread().getStackTrace()[2];
        String location = caller.getClassName() + "." + caller.getMethodName() + "(" + caller.getFileName() + ":" + caller.getLineNumber() + ")";
        getSoftAssert().assertEquals(actual, expected, message + "  [at " + location + "]");
    }

    public static void softAssertFail(String message) {
        StackTraceElement caller = Thread.currentThread().getStackTrace()[2];
        String location = caller.getClassName() + "." + caller.getMethodName() + "(" + caller.getFileName() + ":" + caller.getLineNumber() + ")";
        getSoftAssert().fail(message + "  [at " + location + "]");
    }

    private String getAppName() {
        String appName = ConfigReader.getConfigProperty("test.app");
        for (String tag : scenario.get().getSourceTagNames()) {
            tag = tag.replace("@", "").trim();
            if (tag.equalsIgnoreCase(APPS.SEVEN_ELEVEN.getAppName())) {
                appName = APPS.SEVEN_ELEVEN.getAppName();
                break;
            } else if (tag.equalsIgnoreCase(APPS.STORE.getAppName())) {
                appName = APPS.STORE.getAppName();
                break;
            } else if (tag.equalsIgnoreCase(APPS.SEVEN_NOW.getAppName())) {
                appName = APPS.SEVEN_NOW.getAppName();
                break;
            } else {
                appName = ConfigReader.getConfigProperty("test.app");
            }
        }
        return appName;
    }
    public void beforeEachScenarioSetProductAndStore(Scenario scenario) throws IOException {
        ExcelUtils excelUtils= new ExcelUtils();
        Collection<String> tags = scenario.getSourceTagNames();
        // Find the tag that starts with @DIGIX- and extract the test case ID
        String testCaseID = tags.stream()
                .filter(tag -> tag.startsWith("@DIGIX-") || tag.startsWith("@CANOWV") || tag.startsWith("@MAX-"))
                .findFirst()
                .map(tag -> tag.replace("@", "")) // Remove '@' prefix
                .orElseThrow(() -> new RuntimeException("Test case ID not found in tags"));
        excelUtils.readProducts("TestData",testCaseID);
        ScenarioContext.setProducts(excelUtils.getProductNames());
        ScenarioContext.setStoreIds(excelUtils.getStoreIds());
        ScenarioContext.setOriginalPrices(excelUtils.getOriginalPrices());
        ScenarioContext.setLabel(excelUtils.getlabels());
        ScenarioContext.setQuantity(excelUtils.getQuantities());
        ScenarioContext.setDiscount(excelUtils.getDiscounts());
        ScenarioContext.setCartThreshold(excelUtils.getCartThresholds());
        ScenarioContext.setOfferedProduct(excelUtils.getOfferedProducts());
        ScenarioContext.setLimit(excelUtils.getLimits());
    }

    public void revokeLocationPermission(Scenario scenario) {
        try {
            Collection<String> tags = scenario.getSourceTagNames();
            if (tags.stream().anyMatch(tag -> tag.equals("@location"))) {
                String packageName = config.get().getAppPackage();
                // Revoke fine location permission
                Process revokeFine = Runtime.getRuntime().exec("adb shell pm revoke " + packageName + " android.permission.ACCESS_FINE_LOCATION");
                revokeFine.waitFor();

                // Revoke coarse location permission (optional)
                Process revokeCoarse = Runtime.getRuntime().exec("adb shell pm revoke " + packageName + " android.permission.ACCESS_COARSE_LOCATION");
                revokeCoarse.waitFor();

                System.out.println("Location permissions revoked via ADB.");
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    // ================= KEEP ALIVE LOGIC =================
    private void startKeepAliveTask() {

        if (config.get().getPlatform().equalsIgnoreCase(PLATFORMS.ANDROID.name())) {
            driver = DriverManager.getAndroidDriver();
        } else if (config.get().getPlatform().equalsIgnoreCase(PLATFORMS.IOS.name())) {
            driver = DriverManager.getIOSdDriver();
        } else {
            driver = null;
        }
        if (driver == null) return;

        isMainThreadRunning.set(true);
        keepAliveExecutor = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "keep-alive-thread");
            t.setDaemon(true);
            return t;
        });

        keepAliveExecutor.scheduleAtFixedRate(() -> {
            if (!isMainThreadRunning.get()) return;

            try {
                synchronized (driver) {
                    // Lightweight ping to keep BrowserStack session alive
                    ((JavascriptExecutor) driver).executeScript(
                            "browserstack_executor: {\"action\": \"annotate\", \"arguments\": {\"data\":\"keep-alive\", \"level\":\"info\"}}"
                    );
                    log.info("BrowserStack Keep-Alive ping successful.");
                    System.out.println("BrowserStack Keep-Alive ping successful.");
                }
            } catch (WebDriverException e) {
                System.out.println(e.getMessage());
                log.warn("Keep-alive ping failed: {}", e.getMessage());
                System.out.println("Keep-alive ping failed");
            } catch (Throwable t) {
                log.error("Unexpected error in keep-alive thread: {}", t.getMessage());
                System.out.println("Unexpected error in keep-alive thread");
            }
        }, 0, 5, TimeUnit.MINUTES); // every 30s
    }

    private void stopKeepAliveTask() {
        isMainThreadRunning.set(false);

        if (keepAliveExecutor == null || keepAliveExecutor.isShutdown()) {
            log.debug("Keep-alive executor already stopped or not initialized.");
            System.out.println("Keep-alive executor already stopped or not initialized.");
            return;
        }

        log.info("Stopping BrowserStack Keep-Alive thread...");
        System.out.println("Stopping BrowserStack Keep-Alive thread...");
        keepAliveExecutor.shutdown();

        try {
            if (!keepAliveExecutor.awaitTermination(3, TimeUnit.SECONDS)) {
                log.warn("Keep-alive thread didn’t terminate in time — forcing shutdown.");
                System.out.println("Keep-alive thread didn’t terminate in time — forcing shutdown.");
                keepAliveExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            log.warn("Keep-alive shutdown interrupted, forcing termination.");
            System.out.println("Keep-alive shutdown interrupted, forcing termination.");
            keepAliveExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        log.info("BrowserStack Keep-Alive thread stopped successfully.");
        System.out.println("BrowserStack Keep-Alive thread stopped successfully.");
    }

    @Before("@Fulfillment")
    public void beforeStoreFeature(Scenario scenario) {
        storeScenariosExecuted = true;
        if (!beforeExecuted) {
            System.out.println("Running BEFORE only ONCE for Store " + STORE_ID);
            beforeExecuted = true;
            BackOfficeAPIHandler.endShift(STORE_ID);
        }
    }

    @After("@Fulfillment")
    public void afterStoreFeature(Scenario scenario) {
        if (storeScenariosExecuted && !afterExecuted) {
            System.out.println("Running AFTER only ONCE for Store " + STORE_ID);
            afterExecuted = true;
            Response response = BackOfficeAPIHandler.endShift(STORE_ID);
            response.getBody().prettyPrint();
            System.out.println("response details"+response.asString());
            String businessDate = response.jsonPath().getString("businessDate");
            String storeId = response.jsonPath().getString("storeId");
            System.out.println("Business Date value ::" +businessDate +"  ,storeId value :: " +storeId );
        }
    }
}
