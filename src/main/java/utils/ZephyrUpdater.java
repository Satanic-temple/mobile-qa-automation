package utils;

import config.Configuration;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;

import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ZephyrUpdater {

    private static Configuration config;
    private static final Map<String, String> testResults = new ConcurrentHashMap<>();
    private static final Map<String, String> testComments = new ConcurrentHashMap<>();
    private static final Map<String, BrowserStackSessionDetails> testSessionDetails = new ConcurrentHashMap<>();

    public static void addResult(String testCaseKey, String status, String comment, BrowserStackSessionDetails sessionDetails) {
        config = Configuration.getInstance().loadConfiguration();
        testResults.put(testCaseKey, status);
        testComments.put(testCaseKey, comment);
        testSessionDetails.put(testCaseKey, sessionDetails);
        if ("true".equalsIgnoreCase(config.getUpdateTestCycle())) {
            ExcelUtils.writeResultsToExcel(testResults, testComments, config);
        }
    }

    public ZephyrUpdater() {
        config = Configuration.getInstance().loadConfiguration();
    }


    public static void updateAll() throws FileNotFoundException {
        updateTestCycleMetadata();
        updateZephyrFromResults(testResults);
    }

    public static void updateTestCycleMetadata() {
        config = Configuration.getInstance().loadConfiguration();
        boolean shouldUpdate = Boolean.parseBoolean(config.getUpdateTestCycle());
        String testCycleId = config.getTestCycleId();

        if (!shouldUpdate) {
            System.out.println("[Zephyr] Skipping test cycle update. UpdateTestCycle = false.");
            return;
        }

        if (testCycleId == null || testCycleId.trim().isEmpty()) {
            throw new IllegalArgumentException("[Zephyr] TestCycleId is required but missing in properties.");
        }

        try {
            System.out.println("[Zephyr] Proceeding to update test cycle metadata...");

            String name = "Automation Cycle Update - " + LocalDate.now();
            String description = "Test cycle updated based on BrowserStack test results.";
            String statusId = "2"; // e.g., 2 = Active

            ZonedDateTime now = ZonedDateTime.now().withNano(0);
            ZonedDateTime twoDaysLater = now.plusDays(2);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'");

            String startDate = formatter.format(now);
            String endDate = formatter.format(twoDaysLater);

            ZephyrScaleService.updateTestCycle(testCycleId, name, description, statusId, startDate, endDate);

        } catch (Exception e) {
            System.err.println("[Zephyr]  Failed to update test cycle metadata:");
            e.printStackTrace();
        }
    }

    public static void updateZephyrFromResults(Map<String, String> testResults) throws FileNotFoundException {
        boolean shouldUpdate = Boolean.parseBoolean(config.getUpdateTestCycle());
        // String testCycleId = config.getTestCycleId();
        String testCycleId = ZephyrCycleExcelReader.getCycleId();

        if (!shouldUpdate) {
            System.out.println("[Zephyr] Skipping Zephyr execution updates. UpdateTestCycle = false.");
            return;
        }

        if (testCycleId == null || testCycleId.trim().isEmpty()) {
            throw new IllegalArgumentException("[Zephyr] TestCycleId is required but missing in properties.");
        }

        try {
            System.out.println("[Zephyr] Updating executions in Zephyr...");

            for (Map.Entry<String, String> entry : testResults.entrySet()) {
                String testCaseKey = entry.getKey();
                String status = entry.getValue();
                String comment = testComments.getOrDefault(testCaseKey, "");

                // Fetch BrowserStack session details
                BrowserStackSessionDetails sessionDetails = testSessionDetails.get(testCaseKey);
                String os = sessionDetails != null ? sessionDetails.getOS() : "N/A";
                String os_version = sessionDetails != null ? sessionDetails.getOs_version() : "N/A";
                String device = sessionDetails != null ? sessionDetails.getDevice() : "N/A";
                String app_name = sessionDetails != null ? sessionDetails.getApp_name() : "N/A";
                String app_version = sessionDetails != null ? sessionDetails.getApp_version() : "N/A";
                String app_filename = sessionDetails != null ? sessionDetails.getAppFilename() : "N/A";

                ZephyrScaleService.createExecutionAndUpdateStatus(testCaseKey, testCycleId, status, comment, os, os_version, device, app_name, app_version,app_filename);
            }

        } catch (Exception e) {
            System.err.println("[Zephyr] Failed to update Zephyr executions:");
            e.printStackTrace();
        }
    }
}