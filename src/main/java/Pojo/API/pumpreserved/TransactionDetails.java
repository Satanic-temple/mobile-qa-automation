package Pojo.API.pumpreserved;

import com.google.gson.annotations.SerializedName;

public class TransactionDetails {

    @SerializedName("brand")
    private String brand;

    @SerializedName("amount")
    private Integer amount;

    @SerializedName("cardId")
    private String cardId;

    @SerializedName("cardName")
    private String cardName;

    @SerializedName("currency")
    private String currency;

    @SerializedName("companyId")
    private String companyId;

    @SerializedName("entryType")
    private String entryType;

    @SerializedName("batchNumber")
    private Integer batchNumber;

    @SerializedName("approvalCode")
    private String approvalCode;

    @SerializedName("payment_mode")
    private String paymentMode;

    @SerializedName("responseCode")
    private String responseCode;

    @SerializedName("vposDeviceId")
    private String vposDeviceId;

    @SerializedName("foreignAmount")
    private Integer foreignAmount;

    @SerializedName("splitSequence")
    private Integer splitSequence;

    @SerializedName("isSpwMastercard")
    private Boolean isSpwMastercard;

    @SerializedName("reportMaskedPan")
    private String reportMaskedPan;

    @SerializedName("paymentMediaType")
    private String paymentMediaType;

    @SerializedName("receiptMaskedPan")
    private String receiptMaskedPan;

    @SerializedName("paymentMediaNumber")
    private Integer paymentMediaNumber;

    @SerializedName("batchSequenceNumber")
    private Integer batchSequenceNumber;

    @SerializedName("hostTransactionTime")
    private Long hostTransactionTime;

    @SerializedName("customerReferenceNumber")
    private String customerReferenceNumber;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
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

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getEntryType() {
        return entryType;
    }

    public void setEntryType(String entryType) {
        this.entryType = entryType;
    }

    public Integer getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(Integer batchNumber) {
        this.batchNumber = batchNumber;
    }

    public String getApprovalCode() {
        return approvalCode;
    }

    public void setApprovalCode(String approvalCode) {
        this.approvalCode = approvalCode;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getVposDeviceId() {
        return vposDeviceId;
    }

    public void setVposDeviceId(String vposDeviceId) {
        this.vposDeviceId = vposDeviceId;
    }

    public Integer getForeignAmount() {
        return foreignAmount;
    }

    public void setForeignAmount(Integer foreignAmount) {
        this.foreignAmount = foreignAmount;
    }

    public Integer getSplitSequence() {
        return splitSequence;
    }

    public void setSplitSequence(Integer splitSequence) {
        this.splitSequence = splitSequence;
    }

    public Boolean getIsSpwMastercard() {
        return isSpwMastercard;
    }

    public void setIsSpwMastercard(Boolean isSpwMastercard) {
        this.isSpwMastercard = isSpwMastercard;
    }

    public String getReportMaskedPan() {
        return reportMaskedPan;
    }

    public void setReportMaskedPan(String reportMaskedPan) {
        this.reportMaskedPan = reportMaskedPan;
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

    public Integer getPaymentMediaNumber() {
        return paymentMediaNumber;
    }

    public void setPaymentMediaNumber(Integer paymentMediaNumber) {
        this.paymentMediaNumber = paymentMediaNumber;
    }

    public Integer getBatchSequenceNumber() {
        return batchSequenceNumber;
    }

    public void setBatchSequenceNumber(Integer batchSequenceNumber) {
        this.batchSequenceNumber = batchSequenceNumber;
    }

    public Long getHostTransactionTime() {
        return hostTransactionTime;
    }

    public void setHostTransactionTime(Long hostTransactionTime) {
        this.hostTransactionTime = hostTransactionTime;
    }

    public String getCustomerReferenceNumber() {
        return customerReferenceNumber;
    }

    public void setCustomerReferenceNumber(String customerReferenceNumber) {
        this.customerReferenceNumber = customerReferenceNumber;
    }
}
