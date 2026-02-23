package APIUtils;

import browserstack.shaded.jackson.databind.ObjectMapper;
import browserstack.shaded.jackson.databind.node.ObjectNode;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class BackOfficeAPIHandler {
    public static String payloadPath = System.getProperty("user.dir") + "/src/test/resources/FuelTransactionApiPayyloads/FuelTokenGeneration.json";
    private static final String TOKEN_URL = "https://api.ris-qa.7-eleven.com/7bosstestapi/auth/token";
    private static final String DEFAULT_API_KEY = "NsdZQJsyZi8zIPqP8zJPg4DmziwJMnCz1TguG7xH";
    private static final String END_SHIFT_URL = "https://api.risservices-qa.7-eleven.com/cashmw/v1/end-shift";


    public static String getApiKey() {
        String apiKey = System.getenv("RIS_QA_API_KEY");
        if (apiKey == null || apiKey.isEmpty()) {
            apiKey = DEFAULT_API_KEY;
        }
        return apiKey;
    }

    public static String fetchAccessToken() {
        String apiKey = getApiKey();

        Response response = given()
                .relaxedHTTPSValidation()
                .log().all()
                .header("x-api-key", apiKey)
                .when()
                .get(TOKEN_URL)
                .then()
                .log().all()
                .extract().response();

        int status = response.getStatusCode();
        String body = response.asString();
        if (status != 200) {
            throw new IllegalStateException("RIS token fetch failed: status=" + status + ", body=" + body);
        }
        JsonPath js = new JsonPath(body);
        String token = js.getString("token");
        System.out.println("RIS token: " + token);
        if (token == null || token.isEmpty()) {
            throw new IllegalStateException("Token not found in RIS token response");
        }
        return token;
    }

    public static Response endShift(String storeId) {
        String token = fetchAccessToken();

        String initiatedTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        Map<String, Object> body = new HashMap<>();
        body.put("storeId", storeId);
        body.put("deviceType", "POS");
        body.put("deviceId", 1);
        body.put("action", "EOD");
        body.put("userId", 1);
        body.put("initiatedTime", initiatedTime);
        body.put("skipWorkFlow", true);

        return given()
                .header("Authorization", token)
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(END_SHIFT_URL)
                .then()
                .log().all()
                .extract().response();

    }
}










