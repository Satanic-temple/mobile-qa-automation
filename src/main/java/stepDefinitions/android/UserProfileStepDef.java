package stepDefinitions.android;

import APIUtils.consumerAppAPIHandler;
import config.Configuration;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.PageManager;
import pageObjects.UserProfile;
import utils.Reporter;
import base.CommonActions;

import java.io.IOException;

import static utils.WaitUtils.waitForSeconds;

public class UserProfileStepDef extends CommonActions{
    private static final Logger log = LoggerFactory.getLogger(UserProfileStepDef.class);
    PageManager pages = PageManager.getInstance();
    UserProfile userProfile = pages.getUserProfile();
    HomePage homePage = pages.getHomePage();
    LoginPage loginPage = pages.getLoginPage();
    private Configuration config;
    Response response;

    @And("user make the {string} payment method default")
    public void userMakeThePaymentMethodDefault(String paymentMethodName) throws InterruptedException {
        userProfile.makeDefaultPayment(paymentMethodName);
    }

    @And("user reorder products from order history")
    public void userReorderProductFromOrderHistory() throws InterruptedException {
        userProfile.reorderProductFromOrderHistory();
    }

    @And("the user logs out from the app")
    public void theUserLogsOutFromTheApp() throws InterruptedException {
//        PageManager pages = PageManager.getInstance();
//        LoginPage loginPage = pages.getLoginPage();
//        homePage.userTapsOnBackButtonFrom7ElevenLandingPage();
//        homePage.clickCancel();
//        homePage.navigateToUserProfile();
//        userProfile.profileSignOut();
//        userProfile.confirmSignOut();
//        loginPage.signInOrRegisterButtonIsVisible();
    }
    //Saranya

    @And("verify sign in or register button is visible")
    public void verifySignInOrRegisterButtonIsVisible() {
        loginPage.signInOrRegisterButtonIsVisible();
    }

    @Then("click on Payment Methods")
    public void clickOnPaymentMethod() {
        userProfile.clickOnPaymentMethod();
    }

    @And("user clicks on account details")
    public void userClicksOnAccountDetails() {
        userProfile.clickOnAccountDetails();
    }

    @And("validates account details field values are equals to {string}, {string}, {string}, {string}, {string}")
    public void validatesAccountDetailsFieldValuesAreEqualsTo(String mobileNumber, String email, String firstName, String lastName, String validZipCode) {
        userProfile.validateAccountDetailsFieldValues(mobileNumber, email, firstName, lastName, validZipCode);
    }

    @And("the user logs out from the user profile")
    public void theUserLogsOutFromTheApps() throws InterruptedException {
        homePage.navigateToUserProfileFromHomePage();
        userProfile.profileSignOut();
        userProfile.confirmSignOut();
        loginPage.signInOrRegisterButtonIsVisible();
    }

    @And("the user logs out from the user profile without entering address")
    public void theUserLogsOutFromTheAppsWithoutEnteringAddress() throws InterruptedException {
        homePage.verifyHomePage();
        homePage.navigateToUserProfileFromHomePageWithoutEnteringAddress();
        userProfile.profileSignOut();
        userProfile.confirmSignOut();
        loginPage.signInOrRegisterButtonIsVisible();
    }

    @And("the user clicks on back button on account details page")
    public void theUserClicksOnBackButtonOnAccountDetailsPage() {
        userProfile.accountDetails_clickOnBackBtn();
    }

    @And("user logs out from profile screen")
    public void userLogsOutFromProfileScreen() throws InterruptedException {
        //this method steps does not have steps to navigate to profile screen.
        // You have to be on profile screen before executing this step.
        // Please do not put any navigation from other tabs to profile screen in this step definition
        userProfile.profileSignOut();
        userProfile.confirmSignOut();
        loginPage.signInOrRegisterButtonIsVisible();
    }

    @And("user is navigated to user profile screen and click Merge Account")
    public void userIsNavigatedToUserProfileScreenAndClickMergeAccount() {
        waitForSeconds(3);
        homePage.clickOnUserProfile();
        waitForSeconds(3);
        userProfile.clickMergeAccountsAndPoints();
    }

    @Then("user selects preferred search method")
    public void userSelectsPreferredSearchMethod() {

        userProfile.clickSearchByPhoneNumber();
    }

    public void userTapsOnVerify() {
        userProfile.UserTapsOnVerify();
    }

    @Then("the user enters other Account {string}")
    public void theUserEntersOtherAccount(String phoneNumber) throws IOException, InterruptedException {
        response = consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", phoneNumber);
        if (response.getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(phoneNumber);
        }
        loginPage.otherUserLogin(phoneNumber);
        waitForSeconds(5);

    }

    @Then("verify Contact support is Displayed")
    public void verifyContactSupportIsDisplayed() {

        userProfile.isContactSupportDisplayed();
    }

    @And("user validate order history page for recent order for status {string} {string}")
    public void validateOrderHistoryForStatus(String status, String country) {
        userProfile.validateOrderHistoryForStatus(status, country);
    }

    @And("user select currently placed order in order history page")
    public void userSelectCurrentlyPlacedOrderInOrderHistoryPage() {
        userProfile.clickOnRecentOrder();
    }

    @And("user is navigated to account details")
    public void userIsNavigatedToAccountDetails() {

        userProfile.userIsNavigatedToAccountDetails();
    }

    @And("user is navigated to Manage Wallet details")
    public void userIsNavigatedToManageWallet() {
        userProfile.userIsNavigatedToManageWallet();
    }

    @And("user set Wallet as default pay in Manage Wallet details page")
    public void userSetWalletAsDefaultPay() {
        userProfile.setWalletAsDefaultPaymentOnManageWalletPage();
    }

    @And("user is checking the email notifications set to {string} in In-App Notifications of Preferences page")
    public void userIsNavigatedToPreferences(String isEnabled) {
        userProfile.userIsNavigatedToPreferences();
        userProfile.userTapsOnNotificationsInPreferences();
        userProfile.userChecksInAppNotificationsScreenshots(isEnabled);

    }

    @Then("user validates Refer A Friend screen")
    public void userValidatesReferAFriendScreen() {
        userProfile.validateReferAFriendScreen();
        userProfile.tapOnShareCodeButton();
    }

    @Then("user copies referral code from Refer A Friend screen")
    public void validatesReferAFriendScreen() {
        userProfile.validateReferAFriendScreen();
    }

    @Then("user navigates back from Refer A Friend screen")
    public void navigateFromReferAFriendScreen() {
        userProfile.tapOnBackButton();
    }

    @Then("user validates the referral credit in Refer A Friend screen")
    public void validatesReferralCreditInReferAFriendScreen() {
        userProfile.validatesReferralCredit();
    }

    @Then("user validates the referral credit for {string} credit in Refer A Friend screen")
    public void validatesReferralCreditCountInReferAFriendScreen(String count) {
        userProfile.validatesReferralCreditCount(count);
    }

    @And("user click on back button on Order History")
    public void userClickOnBackButtonOnOrderHistory() {
        userProfile.userClickOnBackFromOrderHistory();
    }

    @And("user validate order history page for 2nd Canceled order for status {string} {string}")
    public void validateOrderHistoryFor2ndCancelledStatus(String status, String country) {

        userProfile.validateOrderHistoryFor2ndOrderStatus(status, country);
    }

    @And("user validate order history page for 1st Canceled order for status {string} {string}")
    public void validateOrderHistoryFor1stCancelledStatus(String status, String country) {
        userProfile.validateOrderHistoryFor1stCanceledOrderStatus(status, country);
    }


    @And("validates account details field values of speedway are equals to {string}, {string}, {string}, {string}")
    public void validatesAccountDetailsFieldValuesOfSpeedWayAreEqualsTo(String mobileNumber, String email, String firstName, String lastName) {
        userProfile.validateAccountDetailsFieldValuesSpeedWay(mobileNumber, email, firstName, lastName);
    }

    @And("verify continue as guest button is visible")
    public void verifyContinueAsGuestButtonIsVisible() {
        loginPage.continueAsGuestButtonIsVisible();
    }

    @And("user select currently placed seven-Eleven order in order history page")
    public void userSelectCurrentlyPlacedSevenElevenOrderInOrderHistoryPage() {
        userProfile.clickOnRecentOrderForSevenEleven();
    }

    @And("user select currently placed {string} order in order history page")
    public void userSelectCurrentlyPlacedOrderInOrderHistoryPage(String restaurant) {
        userProfile.clickOnRecentOrderForRestaurant(restaurant);
    }

    @And("user validate order history page for 2nd Complete order for status {string} {string}")
    public void validateOrderHistoryFor2ndCompleteStatus(String status, String country) {
        userProfile.validateOrderHistoryFor2ndOrderStatus(status, country);
    }

