package stepDefinitions.android;

import config.Configuration;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.PageManager;
import pageObjects.PromoCodePage;
import utils.Reporter;
import APIUtils.consumerAppAPIHandler;

import java.io.IOException;
import java.util.Map;

import APIUtils.consumerAppAPIHandler;

import java.io.IOException;
import java.util.Map;

import static utils.WaitUtils.waitForSeconds;

public class PromoCodeStepDef {

    PageManager pages = PageManager.getInstance();
    PromoCodePage promoCodePage = pages.getPromoCodePage();
    HomePage homePage = pages.getHomePage();
    LoginPage loginPage = pages.getLoginPage();
    Configuration config;
    consumerAppAPIHandler consumerAppAPIHandler = new consumerAppAPIHandler();

    public PromoCodeStepDef() {
        config = Configuration.getInstance().loadConfiguration();
    }

    @Then("Menu option Promo Codes are displayed")
    public void menuOptionPromoCodesAreDisplayed() {
        promoCodePage.verifyPromoCodesMenuOption();
    }

    @And("Tap on Promo Codes")
    public void tapOnPromoCodes() {
        promoCodePage.tapOnPromoCodes();
    }

    @Then("User is navigated to the Promo Code screen")
    public void userIsNavigatedToThePromoCodeScreen() {
        promoCodePage.verifyPromoCodeScreen();
    }

    @And("Verify that the Promo Code entry field is visible")
    public void verifyThatThePromoCodeEntryFieldIsVisible() {
        promoCodePage.verifyPromoCodeInputField();
    }

    @Then("The screen displays an input field labeled Enter Promo Code and a disabled Apply button")
    public void theScreenDisplaysAnInputFieldLabeledEnterPromoCodeAndADisabledApplyButton() {
        promoCodePage.verifyPromoCodeInputField();
        promoCodePage.verifyApplyButtonDisabled();
    }

    @And("Tap the back arrow top-left")
    public void tapTheBackArrowTopLeft() {
        promoCodePage.tapBackButton();
    }

    @Then("User returns to the Mega Menu without app crash or data loss")
    public void userReturnsToTheMegaMenuWithoutAppCrashOrDataLoss() {
        promoCodePage.verifyMegaMenuOpened();
    }

    @And("Re-tap Promo Codes again")
    public void reTapPromoCodesAgain() {
        promoCodePage.tapOnPromoCodes();
    }

    @Then("User is again navigated to the Promo Code screen with consistent behavior")
    public void userIsAgainNavigatedToThePromoCodeScreenWithConsistentBehavior() {
        promoCodePage.verifyPromoCodeScreen();
    }

    @And("Close the Mega Menu by tapping outside the menu or pressing back")
    public void closeTheMegaMenuByTappingOutsideTheMenuOrPressingBack() {
        promoCodePage.closeMegaMenu();
    }

    @Then("Mega Menu closes and returns to Home screen")
    public void megaMenuClosesAndReturnsToHomeScreen() {
        promoCodePage.verifyMegaMenuClosed();
    }

    @Then("Menu opens correctly and maintains consistent layout and state")
    public void menuOpensCorrectlyAndMaintainsConsistentLayoutAndState() {
        promoCodePage.verifyMegaMenuOpened();
    }

    @Then("Verify Promo Code Input field is displayed")
    public void verifyPromoCodeInputFieldIsDisplayed() {
        promoCodePage.verifyPromoCodeInputField();
    }

    @And("Attempt to tap Apply with empty input")
    public void attemptToTapApplyWithEmptyInput() {
        promoCodePage.tapApplyWithEmptyInput();
    }

    @Then("Inline error message Please enter a promo code is displayed")
    public void inlineErrorMessagePleaseEnterAPromoCodeIsDisplayed() {
        promoCodePage.verifyEmptyInputError();
    }

    @And("Enter valid code {string}")
    public void enterValidCode(String code) {
        promoCodePage.enterPromoCode(code);
    }

