package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class PaymentMethodsWalletScreenConfigs {

    @SerializedName("screen_content")
    private List<String> screenContent;

    @SerializedName("show_learn_more")
    private Boolean showLearnMore;

    @SerializedName("learn_more_content")
    private PaymentMethodsLearnMoreContent learnMoreContent;

    public List<String> getScreenContent() {
        return screenContent;
    }

    public void setScreenContent(List<String> screenContent) {
        this.screenContent = screenContent;
    }

    public Boolean getShowLearnMore() {
        return showLearnMore;
    }

    public void setShowLearnMore(Boolean showLearnMore) {
        this.showLearnMore = showLearnMore;
    }

    public PaymentMethodsLearnMoreContent getLearnMoreContent() {
        return learnMoreContent;
    }

    public void setLearnMoreContent(PaymentMethodsLearnMoreContent learnMoreContent) {
        this.learnMoreContent = learnMoreContent;
    }
}
