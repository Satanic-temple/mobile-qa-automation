package APIUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;

import java.util.Map;
public class JsonUtil {
    public static String updateJsonValuesMobile(String json, String newMobile, String newCode) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);

        // Modify values dynamically
        jsonMap.put("code", newCode);
        jsonMap.put("mobile_number", newMobile);
        return objectMapper.writeValueAsString(jsonMap);
    }
    public static String updateJsonValuesEmail(String json, String newMobile, String newCode, String email) throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);
        // Modify values dynamically
        jsonMap.put("code", newCode);
        jsonMap.put("mobile_number", newMobile);
        jsonMap.put("email", email);
        return objectMapper.writeValueAsString(jsonMap);
    }

    public static String updateJsonValues(String json, String mobileNumber) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> jsonMap = objectMapper.readValue(json, Map.class);
        // Modify values dynamically
        jsonMap.put("mobile_number", mobileNumber);
        return objectMapper.writeValueAsString(jsonMap);
    }

}