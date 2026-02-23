package Pojo.API.stageqaprofile;

import com.google.gson.annotations.SerializedName;

public class PendingOtp {

    @SerializedName("token")
    private String token;

    @SerializedName("device_id")
    private String deviceId;

    @SerializedName("timestamp")
    private String timestamp;

    @SerializedName("expires_at")
    private String expiresAt;

    @SerializedName("mobile_number")
    private String mobileNumber;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(String expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }
}
