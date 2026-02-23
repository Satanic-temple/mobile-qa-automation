package Pojo.API.fuellite;

import com.google.gson.annotations.SerializedName;

public class ActionData {

    @SerializedName("path")
    private String path;

    @SerializedName("share_text")
    private String shareText;

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getShareText() {
        return shareText;
    }

    public void setShareText(String shareText) {
        this.shareText = shareText;
    }
}