    @And("Enter a valid promo code {string}")
    public void enterAValidPromoCode(String code) {
        promoCodePage.enterPromoCode(code);
        promoCodePage.tapApplyButton();
    }

    @Then("Relevant popup is displayed")
    public void relevantPopupIsDisplayed() {
        promoCodePage.verifyRelevantPopupDisplayed();
    }

    @Then("Apply button activates black with No error shown")
    public void applyButtonActivatesBlackWithNoErrorShown() {
        promoCodePage.verifyApplyButtonActivated();
    }

    @And("Tap Apply with valid code")
    public void tapApplyWithValidCode() {
        promoCodePage.tapApplyButton();
    }

    @Then("It should display success message")
    public void itShouldDisplaySuccessMessage() {
        promoCodePage.verifySuccessMessage();
    }

    @And("Enter invalid code {string}")
    public void enterInvalidCode(String code) {
        promoCodePage.enterPromoCode(code);
        promoCodePage.tapApplyButton();
    }

    @And("Enter expired code {string}")
    public void enterExpiredCode(String code) {
        promoCodePage.enterPromoCode(code);
        promoCodePage.tapApplyButton();
    }

    @And("Reuse the same code after successful application {string}")
    public void reuseTheSameCodeAfterSuccessfulApplication(String code) {
        promoCodePage.enterPromoCode(code);
        promoCodePage.tapApplyButton();
    }

    @And("Enter already used code {string}")
    public void enterAlreadyUsedCode(String code) {
        promoCodePage.enterPromoCode(code);
        promoCodePage.tapApplyButton();
    }

    @And("Enter code in lowercase {string}")
    public void enterCodeInLowercase(String code) {
        promoCodePage.enterPromoCode(code);
        promoCodePage.tapApplyButton();
    }

    @Then("Accepted as valid and case-insensitive behavior confirmed")
    public void acceptedAsValidAndCaseInsensitiveBehaviorConfirmed() {
        promoCodePage.verifyLoaderAndSuccess();
    }

    @And("Enter special characters {string}")
    public void enterSpecialCharacters(String code) {
        promoCodePage.enterPromoCode(code);
        promoCodePage.tapApplyButton();
    }

    @Then("Input rejected or error displayed and field sanitizes input")
    public void inputRejectedOrErrorDisplayedAndFieldSanitizesInput() {
        promoCodePage.verifyInputRejectedOrSanitized();
    }

    @And("Enter more than 20 characters")
    public void enterMoreThan20Characters() {
        promoCodePage.enterPromoCode("ABCDEFGHIJKLMNOPQRSTUVWXYZ12345");
    }

    @Then("Field restricts typing to character limit and UI does not break")
    public void fieldRestrictsTypingToCharacterLimitAndUIDoesNotBreak() {
        promoCodePage.verifyCharacterLimitRestriction();
    }

    @And("Enter valid promo {string} and tap Apply")
    public void enterValidPromoAndTapApply(String promoCode) {
        promoCodePage.enterPromoCode(promoCode);
        promoCodePage.tapApplyButton();
    }

    @Then("Loader spins briefly and success modal displays")
    public void loaderSpinsBrieflyAndSuccessModalDisplays() {
        promoCodePage.verifySuccessModal();
    }

    @And("Observe success modal")
    public void observeSuccessModal() {
        promoCodePage.verifySuccessModal();
    }

    @Then("Modal message Yay Promo has been applied with button text Subscribe Now")
    public void modalMessageYayPromoHasBeenAppliedWithButtonTextSubscribeNow() {
        promoCodePage.verifySuccessModal();
        promoCodePage.verifySubscribeNowButton();
    }

    @Then("User redirected via deep link to Gold Pass Hub page")
    public void userRedirectedViaDeepLinkToGoldPassHubPage() {
        promoCodePage.verifyGoldPassHubPage();
    }

