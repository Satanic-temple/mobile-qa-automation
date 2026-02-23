
package Pojo.API;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SubscriptionBenefitsOffered {


    private Boolean isLive;

    private String displayContentWeb;

    private String displayContent;

    private String subSavingsText;

    private String savingsText;

    private String ctaText;


    public Boolean getIsLive() {
        return isLive;
    }

    public void setIsLive(Boolean isLive) {
        this.isLive = isLive;
    }

    public String getDisplayContentWeb() {
        return displayContentWeb;
    }

    public void setDisplayContentWeb(String displayContentWeb) {
        this.displayContentWeb = displayContentWeb;
    }

    public String getDisplayContent() {
        return displayContent;
    }

    public void setDisplayContent(String displayContent) {
        this.displayContent = displayContent;
    }

    public String getSubSavingsText() {
        return subSavingsText;
    }

    public void setSubSavingsText(String subSavingsText) {
        this.subSavingsText = subSavingsText;
    }

    public String getSavingsText() {
        return savingsText;
    }

    public void setSavingsText(String savingsText) {
        this.savingsText = savingsText;
    }

    public String getCtaText() {
        return ctaText;
    }

    public void setCtaText(String ctaText) {
        this.ctaText = ctaText;
    }

}
