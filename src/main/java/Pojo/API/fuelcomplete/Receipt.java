package Pojo.API.fuelcomplete;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Receipt {

    @SerializedName("date")
    private Long date;

    @SerializedName("loyalty_id")
    private String loyaltyId;

    @SerializedName("alt_id")
    private String altId;

    @SerializedName("store_id")
    private String storeId;

    @SerializedName("store")
    private Store store;

    @SerializedName("volume")
    private Double volume;

    @SerializedName("total")
    private String total;

    @SerializedName("payment_details")
    private List<PaymentDetail> paymentDetails;

    @SerializedName("payment")
    private Payment payment;

    @SerializedName("savings")
    private Savings savings;

    @SerializedName("fuel_price_lock")
    private Object fuelPriceLock;

    @SerializedName("offers")
    private List<Offer> offers;

    @SerializedName("offers_redeemed")
    private List<OfferRedeemed> offersRedeemed;

    @SerializedName("order_id")
    private String orderId;

    @SerializedName("sequence_id")
    private String sequenceId;

    @SerializedName("pump_number")
    private Integer pumpNumber;

    @SerializedName("fuel_grade")
    private String fuelGrade;

    @SerializedName("fuel_product_code")
    private String fuelProductCode;

    @SerializedName("fuel_price")
    private String fuelPrice;

    @SerializedName("store_price")
    private String storePrice;

    @SerializedName("original_street_price_label")
    private String originalStreetPriceLabel;

    @SerializedName("loyalty_street_price_label")
    private String loyaltyStreetPriceLabel;

    @SerializedName("final_price_label")
    private String finalPriceLabel;

    @SerializedName("entry_type")
    private String entryType;

    @SerializedName("additional_discounts")
    private List<Object> additionalDiscounts;

    @SerializedName("offers_display")
    private OffersDisplay offersDisplay;

    @SerializedName("loyalty_receipt")
    private List<String> loyaltyReceipt;

    @SerializedName("loyalty_points")
    private Object loyaltyPoints;

    @SerializedName("transaction_level_offer_breakdown")
    private List<TransactionLevelOfferBreakdown> transactionLevelOfferBreakdown;

    public Long getDate() {
        return date;
    }

    public void setDate(Long date) {
        this.date = date;
    }

    public String getLoyaltyId() {
        return loyaltyId;
    }

    public void setLoyaltyId(String loyaltyId) {
        this.loyaltyId = loyaltyId;
    }

    public String getAltId() {
        return altId;
    }

    public void setAltId(String altId) {
        this.altId = altId;
    }

    public String getStoreId() {
        return storeId;
    }

    public void setStoreId(String storeId) {
        this.storeId = storeId;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public Double getVolume() {
        return volume;
    }

    public void setVolume(Double volume) {
        this.volume = volume;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public List<PaymentDetail> getPaymentDetails() {
        return paymentDetails;
    }

    public void setPaymentDetails(List<PaymentDetail> paymentDetails) {
        this.paymentDetails = paymentDetails;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public Savings getSavings() {
        return savings;
    }

    public void setSavings(Savings savings) {
        this.savings = savings;
    }

    public Object getFuelPriceLock() {
        return fuelPriceLock;
    }

    public void setFuelPriceLock(Object fuelPriceLock) {
        this.fuelPriceLock = fuelPriceLock;
    }

    public List<Offer> getOffers() {
        return offers;
    }

    public void setOffers(List<Offer> offers) {
        this.offers = offers;
    }

    public List<OfferRedeemed> getOffersRedeemed() {
        return offersRedeemed;
    }

    public void setOffersRedeemed(List<OfferRedeemed> offersRedeemed) {
        this.offersRedeemed = offersRedeemed;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getSequenceId() {
        return sequenceId;
    }

    public void setSequenceId(String sequenceId) {
        this.sequenceId = sequenceId;
    }

    public Integer getPumpNumber() {
        return pumpNumber;
    }

    public void setPumpNumber(Integer pumpNumber) {
        this.pumpNumber = pumpNumber;
    }

    public String getFuelGrade() {
        return fuelGrade;
    }

    public void setFuelGrade(String fuelGrade) {
        this.fuelGrade = fuelGrade;
    }

    public String getFuelProductCode() {
        return fuelProductCode;
    }

    public void setFuelProductCode(String fuelProductCode) {
        this.fuelProductCode = fuelProductCode;
    }

    public String getFuelPrice() {
        return fuelPrice;
    }

    public void setFuelPrice(String fuelPrice) {
        this.fuelPrice = fuelPrice;
    }

    public String getStorePrice() {
        return storePrice;
    }

    public void setStorePrice(String storePrice) {
        this.storePrice = storePrice;
    }

    public String getOriginalStreetPriceLabel() {
        return originalStreetPriceLabel;
    }

    public void setOriginalStreetPriceLabel(String originalStreetPriceLabel) {
        this.originalStreetPriceLabel = originalStreetPriceLabel;
    }

    public String getLoyaltyStreetPriceLabel() {
        return loyaltyStreetPriceLabel;
    }

    public void setLoyaltyStreetPriceLabel(String loyaltyStreetPriceLabel) {
        this.loyaltyStreetPriceLabel = loyaltyStreetPriceLabel;
    }

    public String getFinalPriceLabel() {
        return finalPriceLabel;
    }

    public void setFinalPriceLabel(String finalPriceLabel) {
        this.finalPriceLabel = finalPriceLabel;
    }

    public String getEntryType() {
        return entryType;
    }

    public void setEntryType(String entryType) {
        this.entryType = entryType;
    }

    public List<Object> getAdditionalDiscounts() {
        return additionalDiscounts;
    }

    public void setAdditionalDiscounts(List<Object> additionalDiscounts) {
        this.additionalDiscounts = additionalDiscounts;
    }

    public OffersDisplay getOffersDisplay() {
        return offersDisplay;
    }

    public void setOffersDisplay(OffersDisplay offersDisplay) {
        this.offersDisplay = offersDisplay;
    }

    public List<String> getLoyaltyReceipt() {
        return loyaltyReceipt;
    }

    public void setLoyaltyReceipt(List<String> loyaltyReceipt) {
        this.loyaltyReceipt = loyaltyReceipt;
    }

    public Object getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(Object loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }

    public List<TransactionLevelOfferBreakdown> getTransactionLevelOfferBreakdown() {
        return transactionLevelOfferBreakdown;
    }

    public void setTransactionLevelOfferBreakdown(List<TransactionLevelOfferBreakdown> transactionLevelOfferBreakdown) {
        this.transactionLevelOfferBreakdown = transactionLevelOfferBreakdown;
    }
}
