package Pojo.API.stageqaprofile;

import com.google.gson.annotations.SerializedName;

public class OtpVerification {

    @SerializedName("date_verified")
    private String dateVerified;

    public String getDateVerified() {
        return dateVerified;
    }

    public void setDateVerified(String dateVerified) {
        this.dateVerified = dateVerified;
    }
}
