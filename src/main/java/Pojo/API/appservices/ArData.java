package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

public class ArData {
    @SerializedName("camera_icon_enabled")
    private Boolean cameraIconEnabled;

    public Boolean getCameraIconEnabled() {
        return cameraIconEnabled;
    }

    public void setCameraIconEnabled(Boolean cameraIconEnabled) {
        this.cameraIconEnabled = cameraIconEnabled;
    }
}
