package Pojo.API.stageqaprofile;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class StageQAProfile {

    @SerializedName("username")
    private String username;

    @SerializedName("email")
    private String email;

    @SerializedName("mobile_number")
    private String mobileNumber;

    @SerializedName("account_status_flag")
    private String accountStatusFlag;

    @SerializedName("account_status")
    private String accountStatus;

    @SerializedName("verifications")
    private Verifications verifications;

    @SerializedName("wallet_status")
    private String walletStatus;

    @SerializedName("attributes")
    private List<Attribute> attributes;

    @SerializedName("account_merge")
    private List<Object> accountMerge;

    @SerializedName("employee_id")
    private String employeeId;

    @SerializedName("first_name")
    private String firstName;

    @SerializedName("last_name")
    private String lastName;

    @SerializedName("postal_code")
    private String postalCode;

    @SerializedName("last_transaction")
    private LastTransaction lastTransaction;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getAccountStatusFlag() {
        return accountStatusFlag;
    }

    public void setAccountStatusFlag(String accountStatusFlag) {
        this.accountStatusFlag = accountStatusFlag;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    public Verifications getVerifications() {
        return verifications;
    }

    public void setVerifications(Verifications verifications) {
        this.verifications = verifications;
    }

    public String getWalletStatus() {
        return walletStatus;
    }

    public void setWalletStatus(String walletStatus) {
        this.walletStatus = walletStatus;
    }

    public List<Attribute> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<Attribute> attributes) {
        this.attributes = attributes;
    }

    public List<Object> getAccountMerge() {
        return accountMerge;
    }

    public void setAccountMerge(List<Object> accountMerge) {
        this.accountMerge = accountMerge;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public LastTransaction getLastTransaction() {
        return lastTransaction;
    }

    public void setLastTransaction(LastTransaction lastTransaction) {
        this.lastTransaction = lastTransaction;
    }
}
