package Pojo.API.slapi;

import com.google.gson.annotations.SerializedName;

public class SlapiHours {

    @SerializedName("message")
    private String message;

    @SerializedName("operating")
    private Object operating;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getOperating() {
        return operating;
    }

    public void setOperating(Object operating) {
        this.operating = operating;
    }
}
