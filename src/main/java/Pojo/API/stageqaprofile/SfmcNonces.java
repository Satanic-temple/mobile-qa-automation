package Pojo.API.stageqaprofile;

import com.google.gson.annotations.SerializedName;

public class SfmcNonces {

    @SerializedName("P2S")
    private String p2s;

    public String getP2s() {
        return p2s;
    }

    public void setP2s(String p2s) {
        this.p2s = p2s;
    }
}
