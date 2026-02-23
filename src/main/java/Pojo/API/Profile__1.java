
package Pojo.API;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Profile__1 {
   @JsonProperty("email")
    private String email;
    @JsonProperty("firstName")
    private String firstName;

    private String lastName;
    @JsonProperty("phoneNumber")
    private Long phoneNumber;

    private String loyaltyId;
    @JsonProperty("country")
    private String country;

    private String currentCountry;

    private Boolean isEmailVerified;

    private String digitalId;

    private Boolean isStudent;

    private String userType;

    private String enrollDate;

    private Integer rewardsPoints;

    private List<Object> requiredTerms;

    private Boolean isSmsVerified;

    private String currentOrderType;

    private List<Object> subscriptions;

    private Boolean trainingMode;

    private String userTags;

    private SubscriptionBenefitsOffered subscriptionBenefitsOffered;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public Long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(Long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getLoyaltyId() {
        return loyaltyId;
    }

    public void setLoyaltyId(String loyaltyId) {
        this.loyaltyId = loyaltyId;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCurrentCountry() {
        return currentCountry;
    }

    public void setCurrentCountry(String currentCountry) {
        this.currentCountry = currentCountry;
    }

    public Boolean getIsEmailVerified() {
        return isEmailVerified;
    }

    public void setIsEmailVerified(Boolean isEmailVerified) {
        this.isEmailVerified = isEmailVerified;
    }

    public String getDigitalId() {
        return digitalId;
    }

    public void setDigitalId(String digitalId) {
        this.digitalId = digitalId;
    }


    public Boolean getIsStudent() {
        return isStudent;
    }

    public void setIsStudent(Boolean isStudent) {
        this.isStudent = isStudent;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getEnrollDate() {
        return enrollDate;
    }

    public void setEnrollDate(String enrollDate) {
        this.enrollDate = enrollDate;
    }

    public Integer getRewardsPoints() {
        return rewardsPoints;
    }

    public void setRewardsPoints(Integer rewardsPoints) {
        this.rewardsPoints = rewardsPoints;
    }

    public List<Object> getRequiredTerms() {
        return requiredTerms;
    }

    public void setRequiredTerms(List<Object> requiredTerms) {
        this.requiredTerms = requiredTerms;
    }

    public Boolean getIsSmsVerified() {
        return isSmsVerified;
    }

    public void setIsSmsVerified(Boolean isSmsVerified) {
        this.isSmsVerified = isSmsVerified;
    }

    public String getCurrentOrderType() {
        return currentOrderType;
    }

    public void setCurrentOrderType(String currentOrderType) {
        this.currentOrderType = currentOrderType;
    }

    public List<Object> getSubscriptions() {
        return subscriptions;
    }

    public void setSubscriptions(List<Object> subscriptions) {
        this.subscriptions = subscriptions;
    }

    public Boolean getTrainingMode() {
        return trainingMode;
    }

    public void setTrainingMode(Boolean trainingMode) {
        this.trainingMode = trainingMode;
    }

    public String getUserTags() {
        return userTags;
    }

    public void setUserTags(String userTags) {
        this.userTags = userTags;
    }

    public SubscriptionBenefitsOffered getSubscriptionBenefitsOffered() {
        return subscriptionBenefitsOffered;
    }

    public void setSubscriptionBenefitsOffered(SubscriptionBenefitsOffered subscriptionBenefitsOffered) {
        this.subscriptionBenefitsOffered = subscriptionBenefitsOffered;
    }

}
