package APIUtils;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SpeedWay_TokenManager {

    private static String spw_ClientAccessToken;
    private static long spw_ClientAccessTokenExpiry; ;

    private static String spw_QAClientToken;
    private static long spw_QAClientTokenExpiry;

    private static final long TOKEN_VALIDITY_MS = 24 * 60 * 60 * 1000L; // 24 hours
    private static final long EXPIRY_BUFFER_MS = 5 * 60 * 1000L; // refresh 5 minutes early


    static String baseURl ="https://api2-test.7-eleven.com/";
    static String payloadPath = System.getProperty("user.dir")+"/src/test/resources/SpeedWayApiPayloads/";


    //Common Headers for QA client token and client access token endpoints
    public static Headers getHeaders_ForClientAccessTokenAndQAClientToken() {
        List<Header> headers = new ArrayList<>();
        headers.add(new Header("Content-Type", "application/json"));
        headers.add(new Header("Accept", "*/*"));
        headers.add(new Header("X-SEI-PLATFORM", "android_spw"));
//        headers.add(new Header("X-SEI-DEVICE-OS", "15"));
        headers.add(new Header("X-SEI-SOURCE", "Speedway"));
//        headers.add(new Header("X-SEI-DEVICE-ID", "adabccb3-25aa-4781-b981-966897917f16"));
        return new Headers(headers);
    }

    public static RequestSpecification getRequestSpec_SpeedwayClientAccessAndQAClientToken(){
        RestAssured.baseURI = baseURl;
        RequestSpecification requestSpec = RestAssured.given().headers(getHeaders_ForClientAccessTokenAndQAClientToken());
        return  requestSpec;
    }

    public static Response postBodyResponse(String body, String pathVariable){
        return getRequestSpec_SpeedwayClientAccessAndQAClientToken().body(body).when().post(pathVariable);
    }

    private static boolean isExpired(long expiry) {
        return System.currentTimeMillis() + EXPIRY_BUFFER_MS >= expiry;
    }

    //Methods to generate Client Access Token
    private static String fetchSpeedWay_ClientAccessToken() throws IOException {
        System.out.println("Fetching SpeedWay Client Access Token...");
        String payload = Files.readString(Path.of(payloadPath+"Spw_ClientAccessToken_RequestPayload.json"));
        return postBodyResponse(payload,"auth/jwt/token").getBody().jsonPath().getString("access_token");
    }

    // Checks if the client access token is nearing its 24-hour expiration and generates a new one 5 minutes before it expires
    public synchronized static String fetchSpeedWay_checkAndRefreshClientAccessTokenIfNeeded() throws IOException {
        if (spw_ClientAccessToken == null || isExpired(spw_ClientAccessTokenExpiry)) {
            spw_ClientAccessToken = fetchSpeedWay_ClientAccessToken();
            spw_ClientAccessTokenExpiry = System.currentTimeMillis() + TOKEN_VALIDITY_MS;
        }
        return spw_ClientAccessToken;
    }


    //Methods to generate QAClient Token
    private static String fetchSpeedWay_QAClientToken() throws IOException {
        System.out.println("Fetching SpeedWay QA Client Token...");
        String payload = Files.readString(Path.of(payloadPath+"Spw_QAClientToken_RequestPayload.json"));
        return postBodyResponse(payload,"auth/jwt/token").getBody().jsonPath().getString("access_token");
    }

    // Checks if the QA client token is nearing its 24-hour expiration and generates a new one 5 minutes before it expires
    public synchronized static String fetchSpeedWay_checkAndRefreshQAClientTokenIfNeeded() throws IOException {
        if (spw_QAClientToken == null || isExpired(spw_QAClientTokenExpiry)) {
            spw_QAClientToken = fetchSpeedWay_QAClientToken();
            spw_QAClientTokenExpiry = System.currentTimeMillis() + TOKEN_VALIDITY_MS;
        }
        return spw_QAClientToken;
    }


}