    @And("user validate order history page for 1st Complete order for status {string} {string}")
    public void validateOrderHistoryFor1stCompleteStatus(String status, String country) {
        userProfile.validateOrderHistoryFor1stCanceledOrderStatus(status, country);
    }

    @Then("all expected filters should be visible after swiping through the filter list")
    public void allExpectedFiltersShouldBeVisibleAfterSwipingThroughTheFilterList() {
        userProfile.validateAllFiltersAreVisibleAfterSwipe();
    }

    @And("taps on clear filters")
    public void tapsOnClearFilters() {
        userProfile.clearFilter();
    }

    @And("tap on filters")
    public void tapOnFilters() {
        userProfile.clickOnFilter();
    }

    @And("verify user is on edit card details screen and default payment method toggle is on")
    public void verifyUserIsOnEditCardDetailsScreenAndDefaultPaymentMethodToggleIsOn() {
        userProfile.verifyUserOnEditCardDetailsScreenAndDefaultPaymentMethodToggleOn();
    }

    @Then("user taps on No start shopping")
    public void userTapsOnNoStartShopping() {
        userProfile.noStartShopping();
    }

    @And("user select the Refer a Friend from User Profile")
    public void userSelectTheReferAFriendLine() {
        userProfile.referAFriendScreen();
    }

    @Then("verify How It Works section in screen")
    public void verifyHowItWorksSectionInScreen() {
        userProfile.howItworks();

    }

    @Then("the user taps on legal")
    public void tapsOnLegal() {
        userProfile.LegalTap();
    }

    @Then("the user click on Terms and Conditions")
    public void tapOnTermsandConditions() {
        userProfile.TermsAndConditions();
    }

    @And("the user validate the Terms And Conditions Web Page")
    public void TermsAndCondition() {
        userProfile.TermsAndConditionsScreenValidation();
    }

    @And("the user validate the Terms And Conditions Web Page for guest user")
    public void TermsAndConditionForGuestUser() {
        userProfile.TermsAndConditionsScreenValidationForGuestUser();
    }

    @Then("the user click back button")
    public void BackBtn() {
        userProfile.BackBtnForLegalPage();
    }

    @Then("the user click back button on terms and conditions")
    public void BackBtnOnTermsAndConditions() {
        userProfile.BackBtnOnTermsAndConditions();
    }

    @And("the user click on Privacy Policy Tab")
    public void PrivacyPolicy() {
        userProfile.ClickOnPrivacyPolicyTab();
    }

    @And("the user validate the Privacy Policy Web Page")
    public void PrivacyPolicyScreen() {
        userProfile.PrivacyPolicyScreenValidation();
    }


    @And("user clicks on arrow beside the non default Credit or Debit card.")
    public void userClicksOnArrowBesideTheNonDefaultCreditOrDebitCard() {
        // Write code here that turns the phrase above into concrete actions
        userProfile.clickOnArrowBesideTheNonDefaultCard();

    }

    @Then("user click on Name tab on account details page")
    public void ClickOnNameTab() {
        userProfile.TabOnName();
    }

    @And("user enter {string}, {string} on account details page  and click on save")
    public void userEnterFirstNameLastNameAndClickOnContinue(String firstName, String lastName) {
        userProfile.enterFirstName(firstName);
        userProfile.enterLastName(lastName);
        userProfile.clickSave();
    }

    @Then("the user click on Zip Code")
    public void clickOnZipOrPostalCode() {

        userProfile.clickOnZipCode();
    }

    @Then("the user enter new Zip Code  {string}, {string}")
    public void EnterNewZipCode(String country, String zipCode) throws InterruptedException, IOException {
        userProfile.enterzipcode(country, zipCode);
    }

    @And("the user validate the Terms and Policy Pop up is displayed")
    public void TermsPolicyPopup() {
        loginPage.navigateToTab("Terms and Privacy");
        userProfile.TermsAndPrivacyPopUp();
    }

    @Then("the user click on Terms and Conditions CA text")
    public void TermsAndConditionsLinkCA() {
        loginPage.navigateToTab("Terms and Privacy");
        userProfile.TermsAndConditionslinkCA();
    }

    @Then("the user click on Terms and Conditions US text")
    public void TermsAndConditionsLinkUS() {
        loginPage.navigateToTab("Terms and Privacy");
        userProfile.TermsAndConditionslinkUS();
    }

    @Then("the user click on Privacy Policy CA text")
    public void PrivacyPolicyLinkCA() {
        loginPage.navigateToTab("Terms and Privacy");
        userProfile.PrivacyPolicyLinkCA();
    }

    @Then("the user click on Privacy Policy US text")
    public void PrivacyPolicyLinkUS() {
        loginPage.navigateToTab("Terms and Privacy");
        userProfile.PrivacyPolicyLinkUS();
    }

    @And("the user click the checkbox on popup")
    public void Clickcheckbox() {
//        loginPage.navigateToTab("Terms and Privacy");
        userProfile.clickTermsAndPrivacyCheckbox();
    }


    @Then("user verifies the zip Code is updated")
    public void verfiyzipcode() {
        userProfile.verifyZipCode();
    }


    @And("verify user is on edit card details screen and default payment method toggle is off")
    public void verifyUserIsOnEditCardDetailsScreenAndDefaultPaymentMethodToggleIsOff() {
        userProfile.verifyUserOnEditCardDetailsScreenAndDefaultPaymentMethodToggleOff();
    }

    @And("the user click on California Consumer Privacy Tab")
    public void clickOnCaliforniaConsumerPrivacy() {
        userProfile.ClickOnCaliforniaConsumerPrivacyTab();
    }

    @And("the user validate California Consumer Privacy Page")
    public void validateCaliforniaConsumerPrivacyScreen() {
        userProfile.californiaConsumerPrivacyScreenValidation();
    }

    @And("the user click on Cleaning Product Act Menu Item Tab")
    public void clickOnCleaningProductActMenuItem() {
        userProfile.ClickOnCleaningProductActMenuItemTab();
    }

    @And("the user validate the Cleaning Product Act Menu Item Page")
    public void validateCleaningProductActMenuItemScreen() {
        userProfile.cleaningProductActMenuItemScreenValidation();
    }

    @And("the user click on do not share info Tab")
    public void doNotShareInfoTab() {
        userProfile.ClickOnDoNotSellOrShareInfoTab();
    }

    @And("the user validate the do not share info Page")
    public void doNotShareInfoScreen() {
        userProfile.doNotSellOrShareInfoTabScreenValidation();
    }

    @And("user validate popup message on do not share info page")
    public void userValidatePopupMessageOnDoNotShareInfoPage() {
        userProfile.validatePopUpMessage();
    }

    @And("user click on submit button by selecting a state")
    public void userClickOnSubmitButtonBySelectingAState() {
        userProfile.clickOnSubmitBtnBySelectingState();
    }

    @Then("user verifies do not sell page after selecting state")
    public void userVerifiesDoNotSellPageAfterSelectingState() {
        userProfile.validateDoNotSellPageAfterSelectingState();
    }

    @And("user clicks on sevenEleven Employees")
    public void userClicksOnSevenElevenEmployees() {
        userProfile.clickOnSevenElevenEmployees();
    }


    @And("user enters {string} ID in Employee Id textbox")
    public void userEntersIDInEmployeeIdTextbox(String ID) {
        userProfile.userEntersIDInEmployeeIdTextbox(ID);
    }

    @And("user validates verify CTA is not shown")
    public void userValidatesVerifyCTAIsNotShown() {
        userProfile.userValidatesVerifyCTAIsNotShown();
    }

    @And("user validates verify CTA is displayed and click on verify")
    public void userValidatesVerifyCTAIsDisplayedAndClickOnVerify() {
        userProfile.userValidatesVerifyCTAIsDisplayedAndClickOnVerify();
    }

    @And("user validates verified toast message is displayed")
    public void userValidatesVerifiedToastMessageIsDisplayed() {
        userProfile.userValidatesVerifiedToastMessageIsDisplayed();
    }

    @And("user click on back button on Employee Verification")
    public void userClickOnBackButtonOnEmployeeVerification() {
        userProfile.userClickOnBackButtonOnEmployeeVerification();
    }

    @And("the user taps on 7-Eleven Employee")
    public void theUserTapsOnElevenEmployee() throws InterruptedException {
        userProfile.ElevenEmployeeTap();
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }


    @Then("user verify the credit tab in Refer a Friend screen")
    public void userVerifyTheCreditTabInReferAFriendScreen() {
        userProfile.referCreditTab();
    }

    @And("user close user profile")
    public void userCloseUserProfile() {
        userProfile.userCloseUserProfile();
    }

    @And("click on i button of Fuel and verify {string}")
    public void clickOnIButtonOfFuelAndVerify(String EmployeeDiscount) {
        userProfile.userClickOnIiconFromFuelStoreAndVerifyDiscount(EmployeeDiscount);


    }

