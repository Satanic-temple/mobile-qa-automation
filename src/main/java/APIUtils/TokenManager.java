package APIUtils;
import config.ConfigAPIManager;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TokenManager {
    private static final String baseURl = ConfigAPIManager.getProperty("baseURL");
    static String payloadPath = System.getProperty("user.dir") + ConfigAPIManager.getProperty("consumerAppRequestPayload");
    private static String token;

    public static String getToken() throws IOException {
        if (token == null) {
            token = getOtp_BearerToken();
        }
        return token;
    }


        public static RequestSpecification getConsumerApiRequestSpecification(){
            RestAssured.baseURI = baseURl;
            RequestSpecification requestSpecification = RestAssured.given().contentType(ContentType.JSON);
            return  requestSpecification;
        }

        public static String getOtp_BearerToken () throws IOException {
            String payload = Files.readString(Path.of(payloadPath + "/BearerAuthToken.json"));
            Response response = getConsumerApiRequestSpecification().
                                header("X-SEI-LOCUST-SWARM-MODE",true).body(payload).when().log().all().post("/auth/jwt/token");
            token =response.getBody().jsonPath().getString("access_token");
            System.out.println(response.jsonPath().getString("access_token"));
            return token;
        }

}