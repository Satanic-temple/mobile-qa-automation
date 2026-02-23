package Pojo.API;


public class UserRegistration {

    private String mobileNumber;
    private String emailId;
    private String appName;
    private String firstName;
    private String lastName;
    private String zipCode;
    private String country;

    public UserRegistration() {
    }


    public void setAppName(String appName) {
        this.appName = appName;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getAppName() {
        return appName;
    }

    public String getEmailId() {
        return emailId;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCountry(){return country;}



}