    @Then("the user taps on Community Discounts")
    public void tapsOnCommunityDiscounts() {
        userProfile.tapOnCommunityDiscounts();
    }

    @Then("the user taps on verifyWithIdMe")
    public void theUserTapsOnVerifyWithIdMe() {
        userProfile.tapOnVerifyWithIdMe();
    }

    @And("the user validate id.me screen")
    public void theUseridMeScreen() {
        userProfile.validateIdMeScreen();
    }

    @Then("the user click on What is id me text")
    public void theUserClickOnWhatIsIdMe() {
        userProfile.whatIsIdWithMe();
    }

    @And("the user validate What is id me screen")
    public void theUserValidateWhatIsIdMeScreen() {
        userProfile.validateWhatIsIdMeScreen();
    }

    @Then("the user validate community discount screen")
    public void theUserValidateCommunityDiscountScreen() {
        userProfile.validateCommunityDiscountScreen();
    }

    @And("the user click on Terms and Conditions on Community Discounts page")
    public void theUserClickOnTermsAndConditionsOnCommunityDiscountsPage() {
        userProfile.clickOnTermsAndConditionLink();
    }

    @And("the user click on Continue To Sign In")
    public void theUserClickOnContinueToSignIn() {
        userProfile.clickOnContinueToSignIn();
    }

    @Then("the user enter email address and password {string}, {string}")
    public void theUserEnterEmailAddressAndPassword(String email, String password) {
        userProfile.enterEmailAddressAndPassword(email, password);
    }

    @Then("the user click on Sign In button")
    public void theUserClickOnSignInButton() {
        userProfile.clickOnSignInButton();
    }

    @Then("the user click on Return To app button")
    public void theUserClickOnReturnToAppButton() {
        userProfile.clickReturnToAppBtn();
    }

    @And("verify {string} {int} off message display on screen")
    public void verifyStudentDiscountAppliedOffMessageDisplayOnScreen(String expectedMsg, int expectedDiscount) {
        userProfile.validatedStudentGoldPassDiscountAndMessage(expectedMsg, expectedDiscount);
    }

    @Then("user clicks on transaction history in user profile")
    public void userClicksOnTransactionHistoryInUserProfile() {
        userProfile.clickOnTransactionHistory();
    }

    @And("user selects a seven eleven transaction where deals applied")
    public void userSelectsASevenElevenTransactionWhereDealsApplied() {
        userProfile.selectDealsBasedTransaction();
    }

    @Then("user taps on i button of applied deals of selected transaction for seven eleven")
    public void userTapsOnIButtonOfAppliedDealsOfSelectedTransactionForSevenEleven() {
        userProfile.clickOnIbuttonapplieddeals711();

    }

    @And("user click on close button in bottom sheet to close deals applied page for seven eleven")
    public void userClickOnCloseButtonInBottomSheetToCloseDealsAppliedPageForSevenEleven() {
        userProfile.closeIBottomSheetWithCloseButton();

    }

    @And("user taps outside of bottom sheet to close deals applied page for seven eleven")
    public void userTapsOutsideOfBottomSheetToCloseDealsAppliedPageForSevenEleven() {
        userProfile.closeIBottomSheetWithOutsideClick();

    }

    @And("user selects a seven eleven transaction in transaction history")
    public void userSelectsASevenElevenTransactionFromHistory() {
        userProfile.selectTransactionsFromTransactionHistory711();

    }

    @Then("user taps on i button of {string} of selected transaction for seven eleven")
    public void userTapsOnIButtonOfSavedMoneyOfSelectedTransactionForSevenEleven(String rewardType) {
        userProfile.clickOnIButtonSavedOrder711(rewardType);
    }

    @And("user click on close button in bottom sheet to {string} page for seven eleven")
    public void userClickOnCloseButtonInBottomSheetToCloseSavedMoneyAppliedPageForSevenEleven(String rewardType) {
        userProfile.closeSavedOnOrderByCloseButton(rewardType);
    }

    @Then("user click on Email on account details page")
    public void ClickOnEmailTab() {
        userProfile.EmailTab();
    }

    @Then("user enters new email id on account details page")
    public void userEntersnewEmailId() {
        userProfile.userEntersNewEmailId();
    }


    @Then("user delete existing card")
    public void userDeleteExistingCard() {
        userProfile.deleteExistingCard();
    }

    @Then("user {string} in user profile under account section")
    public void userChangeExistingMobileNumber(String mobileNumber) {
        userProfile.changeExistingMobileNumber(mobileNumber);
    }

    @And("the user validate the Terms And Conditions Page after changing country")
    public void TermsAndConditionPage() {
        userProfile.TermsAndConditionsPageValidation();
    }

    @And("the user validate the Consumer Privacy Policy Page after changing country")
    public void ConsumerPrivacyPolicyScreen() {
        userProfile.ConsumerPrivacyPolicyScreenValidation();
    }

    @And("the user validate Terms and Condition screen")
    public void theUserValidateTermsAndConditionScreen() {
        userProfile.validateTermsAndConditionScreen();
    }

    @Then("the user click on close button")
    public void theUserClickOnCloseButton() {
        userProfile.clickOnCloseButton();
    }

    @And("the user click on Sign Out button")
    public void theUserClickOnSignOutButton() throws InterruptedException {
        userProfile.profileSignOut();
        userProfile.confirmSignOut();
    }

    @And("user clicks on Paypal from Payment Method Screen")
    public void userClickOnPaypalFromPaymentMethod() {
        userProfile.userClickOnPaypalFromPaymentMethod();

    }

    @And("user verifies no transactions yet screen for no transaction user for seven eleven")
    public void userVerifiesNoTransactionsYetScreenForNoTransactionUserForSevenEleven() {
        userProfile.verifyNoTransaction711();
    }

    @And("user taps on filter icon in transaction history page of seven eleven")
    public void userTapsOnFilterIconInTransactionHistoryPageOfSevenEleven() {
        userProfile.clickOnFilterTransactionHistory711();

    }

    @And("user checks {string} checkbox to select related transaction")
    public void userChecksCheckboxToSelectRelatedTransaction(String typeoftransaction) {
        userProfile.checkCheckboxForRelatedTransaction(typeoftransaction);
    }

    @And("user taps on close icon in filter screen to close filter screen")
    public void userTapsOnCloseIconInFilterScreen() {
        userProfile.CloseFilterScreenTransacHistory711();
    }

    @And("user taps on Help icon in Transaction Details screen")
    public void userTapsOnHelpIconInTransactionDetailsScreen() {
        userProfile.clickOnHelpTransacDetails711();
    }

    @And("user click on back button of help screen of transaction history")
    public void userClickOnBackButtonOfHelpScreenOfTransactionHistory() {
        userProfile.clickBackBtnHelpScreenTransaction();

    }

    @And("user click on back button of transaction detail screen")
    public void userClickOnBackButtonOfTransactionDetailPage() {
        userProfile.clickOnBackBtnTransacDetails();
    }

    @And("user click on back button of transaction history screen")
    public void userClickOnBackButtonOfTransactionHistoryScreen() {
        userProfile.backBtnTransactionHistory();
    }

    @And("user scroll down to give feedback in help center page of transaction history")
    public void userScrollDownToGiveFeedbackInHelpCenterPageOfTransactionHistory() throws InterruptedException {
        userProfile.scrollAndGiveFeedbackHelpCenter();
    }

    @And("user verify error message {string}")
    public void userVerifyErrorMessage(String error) {
        userProfile.userVerifyErrorMessage(error);
    }


    @And("verify message for issue with order in help center")
    public void verifyMessageForIssueWithOrderInHelpCenter() {
        userProfile.verifyMessageForIssueWithOrderInHelpCenter();
    }

    @And("user click on recent order in help center")
    public void userClickOnRecentOrderInHelpCenter() {
        userProfile.userClickOnRecentOrderInHelpCenter();
    }


    @And("verify message refund is eligible for cancel order popup")
    public void verifyMessageRefundIsEligibleForCancelOrderPopup() {
        userProfile.verifyMessageRefundIsEligibleForCancelOrderPopup();
    }

    @And("the user adds the text {string} for submitting ticket in help center")
    public void theUserAddsTheTextForSubmittingTicketInHelpCenter(String text) {
        userProfile.theUserAddsTheTextForSubmittingTicketInHelpCenter(text);
    }

    @And("the user taps on Submit button")
    public void theUserTapsOnSubmitButton() throws InterruptedException {
        userProfile.theUserTapsOnSubmitButton();
    }

    @And("user checks problem with driver popup for the options in help center")
    public void userChecksProblemWithDriverPopupForTheOptionsInHelpCenter() {
        userProfile.userChecksProblemWithDriverPopupForTheOptionsInHelpCenter();
    }

    @And("verify image required is removed from the screen")
    public void verifyImageRequiredIsRemovedFromTheScreen() {

        userProfile.verifyImageRequiredIsRemovedFromTheScreen();
    }

