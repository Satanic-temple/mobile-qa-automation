package utils;

import Pojo.API.UserRegistration;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonReader {
    public final static String TEST_DATA_DIR = "/src/main/resources/testData";

    private static JSONObject readJson(String filePath) {
        try {
            String content = new String(Files.readAllBytes(Paths.get(filePath)), StandardCharsets.UTF_8);
            return new JSONObject(content);
        } catch (Exception e) {
            System.err.println(e.getMessage());
            return null;
        }
    }

    public static JSONObject getJsonData(String filePath) throws IOException {
        return JsonReader.readJson(System.getProperty("user.dir") + File.separator + TEST_DATA_DIR + File.separator + filePath);
    }

    public static List<UserRegistration> readUsersFromJson(String filePath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(new File(filePath), new TypeReference<List<UserRegistration>>() {});
    }
}
