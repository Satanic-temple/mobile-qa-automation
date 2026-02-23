package Pojo.API.preferences;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class PreferencesResponse {

    @SerializedName("preferences")
    private List<Preference> preferences;

    public List<Preference> getPreferences() {
        return preferences;
    }

    public void setPreferences(List<Preference> preferences) {
        this.preferences = preferences;
    }
}