    @And("verify help screen to select items for recent order from help center")
    public void verifyHelpScreenToSelectItemsForRecentOrderFromHelpCenter() {

        userProfile.verifyHelpScreenForRecentOrderFromHelpCenter();
    }

    @And("verify ticket submitted successfully from help center")
    public void verifyTicketSubmittedSuccessfullyFromHelpCenter() {

        userProfile.verifyTicketSubmittedSuccessfullyFromHelpCenter();
    }


    @And("verify text on the screen {string}")
    public void verifyTextOnTheScreen(String text) {

        userProfile.verifyTextOnTheScreen(text);
    }

    @And("user click on {string} radio button")
    public void userClickOnRadioButton(String text) {

        userProfile.userClickOnRadioButton(text);
    }

    @And("the user verify continue button is enabled")
    public void theUserVerifyContinueButtonIsEnabled() {

        userProfile.theUserVerifyContinueButtonIsEnabled();
    }

    @And("the user click down arrow button of select items screen for help center")
    public void theUserClickDownArrowButtonOfSelectItemsScreenForHelpCenter() {

        userProfile.theUserClickDownArrowButtonOfSelectItemsScreenForHelpCenter();
    }

    @And("user click on the arrow next to Auto Reload")
    public void ClickOnAutoReloadArrow() {

        userProfile.clickOnAutoReload();
    }

    @And("user turn on Auto Reload toggle")
    public void ClickOnAutoReloadArrowToggle() {

        userProfile.ClickOnAutoReloadToggle();
    }

    @And("user click on save btn on Auto Reload page")
    public void ClickOnSaveButtonAutoReload() {

        userProfile.ClickOnSaveBtnForAutoReload();
    }

    @And("user navigate to Manage Wallet screen")
    public void ValidateManageWalletScreen() {

        userProfile.ManageWalletScreen();
    }


    @And("user turn off Auto Reload toggle")
    public void ClickOnAutoReloadArrowToggleoff() {
        userProfile.ClickOnAutoReloadToggle();
    }

    @And("user click on don't need to be contacted option")
    public void userClickOnDonTNeedToBeContactedOption() throws InterruptedException {
        userProfile.selectDontNeedToContact();
    }

    @And("user click on need to be contacted option for help")
    public void userClickOnNeedToBeContactedOptionForHelp() {
        userProfile.selectNeedToBeContactedForHelp();
    }

    @And("user click on Redeem 7Eleven Gift Card")
    public void ClickOn7ElevenGiftCard() {
        userProfile.clickOnSevenElevenGiftCArdBtn();
    }

    @Then("user enter Gift Card Number{string}")
    public void userEnterGiftCardNumber(String number) {
        userProfile.enterGiftCardNumber(number);
    }

    @Then("user click on Apply button")
    public void userclickonapplybtn() {
        userProfile.clickOnApplyBtn();
    }

    @And("user validate the popup with No funds were added")
    public void verifyZeroBalanceScreen() {
        userProfile.verifyZeroBalanceScreen();
    }

    @Then("user click on Load cash")
    public void ClickOnLoadCash() {
        userProfile.ClickOLoadCash();
    }

    @And("user validate load cash screen")
    public void ValidateLoadCash() {
        userProfile.LoadCashScreen();
    }

    @And("verify user is on Active order help screen")
    public void verifyUserIsOnActiveOrderHelpScreen() {
        userProfile.validateActiveOrderHelpScreen();
    }


    @Then("verify Community Discounts section is not display")
    public void verifyCommunityDiscountsSectionIsNotDisplay() {
        userProfile.communityDiscountNotDisply();
    }

    @And("the user select {string} radio button option")
    public void theUserSelectTeacherRadioButtonOption(String radioButtonText) {
        userProfile.selectWhichGroupDescribesYouRadioButton(radioButtonText);
    }

    @Then("verify Verified label is display for {string} text")
    public void verifyVerifiedLableIsDisplayForStudentsExtra¢GalText(String groupText) {
        userProfile.validateVerifiedLableText(groupText);
    }

    @Then("verify {string} radio button is not display")
    public void verifyStudentsRadioButtonIsNotDisplay(String radioButtonText) {
        userProfile.validateVerifiedRadioButtonNotDisplay(radioButtonText);
    }

    @Then("user clicks on Continue as guest")
    public void userClicksOnContinueAsGuest() {
        userProfile.continueAsGuest();
    }

    @Then("user select Refer a Friend line for ContinueAsGuest")
    public void userSelectReferAFriendLineForContinueAsGuest() {
        userProfile.referAFriendLine();
    }

    @And("user verify the register page in Refer a Friend screen for continue as guest")
    public void userVerifyTheRegisterPageInReferAFriendScreenForContinueAsGuest() {
        userProfile.registerPage();
    }

    @And("user verify the referral history screen")
    public void userVerifyTheReferralHistoryScreen() {
        userProfile.referralHistory();
    }

    @And("user click on view results for filtered transaction type through checkbox")
    public void userClickOnViewResultsForFilteredTransactionTypeThroughCheckbox() {
        userProfile.clickOnViewResultsCheckoxFilter();
    }

    @And("user verifies {string} related transactions are visible")
    public void userVerifiesRelatedTransactionsAreVisible(String transactionType) {
        userProfile.verifyFilteredTransactionVisible(transactionType);
    }

    @And("user click on Help with Order button")
    public void userClickOnHelpWithOrderButton() throws InterruptedException {
        userProfile.userClickOnHelpWithOrder();
    }

    @And("user click on gift card option")
    public void userClickOnGiftCardOption() {
        userProfile.tapsOnGiftCard();
    }

    @And("user taps on manage wallet")
    public void userTapsOnManageWallet() {
        userProfile.clickManageWallet();
    }

    @Then("user verify the helper sheet")
    public void userVerifyTheHelperSheet() {
        userProfile.verifyHelperSheet();
    }

    @Then("user verify the helper sheet after three times")
    public void userVerifyTheHelperSheetAfterThreeTimes() {
        userProfile.verifyHelperSheetAfterThreeTimes();
    }

    @And("user clicks on close button in helper sheet")
    public void userClicksOnCloseButtonInHelperSheet() {
        userProfile.clicksCloseHelperSheet();
    }

    @And("user taps on Got It button")
    public void userTapsOnGotItButton() {
        userProfile.tapGotIt();
    }

    @And("user verify the Gift Card Limit Reached popup")
    public void userVerifyTheGiftCardLimitReachedPopup() {
        userProfile.verifyGiftCardLimitPopup();
    }

    @And("user validate the popup with with inactive Gift Card")
    public void ValidateGiftCardPopup() {
        userProfile.verifyGiftCardPopupScreenWithInActive();
    }

    @Then("user Verify bullet points in manage wallet screen")
    public void VerifyBulletPoints() {
        userProfile.verifyBulletPointOnScreen();
    }

    @And("Verify user navigated to manage wallet screen")
    public void verifyUserNavigatedToManageWalletScreen() {
        userProfile.ManageWalletScreen();
    }

    @Then("user verify the wallet screen auto reload status should be hold and verify the in-line error message")
    public void userVerifyTheWalletScreenAutoReloadStatus() {
        userProfile.VerifyWalletScreenForDeclinedCard();
    }


    @Then("user verify the auto reload screen with in-line error message")
    public void userVerifyTheAutoReloadScreenWithInLineErrorMessage() {
        userProfile.VerifyAutoReloadScreenForDeclinedCard();
    }

    @And("user taps outside of bottom sheet to close {string} for seven eleven")
    public void userTapsOutsideOfBottomSheetToCloseForSevenEleven(String rewardType) {
        userProfile.clickOutsideToCloseBottomSheet711(rewardType);
    }

    @And("user taps back button of transaction history page to close {string} page for seven eleven")
    public void userTapsBackButtonOfTransactionHistoryPageToClosePageForSevenEleven(String rewardType) {
        userProfile.clickBackBtnToCloseBottomSheet71(rewardType);
    }

    @Then("verify the user is on Auto Reload screen")
    public void verifyTheUserIsOnAutoReloadScreen() {
        userProfile.verifyAutoReloadScreen();
    }

    @Then("user select the minimum balance from auto reload screen")
    public void userSelectTheMinimumBalanceFromAutoReloadScreen() {
        userProfile.minimumBalance();
    }

    @And("user verify the error message under the Reload Amount")
    public void userVerifyTheErrorMessageUnderTheReloadAmount() {
        userProfile.verifyErrorMessageUnderReloadAmount();
    }

    @And("user select option {string}")
    public void userSelectOption(String mediumOfContact) {
        userProfile.selectContactThroughMediumType(mediumOfContact);
    }

    @And("user send feedback after entering required fields")
    public void userSendFeedbackAfterEnteringRequiredFields() {
        userProfile.sendFeedbackTransactionHistory();
    }

