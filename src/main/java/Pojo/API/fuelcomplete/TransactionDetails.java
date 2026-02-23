package Pojo.API.fuelcomplete;

import com.google.gson.annotations.SerializedName;

public class TransactionDetails {

    @SerializedName("amount")
    private Integer amount;

    @SerializedName("approvalCode")
    private String approvalCode;

    @SerializedName("cardId")
    private String cardId;

    @SerializedName("cardName")
    private String cardName;

    @SerializedName("companyId")
    private String companyId;

    @SerializedName("customerReferenceNumber")
    private String customerReferenceNumber;

    @SerializedName("entryType")
    private String entryType;

    @SerializedName("foreignAmount")
    private Integer foreignAmount;

    @SerializedName("hostTransactionTime")
    private Long hostTransactionTime;

    @SerializedName("isSpwMastercard")
    private Boolean isSpwMastercard;

    @SerializedName("paymentMediaNumber")
    private Integer paymentMediaNumber;

    @SerializedName("paymentMediaType")
    private String paymentMediaType;

    @SerializedName("receiptMaskedPan")
    private String receiptMaskedPan;

    @SerializedName("reportMaskedPan")
    private String reportMaskedPan;

    @SerializedName("brand")
    private String brand;

    @SerializedName("payment_mode")
    private String paymentMode;

    @SerializedName("currency")
    private String currency;

    @SerializedName("batchNumber")
    private Integer batchNumber;

    @SerializedName("batchSequenceNumber")
    private Integer batchSequenceNumber;

    @SerializedName("vposDeviceId")
    private Integer vposDeviceId;

    @SerializedName("responseCode")
    private Integer responseCode;

    @SerializedName("splitSequence")
    private Integer splitSequence;

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public String getApprovalCode() {
        return approvalCode;
    }

    public void setApprovalCode(String approvalCode) {
        this.approvalCode = approvalCode;
    }

    public String getCardId() {
        return cardId;
    }

    public void setCardId(String cardId) {
        this.cardId = cardId;
    }

    public String getCardName() {
        return cardName;
    }

    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getCustomerReferenceNumber() {
        return customerReferenceNumber;
    }

    public void setCustomerReferenceNumber(String customerReferenceNumber) {
        this.customerReferenceNumber = customerReferenceNumber;
    }

    public String getEntryType() {
        return entryType;
    }

    public void setEntryType(String entryType) {
        this.entryType = entryType;
    }

    public Integer getForeignAmount() {
        return foreignAmount;
    }

    public void setForeignAmount(Integer foreignAmount) {
        this.foreignAmount = foreignAmount;
    }

    public Long getHostTransactionTime() {
        return hostTransactionTime;
    }

    public void setHostTransactionTime(Long hostTransactionTime) {
        this.hostTransactionTime = hostTransactionTime;
    }

    public Boolean getIsSpwMastercard() {
        return isSpwMastercard;
    }

    public void setIsSpwMastercard(Boolean isSpwMastercard) {
        this.isSpwMastercard = isSpwMastercard;
    }

    public Integer getPaymentMediaNumber() {
        return paymentMediaNumber;
    }

    public void setPaymentMediaNumber(Integer paymentMediaNumber) {
        this.paymentMediaNumber = paymentMediaNumber;
    }

    public String getPaymentMediaType() {
        return paymentMediaType;
    }

    public void setPaymentMediaType(String paymentMediaType) {
        this.paymentMediaType = paymentMediaType;
    }

    public String getReceiptMaskedPan() {
        return receiptMaskedPan;
    }

    public void setReceiptMaskedPan(String receiptMaskedPan) {
        this.receiptMaskedPan = receiptMaskedPan;
    }

    public String getReportMaskedPan() {
        return reportMaskedPan;
    }

    public void setReportMaskedPan(String reportMaskedPan) {
        this.reportMaskedPan = reportMaskedPan;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Integer getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(Integer batchNumber) {
        this.batchNumber = batchNumber;
    }

    public Integer getBatchSequenceNumber() {
        return batchSequenceNumber;
    }

    public void setBatchSequenceNumber(Integer batchSequenceNumber) {
        this.batchSequenceNumber = batchSequenceNumber;
    }

    public Integer getVposDeviceId() {
        return vposDeviceId;
    }

    public void setVposDeviceId(Integer vposDeviceId) {
        this.vposDeviceId = vposDeviceId;
    }

    public Integer getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(Integer responseCode) {
        this.responseCode = responseCode;
    }

    public Integer getSplitSequence() {
        return splitSequence;
    }

    public void setSplitSequence(Integer splitSequence) {
        this.splitSequence = splitSequence;
    }
}
