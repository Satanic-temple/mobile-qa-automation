package Pojo.API.stageqaprofile;

import com.google.gson.annotations.SerializedName;

public class Verifications {

    @SerializedName("otp")
    private OtpVerification otp;

    @SerializedName("sms")
    private OtpVerification sms;

    @SerializedName("mfa_otp")
    private OtpVerification mfaOtp;

    @SerializedName("pending_otp")
    private PendingOtp pendingOtp;

    @SerializedName("sfmc_nonces")
    private SfmcNonces sfmcNonces;

    @SerializedName("attempt_count")
    private Integer attemptCount;

    @SerializedName("favorite_stores_updated")
    private String favoriteStoresUpdated;

    public OtpVerification getOtp() {
        return otp;
    }

    public void setOtp(OtpVerification otp) {
        this.otp = otp;
    }

    public OtpVerification getSms() {
        return sms;
    }

    public void setSms(OtpVerification sms) {
        this.sms = sms;
    }

    public OtpVerification getMfaOtp() {
        return mfaOtp;
    }

    public void setMfaOtp(OtpVerification mfaOtp) {
        this.mfaOtp = mfaOtp;
    }

    public PendingOtp getPendingOtp() {
        return pendingOtp;
    }

    public void setPendingOtp(PendingOtp pendingOtp) {
        this.pendingOtp = pendingOtp;
    }

    public SfmcNonces getSfmcNonces() {
        return sfmcNonces;
    }

    public void setSfmcNonces(SfmcNonces sfmcNonces) {
        this.sfmcNonces = sfmcNonces;
    }

    public Integer getAttemptCount() {
        return attemptCount;
    }

    public void setAttemptCount(Integer attemptCount) {
        this.attemptCount = attemptCount;
    }

    public String getFavoriteStoresUpdated() {
        return favoriteStoresUpdated;
    }

    public void setFavoriteStoresUpdated(String favoriteStoresUpdated) {
        this.favoriteStoresUpdated = favoriteStoresUpdated;
    }
}