    @And("user verifies substituted items present in Help screen")
    public void userVerifiesSubstitutedItemsPresentInHelpScreen() {
        userProfile.verifySubstitutedItemsInHelpScreen();
    }

    @And("user adds text {string} to search FAQ question")
    public void userAddsTextToSearchFAQQuestion(String text) {
        if (userProfile == null) {
            userProfile = pages.getUserProfile();
        }
        userProfile.userAddsTextToSearchFAQQuestion(text);
    }

    @Then("user validates unsaved changes tab")
    public void userValidatesUnsavedChangesTab() {
        userProfile.validatesUnsavedChangesTab();
    }

    @Then("user clicks on discard button")
    public void userClicksOnDiscardButton() {
        userProfile.clickOnDiscardButton();
    }

    @Then("user clicks on save button from unsave changes popup")
    public void userClicksOnSaveButtonFromUnSaveChangesPopup() {
        userProfile.clickOnSaveButtonFromUnSaveChangesPopup();
    }

    @Then("user clicks on save button from auto reload page")
    public void userClicksOnSaveButtonFromAutoReloadPage() {
        userProfile.clickOnSaveButtonToSaveAutoReloadPage();
    }

    @Then("user click on not now button to add card in payment method to link with auto reload")
    public void userClickOnNotNowButtonToAddCardInPaymentMethodToLinkWithAutoReload() {
        userProfile.clickOnNotNowBtn();
    }

    @And("user click on Check Order Status button")
    public void userClickOnCheckOrderStatusButton() throws InterruptedException {
        userProfile.userClickCheckOrderStatus();
    }

    @And("user verify text {string} button is not displayed")
    public void userVerifyTextButtonIsNotDisplayed(String textBtn) {
        userProfile.verifyCheckOrderStatusIsNotDisplayed(textBtn);
    }

    @And("the user add the image for submitting ticket in help center")
    public void theUserAddTheImageForSubmittingTicketInHelpCenter() {
        userProfile.userUploadImageSubmitTicket();
    }


    @And("user verify CTA button {string}")
    public void userVerifyCTAButton(String CTAText) {
        if (userProfile == null) {
            userProfile = pages.getUserProfile();
        }
        userProfile.userVerifyCTAButton(CTAText);
    }

    @And("user clicks {string} on CTA button")
    public void userClicksOnCTAButton(String CTABtn) {
        userProfile.userClicksOnCTAButton(CTABtn);
    }

    @And("verify {string} screen after clicking on CTA button")
    public void verifyScreenAfterClickingOnCTAButton(String screenText) {
        userProfile.verifyScreenAfterClickingOnCTAButton(screenText);
    }

    @And("user click on Cancel My Order button")
    public void userClickOnCancelMyOrderButton() {
        userProfile.clickCancelMyOrder();
    }

    @And("the user click on Cancel Order button on cancel order popup")
    public void theUserClickOnCancelOrderButtonOnCancelOrderPopup() {
        userProfile.clickCancelOrder();
    }

    @And("user taps on {string} option")
    public void userTapsOnOption(String optionName) {
        userProfile.clickOnHelpCenterOption(optionName);
    }

    @And("verify default payment method toggle is off")
    public void verifyDefaultPaymentMethodToggleIsOff() {
        userProfile.defaultPaymentMethodToggleIsOff();
    }

    @Then("verify {string} message")
    public void verifyMessage(String arg0) {
        userProfile.verifySubmittedRequestConfirmationMessage();
    }

    @And("user should see downloaded data in transaction history")
    public void userShouldSeeDownloadedDataInTransactionHistory() {
        userProfile.downloadedDataInTransactionHistory();
    }

    @And("user should see purchase transaction history table")
    public void userShouldPurchaseTransactionHistoryTable() {
        userProfile.validatePurchaseTransaction();
    }

    @And("user should see plus icon on reward earned transaction")
    public void userShouldSeePlusIconOnRewardEarnedTransaction() {
        userProfile.validatePlusIconOnRewardsEarned();
    }

    @And("user click on Show Barcode")
    public void ClickOnClickBarcode() {
        userProfile.ClickBarcode();
    }

    @Then("user validate the barcode screen")
    public void Barcodepage() {
        userProfile.BarcodePageValidation();
    }

    @Then("user validate the barcode screen when Auto Reload is on")
    public void userValidateTheBarcodeScreenWhenAutoReloadIsOn() {
        userProfile.validatebarcodescreenautoreloadon();
    }

    @And("user click on wallet")
    public void ClickOnWallet() {
        userProfile.ClickWallet();
    }

    @Then("Validated user is on manage wallet screen")
    public void validateManagewallwetscreen() {
        userProfile.ValidateManageWalletScreen();
    }

    @Then("user validate the Barcode Screen when Wallet is inactive")
    public void Barcodepageforinactivewallet() {
        userProfile.BarcodePageValidationforinactivewallet();
    }

    @Then("user validate the Barcode Screen when Wallet is on hold")
    public void userValidateTheBarcodeWalletIsOnHold() {
        userProfile.BarcodePageValidationForOnHoldWallet();
    }

    @Then("user validate the Barcode Screen when wallet is disabled")
    public void userValidateTheBarcodeWalletIsDisabled() {
        userProfile.BarcodePageValidationForIsDisabledWallet();
    }


    @And("the user select {string} radio button")
    public void theUserSelectRadioButtonAndClickOnContinue(String radioButtonText) {
        userProfile.selectRadioBtnAndClickContinue(radioButtonText);
    }

    @And("user submits Feedback Entry Form")
    public void userSubmitsFeedBackEntryForm() throws InterruptedException {
        userProfile.userClickOnFeedBackEntryForm();

    }

    @And("user taps Feedback Entry Form Without Click On SendFeedBack Button")
    public void userTapsFeedbackEntryFormAndClosesIt() throws InterruptedException {
        userProfile.userClickOnFeedBackEntryFormAndClosesWithoutSubmit();

    }

    @And("user validates View Filter and Clear Filter Options after Multiselect checkbox")
    public void userValidatesViewFilterAndClearFilterOptions() throws InterruptedException {
        userProfile.userValidateViewFilterAndClearFilterOptions();
    }

    @Then("user verify the card footer message in barcode screen")
    public void userVerifyTheCardFooterMessageInBarcodeScreen() {
        userProfile.verifyCardFooterBarcodeScreen();
    }

    @Then("user validate the Barcode screen out of wallet region.")
    public void USerValidateTheBarcodeScreenOutOfWalletRegion() {
        userProfile.validatebarcodescreenwalletRegion();
    }

    @And("the user click on Present Location Test link")
    public void clickPresentLocationTestlink() {
        userProfile.clickPresentLocationTestlink();
    }

    @Then("user enter Cash Back StoreId{string}, {string}, {string}")
    public void userEnterCashBackStoreId(String number, String lat, String lon) {
        userProfile.enterCashBackStoreId(number,lat,lon);
    }

    @And("the user click on back button on profile page")
    public void clickBackBtnprofilepage() {
        userProfile.profileBackBtn();
    }

    @And("user selects a transaction where rewards and savings involved")
    public void userSelectsATransactionWhereRewardsAndSavingsInvolved() {
        userProfile.selectRewardsAndSavingsBasedTransaction();
    }

    @And("user verifies the popup saying the number is already in use")
    public void userVerifiesThePopupSayingTheNumberIsAlreadyInUse() {
        userProfile.verifyNumberIsAlreadyInUse();
    }

    @Then("user clicks on cancel button on number is already in use popup")
    public void userClicksOnCancelButtonOnNumberIsAlreadyInUsePopup() {
        userProfile.clickOnCancelBtn();
    }

    @Then("user clicks on contact support button")
    public void userClicksOnContactSupportButton() {
        userProfile.clickOnContactSupportBtn();
    }

    @And("user verify contact support phone number and cancel button")
    public void userVerifyContactSupportPhoneNumberAndCancelButton() {
        userProfile.verifyContactSupportPhoneNumberAndCancelButton();
    }

    @Then("user click on call cancel button")
    public void userClickOnCallCancelButton() {
        userProfile.clickOnCallCancelButton();
    }

    @And("user verifies email already in use message is displayed")
    public void userVerifiesEmailAlreadyInUseMessageIsDisplayed() {
        userProfile.verifyEmailAlreadyInUseMessage();
    }

    @Then("user verifies contact support button is visible")
    public void userVerifiesContactSupportButtonIsVisible() {
        userProfile.verifyContactSupportButtonIsVisible();
    }

    @And("user verifies sign in with existing number button is visible")
    public void userVerifiesSignInWithExistingNumberButtonIsVisible() {
        userProfile.verifySignInWithExistingNumberButtonIsVisible();
    }

