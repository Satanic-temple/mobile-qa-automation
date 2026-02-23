package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class TopLevelLearnMoreContent {

    @SerializedName("title")
    private String title;

    @SerializedName("body")
    private List<String> body;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getBody() {
        return body;
    }

    public void setBody(List<String> body) {
        this.body = body;
    }
}