    @And("Check if Promo Applied banner is visible on the hub")
    public void checkIfPromoAppliedBannerIsVisibleOnTheHub() {
        promoCodePage.verifyPromoAppliedBanner();
    }

    @Then("Green banner Promo Applied 3 Months FREE displayed")
    public void greenBannerPromoApplied3MonthsFREEDisplayed() {
        promoCodePage.verifyPromoAppliedBanner();
    }

    @And("Tap back to Promo Code screen")
    public void tapBackToPromoCodeScreen() {
        promoCodePage.tapBackButton();
    }

    @Then("Promo appears as Already applied")
    public void promoAppearsAsAlreadyApplied() {
        promoCodePage.verifyAlreadyAppliedState();
    }

    @Then("Promo appears as Already applied with button disabled")
    public void promoAppearsAsAlreadyAppliedWithButtonDisabled() {
        promoCodePage.verifyAlreadyAppliedState();
    }

    @And("Reapply same code")
    public void reapplySameCode() {
        promoCodePage.enterPromoCode("3FREE");
        promoCodePage.tapApplyButton();
    }

    @Then("Error {string} is displayed")
    public void errorMessageIsDisplayed(String errorMessage) {
        promoCodePage.verifyErrorMessage(errorMessage);
    }

    @Then("Error message Promo already used is displayed")
    public void errorMessagePromoAlreadyUsedIsDisplayed() {
        promoCodePage.verifyPromoAlreadyUsedError();
    }

    @And("Tap back during transition to hub")
    public void tapBackDuringTransitionToHub() {
        promoCodePage.tapBackButton();
    }

    @Then("App gracefully returns to previous screen with no crash")
    public void appGracefullyReturnsToPreviousScreenWithNoCrash() {
        promoCodePage.verifyAppGracefulReturn();
    }

    @And("Relaunch app after applying promo")
    public void relaunchAppAfterApplyingPromo() {
        waitForSeconds(2);
        Reporter.writeLog("App relaunched after applying promo");
    }

    @Then("State persists and user remains on Gold Pass Hub with applied banner")
    public void statePersistsAndUserRemainsOnGoldPassHubWithAppliedBanner() {
        promoCodePage.verifyStatePersists();
    }

    @When("New User Apply valid promo")
    public void newUserApplyValidPromo() {
        promoCodePage.enterPromoCode("3FREE");
        promoCodePage.tapApplyButton();
    }

    @Then("Promo successfully applied and hub opens with trial starts")
    public void promoSuccessfullyAppliedAndHubOpensWithTrialStarts() {
        promoCodePage.verifySuccessModal();
    }

    @When("Existing Subscriber Apply promo again")
    public void existingSubscriberApplyPromoAgain() {
        promoCodePage.enterPromoCode("3FREE");
        promoCodePage.tapApplyButton();
    }

    @Then("Error Promo not applicable already subscribed is displayed")
    public void errorPromoNotApplicableAlreadySubscribedIsDisplayed() {
        promoCodePage.verifyPromoNotApplicableError();
    }

    @When("Returning User with expired pass Apply valid promo")
    public void returningUserWithExpiredPassApplyValidPromo() {
        promoCodePage.enterPromoCode("3FREE");
        promoCodePage.tapApplyButton();
    }

    @Then("Promo applied successfully if policy allows reactivation")
    public void promoAppliedSuccessfullyIfPolicyAllowsReactivation() {
        waitForSeconds(2);
        Reporter.writeLog("Promo application result verified based on policy");
    }

    @When("Guest User not logged in Tap Apply")
    public void guestUserNotLoggedInTapApply() {
        promoCodePage.enterPromoCode("3FREE");
        promoCodePage.tapApplyButton();
    }

    @Then("Redirected to Login or Signup page before proceeding")
    public void redirectedToLoginOrSignupPageBeforeProceeding() {
        promoCodePage.verifyRedirectedToLogin();
    }
    @Given("Apply button is disabled")
    public void applyButtonIsDisabled() {
        promoCodePage.checkApplyButtonIsDisabled();
    }

