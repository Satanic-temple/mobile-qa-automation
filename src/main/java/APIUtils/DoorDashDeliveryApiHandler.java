package APIUtils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.Reporter;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class DoorDashDeliveryApiHandler {

    private static final String API_URL = "https://api-stage.7-eleven.com/now/delivery/v2/delivery/provider/doordash/deliveryUpdates";
    private static final String API_KEY = "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB";

    public static void updateDeliveryStatus(String orderId, String eventCategory) {
        String jsonString = loadJsonFromFile(eventCategory + ".json");
        if (jsonString != null) {
            jsonString = jsonString.replace("{{orderId}}", orderId + "N");

            Response response = RestAssured.given()
                    .header("x-api-key", API_KEY)
                    .contentType("application/json")
                    .body(jsonString)
                    .post(API_URL);

            if (response.getStatusCode() == 200) {
                Reporter.writeLog("Successfully updated delivery status for order " + orderId + " with event " + eventCategory);
            } else {
                Reporter.writeLog("Failed to update delivery status for order " + orderId + ": " + response.getStatusCode() + " - " + response.getBody().asString());
            }
        } else {
            Reporter.writeLog("Failed to load JSON payload for event " + eventCategory);
        }
    }

    private static String loadJsonFromFile(String filename) {
        InputStream is = DoorDashDeliveryApiHandler.class.getClassLoader().getResourceAsStream("DoorDashDeliveryPayloads/" + filename);
        if (is == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
        } catch (IOException e) {
            Reporter.writeLog("Error reading JSON file: " + e.getMessage());
            return null;
        }
        return sb.toString();
    }

    // Convenience methods for each step
    public static void dasherConfirmed(String orderId) {
        updateDeliveryStatus(orderId, "dasher_confirmed");
    }

    public static void dasherEnrouteToPickup(String orderId) {
        updateDeliveryStatus(orderId, "dasher_enroute_to_pickup");
    }

    public static void dasherPickedUp(String orderId) {
        updateDeliveryStatus(orderId, "dasher_picked_up");
    }

    public static void dasherEnrouteToDropoff(String orderId) {
        updateDeliveryStatus(orderId, "dasher_enroute_to_dropoff");
    }

    public static void dasherDroppedOff(String orderId) {
        updateDeliveryStatus(orderId, "dasher_dropped_off");
    }
}
