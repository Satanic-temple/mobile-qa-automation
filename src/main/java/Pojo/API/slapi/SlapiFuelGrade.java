package Pojo.API.slapi;

import com.google.gson.annotations.SerializedName;

public class SlapiFuelGrade {

    @SerializedName("abbr")
    private String abbr;

    @SerializedName("name")
    private String name;

    @SerializedName("order")
    private Integer order;

    @SerializedName("price")
    private Integer price;

    @SerializedName("grade_id")
    private String gradeId;

    @SerializedName("group_id")
    private Integer groupId;

    @SerializedName("cash_price")
    private Integer cashPrice;

    @SerializedName("product_id")
    private Integer productId;

    @SerializedName("price_label")
    private String priceLabel;

    @SerializedName("cash_price_label")
    private String cashPriceLabel;

    @SerializedName("fpis_abbr")
    private String fpisAbbr;

    @SerializedName("fpis_grade_id")
    private String fpisGradeId;

    public String getAbbr() {
        return abbr;
    }

    public void setAbbr(String abbr) {
        this.abbr = abbr;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getOrder() {
        return order;
    }

    public void setOrder(Integer order) {
        this.order = order;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getGradeId() {
        return gradeId;
    }

    public void setGradeId(String gradeId) {
        this.gradeId = gradeId;
    }

    public Integer getGroupId() {
        return groupId;
    }

    public void setGroupId(Integer groupId) {
        this.groupId = groupId;
    }

    public Integer getCashPrice() {
        return cashPrice;
    }

    public void setCashPrice(Integer cashPrice) {
        this.cashPrice = cashPrice;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getPriceLabel() {
        return priceLabel;
    }

    public void setPriceLabel(String priceLabel) {
        this.priceLabel = priceLabel;
    }

    public String getCashPriceLabel() {
        return cashPriceLabel;
    }

    public void setCashPriceLabel(String cashPriceLabel) {
        this.cashPriceLabel = cashPriceLabel;
    }

    public String getFpisAbbr() {
        return fpisAbbr;
    }

    public void setFpisAbbr(String fpisAbbr) {
        this.fpisAbbr = fpisAbbr;
    }

    public String getFpisGradeId() {
        return fpisGradeId;
    }

    public void setFpisGradeId(String fpisGradeId) {
        this.fpisGradeId = fpisGradeId;
    }
}
