package Pojo.API.storepumps;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class FuelPump {

    @SerializedName("id")
    private String id;

    @SerializedName("title")
    private Integer title;

    @SerializedName("can_be_authorized")
    private Boolean canBeAuthorized;

    @SerializedName("is_offline")
    private Boolean isOffline;

    @SerializedName("grades")
    private List<Object> grades;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getTitle() {
        return title;
    }

    public void setTitle(Integer title) {
        this.title = title;
    }

    public Boolean getCanBeAuthorized() {
        return canBeAuthorized;
    }

    public void setCanBeAuthorized(Boolean canBeAuthorized) {
        this.canBeAuthorized = canBeAuthorized;
    }

    public Boolean getIsOffline() {
        return isOffline;
    }

    public void setIsOffline(Boolean offline) {
        isOffline = offline;
    }

    public List<Object> getGrades() {
        return grades;
    }

    public void setGrades(List<Object> grades) {
        this.grades = grades;
    }
}
