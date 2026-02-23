package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

public class ErrorDetails {

    @SerializedName("message")
    private String message;

    @SerializedName("description")
    private String description;

    @SerializedName("title")
    private String title;

    @SerializedName("code")
    private String code;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
