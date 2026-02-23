package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Pay {

    @SerializedName("channels")
    private List<String> channels;

    @SerializedName("isEnabled")
    private Boolean isEnabled;

    @SerializedName("isSplitSupported")
    private Boolean isSplitSupported;

    @SerializedName("splitSupportedPaymentModes")
    private List<String> splitSupportedPaymentModes;

    public List<String> getChannels() {
        return channels;
    }

    public void setChannels(List<String> channels) {
        this.channels = channels;
    }

    public Boolean getIsEnabled() {
        return isEnabled;
    }

    public void setIsEnabled(Boolean enabled) {
        isEnabled = enabled;
    }

    public Boolean getIsSplitSupported() {
        return isSplitSupported;
    }

    public void setIsSplitSupported(Boolean splitSupported) {
        isSplitSupported = splitSupported;
    }

    public List<String> getSplitSupportedPaymentModes() {
        return splitSupportedPaymentModes;
    }

    public void setSplitSupportedPaymentModes(List<String> splitSupportedPaymentModes) {
        this.splitSupportedPaymentModes = splitSupportedPaymentModes;
    }
}
