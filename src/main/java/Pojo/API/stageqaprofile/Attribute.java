package Pojo.API.stageqaprofile;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

public class Attribute {

    @SerializedName("config__slug")
    private String configSlug;

    @SerializedName("linked_id")
    private String linkedId;

    @SerializedName("verifications")
    private Map<String, Object> verifications;

    public String getConfigSlug() {
        return configSlug;
    }

    public void setConfigSlug(String configSlug) {
        this.configSlug = configSlug;
    }

    public String getLinkedId() {
        return linkedId;
    }

    public void setLinkedId(String linkedId) {
        this.linkedId = linkedId;
    }

    public Map<String, Object> getVerifications() {
        return verifications;
    }

    public void setVerifications(Map<String, Object> verifications) {
        this.verifications = verifications;
    }
}
