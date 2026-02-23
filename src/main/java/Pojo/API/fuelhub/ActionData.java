package Pojo.API.fuelhub;

import com.google.gson.annotations.SerializedName;

public class ActionData {

    @SerializedName("path")
    private Object path;

    @SerializedName("share_text")
    private Object shareText;

    public Object getPath() {
        return path;
    }

    public void setPath(Object path) {
        this.path = path;
    }

    public Object getShareText() {
        return shareText;
    }

    public void setShareText(Object shareText) {
        this.shareText = shareText;
    }
}
