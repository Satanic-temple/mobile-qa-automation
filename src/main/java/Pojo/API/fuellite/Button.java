package Pojo.API.fuellite;

import com.google.gson.annotations.SerializedName;

public class Button {

    @SerializedName("text")
    private String text;

    @SerializedName("bg_color")
    private String bgColor;

    @SerializedName("text_color")
    private String textColor;

    @SerializedName("action_data")
    private ActionData actionData;

    @SerializedName("action_type")
    private String actionType;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getBgColor() {
        return bgColor;
    }

    public void setBgColor(String bgColor) {
        this.bgColor = bgColor;
    }

    public String getTextColor() {
        return textColor;
    }

    public void setTextColor(String textColor) {
        this.textColor = textColor;
    }

    public ActionData getActionData() {
        return actionData;
    }

    public void setActionData(ActionData actionData) {
        this.actionData = actionData;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }
}
