package Pojo.API.fuelhub;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class FuelGradesGroupId {

    @SerializedName("abbr")
    private List<String> abbr;

    @SerializedName("grade")
    private String grade;

    @SerializedName("group_id")
    private Integer groupId;

    public List<String> getAbbr() {
        return abbr;
    }

    public void setAbbr(List<String> abbr) {
        this.abbr = abbr;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public Integer getGroupId() {
        return groupId;
    }

    public void setGroupId(Integer groupId) {
        this.groupId = groupId;
    }
}
