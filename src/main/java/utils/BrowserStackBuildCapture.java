package utils;

import org.json.JSONObject;
import org.yaml.snakeyaml.Yaml;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class BrowserStackBuildCapture {

    private static final String TEMP_DIR = System.getProperty("user.dir") + File.separator + "target/build-links";
    private static final String CSV_PATH = System.getProperty("user.dir") + File.separator + "target/buildLinks.csv";

    // Read credentials from environment variables (set in CI)
    private static String getUsername() {
        String username = System.getenv("BROWSERSTACK_USERNAME");
        if (username == null || username.isEmpty()) {
            username = System.getProperty("browserstack.username");
        }
        return username;
    }

    private static String getAccessKey() {
        String accessKey = System.getenv("BROWSERSTACK_ACCESS_KEY");
        if (accessKey == null || accessKey.isEmpty()) {
            accessKey = System.getProperty("browserstack.accessKey");
        }
        return accessKey;
    }

    /**
     * Main method for CLI execution.
     * Usage:
     *   mvn exec:java -Dexec.mainClass="utils.BrowserStackBuildCapture" -Dexec.args="consolidate"
     *   mvn exec:java -Dexec.mainClass="utils.BrowserStackBuildCapture" -Dexec.args="clear"
     *   mvn exec:java -Dexec.mainClass="utils.BrowserStackBuildCapture" -Dexec.args="capture"
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: BrowserStackBuildCapture <command>");
            System.out.println("Commands:");
            System.out.println("  consolidate - Consolidate all temp JSON files into CSV");
            System.out.println("  clear       - Clear temp directory");
            System.out.println("  capture     - Capture build link and save to temp JSON");
            return;
        }

        String command = args[0].toLowerCase();
        switch (command) {
            case "consolidate":
                consolidateToCsv();
                break;
            case "clear":
                clearTempDirectory();
                break;
            case "capture":
                captureAndSaveBuildLink();
                break;
            case "recipients":
                // Output email recipients from Excel for shell script consumption
                String recipients = ExcelUtils.getEmailRecipients();
                System.out.println("EMAIL_RECIPIENTS=" + recipients);
                break;
            default:
                System.out.println("Unknown command: " + command);
                System.out.println("Valid commands: consolidate, clear, capture, recipients");
        }
    }

    /**
     * Captures build link and saves to a temporary JSON file.
     * Call this at the end of each parallel job/module.
     */
    /**
     * Captures build link for Android platform (uses browserstack.yml).
     */
    public static void captureAndSaveBuildLink() {
        captureAndSaveBuildLink("android");
    }

    /**
     * Captures build link for specified platform.
     * @param platform "android" uses browserstack.yml, "ios" uses browserstack7NiOS.yml
     */
    public static void captureAndSaveBuildLink(String platform) {
        captureAndSaveBuildLink(platform, null);
    }

    /**
     * Captures build link for specified platform with custom finishedAt time.
     * @param platform "android" uses browserstack.yml, "ios" uses browserstack7NiOS.yml
     * @param finishedAt custom finish time in ISO format (e.g., 2026-01-22T09:50:19.282+00:00)
     */
    public static void captureAndSaveBuildLink(String platform, String finishedAt) {
        String yamlFile = getYamlFileForPlatform(platform);
        String projectName = readProjectNameFromYaml(yamlFile);

        // Log ALL available sources for debugging
        System.out.println("[BuildCapture] === Available Build Name Sources ===");
        System.out.println("[BuildCapture] -Dbrowserstack.build.name: " + System.getProperty("browserstack.build.name"));
        System.out.println("[BuildCapture] BS_BUILD_NAME env: " + System.getenv("BS_BUILD_NAME"));
        System.out.println("[BuildCapture] -Dmodule: " + System.getProperty("module"));
        System.out.println("[BuildCapture] YAML buildName: " + getBuildNameFromYaml(yamlFile));
        System.out.println("[BuildCapture] CI_JOB_ID env: " + System.getenv("CI_JOB_ID"));
        System.out.println("[BuildCapture] BUILD_NUMBER env: " + System.getenv("BUILD_NUMBER"));

        // Use BS_BUILD_NAME env var as the base (matches what BrowserStack SDK uses)
        String buildName = System.getenv("BS_BUILD_NAME");
        System.out.println("[BuildCapture] Using BS_BUILD_NAME as buildName: " + buildName);

        if (buildName == null || buildName.isEmpty()) {
            buildName = System.getProperty("browserstack.build.name");
            System.out.println("[BuildCapture] Fallback to -Dbrowserstack.build.name: " + buildName);
        }

        if (buildName == null || buildName.isEmpty()) {
            buildName = System.getProperty("module");
            System.out.println("[BuildCapture] Fallback to -Dmodule: " + buildName);
        }

        if (buildName == null || buildName.isEmpty()) {
            buildName = getBuildNameFromYaml(yamlFile);
            System.out.println("[BuildCapture] Fallback to YAML: " + buildName);
        }

        if (buildName == null || buildName.isEmpty()) {
            System.out.println("[BuildCapture] Could not determine buildName. Skipping build capture.");
            return;
        }

        System.out.println("Capturing BrowserStack build for buildName: " + buildName + " (platform: " + platform + ")");

        try {
            // Use App Automate build APIs with retry for stats finalization
            JSONObject buildInfo = fetchLatestBuildWithRetry(projectName, buildName, 2, 15000);
            if (buildInfo != null) {
                saveBuildInfoToTempJson(buildInfo, projectName, buildName, finishedAt);
                System.out.println("Build details saved to temp file for buildName: " + buildName);
            } else {
                System.out.println("[BuildCapture] Unable to retrieve build info after retries. Skipping save to avoid stale data.");
            }
        } catch (Exception e) {
            System.err.println("Error capturing build link: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Fetches latest build with retry mechanism.
     * Waits for BrowserStack to finalize stats (status != pending/running).
     * @param maxRetries maximum number of retries
     * @param delayMs delay between retries in milliseconds
     */
    private static JSONObject fetchLatestBuildWithRetry(String projectName, String buildName, int maxRetries, long delayMs) {
        System.out.println("[BuildCapture] ===== RETRY MECHANISM ACTIVE =====");
        System.out.println("[BuildCapture] Waiting " + (delayMs/1000) + "s before first API call to allow BrowserStack to finalize stats...");
        System.out.flush();
        try {
            Thread.sleep(delayMs); // Initial delay to let BrowserStack process
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("[BuildCapture] Initial wait complete. Starting API calls...");

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            System.out.println("[BuildCapture] Fetch attempt " + attempt + "/" + maxRetries);
            JSONObject buildInfo = fetchLatestBuild(projectName, buildName);

            if (buildInfo != null) {
                String status = buildInfo.optString("status", "");
                JSONObject statusStats = buildInfo.optJSONObject("status_stats");
                int pending = statusStats != null ? statusStats.optInt("pending", 0) : 0;
                int aggregate = statusStats != null ? statusStats.optInt("aggregate", 0) : 0;

                System.out.println("[BuildCapture] Build status: " + status + ", pending: " + pending + ", aggregate: " + aggregate);

                // Check if we have the observability URL - that's the critical piece
                String observabilityUrl = buildInfo.optString("observability_url", "");
                boolean hasUrl = observabilityUrl != null && !observabilityUrl.isEmpty();
                System.out.println("[BuildCapture] Has observability_url: " + hasUrl);

                // Accept results immediately if we have the build link
                if (hasUrl) {
                    System.out.println("[BuildCapture] Have observability URL. Returning build info (pending status ignored).");
                    return buildInfo;
                }

                // If no pending tests or status is done/passed/failed, return immediately
                if (pending == 0 || "passed".equalsIgnoreCase(status) || "failed".equalsIgnoreCase(status) || "done".equalsIgnoreCase(status)) {
                    System.out.println("[BuildCapture] Stats finalized. Returning build info.");
                    return buildInfo;
                }

                // If this is the last attempt, return whatever we have
                if (attempt == maxRetries) {
                    System.out.println("[BuildCapture] Max retries reached. Returning current build info.");
                    return buildInfo;
                }

                System.out.println("[BuildCapture] Stats still pending. Waiting " + (delayMs/1000) + "s before retry...");
                try {
                    Thread.sleep(delayMs);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return buildInfo;
                }
            } else {
                // API call failed, wait and retry
                if (attempt < maxRetries) {
                    System.out.println("[BuildCapture] API call failed. Waiting " + (delayMs/1000) + "s before retry...");
                    try {
                        Thread.sleep(delayMs);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return null;
                    }
                }
            }
        }
        return null;
    }

    /**
     * Fetches latest build from BrowserStack App Automate API (recommended by BrowserStack support).
     * Primary API: GET /app-automate/builds.json (list recent builds, filter by name)
     * Fallback API: GET /ext/v1/builds/latest (observability API - may have delays)
     *
     * Reference: https://www.browserstack.com/docs/app-automate/api-reference/appium/builds#list-recent-builds
     */
    private static JSONObject fetchLatestBuild(String projectName, String buildName) {
        return fetchLatestBuildFromAppAutomate(projectName, buildName);
    }

    /**
     * Fetches build from BrowserStack App Automate API (recommended).
     * API: GET https://api-cloud.browserstack.com/app-automate/builds.json
     * This API provides immediate results without the delay seen in observability API.
     */
    private static JSONObject fetchLatestBuildFromAppAutomate(String projectName, String buildName) {
        HttpURLConnection conn = null;
        try {
            // App Automate API - list recent builds (max 100)
            String urlStr = "https://api-cloud.browserstack.com/app-automate/builds.json?limit=50";

            System.out.println("[BuildCapture] Calling App Automate API: " + urlStr);
            System.out.println("[BuildCapture] Looking for build: " + buildName + " in project: " + projectName);
            String username = getUsername();
            String accessKey = getAccessKey();
            System.out.println("[BuildCapture] BS_USERNAME: " + (username != null ? username.substring(0, Math.min(5, username.length())) + "***" : "NULL"));
            System.out.println("[BuildCapture] BS_ACCESS_KEY: " + (accessKey != null ? "***" + accessKey.substring(Math.max(0, accessKey.length() - 4)) : "NULL"));

            if (username == null || accessKey == null) {
                System.err.println("[BuildCapture] Credentials not available. Cannot call API.");
                return null;
            }

            URL url = new URL(urlStr);
            conn = (HttpURLConnection) url.openConnection();
            String auth = username + ":" + accessKey;
            String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
            conn.setRequestProperty("Authorization", "Basic " + encodedAuth);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(30000);
            conn.setReadTimeout(30000);

            int responseCode = conn.getResponseCode();
            System.out.println("[BuildCapture] App Automate API Response Code: " + responseCode);

            if (responseCode == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = in.readLine()) != null) {
                    response.append(line);
                }
                in.close();

                String responseStr = response.toString();
                System.out.println("[BuildCapture] App Automate API Response length: " + responseStr.length());

                // Parse the array of builds and find matching build
                org.json.JSONArray buildsArray = new org.json.JSONArray(responseStr);
                System.out.println("[BuildCapture] Found " + buildsArray.length() + " builds in response");

                // Log first 5 build names for debugging
                System.out.println("[BuildCapture] First 5 builds in BrowserStack:");
                for (int i = 0; i < Math.min(5, buildsArray.length()); i++) {
                    JSONObject bw = buildsArray.getJSONObject(i);
                    JSONObject b = bw.optJSONObject("automation_build");
                    if (b != null) {
                        System.out.println("[BuildCapture]   " + (i+1) + ". " + b.optString("name", "N/A"));
                    }
                }

                for (int i = 0; i < buildsArray.length(); i++) {
                    JSONObject buildWrapper = buildsArray.getJSONObject(i);
                    JSONObject build = buildWrapper.optJSONObject("automation_build");
                    if (build == null) continue;

                    String name = build.optString("name", "");
                    String project = build.optString("project_name", "");

                    // Match by build name - EXACT match only to avoid picking wrong builds
                    // BS_BUILD_NAME format: "{ModuleName} - CI {JobID} - {APKFilename}"
                    // BrowserStack build name should match exactly
                    boolean isMatch = name.equals(buildName);

                    // If no exact match, try checking if BrowserStack name contains our full build name
                    // (but NOT the reverse - we don't want to match just the APK filename)
                    if (!isMatch && name.contains(buildName)) {
                        isMatch = true;
                    }

                    if (isMatch) {
                        System.out.println("[BuildCapture] Found matching build: " + name);
                        System.out.println("[BuildCapture] Build hashed_id: " + build.optString("hashed_id", ""));

                        String hashedId = build.optString("hashed_id", "");

                        JSONObject buildDetails = fetchBuildDetails(hashedId);
                        JSONObject sessionStats = fetchBuildSessionStats(hashedId);

                        // Convert App Automate format to our expected format
                        JSONObject result = new JSONObject();
                        result.put("id", hashedId);
                        result.put("hashed_id", hashedId);
                        result.put("name", name);
                        result.put("project_name", project);

                        if (!hashedId.isEmpty()) {
                            result.put("observability_url", "https://app-automate.browserstack.com/dashboard/v2/builds/" + hashedId);
                            result.put("public_url", build.optString("public_url", ""));
                        }

                        if (buildDetails != null) {
                            JSONObject automationBuild = buildDetails.optJSONObject("automation_build");
                            if (automationBuild != null) {
                                result.put("status", automationBuild.optString("status", build.optString("status", "")));
                                result.put("duration", automationBuild.optLong("duration", build.optLong("duration", 0)));
                                String startedAt = automationBuild.optString("started_at", automationBuild.optString("created_at", ""));
                                if (!startedAt.isEmpty()) {
                                    result.put("started_at", startedAt);
                                }
                            }
                        } else {
                            result.put("status", build.optString("status", ""));
                            result.put("duration", build.optLong("duration", 0));
                        }

                        if (sessionStats != null) {
                            JSONObject statsFromSessions = sessionStats.optJSONObject("status_stats");
                            if (statsFromSessions != null) {
                                result.put("status_stats", statsFromSessions);
                            }
                            if (result.optString("started_at", "").isEmpty()) {
                                result.put("started_at", sessionStats.optString("started_at", ""));
                            }
                            result.put("sessions_count", sessionStats.optInt("sessions_count", 0));
                        }

                        if (!result.has("status_stats")) {
                            JSONObject statusStats = new JSONObject();
                            statusStats.put("passed", 0);
                            statusStats.put("failed", 0);
                            statusStats.put("pending", 0);
                            statusStats.put("skipped", 0);
                            statusStats.put("unknown", 0);
                            statusStats.put("aggregate", 0);
                            result.put("status_stats", statusStats);
                        }

                        JSONObject stats = result.optJSONObject("status_stats");
                        System.out.println("[BuildCapture] Build status: " + result.optString("status", ""));
                        System.out.println("[BuildCapture] Passed: " + (stats != null ? stats.optInt("passed") : 0) +
                                ", Failed: " + (stats != null ? stats.optInt("failed") : 0) +
                                ", Pending: " + (stats != null ? stats.optInt("pending") : 0));
                        System.out.println("[BuildCapture] Started At: " + result.optString("started_at", "N/A"));
                        System.out.println("[BuildCapture] Build Link: " + result.optString("observability_url", "N/A"));

                        return result;
                    }
                }

                System.out.println("[BuildCapture] No matching build found in App Automate API response");
                System.out.println("[BuildCapture] Searched for: '" + buildName + "'");
            } else {
                System.err.println("[BuildCapture] App Automate API returned non-200: " + responseCode);
                InputStream errorStream = conn.getErrorStream();
                if (errorStream != null) {
                    BufferedReader err = new BufferedReader(new InputStreamReader(errorStream));
                    StringBuilder errorResponse = new StringBuilder();
                    String errLine;
                    while ((errLine = err.readLine()) != null) {
                        errorResponse.append(errLine);
                    }
                    err.close();
                    System.err.println("[BuildCapture] App Automate API Error: " + errorResponse.toString());
                }
            }
        } catch (Exception e) {
            System.err.println("[BuildCapture] Exception calling App Automate API: " + e.getClass().getName() + " - " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
        return null;
    }

    /**
     * Fetches session details for a build to get accurate stats and startedAt.
     * API: GET /app-automate/builds/{buildID}/sessions.json
     * Uses pagination to fetch all sessions (max 100 per request).
     * Reference: https://www.browserstack.com/docs/app-automate/api-reference/appium/builds#get-build-details
     */
    private static JSONObject fetchBuildSessionStats(String buildId) {
        if (buildId == null || buildId.isEmpty()) {
            return null;
        }

        String username = getUsername();
        String accessKey = getAccessKey();

        if (username == null || accessKey == null) {
            return null;
        }

        // Count session statuses across all pages
        int totalPassed = 0, totalFailed = 0, totalPending = 0, totalSkipped = 0, totalUnknown = 0;
        String earliestStartTime = null;
        int offset = 0;
        int limit = 100; // Maximum allowed per API
        int totalSessions = 0;

        try {
            // Fetch sessions in batches
            while (true) {
                String urlStr = "https://api-cloud.browserstack.com/app-automate/builds/" + buildId +
                        "/sessions.json?limit=" + limit + "&offset=" + offset;

                if (offset == 0) {
                    System.out.println("[BuildCapture] Fetching session stats: " + urlStr);
                }

                HttpURLConnection conn = null;
                try {
                    URL url = new URL(urlStr);
                    conn = (HttpURLConnection) url.openConnection();
                    String auth = username + ":" + accessKey;
                    String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
                    conn.setRequestProperty("Authorization", "Basic " + encodedAuth);
                    conn.setRequestProperty("Content-Type", "application/json");
                    conn.setRequestMethod("GET");
                    conn.setConnectTimeout(30000);
                    conn.setReadTimeout(30000);

                    int responseCode = conn.getResponseCode();

                    if (responseCode == 200) {
                        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                        StringBuilder response = new StringBuilder();
                        String line;
                        while ((line = in.readLine()) != null) {
                            response.append(line);
                        }
                        in.close();

                        org.json.JSONArray sessionsArray = new org.json.JSONArray(response.toString());
                        int sessionsInPage = sessionsArray.length();

                        if (offset == 0) {
                            System.out.println("[BuildCapture] Sessions API Response Code: " + responseCode);
                            System.out.println("[BuildCapture] Found " + sessionsInPage + " sessions in first page");
                        }

                        // If no sessions returned, we're done
                        if (sessionsInPage == 0) {
                            break;
                        }

                        totalSessions += sessionsInPage;

                        // Count session statuses in this page
                        for (int i = 0; i < sessionsInPage; i++) {
                            JSONObject sessionWrapper = sessionsArray.getJSONObject(i);
                            JSONObject session = sessionWrapper.optJSONObject("automation_session");
                            if (session == null) continue;

                            String status = session.optString("status", "").toLowerCase();
                            switch (status) {
                                case "passed":
                                case "done":
                                    totalPassed++;
                                    break;
                                case "failed":
                                case "error":
                                case "timeout":
                                    totalFailed++;
                                    break;
                                case "running":
                                case "queued":
                                    totalPending++;
                                    break;
                                case "skipped":
                                    totalSkipped++;
                                    break;
                                default:
                                    totalUnknown++;
                            }

                            String sessionStart = session.optString("start_time",
                                    session.optString("created_at", session.optString("device_session_start_time", "")));
                            if (!sessionStart.isEmpty()) {
                                if (earliestStartTime == null || sessionStart.compareTo(earliestStartTime) < 0) {
                                    earliestStartTime = sessionStart;
                                }
                            }
                        }

                        // If we got less than the limit, we're done
                        if (sessionsInPage < limit) {
                            break;
                        }

                        // Prepare for next page
                        offset += limit;

                    } else {
                        System.err.println("[BuildCapture] Failed to fetch session stats. Response code: " + responseCode);
                        break;
                    }
                } finally {
                    if (conn != null) {
                        conn.disconnect();
                    }
                }
            }

            System.out.println("[BuildCapture] Total sessions fetched: " + totalSessions);

            JSONObject statusStats = new JSONObject();
            statusStats.put("passed", totalPassed);
            statusStats.put("failed", totalFailed);
            statusStats.put("pending", totalPending);
            statusStats.put("skipped", totalSkipped);
            statusStats.put("unknown", totalUnknown);
            statusStats.put("aggregate", totalPassed + totalFailed + totalPending + totalSkipped + totalUnknown);

            JSONObject result = new JSONObject();
            result.put("status_stats", statusStats);
            result.put("sessions_count", totalSessions);
            if (earliestStartTime != null) {
                result.put("started_at", earliestStartTime);
            }

            return result;
        } catch (Exception e) {
            System.err.println("[BuildCapture] Error fetching session stats: " + e.getMessage());
            return null;
        }
    }

    /**
     * Fetches build stats by specific build ID.
     * Used during consolidation to get final stats for a specific build (not latest).
     * API set: /app-automate/builds.json, /app-automate/builds/{build_id}.json, /app-automate/builds/{build_id}/sessions.json
     */
    private static JSONObject fetchBuildById(String buildId) {
        if (buildId == null || buildId.isEmpty()) {
            System.out.println("[BuildCapture] No build ID provided for refresh");
            return null;
        }

        JSONObject buildDetails = fetchBuildDetails(buildId);
        JSONObject sessionStats = fetchBuildSessionStats(buildId);

        if (buildDetails == null && sessionStats == null) {
            return null;
        }

        JSONObject result = new JSONObject();
        result.put("id", buildId);
        result.put("hashed_id", buildId);
        result.put("observability_url", "https://app-automate.browserstack.com/dashboard/v2/builds/" + buildId);

        if (buildDetails != null) {
            JSONObject automationBuild = buildDetails.optJSONObject("automation_build");
            if (automationBuild != null) {
                result.put("status", automationBuild.optString("status", ""));
                result.put("duration", automationBuild.optLong("duration", 0));
                String startedAt = automationBuild.optString("started_at", automationBuild.optString("created_at", ""));
                if (!startedAt.isEmpty()) {
                    result.put("started_at", startedAt);
                }
            }
        }

        if (sessionStats != null) {
            JSONObject stats = sessionStats.optJSONObject("status_stats");
            if (stats != null) {
                result.put("status_stats", stats);
            }
            if (result.optString("started_at", "").isEmpty()) {
                result.put("started_at", sessionStats.optString("started_at", ""));
            }
        }

        if (!result.has("status_stats")) {
            JSONObject statusStats = new JSONObject();
            statusStats.put("passed", 0);
            statusStats.put("failed", 0);
            statusStats.put("pending", 0);
            statusStats.put("skipped", 0);
            statusStats.put("unknown", 0);
            statusStats.put("aggregate", 0);
            result.put("status_stats", statusStats);
        }

        return result;
    }

    private static JSONObject fetchBuildDetails(String buildId) {
        if (buildId == null || buildId.isEmpty()) {
            return null;
        }

        String username = getUsername();
        String accessKey = getAccessKey();

        if (username == null || accessKey == null) {
            return null;
        }

        HttpURLConnection conn = null;
        try {
            String urlStr = "https://api-cloud.browserstack.com/app-automate/builds/" + buildId + ".json";
            URL url = new URL(urlStr);
            conn = (HttpURLConnection) url.openConnection();
            String auth = username + ":" + accessKey;
            String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
            conn.setRequestProperty("Authorization", "Basic " + encodedAuth);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(30000);
            conn.setReadTimeout(30000);

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = in.readLine()) != null) {
                    response.append(line);
                }
                in.close();
                return new JSONObject(response.toString());
            } else {
                System.err.println("[BuildCapture] Build details API returned non-200: " + responseCode);
            }
        } catch (Exception e) {
            System.err.println("[BuildCapture] Exception fetching build details: " + e.getMessage());
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
        return null;
    }

    /**
     * Saves build info from API response to JSON file.
     */
    private static void saveBuildInfoToTempJson(JSONObject apiResponse, String projectName, String buildName, String finishedAt) throws IOException {
        File tempDir = new File(TEMP_DIR);
        if (!tempDir.exists()) {
            tempDir.mkdirs();
        }

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
        String fileName = buildName.replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".json";
        File jsonFile = new File(tempDir, fileName);

        JSONObject json = new JSONObject();
        json.put("projectName", projectName);
        json.put("buildName", buildName);
        json.put("buildLink", apiResponse.optString("observability_url", ""));

        // Store build_id for later re-fetch during consolidation (avoids fetching wrong build)
        json.put("buildId", apiResponse.optString("id", ""));
        json.put("hashedId", apiResponse.optString("hashed_id", ""));

        // Get stats from status_stats
        JSONObject statusStats = apiResponse.optJSONObject("status_stats");
        if (statusStats != null) {
            int passed = statusStats.optInt("passed", 0);
            int failed = statusStats.optInt("failed", 0);
            int pending = statusStats.optInt("pending", 0);
            int skipped = statusStats.optInt("skipped", 0);
            int unknown = statusStats.optInt("unknown", 0);
            int aggregate = statusStats.optInt("aggregate", passed + failed + pending + skipped + unknown);
            json.put("aggregate", aggregate);
            json.put("passed", passed);
            json.put("failed", failed);
            json.put("pending", pending);
            json.put("skipped", skipped);
            json.put("unknown", unknown);
        } else {
            json.put("aggregate", 0);
            json.put("passed", 0);
            json.put("failed", 0);
            json.put("pending", 0);
            json.put("skipped", 0);
            json.put("unknown", 0);
        }

        // Started At from API
        String startedAt = apiResponse.optString("started_at", "");
        json.put("startedAt", startedAt);

        // Finished At from @afterSuite
        json.put("finishedAt", finishedAt != null ? finishedAt : "");

        // Calculate duration = finishedAt - startedAt
        long durationMs = calculateDuration(startedAt, finishedAt);
        json.put("duration", durationMs);

        // Mark as needing refresh during consolidation (stats may be pending)
        boolean needsRefresh = statusStats != null && statusStats.optInt("pending", 0) > 0;
        json.put("needsRefresh", needsRefresh);

        try (FileWriter writer = new FileWriter(jsonFile)) {
            writer.write(json.toString(2));
        }
        System.out.println("[BuildCapture] JSON saved: " + jsonFile.getAbsolutePath());
    }

    /**
     * Calculates duration in milliseconds between startedAt and finishedAt.
     */
    private static long calculateDuration(String startedAt, String finishedAt) {
        if (startedAt == null || startedAt.isEmpty() || finishedAt == null || finishedAt.isEmpty()) {
            return 0;
        }
        try {
            OffsetDateTime start = OffsetDateTime.parse(startedAt);
            OffsetDateTime end = OffsetDateTime.parse(finishedAt);
            return java.time.Duration.between(start, end).toMillis();
        } catch (Exception e) {
            System.err.println("[BuildCapture] Error calculating duration: " + e.getMessage());
            return 0;
        }
    }


    /**
     * Returns the appropriate YAML file path based on platform.
     */
    private static String getYamlFileForPlatform(String platform) {
        if ("ios".equalsIgnoreCase(platform)) {
            return "browserstack7EiOS.yml";
        }
        return "browserstack.yml";
    }

    /**
     * Consolidates all temporary JSON files into target/buildLinks.csv.
     * Call this in a final CI job/module after all parallel jobs complete.
     */
    public static void consolidateToCsv() {
        System.out.println("[Consolidate] Starting CSV consolidation...");
        System.out.println("[Consolidate] TEMP_DIR: " + TEMP_DIR);
        System.out.println("[Consolidate] CSV_PATH: " + CSV_PATH);

        File tempDir = new File(TEMP_DIR);
        System.out.println("[Consolidate] Temp dir exists: " + tempDir.exists());
        System.out.println("[Consolidate] Temp dir is directory: " + tempDir.isDirectory());

        if (!tempDir.exists() || !tempDir.isDirectory()) {
            System.out.println("[Consolidate] No temp build-links directory found at: " + TEMP_DIR);
            System.out.println("[Consolidate] Creating empty CSV with header only...");
            createEmptyCsv();
            return;
        }

        File[] jsonFiles = tempDir.listFiles((dir, name) -> name.endsWith(".json"));
        System.out.println("[Consolidate] JSON files found: " + (jsonFiles != null ? jsonFiles.length : 0));

        if (jsonFiles == null || jsonFiles.length == 0) {
            System.out.println("[Consolidate] No JSON files found in temp directory: " + TEMP_DIR);
            System.out.println("[Consolidate] Creating empty CSV with header only...");
            createEmptyCsv();
            return;
        }

        System.out.println("Found " + jsonFiles.length + " build link file(s) to consolidate.");

        try (PrintWriter csvWriter = new PrintWriter(new FileWriter(CSV_PATH))) {
            // Write CSV header
            csvWriter.println("Project Name,Build Name,Build Link,Aggregate,Passed,Failed,Pending,Skipped,Unknown,Started At,Finished At,Duration (hh:mm:ss)");

            for (File jsonFile : jsonFiles) {
                String content = new String(Files.readAllBytes(jsonFile.toPath()), StandardCharsets.UTF_8);
                JSONObject json = new JSONObject(content);

                String projectName = escapeCsvField(json.optString("projectName", ""));
                String buildName = escapeCsvField(json.optString("buildName", ""));
                // Replace observability URL with app-automate URL
                String buildLink = escapeCsvField(json.optString("buildLink", "").replace("observability.browserstack.com", "app-automate.browserstack.com"));
                String startedAt = escapeCsvField(json.optString("startedAt", ""));
                String finishedAt = escapeCsvField(json.optString("finishedAt", ""));
                long durationMs = json.optLong("duration", 0);

                int aggregate = json.optInt("aggregate", 0);
                int passed = json.optInt("passed", 0);
                int failed = json.optInt("failed", 0);
                int pending = json.optInt("pending", 0);
                int skipped = json.optInt("skipped", 0);
                int unknown = json.optInt("unknown", 0);

                // Re-fetch final stats using stored build ID (avoids getting wrong build from other pipelines)
                String buildId = json.optString("buildId", "");
                boolean needsRefresh = json.optBoolean("needsRefresh", false);

                if (needsRefresh && !buildId.isEmpty()) {
                    System.out.println("[Consolidate] Re-fetching final stats for build ID: " + buildId);
                    JSONObject freshBuild = fetchBuildById(buildId);
                    if (freshBuild != null) {
                        JSONObject statusStats = freshBuild.optJSONObject("status_stats");
                        if (statusStats != null) {
                            passed = statusStats.optInt("passed", passed);
                            failed = statusStats.optInt("failed", failed);
                            pending = statusStats.optInt("pending", pending);
                            skipped = statusStats.optInt("skipped", skipped);
                            unknown = statusStats.optInt("unknown", unknown);
                            aggregate = passed + failed + pending + skipped + unknown;
                            System.out.println("[Consolidate] Updated stats - passed:" + passed + " failed:" + failed + " pending:" + pending);
                        }
                        // Update build link if it was empty (also replace observability with app-automate)
                        if (buildLink.isEmpty()) {
                            buildLink = escapeCsvField(freshBuild.optString("observability_url", "").replace("observability.browserstack.com", "app-automate.browserstack.com"));
                        }
                    } else {
                        System.out.println("[Consolidate] Could not refresh stats for build ID: " + buildId + " - using cached values");
                    }
                }

                String durationFormatted = formatDuration(durationMs);

                csvWriter.println(String.format("%s,%s,%s,%d,%d,%d,%d,%d,%d,%s,%s,%s",
                        projectName, buildName, buildLink, aggregate, passed, failed, pending, skipped, unknown, startedAt, finishedAt, durationFormatted));
                System.out.println("Consolidated: " + buildName + " -> " + buildLink);
            }

            System.out.println("CSV saved to: " + CSV_PATH);

            // Clean up temp files after consolidation
            for (File jsonFile : jsonFiles) {
                jsonFile.delete();
            }
            System.out.println("Temp files cleaned up. Consolidation complete.");

        } catch (Exception e) {
            System.err.println("Error consolidating build links to CSV: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Creates an empty CSV file with just the header.
     * Used when no JSON files are found to consolidate.
     */
    private static void createEmptyCsv() {
        try {
            File csvFile = new File(CSV_PATH);
            File parentDir = csvFile.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }
            try (PrintWriter csvWriter = new PrintWriter(new FileWriter(CSV_PATH))) {
                csvWriter.println("Project Name,Build Name,Build Link,Aggregate,Passed,Failed,Pending,Skipped,Unknown,Started At,Finished At,Duration (hh:mm:ss)");
            }
            System.out.println("[Consolidate] Empty CSV created at: " + CSV_PATH);
        } catch (Exception e) {
            System.err.println("[Consolidate] Error creating empty CSV: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Escapes a field for CSV format.
     */
    private static String escapeCsvField(String field) {
        if (field.contains(",") || field.contains("\"") || field.contains("\n")) {
            return "\"" + field.replace("\"", "\"\"") + "\"";
        }
        return field;
    }

    /**
     * Formats duration from milliseconds to hh:mm:ss format.
     */
    private static String formatDuration(long durationMs) {
        long totalSeconds = durationMs / 1000;
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    /**
     * Clears the temp directory before a new CI pipeline run.
     * Call this at the start of the pipeline.
     */
    public static void clearTempDirectory() {
        File tempDir = new File(TEMP_DIR);
        if (tempDir.exists() && tempDir.isDirectory()) {
            File[] files = tempDir.listFiles();
            if (files != null) {
                for (File file : files) {
                    file.delete();
                }
            }
            System.out.println("Temp build-links directory cleared.");
        }
    }

    /**
     * Gets buildName from default browserstack.yml (for backward compatibility).
     */
    public static String getBuildNameFromYaml() {
        return getBuildNameFromYaml("browserstack.yml");
    }

    /**
     * Gets buildName from specified YAML file.
     */
    public static String getBuildNameFromYaml(String yamlFileName) {
        String yamlPath = System.getProperty("user.dir") + File.separator + yamlFileName;
        System.out.println("[BuildCapture] Reading YAML from: " + yamlPath);
        try (FileInputStream fis = new FileInputStream(yamlPath)) {
            Yaml yaml = new Yaml();
            Map<String, Object> config = yaml.load(fis);
            Object buildNameObj = config.get("buildName");
            System.out.println("[BuildCapture] Raw buildName from YAML: " + buildNameObj);
            if (buildNameObj != null) {
                String buildName = buildNameObj.toString();
                // Handle environment variable placeholder like ${BUILD_NAME}
                if (buildName.startsWith("${") && buildName.endsWith("}")) {
                    String envVar = buildName.substring(2, buildName.length() - 1);
                    String envValue = System.getenv(envVar);
                    System.out.println("[BuildCapture] Env var " + envVar + " = " + envValue);
                    return (envValue != null && !envValue.isEmpty()) ? envValue : buildName;
                }
                return buildName;
            }
        } catch (Exception e) {
            System.err.println("[BuildCapture] Error reading " + yamlFileName + ": " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    private static String readProjectNameFromYaml(String yamlFileName) {
        String yamlPath = System.getProperty("user.dir") + File.separator + yamlFileName;
        try (FileInputStream fis = new FileInputStream(yamlPath)) {
            Yaml yaml = new Yaml();
            Map<String, Object> config = yaml.load(fis);
            Object projectNameObj = config.get("projectName");
            if (projectNameObj != null) {
                String projectName = projectNameObj.toString();
                System.out.println("[BuildCapture] projectName from YAML: " + projectName);
                return projectName;
            }
        } catch (Exception e) {
            System.err.println("Error reading " + yamlFileName + ": " + e.getMessage());
        }
        System.out.println("[BuildCapture] projectName from YAML: null");
        return null;
    }
}


