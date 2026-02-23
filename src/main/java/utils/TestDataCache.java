package utils;

import config.Configuration;
import io.cucumber.java.Scenario;
import pageObjects.LoginPage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import static stepDefinitions.android.HookManager.getScenario;

public class TestDataCache {
    public static String mobileNumber;
    private static Configuration config;
    static Scenario scenario;
    private static ThreadLocal<Map<String, String>> cache = ThreadLocal.withInitial(HashMap::new);
    private static ThreadLocal<Map<String, Double>> doubleCache = ThreadLocal.withInitial(HashMap::new);
    private static ThreadLocal<Map<String, Integer>> intCache = ThreadLocal.withInitial(HashMap::new);
    private static ThreadLocal<Map<String, Map<String, String>>> mapCache = ThreadLocal.withInitial(HashMap::new);

    public static String getMobileNumber(){
        config = Configuration.getInstance().loadConfiguration();
        String platform=config.getPlatformName();


        // Get all tags from scenario
        scenario=getScenario();
        Collection<String> tags = scenario.getSourceTagNames();
        // Find the tag that starts with @DIGIX- or @MAX- and extract the test case ID
        String testCaseID = tags.stream()
                .filter(tag -> tag.startsWith("@DIGIX-") || tag.startsWith("@MAX-") || tag.startsWith("@CANOWV2-"))
                .findFirst()
                .map(tag -> tag.replace("@", "")) // Remove '@' prefix
                .orElseThrow(() -> new RuntimeException("Test case ID not found in tags"));
        System.out.println("Platform: " + platform);
        System.out.println("Test Case ID: " + testCaseID);
        TestDataCache.mobileNumber=ExcelUtils.readMobileNumber(testCaseID,platform);
        return mobileNumber;

    }

    public static void set(String key, String value) {
        cache.get().put(key, value);
    }

    public static String get(String key) {
        return cache.get().get(key);
    }

    public static void setDouble(String key, double value) {
        doubleCache.get().put(key, value);
    }

    public static Double getDouble(String key) {
        return doubleCache.get().get(key);
    }

    public static void setString(String key, String value) {
        cache.get().put(key, value);
    }

    public static String getString(String key) {
        return cache.get().get(key);
    }

    public static void setInt(String key, int value) {
        intCache.get().put(key, value);
    }

    public static Integer getInt(String key) {
        return intCache.get().get(key);
    }

    public static void clear() {
        cache.get().clear();
        doubleCache.get().clear();
        intCache.get().clear();
        mapCache.get().clear();
    }

}