    @And("user verifies cancel button is visible in VOC dialog")
    public void userVerifiesCancelButtonIsVisibleInVOCDialog() {
        userProfile.verifyCancelButtonIsVisibleInVOCDialog();
    }

    @And("verify user is landing on entering mobile number screen")
    public void verifyUserIsLandingOnEnteringMobileNumberScreen() {
        userProfile.userIsOnEnteringMobileNumberScreen();
    }

    @Then("user enters invalid {string} for {string}")
    public void entersInvalidZipCode(String zipCode, String country) {
        userProfile.enterInvalidZipCode(zipCode, country);
    }

    @And("user validate the error message for invalid {string} for {string}")
    public void userValidateErrorMessageForInvalidZipcode(String zipCode, String country) {
        userProfile.validateErrorMessageForInvalidZipcode(zipCode, country);
    }

    @Then("user validate California Consumer Privacy and Cleaning Product Act Menu Item Tab for 7Now guest user")
    public void validateCaliforniaConsumerPrivacyAndCleaningProductActMenuItemTab() {
        userProfile.validateCaliforniaConsumerPrivacyAndCleaningProductAct();
    }

    @Then("user click on card added in payment methods")
    public void userClickOnCardAddedInPaymentMethods() {
        userProfile.clickOnCardAddedInPaymentMethods();
    }

    @And("user validate auto reload screen without payments on file")
    public void userValidateAutoReloadScreenWithoutPaymentsOnFile() {
        userProfile.validateAutoReloadScreenWithoutPaymentsOnFile();
    }

    @Then("user click on add button to add payment from auto reload screen")
    public void userClickOnAddButtonToAddPaymentFromAutoReloadScreen() {
        userProfile.clickOnAddButtonToAddPaymentFromAutoReloadScreen();
    }

    @And("user verify toast for auto load setting on")
    public void userVerifyToastForAutoLoadSettingOn() {
        userProfile.verifyToastForAutoLoadSettingOn();
    }

    @Then("user select the minimum balance ${int} from auto reload screen")
    public void userSelectTheMinimumBalance$FromAutoReloadScreen(int amount) {
        userProfile.reloadAmountOnAutoReload(amount);
    }

    @And("user verifies auto reload toast message")
    public void userVerifiesAutoReloadToastMessage() {
        userProfile.verifyToastForAutoLoadSettingOn();
    }

    @And("user click on submit button by selecting a state for guest user")
    public void userClickOnSubmitButtonBySelectingAStateForGuestUser() {
        userProfile.selectStateForGuestUser();
    }

    @And("verify user is on Mega menu screen")
    public void verifyUserIsOnMegaMenuScreen() {
        userProfile.verifyUserIsOnMegaMenuScreen();
    }

    @Then("the user should be on the Mega Menu screen")
    public void theUserShouldBeOnTheMegaMenuScreen() {
        userProfile.verifyUserIsOnMegaMenuScreen();
    }

    @Then("user click on delete gift card icon")
    public void userClickOnDeleteGiftCardIcon() {
        userProfile.clickOnDeleteGiftCardIcon();
    }

    @And("the user validate the Privacy Policy Web Page for guest user")
    public void userValidatePrivacyPolicyWebPageForGuestUser() {
        userProfile.PrivacyPolicyScreenValidationForGuestuser();
    }

    @Then("user validate the Cashback component under Scan & Pay tab")
    public void userValidateTheCashbackComponentUnderScanPayTab() {
        userProfile.userValidateTheCashbackComponent();
    }

    @And("user clicks on i button on cashback banner and validate the info")
    public void userClicksOnIButtonOnCashbackBanner() {
        userProfile.userValidateTheCashbackIButton();
    }

    @Then("user validate the barcode screen when cashback balance is zero")
    public void userValidateTheBarcodeScreenWhenCashbackBalanceIsZero() {
        userProfile.userValidateTheCashBackZeroBalance();
    }

    @And("user validate load cash screen with supported region")
    public void ValidateLoadCashScreen() {
        userProfile.LoadCash();
    }

    @Then("user clicks on cancel button of contact support screen")
    public void userClicksOnCancelButtonOfContactSupportScreen() {
        userProfile.clickOnCancelButtonOfContactSupportScreen();
    }

    @Then("user click on contact support phone number")
    public void userClickOnContactSupportPhoneNumber() {
        userProfile.clickOnContactSupportPhoneNumber();
    }

    @And("verify user is on dail page")
    public void verifyUserIsOnDailPage() {
        userProfile.verifyUserIsOnDailPage();
    }

    @When("the user taps on Continue in update mobile number")
    public void userTapsOnContinueInUpdateMobileNumber() {
        userProfile.tapsOnContinueInUpdateMobileNumber();
    }

    @Then("user click on back button on manage wallet screen")
    public void userClickOnBackButtonOnManageWalletScreen() {
        userProfile.ClickOnBackBtnForManageWalletScreen();
    }

    @Then("user verify the Seven Eleven Wallet payment added as default")
    public void userVerifyTheElevenWalletPaymentAddedAsDefault() {
        userProfile.userValidateSevenElevenDefaultCard();
    }

    @Then("verify the Scan and Pay button")
    public void verifyTheScanAndPayButton() {
        userProfile.verifyScanAndPayTab();
    }

    @And("verify the Scan Only tab")
    public void verifyTheScanOnlyTab() {
        userProfile.verifyScanOnlyTab();
    }

    @Then("the user taps on Continue button")
    public void theUserTapsOnContinueButton() {
        userProfile.tapOnContinueButton();
    }

    @And("the user tap on back button")
    public void theUserTapOnBackButton() {
        userProfile.clickBackBtn();
    }


//    @Then("user validate the barcode screen when Auto Reload is on")
//    public void userValidateTheBarcodeScreenWhenAutoReloadIsOn() {
//        userProfile.validatebarcodescreenautoreloadon();
//    }

    @And("user clicks on close button in user profile")
    public void userClicksOnCloseButtonInUserProfile() {
        userProfile.clickoncloseinuserprofile();
    }

    @And("user notes the amount for the recent order in Order History")
    public void userNotesTheAmountForTheRecentOrderInOrderHistory() {
        userProfile.noteAmountForTheRecentInOrderHistory();
    }

    @And("observe the total amount in receipt if it matches the Total Saved above")
    public void observeTheTotalAmountInReceipt() {
        userProfile.observeAmountInReceipt();
    }


    @And("user close user profile for SPW")
    public void userCloseUserProfileForSPW() {
        userProfile.userCloseUserProfileForSPW();
    }

    @And("the user validate all the options are displayed under legal page")
    public void theUserValidateAllTheOptionsAreDisplayedUnderLegalPage() {
        userProfile.VerifyOptionForGuestSpeedwayLegalScreen();
    }

    @And("the user validate all the five options are displayed under legal page")
    public void theUserValidateAllTheFiveOptionsAreDisplayedUnderLegalPage() {
        userProfile.VerifyOptionForSpeedwayLegalScreen();
    }

    @And("user update first Name {string} and verify save button is display")
    public void userEnterFirstName(String firstName) {
        userProfile.enterFirstNameForSpeedway(firstName);
        userProfile.verifySaveButton();
    }

    @And("user enter {string}, {string} on account details page and click on save for SpeedWay")
    public void userEnterFirstNameLastNameAndClickOnContinueSpeedway(String firstName, String lastName) {
        userProfile.enterFirstNameForSpeedway(firstName);
        userProfile.enterLastNameForSpeedway(lastName);
        userProfile.clickSave();
    }

    @And("user verifies the popup saying the number is already in use for speedway")
    public void userVerifiesThePopupSayingTheNumberIsAlreadyInUseForSpeedway() {
        userProfile.verifyNumberIsAlreadyInUseForSpeedway();
    }

    @Then("verify user is on account details page")
    public void verifyUserIsOnAccountDetailsPage() {
        userProfile.verifyUserIsOnAccountDetailsPage();
    }

    @Then("user navigate to mobile number page from account details section")
    public void userNavigateToMobileNumberPageFromAccountDetailsSection() {
        userProfile.selectMobileNumber();
    }

    @Then("user entered {string} on change mobile number screen")
    public void userEnteredInvalidMobileNumberOnChangeMobileNumberScreen(String mobileNumber) {
        userProfile.enterInvalidMobileNumber(mobileNumber);
    }

    @And("user validate the change mobile number screen")
    public void userValidateTheChangeMobileNumberScreen() {
        userProfile.validateTheChangeMobileNumberScreen();
    }

    @And("user click on claim mobile number")
    public void userClickOnClaimMobileNumber() {
        userProfile.clickOnClaimMobileNumber();
    }

    @Then("user click on Rewards Passcode")
    public void userClickOnRewardsPasscode() {
        userProfile.ClickOnRewardsPasscode();
    }

    @And("user enters the Invalid passcode and verify the error messages")
    public void userEntersTheInvalidPasscode() {
        userProfile.enterInvalidPasscode();
    }

