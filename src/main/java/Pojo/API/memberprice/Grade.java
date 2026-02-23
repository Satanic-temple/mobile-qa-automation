package Pojo.API.memberprice;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Grade {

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

    @SerializedName("credit_price")
    private Integer creditPrice;

    @SerializedName("loyalty_street_price")
    private Integer loyaltyStreetPrice;

    @SerializedName("credit_price_label")
    private String creditPriceLabel;

    @SerializedName("locked_price")
    private Integer lockedPrice;

    @SerializedName("locked_price_label")
    private String lockedPriceLabel;

    @SerializedName("price_lock_savings")
    private Integer priceLockSavings;

    @SerializedName("price_lock_savings_label")
    private String priceLockSavingsLabel;

    @SerializedName("price_label")
    private String priceLabel;

    @SerializedName("original_street_price")
    private Integer originalStreetPrice;

    @SerializedName("loyalty_street_price_label")
    private String loyaltyStreetPriceLabel;

    @SerializedName("original_street_price_label")
    private String originalStreetPriceLabel;

    @SerializedName("discount_price")
    private Integer discountPrice;

    @SerializedName("discount_price_label")
    private String discountPriceLabel;

    @SerializedName("final_price")
    private Integer finalPrice;

    @SerializedName("final_price_label")
    private String finalPriceLabel;

    @SerializedName("discount")
    private Integer discount;

    @SerializedName("promptable_discounts")
    private List<PromptableDiscount> promptableDiscounts;

    @SerializedName("discount_label")
    private String discountLabel;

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

    public Integer getCreditPrice() {
        return creditPrice;
    }

    public void setCreditPrice(Integer creditPrice) {
        this.creditPrice = creditPrice;
    }

    public Integer getLoyaltyStreetPrice() {
        return loyaltyStreetPrice;
    }

    public void setLoyaltyStreetPrice(Integer loyaltyStreetPrice) {
        this.loyaltyStreetPrice = loyaltyStreetPrice;
    }

    public String getCreditPriceLabel() {
        return creditPriceLabel;
    }

    public void setCreditPriceLabel(String creditPriceLabel) {
        this.creditPriceLabel = creditPriceLabel;
    }

    public Integer getLockedPrice() {
        return lockedPrice;
    }

    public void setLockedPrice(Integer lockedPrice) {
        this.lockedPrice = lockedPrice;
    }

    public String getLockedPriceLabel() {
        return lockedPriceLabel;
    }

    public void setLockedPriceLabel(String lockedPriceLabel) {
        this.lockedPriceLabel = lockedPriceLabel;
    }

    public Integer getPriceLockSavings() {
        return priceLockSavings;
    }

    public void setPriceLockSavings(Integer priceLockSavings) {
        this.priceLockSavings = priceLockSavings;
    }

    public String getPriceLockSavingsLabel() {
        return priceLockSavingsLabel;
    }

    public void setPriceLockSavingsLabel(String priceLockSavingsLabel) {
        this.priceLockSavingsLabel = priceLockSavingsLabel;
    }

    public String getPriceLabel() {
        return priceLabel;
    }

    public void setPriceLabel(String priceLabel) {
        this.priceLabel = priceLabel;
    }

    public Integer getOriginalStreetPrice() {
        return originalStreetPrice;
    }

    public void setOriginalStreetPrice(Integer originalStreetPrice) {
        this.originalStreetPrice = originalStreetPrice;
    }

    public String getLoyaltyStreetPriceLabel() {
        return loyaltyStreetPriceLabel;
    }

    public void setLoyaltyStreetPriceLabel(String loyaltyStreetPriceLabel) {
        this.loyaltyStreetPriceLabel = loyaltyStreetPriceLabel;
    }

    public String getOriginalStreetPriceLabel() {
        return originalStreetPriceLabel;
    }

    public void setOriginalStreetPriceLabel(String originalStreetPriceLabel) {
        this.originalStreetPriceLabel = originalStreetPriceLabel;
    }

    public Integer getDiscountPrice() {
        return discountPrice;
    }

    public void setDiscountPrice(Integer discountPrice) {
        this.discountPrice = discountPrice;
    }

    public String getDiscountPriceLabel() {
        return discountPriceLabel;
    }

    public void setDiscountPriceLabel(String discountPriceLabel) {
        this.discountPriceLabel = discountPriceLabel;
    }

    public Integer getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(Integer finalPrice) {
        this.finalPrice = finalPrice;
    }

    public String getFinalPriceLabel() {
        return finalPriceLabel;
    }

    public void setFinalPriceLabel(String finalPriceLabel) {
        this.finalPriceLabel = finalPriceLabel;
    }

    public Integer getDiscount() {
        return discount;
    }

    public void setDiscount(Integer discount) {
        this.discount = discount;
    }

    public List<PromptableDiscount> getPromptableDiscounts() {
        return promptableDiscounts;
    }

    public void setPromptableDiscounts(List<PromptableDiscount> promptableDiscounts) {
        this.promptableDiscounts = promptableDiscounts;
    }

    public String getDiscountLabel() {
        return discountLabel;
    }

    public void setDiscountLabel(String discountLabel) {
        this.discountLabel = discountLabel;
    }
}
