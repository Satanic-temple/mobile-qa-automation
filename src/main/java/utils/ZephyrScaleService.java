package utils;
import config.Configuration;

import org.json.JSONObject;
import org.openqa.selenium.support.PageFactory;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

public class ZephyrScaleService {

    private static Configuration config;

    private static final String BASE_URL = "https://api.zephyrscale.smartbear.com/v2";
    private static final String ZEPHYR_TOKEN = Configuration.getInstance().getZephyrToken();
    private static final String PROJECT_ID = Configuration.getInstance().getProjectID();
    private static final String PROJECT_KEY = Configuration.getInstance().getProjectKey();

    public ZephyrScaleService() {
        config = Configuration.getInstance().loadConfiguration();
    }

    public static void updateTestCycle(String testCycleIdOrKey, String newName, String description, String statusId, String plannedStartDate, String plannedEndDate) throws Exception {
        String url = BASE_URL + "/testcycles/" + testCycleIdOrKey;

        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setRequestMethod("PUT");
        conn.setRequestProperty("Authorization", "Bearer " + ZEPHYR_TOKEN);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        JSONObject body = new JSONObject();
        body.put("id", Long.parseLong(testCycleIdOrKey.replaceAll("[^0-9]", "")));
        body.put("key", testCycleIdOrKey);
        body.put("name", newName);

        JSONObject project = new JSONObject();
        project.put("id", Long.parseLong(PROJECT_ID));
        body.put("project", project);

        JSONObject status = new JSONObject();
        status.put("id", statusId); // e.g., 2 = Active
        body.put("status", status);

        body.put("description", description != null ? description : "");

        if (plannedStartDate != null) body.put("plannedStartDate", plannedStartDate);
        if (plannedEndDate != null) body.put("plannedEndDate", plannedEndDate);

        body.put("customFields", new JSONObject());

        try (OutputStream os = conn.getOutputStream()) {
            os.write(body.toString().getBytes());
            os.flush();
        }

//        int responseCode = conn.getResponseCode();
//        String response = new BufferedReader(new InputStreamReader(
//                (responseCode >= 200 && responseCode < 300) ? conn.getInputStream() : conn.getErrorStream()))
//                .lines().collect(Collectors.joining("\n"));
//
//       if (responseCode == 200) {
//            System.out.println("[Zephyr] Test cycle updated successfully.");
//        } else {
//            System.err.println("[Zephyr]  Failed to update test cycle. HTTP " + responseCode);
//            System.err.println("Response: " + response);
//        }
    }

    public static void createExecutionAndUpdateStatus(String testCaseKey, String cycleKey, String status, String browser_url,String OS, String os_version, String device, String app_name, String app_version, String app_filename) throws Exception {
        String url = BASE_URL + "/testexecutions";

        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Authorization", "Bearer " + ZEPHYR_TOKEN);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        JSONObject customFields = new JSONObject();
        customFields.put("OSVersion", OS + " " + os_version);   // use exact field name
        customFields.put("Device", device);
        customFields.put("ReleaseVersion", "App = "+app_filename+", App Package = "+app_name+", Version = " + app_version);
        customFields.put("accSignOff Eligible", false);

        JSONObject payload = new JSONObject();
        payload.put("projectKey", PROJECT_ID);
        payload.put("testCaseKey", testCaseKey);
        payload.put("testCycleKey", cycleKey);
        payload.put("projectKey", PROJECT_KEY);
        payload.put("statusName", status.equalsIgnoreCase("passed") ? "Pass" : "Fail");
        payload.put("comment",browser_url);
        payload.put("executedById", "712020:c52f486c-2823-49d2-b4a3-c419ae2a815c");
        payload.put("customFields", customFields);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(payload.toString().getBytes(StandardCharsets.UTF_8));
            os.flush();
        }

        int responseCode = conn.getResponseCode();

        if (responseCode != 201) {
            // Read the error response from the server
            InputStream errorStream = conn.getErrorStream();
            if (errorStream != null) {
                BufferedReader reader = new BufferedReader(new InputStreamReader(errorStream));
                String line;
                StringBuilder response = new StringBuilder();
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();
                System.out.println("Error response: " + response);
            }
            throw new RuntimeException("Failed to create execution for " + testCaseKey + ". HTTP " + responseCode);
        }
    }
}