    @And("user enters the valid passcode on Rewards passcode screen")
    public void userEntersTheValidPasscodeOnRewardsPasscodeScreen() {
        userProfile.EnterValidPasscode();
    }

    @And("user taps on cross button in User Profile")
    public void userTapsOnCrossButton() {
        userProfile.userTapsOnCrossButton();
    }

    @And("user clicks on back arrow button")
    public void userClicksOnBackArrowButton() {
        userProfile.userClickOnBackArrowButton();
    }

    @And("verify user is on mobile OTP screen for {string}")
    public void verifyUserIsOnMobileOTPScreen(String phoneNumber) {
        userProfile.verifyUserIsOnMobileOTPScreen(phoneNumber);
    }

    @And("user clicks on merge accounts")
    public void userClicksOnMergeAccounts() {
        userProfile.clickOnMergeAccounts();
    }

    @Then("user select search by phone number from merge accounts and points")
    public void userSelectSearchByPhoneNumberFromMergeAccountsAndPoints() {
        userProfile.selectSearchByPhoneNumber();
    }

    @Then("user select search by email from merge accounts and points")
    public void userSelectSearchByEmailFromMergeAccountsAndPoints() {
        userProfile.selectSearchByEmail();
    }

    @Then("user verifies merge accounts enter phone number screen")
    public void userVerifiesMergeAccountsEnterPhoneNumberScreen() {
        userProfile.verifyMergeAccountsEnterPhoneNumberScreen();
    }

    @And("user enter {string} on search by phone number screen")
    public void userEnterMobileNumberOnSearchByPhoneNumberScreen(String mobileNumber) {
        userProfile.enterPhonenumberInSelectByPhoneScreen(mobileNumber);
    }

    @Then("user verifies merge accounts enter email screen")
    public void userVerifiesMergeAccountsEnterEmailScreen() {
        userProfile.verifyMergeAccountsEnterEmailScreen();
    }

    @And("user enter {string} on search by email screen")
    public void userEnterEmailIdOnSearchByPhoneNumberScreen(String email) {
        userProfile.enterEmailInSelectByPhoneScreen(email);
    }

    @And("the user enters incorrect OTP {string} and click on verify")
    public void theUserEntersIncorrectOTPAndClickOnVerify(String incorrectOTP) {
        userProfile.enterIncorrectOTPAndClickOnVerify(incorrectOTP);
    }

    @And("user verify didn't get a code option is present on the screen")
    public void userVerifyDidntGetACodeOptionIsPresentOnTheScreen() {
        userProfile.verifyDidnTGetACodeOption();
    }

    @And("user verify the toast message of something went wrong")
    public void userVerifyTheToastMessageOfSomethingWentWrong() {
        userProfile.verifyToastMessage();
    }

    @And("user verify accounts merged screen")
    public void userVerifyAccountsMergedScreen() {
        userProfile.verifyAccountsMergedScreen();
    }

    @Then("user clicked on update account details")
    public void userClickedOnUpdateAccountDetails() {
        userProfile.clickOnUpdateaccountDetails();
    }

    @Then("user clicked on may be later")
    public void userClickedOnMayBeLater() {
        userProfile.clickOnMayBeLater();
    }

    @Then("user redirect to account details page or mega menu screen")
    public void userRedirectToAccountDetailsPageOrMegamenuScreen() {
        userProfile.redirectToAccountDetailsPageOrMegaMenuScreen();
    }

    @Then("user clicks on try email again button")
    public void userClicksOnTryEmailAgainButton() {
        userProfile.clickOnTryEmailAgain();
    }

    @Then("user enters new email id on account details page for speedway")
    public void userEntersnewEmailIdspeedway() {
        userProfile.userEntersNewEmailIdSpeedway();
    }

    @And("user checks order history UI screen view")
    public void userChecksOrderHistoryScreenView() {
        // Write code here that turns the phrase above into concrete actions
        userProfile.checksUIScreenView();
    }

    @And("user verifies Pickup and Delivery Order Type details and status {string} are present on the Order History")
    public void userVerifiesPickupAndDeliveryDetailsArePresentOnTheOrderHistory(String status) {
        // Write code here that turns the phrase above into concrete actions
        userProfile.verifyPickupAndDeliveryOrdersInHistory(status);
    }

    @And("the user validate the Terms And Conditions for speedway guest user")
    public void theUserValidateTheTermsAndConditionsForGuestUser() {
        userProfile.TermsAndConditionsValidationForSpeedwayGuestUser();
    }

    @And("the user validate the Privacy Policy for guest user")
    public void theUserValidateThePrivacyPolicyForGuestUser() {
        userProfile.PrivacyPolicyValidationForGuestuser();
    }

    @And("the user validate the do not share info Page for guest user")
    public void theUserValidateTheDoNotShareInfoPageForGuestUser() {
        userProfile.validateDoNotShareInfoPageGuestUser();
    }

    @And("user click on try different email button")
    public void userClickOnTryDifferentEmailButton() {
        userProfile.clickontrydifferentemail();
    }

    @And("the user validate the profile page")
    public void theUserValidateTheProfilePage() {
        userProfile.validateTheProfileScreen();
    }

    @Then("user clicks on send new code option on merge account")
    public void userClicksOnSendNewCodeOptionOnMergeAccount() {
        userProfile.clickOnSendNewCodeInMergeAcount();
    }

    @And("user clicks on do it later button")
    public void userClicksOnDoItLaterButton() {
        userProfile.clickondoitlaterbutton();
    }

    @And("user clicks on merge accounts and points")
    public void userClicksOnMergeAccountsAndPoints() {
        userProfile.clickMergeAccountsAndPoints();
    }

    @And("user enters invalid email {string}")
    public void userEntersInvalidEmail(String invalidEmail) throws Exception {
        userProfile.theuserEntersInvalidEmail(invalidEmail);
    }

    @And("user enters valid email {string}")
    public void userEntersValidEmail(String validEmail) throws Exception {
        userProfile.entervalidemail(validEmail);
    }

    @Then("validate the merge accounts and Points screen")
    public void validateTheMergeAccountsAndPointsScreen() {
        userProfile.verifyMergeAccountsScreen();
    }

    @And("user click on Search by Email")
    public void userClickOnSearchByEmail() {
        userProfile.ClickOnSearchByEmailTextButton();
    }

    @Then("Verify Search by Email Screen")
    public void verifySearchByEmailScreen() {
        userProfile.validateSearchByEmailScreen();
    }

    @And("user click on Search by Phone")
    public void userClickOnSearchByPhone() {
        userProfile.ClickOnSearchByPhoneTextButton();
    }

    @Then("Verify Search by Phone Screen")
    public void verifySearchByPhoneScreen() {
        userProfile.validateSearchByPhoneScreen();
    }

    @And("user verifies the number is already in use popup")
    public void userVerifiesTheNumberIsAlreadyInUse() {
        userProfile.verifyNumberIsAlreadyInUseForAccounts();
    }

    @And("user validates subtitle of the page after clicking on merge accounts")
    public void userValidatesSubtitleOfThePageAfterClickingOnMergeAccounts() {
        userProfile.verifySubtitleOfTheMergeAccountPage();
    }

    @And("user validates 2 options are there in the merge accounts page")
    public void userValidatesOptionsAreThereInTheMergeAccountsPage() {
        userProfile.verify2OptionsDisplayedInTheMergeAccountPage();
    }

    @And("user enter {string} ten times on search by phone number screen")
    public void userEnterTenTimesOnSearchByPhoneNumberScreen(String mobileNumber) {
        userProfile.userEnterTenTimesOnSearchByPhoneNumberScreen(mobileNumber);
    }

    @Then("user validate limit exceeded popup for merge account")
    public void userValidateLimitExceededPopupForMergeAccount() {
        userProfile.validateLimitExceededPopupForMergeAccount();
    }

    @And("user enter {string} ten times on search by email screen")
    public void userEnterTenTimesOnSearchByEmailScreen(String email) {
        userProfile.userEnterTenTimesOnSearchByEmailScreen(email);
    }

    @Then("user validate limit exceeded popup for merge account for lookup attempts")
    public void userValidateLimitExceededPopupForMergeAccountForLookupAttempts() {
        userProfile.userValidateLimitExceededPopupForMergeAccountForLookupAttempts();
    }


    @And("the user verify Barcode screen")
    public void theUserVerifyBarcodeScreen() {
        userProfile.verifyBarcodeScreen();
    }

    @Then("user click on try email again or email new code button")
    public void userClickOnTryEmailAgainOrEmailNewCodeButton() {
        userProfile.clickOnTryEmailAgainOrEmailNewCodeButton();
    }

    @Then("user verifies another account found popup")
    public void userVerifiesAnotherAccountFoundPopup() {
        userProfile.AnotherAccountFoundDisplayed();
    }

