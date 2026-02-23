package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

public class CountryBanners {

    @SerializedName("differentCountryBanner")
    private String differentCountryBanner;

    @SerializedName("sameCountryBanner")
    private String sameCountryBanner;

    @SerializedName("sameCountryBannerLearnMore")
    private SameCountryBannerLearnMore sameCountryBannerLearnMore;

    public String getDifferentCountryBanner() {
        return differentCountryBanner;
    }

    public void setDifferentCountryBanner(String differentCountryBanner) {
        this.differentCountryBanner = differentCountryBanner;
    }

    public String getSameCountryBanner() {
        return sameCountryBanner;
    }

    public void setSameCountryBanner(String sameCountryBanner) {
        this.sameCountryBanner = sameCountryBanner;
    }

    public SameCountryBannerLearnMore getSameCountryBannerLearnMore() {
        return sameCountryBannerLearnMore;
    }

    public void setSameCountryBannerLearnMore(SameCountryBannerLearnMore sameCountryBannerLearnMore) {
        this.sameCountryBannerLearnMore = sameCountryBannerLearnMore;
    }
}
