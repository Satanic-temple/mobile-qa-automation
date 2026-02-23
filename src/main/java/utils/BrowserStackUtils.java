package utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Base64;

import org.json.JSONObject;

public class BrowserStackUtils {

    public static BrowserStackSessionDetails getSessionDetails(String sessionId, String username, String accessKey) throws Exception {
        String url = "https://api-cloud.browserstack.com/app-automate/sessions/" + sessionId + ".json";

        URL obj = new URL(url);
        HttpURLConnection con = (HttpURLConnection) obj.openConnection();

        String auth = username + ":" + accessKey;
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
        con.setRequestProperty("Authorization", "Basic " + encodedAuth);
        con.setRequestMethod("GET");

        int responseCode = con.getResponseCode();

        if (responseCode == 200) {
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            JSONObject json = new JSONObject(response.toString());
            JSONObject session = json.getJSONObject("automation_session");

            String status = session.getString("status");
            String browserUrl = session.getString("browser_url");
            String appFilename = session.getJSONObject("app_details").getString("app_filename");
            String os = session.getString("os");
            String os_version = session.getString("os_version");
            String device = session.optString("device", "N/A");
            String app_name = session.getJSONObject("app_details").getString("app_name");
            String app_version= session.getJSONObject("app_details").getString("app_version");

            return new BrowserStackSessionDetails(status, appFilename, browserUrl, os, os_version, device, app_name, app_version);
        } else {
            throw new RuntimeException("Failed to fetch BrowserStack session details. HTTP code: " + responseCode);
        }
    }

}