    @And("user enter {string} on search by phone number screen For 7Eleven")
    public void UserEnterMobileNumberOnSearchByPhoneNumberScreen7Eleven(String mobileNumber) {
        userProfile.EnterPhoneNumberInSelectByPhoneScreenFor7Eleven(mobileNumber);
    }

    @Then("user verifies no account found popup")
    public void userVerifiesNoAccountFoundPopup() {
        userProfile.NoAccountFoundDisplayed();
    }

    @Then("click on Try different number")
    public void clickOnTryDifferentNumber() {
        userProfile.TryDifferentNumberButton();
    }

    @And("user verifies the popup of mobile number linked with another account")
    public void userVerifiesThePopupOfMobileNumberLikedWithAnotherNumber() {
        userProfile.verifiesThePopupOfMobileNumberLikedWithAnotherNumber();
    }

    @Then("user verifies another account found popup for Email")
    public void userVerifiesAnotherAccountFoundPopupForEmail() {
        userProfile.verifyAnotherAccountFound();
    }

    @Then("user verify the Mobile Checkout button")
    public void userVerifyTheMobileCheckoutButton() {
        userProfile.verifyMobileCheckoutButton();
    }

    @And("user verify Canceled label")
    public void andUserVerifyCanceledLabel() {
        userProfile.userVerifyCanceledLabel();
    }

    @Then("user verifies {string} {string} {string} {string} {string} {string} is present in the {int} index of order history")
    public void userVerifiesIsPresentInIndexofOrderHistory(String name, String totalOrder, String date, String status, String cashBackText, String cashBackAmount, int index) {
        userProfile.userVerifiesIsPresentInIndexofOrderHistory(name, totalOrder, date, status, cashBackText, cashBackAmount, index);
    }

    @Then("user click on {int} order in the list")
    public void userClickOnThOrderInTheList(int index) {
        userProfile.userClickOnTheOrderInTheList(index);
    }

    @Then("verify label Cashback should be added to wallet")
    public void verifyLabelCashbackShouldBeAddedToWallet() {
        userProfile.userVerifyLabelCashbackShouldBeAddedToWallet();
    }

    @Then("verify Cashback should be added to wallet")
    public void verifyCashbackShouldBeAddedToWallet() {
        userProfile.userverifyCashbackShouldbeAddedtowallet();
    }

    @Then("user verifies that no cashback is awarded after three transactions on the same day")
    public void userVerifiesThatNoCashbackIsAwardedAfterThreeTransactionsOnTheSameDay() {
        userProfile.userVerifiesThatNoCashbackIsAwardedAfterThreeTransactionOnTheSameDay();
    }

    @And("the user select {string} radio button on id.me page")
    public void theUserSelectRadioButtonAndClickOnContinueOnIdMePage(String radioButtonText) {
        userProfile.selectRadioBtnAndClickContinueOnIdMePage(radioButtonText);
    }

    @And("the user validate the Terms And Conditions Web Page for US user")
    public void theUserValidateTheTermsAndConditionsWebPageForUSUser() {
        userProfile.TermsAndConditionsScreenValidationUS();
    }

    @And("the user validate the Privacy Policy Web Page for US user")
    public void theUserValidateThePrivacyPolicyWebPageForUSUser() {
        userProfile.PrivacyPolicyScreenValidationUS();
    }

    @And("verifies purchase receipt visible in transaction history of filtered {string} transaction")
    public void verifiesPurchaseReceiptVisibleInTransactionHistoryOfFilteredTransaction(String transactionType) throws InterruptedException {
        userProfile.verifiesPurchaseReceiptVisibleOfFilteredTransaction(transactionType);
    }

    @And("user selects a seven eleven gold pass transaction  in transaction history")
    public void userSelectsASevenElevenGoldPassTransactionInTransactionHistory() {
        userProfile.selectGoldPassTransaction();

    }

    @And("user Verify Order status")
    public void userVerifyOrderStatus() {
        userProfile.userVerifyOrderStatus();
    }

    @And("user click on Contact us for Cancelled Order")
    public void userClickOnContactUsForCancelledOrder() {
        userProfile.userclickonContactUsForCancelledOrder();
    }

    @And("user click on something else option")
    public void userClickOnSomethingElseOption() {
        // Write code here that turns the phrase above into concrete actions
      userProfile.userClickonSomethingElseOption();
    }

    @And("user verify In progress order status")
    public void userVerifyInProgressOrderStatus() {
       userProfile.userVerifystatus();
    }

    @And("user click on cross utility Button")
    public void userClickOnCrossUtilityButton() {
        userProfile.userClickonCrossUtilityButton();
    }


    @Then("user click on second order in order history")
    public void userClickOnSecondOrderInOrderHistory() {
       userProfile.userClickonSecondOrderInorderHistory();
    }

    @And("user verify Chat Support btn is displayed.")
    public void userVerifyChatSupportBtnIsDisplayed() {
        userProfile.userClickonChatSupportBtnDisplayed();
    }

    @And("user click on cross button on order status page")
    public void userClickOnCrossButtonOnOrderStatusPage() {
     userProfile.userClickonCrossButtonOrderStatusPage();
    }

    @And("user click on help icon on order status")
    public void userClickOnQuestionIconOnOrderStatus() {
      userProfile.userClickonhelpIconOnOrderStatus();

    }

    @And("user selects the recent order")
    public void userSelectsTheRecentOrder() {
        userProfile.selectRecentOrder();
    }

    @And("verify that Reorder option should not be display")
    public void verifyThatReorderOptionShouldNotBeDisplay() {
        userProfile.reorderButtonNotDisplay();
    }

    @And("verify Rate Your order section not display")
    public void verifyRateYourOrderSectionNotDisplay(){
        userProfile.rateYourOrderNotDisplay();
    }

    @And("user click on back button on Order History or transaction detail screen")
    public void userClickOnBackButtonOnOrderHistoryOrTransactionDetailScreen() {
        userProfile.clickOnTransactionDetailOrOrderDetailBack();
    }

    @Then("verify Verified label is display for {string}")
    public void verifyVerifiedLableIsDisplayForStudentsExtra¢Gal(String groupText) {
        userProfile.validateVerifiedLable(groupText);
    }

    @And("user verify CTA button {string} for SevenEleven")
    public void userVerifyCTAButtonForSevenEleven(String CTAText) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getAppName().equalsIgnoreCase("7Eleven")){
            userVerifyCTAButton(CTAText);
        }else{
            Reporter.writeLog("CTA button validation not executed for 7Now as the app uses case-sensitive CTA text with inconsistent first-letter capitalization.");
        }
    }

    @And("user verify CTA button {string} for SevenNow")
    public void userVerifyCTAButtonForSevenNow(String CTAText) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getAppName().equalsIgnoreCase("7Now")){
            userVerifyCTAButton(CTAText);
        }else{
            Reporter.writeLog("CTA button validation not executed for 7Eleven as the app uses case-sensitive CTA text with inconsistent first-letter capitalization.");
        }
    }

    @And("the user click on account in FAQ")
    public void theUserClickOnAccountInFAQ() {
        userProfile.clickaccountFAQ();
    }

    @And("user verify call support option")
    public void userVerifyCallSupportOption() {
        userProfile.verifycallsupport();
    }

    @And("user click on can I update my account information")
    public void userClickOnCanIUpdateMyAccountInformation() {
        userProfile.clickonupdateaccountinformation();
    }

    @And("user verifies link is available or not")
    public void userVerifiesLinkIsAvailableOrNot() {
        userProfile.linkavail();
    }

    @And("user verify link for Redeem points")
    public void userVerifyLinkForRedeemPoints() {
        userProfile.verifylink();
    }

    @And("user verify link for Merge Accounts")
    public void userVerifyLinkForMergeAccounts() {
        userProfile.verifylinkmerge();
    }

    @And("clicks on continue")
    public void clicksOnContinue() {
        userProfile.clickcontinue();
    }

    @And("user click on i need help , and would like to be contacted")
    public void userClickOnINeedHelpAndWouldLikeToBeContacted() {
        userProfile.ineedhelp();
    }

    @And("user click on cross button in FAQ screen")
    public void userClickOnCrossButtonInFAQScreen() {
        userProfile.clickcross();
    }

    @And("user is navigated to user profile screen and click Promo Code")
    public void userIsNavigatedToUserProfileScreenAndClickPromoCode() {
        waitForSeconds(3);
        homePage.clickOnUserProfile();
        waitForSeconds(3);
        scrollDown();
        userProfile.clickPromoCode();
    }

    @And("user validate 7-Eleven cashback is 5-percent of subtotal")
    public void userValidateElevenCashbackIsPercentOfSubtotal() {
        userProfile.isValueWithinFivePercent();
    }

    @And("user clicks on how it works")
    public void userClicksOnHowItWorks() {
        userProfile.clickhowitworks();
    }
}