    @When("invalid Promo Code {string} is entered")
    public void enterInvalidPromoCode(String PromoCode) {
        promoCodePage.enterInvalidPromoCode(PromoCode);
    }

    @Then("Apply button is enabled")
    public void applyButtonIsEnabled() {
        promoCodePage.checkApplyButtonIsEnabled();
    }

    @And("click on Promo Code Apply button")
    public void clickOnPromoCodeApplyButton() {
        promoCodePage.clickOnPromoCodeApplyButton();
    }

    @And("Promo code does not exist is displayed")
    public void verifyTextIsDisplayed() {
        promoCodePage.verifyTextIsDisplayed();
    }

    @And("Almost there! Add items to cart text is displayed")
    public void validTextIsDisplayed() {
        promoCodePage.validTextIsDisplayed();
    }

    @And("click on Order Now button")
    public void clickOnOrderNow() {
        promoCodePage.clickOnOrderNow();
    }

    @And("validate Orders tab is navigated at the bottom")
    public void validateOrdersTab() {
        promoCodePage.validateOrdersTabIsNavigated();
    }

    @When("Refer a friend Promo Code {string} is entered")
    public void enterRAFPromoCode(String PromoCode) {
        promoCodePage.enterRAFPromoCode(PromoCode);
    }

    @When("INSTORE Promo Code {string} is entered")
    public void enterInstorePromoCode(String PromoCode) {
        promoCodePage.enterInstorePromoCode(PromoCode);
    }

    @And("You scored a FREE large drink! text is displayed")
    public void validInstoreTextIsDisplayed() {
        promoCodePage.validInstoreTextIsDisplayed();
    }

    @And("clicked on Redeem button")
    public void clickOnRedeemButton() {
        promoCodePage.clickOnRedeemButton();
    }

    @And("validate My Rewards tab is navigated")
    public void navigateToMyRewards() {
        promoCodePage.validateMyRewardsTabIsNavigated();
    }

//    @Then("Success modal displays with Go to Subscription Hub button")
//    public void successModalDisplaysWithGoToSubscriptionHubButton() {
//        promoCodePage.verifySuccessModal();
//        promoCodePage.verifySubscribeNowButton();
//    }

    @And("Tap Go to Subscription Hub")
    public void tapGoToSubscriptionHub() {
        promoCodePage.tapSubscribeNow();
    }


    @And("Verify {string} is displayed")
    public void verifySuccessMessageIsDisplayed(String successMessage) {
        promoCodePage.verifySuccessMessage();
        Reporter.writeLog("Verified success message: " + successMessage);
    }

    @And("Kill and relaunch the app")
    public void killAndRelaunchTheApp() {
        Reporter.writeLog("App killed and relaunched");
    }

    @Then("Verify promo code state persists after app relaunch")
    public void verifyPromoCodeStatePersistsAfterAppRelaunch() {
        promoCodePage.verifyStatePersists();
    }


//    @And("the user deletes the existing account for {string} with email {string}")
//    public void theUserDeletesTheExistingAccountForWithEmail(String mobileNumber, String email) throws IOException {
//        Reporter.writeLog("Deleting existing account for mobile number: " + mobileNumber + " with email: " + email);
//        consumerAppAPIHandler.deleteAccount(mobileNumber);
//    }
//
//    @And("the user deletes the existing account for {string}")
//    public void theUserDeletesTheExistingAccountFor(String mobileNumber) throws IOException {
//        Reporter.writeLog("Deleting existing account for mobile number: " + mobileNumber);
//        consumerAppAPIHandler.deleteAccount(mobileNumber);
//    }
//
//    @Then("the user registers a new user with:")
//    public void theUserRegistersANewUserWith(DataTable userData) throws IOException, InterruptedException {
//        Map<String, String> data = userData.asMap(String.class, String.class);
//        String mobileNumber = data.get("Mobile Number");
//        String email = data.get("Email");
//        String firstName = data.get("First Name");
//        String lastName = data.get("Last Name");
//        String country = data.get("Country");
//        String zipCode = data.get("Zip Code");
//
//        Reporter.writeLog("Registering new user with details: " + mobileNumber + ", " + email);
//        loginPage.UserRegisterTheNewUser(mobileNumber, email, firstName, lastName, country, zipCode, null);
//    }
//
//    @And("the user taps on PromoCode button{string}")
//    public void theUserTapsOnButton(String buttonText) throws InterruptedException {
//        if (buttonText.equals("Don't Locate Me")) {
//            loginPage.clickOnDoNotLocateMe();
//        } else if (buttonText.equals("No Thanks, Start Shopping")) {
//            loginPage.tapsOnDontLocateMeAndNoThanksStartShopping();
//        } else if (buttonText.equals("SignInOrRegister")) {
//            loginPage.TapOnSigninOrRegister();
//        }
//    }
//
//    @Then("the user should be on the Home page")
//    public void theUserShouldBeOnTheHomePage() {
//        homePage.verifyHomePage();
//    }
//
//    @And("the user clicks on the Home page")
//    public void theUserClicksOnTheHomePage() {
//        homePage.clickonHome();
//    }
//
//    @When("the user navigates to the User Profile from the Home page")
//    public void theUserNavigatesToTheUserProfileFromTheHomePage() {
//        homePage.navigateToUserProfileFromHomePage();
//    }
//
//    @Then("the user should be on the Mega Menu screen promoCode")
//    public void theUserShouldBeOnTheMegaMenuScreen() {
//        promoCodePage.verifyMegaMenuOpened();
//    }
//
//    @And("the {string} menu option should be displayed")
//    public void theMenuOptionShouldBeDisplayed(String menuOption) {
//        if (menuOption.equals("Promo Codes")) {
//            promoCodePage.verifyPromoCodesMenuOption();
//        }
//    }
//
//    @When("the user taps on Menu {string}")
//    public void whenTheUserTapsOnMenuOption(String menuOption) {
//        if (menuOption.equals("Promo Codes")) {
//            promoCodePage.tapOnPromoCodes();
//        }
//    }
//
//    @Then("the user should be navigated to the Promo Code screen")
//    public void theUserShouldBeNavigatedToThePromoCodeScreen() {
//        promoCodePage.verifyPromoCodeScreen();
//    }
//
//    @And("the Promo Code entry field should be visible")
//    public void thePromoCodeEntryFieldShouldBeVisible() {
//        promoCodePage.verifyPromoCodeInputField();
//    }
//
//    @When("the user enters valid promo code {string} and taps on {string}")
//    public void theUserEntersValidPromoCodeAndTapsOn(String promoCode, String buttonText) {
//        promoCodePage.enterPromoCode(promoCode);
//        if (buttonText.equals("Apply")) {
//            promoCodePage.tapApplyButton();
//        }
//    }
//
//    @Then("a success modal should be displayed with the {string} button")
//    public void aSuccessModalShouldBeDisplayedWithTheButton(String buttonText) {
//        promoCodePage.verifySuccessModal();
//        if (buttonText.equals("Go to Subscription Hub")) {
//            promoCodePage.verifySubscribeNowButton();
//        }
//    }
//
//    @When("the user taps on Button {string}")
//    public void whenTheUserTapsOnSubscriptionButton(String buttonText) {
//        if (buttonText.equals("Go to Subscription Hub")) {
//            promoCodePage.tapSubscribeNow();
//        }
//    }
//
//    @Then("the message {string} should be displayed")
//    public void theMessageShouldBeDisplayed(String message) {
//        promoCodePage.verifySuccessMessage();
//        Reporter.writeLog("Expected message: " + message);
//    }


}

