package stepDefinitions.android;

import base.CommonActions;
import config.Configuration;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pageObjects.*;
import utils.Reporter;

import java.io.IOException;
import java.util.Map;

import static Constants.SubscriptionsConstants.EBT_DISCOUNT;
import static Constants.SubscriptionsConstants.EBT_DISCOUNT_APPLIED;
import static utils.WaitUtils.waitForElementToAppear;

public class GoldPassSubscriptionStepDef {

    PageManager pages = PageManager.getInstance();
    GoldPassSubscriptionPage GPSubscriptionPage = pages.getGoldPassSubscriptionPage();
    HomePage homePage = pages.getHomePage();
    UserProfile userProfile = pages.getUserProfile();
    PaymentMethods paymentsMethod = pages.getPaymentMethods();
    CartPage cartPage = pages.getCartPage();
    private Configuration config;

    @When("user click on get new 7eleven gold pass banner")
    public void userClickOnGetNew7ElevenGoldPassBanner() {
        GPSubscriptionPage.clickOnGet7ElevenGoldPassBanner();
    }

    @Then("verify user navigates to gold pass subscription screen")
    public void verifyUserNavigatesToGoldPassSubscriptionScreen() {
        GPSubscriptionPage.verify7ElevenGoldPassHeader();
    }

    @And("the user taps on subscribe button")
    public void theUserTapsOnSubscribeButton() {
        GPSubscriptionPage.tapsOnSubscribeButton();

    }

    @Then("verify 7-Eleven Gold Pass Benefits on Hold overlay")
    public void verify7ElevenGoldPassBenefitsonHoldoverlay() {
        GPSubscriptionPage.verify7ElevenGoldPassOnHold();
    }

    @And("User click on Don't Show This Again CTA")
    public void userClickOnDonTShowThisAgainCTA() {
        GPSubscriptionPage.clickOnDontShow();
    }

    @When("the user navigate to user profile from home page")
    public void theUserNavigateToUserProfileFromHomePage() {
        homePage.navigateToUserProfileFromHomePage();
    }

    @When("user opens gold pass from mega menu entry point")
    public void userOpensGoldPassFromMegaMenuEntryPoint() {
        homePage.navigateToGpSubscriptionPage();
    }

    @When("user click on fuel savings and free drinks with 7eleven gold pass banner at bottom")
    public void userClickOnFuelSavingsAndFreeDrinksWith7ElevenGoldPassBannerAtBottom() {
        GPSubscriptionPage.clickOnFuelSavingsAndFreeDrinksWith7ElevenGoldPassBanner();
    }

//    @And("verify gold pass plan with the following details:")
//    public void verifyGoldPassPlanWithTheFollowingDetails(Map<String,String> planDetails) throws InterruptedException {
//        GPSubscriptionPage.verifyGoldPassPlanDetails(planDetails);
//    }

    @And("verify {string} gold pass plan with the following details:")
    public void verifyGoldPassPlanWithTheFollowingDetails(String subStatus, Map<String, String> planDetails) throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        // Read platform from data.properties
        String platform = config.getPlatform();

        // Override Subscription Type if placeholder is present
        String subType = planDetails.get("Subscription Type");
        if ("PLATFORM_SPECIFIC".equalsIgnoreCase(subType)) {
            if (platform.equalsIgnoreCase("ios")) {
                planDetails.put("Subscription Type", "Daily (INTERNAL!)");
            } else if (platform.equalsIgnoreCase("android")) {
                planDetails.put("Subscription Type", "Daily Student (INTERNAL!)");
            }
        }

        // Override Payment Amount if placeholder is present
        String payment = planDetails.get("Payment Amount");
        if ("PLATFORM_SPECIFIC".equalsIgnoreCase(payment)) {
            if (platform.equalsIgnoreCase("ios")) {
                planDetails.put("Payment Amount", "$9.95 (plus tax)");
            } else if (platform.equalsIgnoreCase("android")) {
                planDetails.put("Payment Amount", "$5.95 (plus tax)");
            }
        }

        // Call the page method as before
        GPSubscriptionPage.verifyGoldPassPlanDetails(subStatus, planDetails);
    }

    @When("user click on G logo in home screen")
    public void userClickOnGLogoInHomeScreen() {
        GPSubscriptionPage.clickOnGLogoInHomeScreen();
    }

    @Then("verify transaction or order details for gold pass subscription with the following details:")
    public void verifyTransactionOrOrderDetailsForGoldPassSubscriptionWithTheFollowingDetails(Map<String,String> txnDetails) {
        GPSubscriptionPage.verifyTransactionOrOrderDetailsForGoldPassSubscription(txnDetails);
    }

    @And("user taps on more fuel savings")
    public void userTapsOnMoreFuelSavings() {
        GPSubscriptionPage.userTapsOnMoreFuelSavings();
    }

    @And("user click on get 7eleven gold pass learn more link")
    public void userClickOnGet7ElevenGoldPassLearnMoreLink() {
        GPSubscriptionPage.clickOnGet7ElevenGoldPassLearnMoreLink();

    }

    @And("verify monthly or yearly toggle set as {string}")
    public void verifyMonthlyOrYearlyToggleSetAs(String toggleType) throws InterruptedException {
        GPSubscriptionPage.setMonthlyOrYearlyToggle(toggleType);
    }

    @When("user click on I agree checkbox")
    public void userClickOnIAgreeCheckbox() throws InterruptedException {
        GPSubscriptionPage.clickOnIAgreeCheckbox();
    }

    @And("user taps on 30Day free trial button")
    public void userTapsOnDayFreeTrialButton() {
        GPSubscriptionPage.userTapsOn30DayFreeTrial();
    }

    @And("verify gold pass {string} {string} subscription details in payment history")
    public void verifyGoldPassSubscriptionDetailsInPaymentHistory(String subscription, String subType) {
        GPSubscriptionPage.verifyGPSubscriptionDetailsInPaymentHistory(subscription,subType);
    }

    @Then("verify gold pass subscription details in transaction or order history")
    public void verifyGoldPassSubscriptionDetailsInTransactionOrOrderHistory() {
        GPSubscriptionPage.verifyGPSubscriptionDetailsInTransactionOrOrderHistory();
    }

    @When("user click on back button in {string} screen")
    public void userClickOnBackButtonInScreen(String screenName) {
        GPSubscriptionPage.clickBackButtonInScreen(screenName);

    }

    @When("user click on right arrow beside zero in transaction or order history")
    public void userClickOnRightArrowBesideZeroInTransactionOrOrderHistory() {
        GPSubscriptionPage.clickRightArrowBesideZeroInTransactionOrOrderHistory();
    }

    @And("enable location if it shows up")
    public void enableLocationIfItShowsUp() {
        GPSubscriptionPage.enableLocation();
    }

    @And("user taps on get started")
    public void userTapsOnGetStarted() {
        GPSubscriptionPage.tapsOnGetStarted();
    }

    @Then("user verify text and click on got it or get started")
    public void userVerifyTextAndClickOnGotItOrGetStarted() throws InterruptedException {
        GPSubscriptionPage.verifyTextAndClickOnGotItOrGetStarted();
    }

    @And("verify exclusive benefits details for {string}")
    public void verifyExclusiveBenefitsDetailsFor(String subType) throws InterruptedException {
        GPSubscriptionPage.verifyExclusiveBenefitsDetails(subType);
    }

    @When("user click on subscribe now button")
    public void userClickOnSubscribeNowButton() {
        GPSubscriptionPage.clickSubscribeNow();
    }

    @And("verify {string} offer for students message")
    public void verifyOfferForStudentsMessage(String offerPercentage) throws InterruptedException {
        GPSubscriptionPage.verifyPercentageOfferMessageForStudents(offerPercentage);
    }

    @When("user click on verify with id me")
    public void userClickOnVerifyWithIdMe() {
        GPSubscriptionPage.clickVerifyWithIdMe();
    }

    @Then("verify user navigates to sign in to id me page")
    public void verifyUserNavigatesToSignInToIdMePage() {
        GPSubscriptionPage.verifySignInToIdMePage();
    }

    @And("the user sign in to id me using {string} {string}")
    public void theUserSignInToIdMeUsing(String IdMeEmail, String IdMePassword) {
        GPSubscriptionPage.userSignInToIdMe(IdMeEmail,IdMePassword);
    }

    @And("verify id me verification complete header success screen")
    public void verifyIdMeVerificationCompleteHeaderSuccessScreen() {
        GPSubscriptionPage.verifyIdMeVerificationCompleteHeaderSuccessScreen();
    }

    @And("verify student discount applied {string} off banner for {string}")
    public void verifyStudentDiscountAppliedOffBannerFor(String offPercentage, String subType) {
        GPSubscriptionPage.verifyStudentDiscountAppliedOffBanner(offPercentage,subType);
    }

    @And("check your connection is not private shows up in browser")
    public void checkYourConnectionIsNotPrivateShowsUpInBrowser() {
        GPSubscriptionPage.checkYourConnectionIsNotPrivateShowsUpInBrowser();
    }

    @And("the user taps on subscribed button")
    public void theUserTapsOnSubscribedButton() {
        GPSubscriptionPage.tapsOnSubscribedButton();
    }

    @When("the user taps on cancel subscription button")
    public void theUserTapsOnCancelSubscriptionButton() throws InterruptedException {
        GPSubscriptionPage.tapsOnCancelSubscriptionButton();
    }

    @Then("validate we're sorry to see you go page")
    public void validateWeReSorryToSeeYouGoPage() throws InterruptedException {
        GPSubscriptionPage.validateWeReSorryToSeeYouGoPage();

    }

    @When("the user taps on switch to yearly button")
    public void theUserTapsOnSwitchToYearlyButton() throws InterruptedException {
        GPSubscriptionPage.tapsOnSwitchToYearlyButton();
    }

    @Then("verify user navigates to checkout page")
    public void verifyUserNavigatesToCheckoutPage() {
        GPSubscriptionPage.verifyCheckoutHeader();
    }

    @And("verify purchase summary details for {string}")
    public void verifyPurchaseSummaryDetailsFor(String switchTo) {
        GPSubscriptionPage.verifyPurchaseSummaryDetails(switchTo);
    }

    @And("the user taps on buy and start button")
    public void theUserTapsOnBuyAndStartButton() throws InterruptedException {
        GPSubscriptionPage.tapsOnBuyAndStartButton();
    }

    @And("the user taps on reactivate button in user profile")
    public void theUserTapsOnReactivateButtonInUserProfile() throws InterruptedException {
        GPSubscriptionPage.tapsOnReactivateButtonInProfile();
    }

    @And("the user taps on reactivate button in benefits screen")
    public void theUserTapsOnReactivateButtonInBenefitsScreen() throws InterruptedException {
        GPSubscriptionPage.tapsOnReactivateButtonInBenefitsScreen();
    }

    @Then("user click on start saving or continue")
    public void userClickOnStartSavingOrContinue() {
        GPSubscriptionPage.clickOnStartSavingOrContinue();
    }

    @And("close cookie consent banner if displayed")
    public void closeCookieConsentBannerIfDisplayed() {
        GPSubscriptionPage.closeCookieConsentBannerIfDisplayed();
    }

    @And("user click on back button in community discounts screen if displayed")
    public void userClickOnBackButtonInCommunityDiscountsScreenIfDisplayed() {
        boolean displayStatus = GPSubscriptionPage.clickBackButtonInCommunityDiscountScreen();
        if (displayStatus) {
            homePage.navigateToUserProfileFromHomePage();
            GPSubscriptionPage.tapsOnSubscribeButton();
        }
    }

    @And("user navigates to transaction or order history based on community discounts screen display")
    public void userNavigatesToTransactionOrOrderHistoryBasedOnCommunityDiscountsScreenDisplay() throws InterruptedException {
        GPSubscriptionPage.navigateToTransactionOrOrderHistoryBasedOnCommunityDiscountsScreenDisplay();
    }


    @When("user click on G logo in home screen or click on {string} button in user profile")
    public void userClickOnGLogoInHomeScreenOrClickOnButtonInUserProfile(String buttonStatus) {
        GPSubscriptionPage.clickOnGLogoInHomeScreenOrClickOnButtonInUserProfile(buttonStatus);
    }

    @When("user taps on fuel icon in footer or taps on {string} button in user profile")
    public void userTapsOnFuelIconInFooterOrTapsOnButtonInUserProfile(String buttonStatus) {
        GPSubscriptionPage.clickOnFuelIconInFooterOrClickOnButtonInUserProfile(buttonStatus);
    }

    @And("user navigates to transaction or order history based on app switch for entry point {string}")
    public void userNavigatesToTransactionOrOrderHistoryBasedOnAppSwitchForEntryPoint(String entryPoint) throws InterruptedException {
        GPSubscriptionPage.navigateToTransactionOrOrderHistoryFromEntryPointsBasedOnAppSwitch(entryPoint);
    }

    @Then("user verify text and click on get started")
    public void userVerifyTextAndClickOnGetStarted() throws InterruptedException {
        GPSubscriptionPage.verifyTextAndClickOnGetStarted();
    }

    @Then("user verify text and click on get started or got it")
    public void userVerifyTextAndClickOnGetStartedOrGotIt() throws InterruptedException {
        GPSubscriptionPage.verifyTextAndClickOnGetStartedOrGotIt();
    }

    @Then("verify gold pass button status as {string}")
    public void verifyGoldPassButtonStatusAs(String buttonStatus) {
        GPSubscriptionPage.verifyButtonStatus(buttonStatus);
    }

    @And("the user taps on onhold button")
    public void theUserTapsOnOnHoldButton() {
        GPSubscriptionPage.tapsOnOnHoldButton();
    }

    @And("verify red banner 7-Eleven Gold Pass membership on hold on top of the hub screen")
    public void verifyRedBanner7ElevenGoldPassMembershipOnHoldOnTopOfTheHubScreen() {
        GPSubscriptionPage.verifyRedBanner7ElevenGPMembershipOnHold();
    }

    @And("close gold pass benefits on hold bottom sheet if shown in home page")
    public void closeGoldPassBenefitsOnHoldBottomSheetIfShownInHomePage() {
        GPSubscriptionPage.closeGoldPassBenefitsOnHoldBottomSheet();
    }

    @And("verify 7-Eleven Gold Pass free drink limit 1 per day tile is displayed")
    public void verify7ElevenGoldPassFreeDrinkLimit1PerDayTileIsDisplayed() {
        GPSubscriptionPage.verifyGoldPassFreeDrinkLimit1PerDayTile();
    }

    @And("the user taps on 7-Eleven Gold Pass free drink limit 1 per day tile")
    public void theUserTapsOn7ElevenGoldPassFreeDrinkLimit1PerDayTile() {
        GPSubscriptionPage.userTapsOnGoldPassFreeDrinkLimit1PerDayTile();
    }

    @And("verify user navigates to 7-Eleven Gold Pass free drink screen")
    public void verifyUserNavigatesTo7ElevenGoldPassFreeDrinkScreen() {
        GPSubscriptionPage.verify7ElevenGoldPassFreeDrinkPageHeader();
    }

    @Then("user verify button label changed to {string}")
    public void userVerifyButtonLabelChangedTo(String labelName) {
        GPSubscriptionPage.verifyGPButtonLabel(labelName);
    }

    @And("verifies I agree checkbox is displayed for gold pass subscription")
    public void verifiesIAgreeCheckboxIsDisplayedForGoldPassSubscription() {
        GPSubscriptionPage.verifyIAgreeCheckboxDisplayed();
    }

    @And("verifies 30Day free trail button is displayed")
    public void verifiesDayFreeTrailButtonIsDisplayed() {
        GPSubscriptionPage.verify30DayFreeTrainDisplayed();
    }

    @And("user validates {string} in transaction details of gold pass subscription transaction of amount {double}")
    public void userValidatesInTransactionDetailsOfGoldPassSubscriptionTransactionOfAmount(String subscriptionPlan, double amount) {
        GPSubscriptionPage.validateGoldPassSubscribedTransaction(subscriptionPlan,amount);

    }


    @And("verifies {string} is displayed for {string} subscription")
    public void verifiesIsDisplayedForSubscription(String pricing, String planType) {
        GPSubscriptionPage.verifiesPlanPricingDisplayed(pricing,planType);
    }

    @And("verifies {string} pricing is displayed after selecting toggle for {string}")
    public void verifiesPricingIsDisplayedAfterSelectingToggleForType(String totalpricepermonth,String substype) {
        GPSubscriptionPage.verifiesTotalmonthlyPricingForToggledType(totalpricepermonth,substype);
    }

    @And("user select another free item")
    public void userSelectAnotherFreeItem() {
        GPSubscriptionPage.selectOtherFreeItem();
    }

    @Then("user verify free item")
    public void userVerifyFreeItem() {
        GPSubscriptionPage.verifyFreeItem();
    }

    @And("click on add to cart button")
    public void clickOnAddToCartButton() {
        GPSubscriptionPage.clickOnAddToCart();
    }

    @And("verifies {string} label is displayed in user profile page")
    public void verifiesLabelIsDisplayedInUserProfilePage(String onHold) {
        GPSubscriptionPage.verifyOnHoldLabelDisplayedInUserProfile(onHold);

    }

    @And("user verifies no transaction for {string} in transaction history page")
    public void userVerifiesNoTransactionForInTransactionHistoryPage(String paymentFailure) {
        GPSubscriptionPage.verifyNoPaymentFailuresInTransactionHistory(paymentFailure);

    }

    @And("verify Daily internal Fee on Payment History page")
    public void verifyOnPaymentHistoryPage() {
        GPSubscriptionPage.verifyOnPaymentHistoryPage();
    }

    @And("click on payment history verify details on payment history for yearly subscription")
    public void clickOnPaymentHistoryVerifyDetailsOnPaymentHistoryForYearlySubscription() {
        GPSubscriptionPage.verifyDetailsOnPaymentHistoryForYearlySubscription();
    }

    @And("close user profile after going back from benefit screen only for SevenNow")
    public void closeUserProfileAfterGoingBackFromBenefitScreenOnlyForSevenNow() {
        GPSubscriptionPage.closeUserProfileAfterGoingBackFromBenefitScreenOnlyForSevenNow();
    }


    @And("user validate details for Cart screen along with G banner for delivery fee")
    public void userValidateDetailsForCartScreenAlongWithGBannerForDeliveryFee() {
        GPSubscriptionPage.userValidateDetailsForCartScreenAlongWithGBannerForDeliveryFee();
    }

    @And("user verify G banner for delivery fee")
    public void userVerifyGBannerForDeliveryFee() {
        GPSubscriptionPage.userVerifyGBannerForDeliveryFee();
    }

    @And("user validate {string} in Gold pass subscription screen")
    public void userValidateTextInGPScreen(String text) throws InterruptedException {
        GPSubscriptionPage.userValidateTextInGPScreen(text);
    }

    @And("user close Eligibility success screen")
    public void userCloseEligibilitySuccessScreen() {
        GPSubscriptionPage.closeEligibilityScreen();
    }

    @And("user select continue and deny non essential cookies")
    public void userSelectContinueAndDenyNonEssentialCookies() {
        GPSubscriptionPage.continueAndDenyCookies();
    }

    @And("click on payment history in gold pass page")
    public void clickOnPaymentHistoryInGoldPassPage() {
        GPSubscriptionPage.clickOnPaymentHistoryGoldPass();
    }

    @And("User verifies yearly fee refund as the gold pass subscription is cancelled")
    public void userVerifiesYearlyFeeRefundAsTheGoldPassSubscriptionIsCancelled() {
        GPSubscriptionPage.validateYearlyFeeRefund();
    }

    @And("verify 7-Eleven cash is {int} percent of the subtotal")
    public void verifyElevenCashIsPercentOfTheSubtotal(int discount) throws InterruptedException {
        GPSubscriptionPage.verifyElevenCashIsPercentOfTheSubtotal(discount);
    }

    @And("user selects recent order from order history or transaction history")
    public void userSelectsRecentOrderFromOrderHistoryOrTransactionHistory() {
        GPSubscriptionPage.userSelectsRecentOrderFromOrderHistoryOrTransactionHistory();
    }

    @And("verify purchase summary details for Student {string}")
    public void verifyPurchaseSummaryDetailsForStudent(String switchTo) {
        GPSubscriptionPage.verifyPurchaseSummaryDetailsForStudent(switchTo);
    }

    @When("user navigates to GP subscription page")
    public void userNavigatesToGpSubscriptionPage() {
        homePage.navigateToGpSubscriptionPage();
    }

    @Then("user navigates to transaction history page")
    public void userNavigatesToTransactionHistoryPage() {
        userProfile.navigateToTransactionHistory();
    }

    @And("verify red banner 7-Eleven Gold Pass membership on hold on top of the hub screen on GP subscription screen")
    public void verifyRedBannerElevenGoldPassMembershipOnHoldOnTopOfTheHubScreenOnGPSubscriptionScreen() {
        GPSubscriptionPage.verifyRedBannerElevenGoldPassMembershipOnHoldOnTopOfTheHubScreenOnGPSubscriptionScreen();
    }

    @And("verify Monthly student Fee on Payment History page")
    public void verifyMonthlyStudentFeeOnPaymentHistoryPage() {
        GPSubscriptionPage.verifyMonthlyStudentFeeOnPaymentHistoryPage();
    }
    @And("verify Yearly student Fee on Payment History page")
    public void verifyYearlyStudentFeeOnPaymentHistoryPage() {
        GPSubscriptionPage.verifyYearlyStudentFeeOnPaymentHistoryPage();
    }

    @Then("verify gold pass subscription details and amount in transaction or order history")
    public void verifyGoldPassSubscriptionDetailsAndAmountInTransactionOrOrderHistory() throws InterruptedException {
        GPSubscriptionPage.verifyGoldPassSubscriptionDetailsAndAmountInTransactionOrOrderHistory();
    }

    @When("user click on right arrow for subscription details transaction or order history")
    public void userClickOnRightArrowForSubscriptionDetailsTransactionOrOrderHistory() {
        GPSubscriptionPage.userClickOnRightArrowForSubscriptionDetailsTransactionOrOrderHistory();
    }

    @When("the user navigate to user profile from home page for GP in Android")
    public void theUserNavigateToUserProfileFromHomePageForGPInAndroid() {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getAppName().equalsIgnoreCase("7Eleven")
                && config.getPlatform().equalsIgnoreCase("Android")) {
            theUserNavigateToUserProfileFromHomePage();
        } else {
            Reporter.writeLog("Skip for IOS");
        }
    }

    @Then("verify user is on subscription hub screen")
    public void verifyUserIsOnSubscriptionHubScreen() {
        GPSubscriptionPage.verifySubscriptionHubScreen();
    }

    @When("user taps on promo codes tile")
    public void userTapsOnPromoCodesTile() {
        GPSubscriptionPage.tapOnPromoCodesTile();
    }

    @Then("verify user navigates to promo codes screen")
    public void verifyUserNavigatesToPromoCodesScreen() {
        GPSubscriptionPage.verifyPromoCodesScreen();
    }

    @When("user enters promo code {string} on promo codes screen")
    public void userEntersPromoCodeOnPromoCodesScreen(String promoCode) {
        GPSubscriptionPage.enterPromoCodeOnPromoCodesScreen(promoCode);
    }

    @And("user taps on apply promo code button")
    public void userTapsOnApplyPromoCodeButton() {
        GPSubscriptionPage.tapOnApplyPromoCodeButton();
    }

    @Then("verify promo code error message {string} is displayed")
    public void verifyPromoCodeErrorMessageIsDisplayed(String expectedErrorMessage) {
        GPSubscriptionPage.verifyPromoCodeErrorMessage(expectedErrorMessage);
    }

    @Then("user sees the Promo Code Tile")
    public void userSeesThePromoCodeTile() {
        GPSubscriptionPage.verifyPromoCodeTileIsDisplayed();
    }

    @When("user clicks on Promo Code Tile user is navigated to the promo code screen with title {string}")
    public void userClicksOnPromoCodeTileUserIsNavigatedToThePromoCodeScreenWithTitle(String expectedTitle) {
        GPSubscriptionPage.openPromoCodesAndVerifyTitle(expectedTitle);
    }

    @Then("user enters the invalid promo code {string} on Promo code text field by clicking apply button")
    public void userEntersTheInvalidPromoCodeOnPromoCodeTextFieldByClickingApplyButton(String invalidPromoCode) {
        GPSubscriptionPage.enterInvalidPromoCodeAndApply(invalidPromoCode);
    }

    @Then("user enters the valid promo code {string} on Promo code text field by clicking apply button")
    public void userEntersTheValidPromoCodeOnPromoCodeTextFieldByClickingApplyButton(String validPromoCode) {
        GPSubscriptionPage.enterValidPromoCodeAndApply(validPromoCode);
    }

    @Then("the user sees the success message {string}")
    public void theUserSeesTheSuccessMessage(String expectedSuccessMessage) {
        GPSubscriptionPage.verifyPromoCodeSuccessMessage(expectedSuccessMessage);
    }

    @Then("the user sees the success message in success modal {string}")
    public void theUserSeesTheSuccessMessageInSuccessModal(String expectedSuccessMessage) {
        GPSubscriptionPage.verifyPromoCodeSuccessMessage(expectedSuccessMessage);
    }

    @Then("user clicks on goToSubscriptionHubButton")
    public void userClicksOnGoToSubscriptionHubButton() {
        GPSubscriptionPage.tapOnGoToSubscriptionHubButton();
    }

    @And("promo discount banner is seen with discounted price")
    public void promoDiscountBannerIsSeenWithDiscountedPrice() {
        GPSubscriptionPage.verifyPromoDiscountBannerIsSeenWithDiscountedPrice();
    }


    @Then("the user sees the error message {string}")
    public void theUserSeesTheErrorMessage(String expectedErrorMessage) {
        GPSubscriptionPage.verifyPromoCodeErrorMessage(expectedErrorMessage);
    }

    @Then("user clicks on back navigation button")
    public void userClicksOnBackNavigationButton() {
        GPSubscriptionPage.tapOnBackNavigationButtonFromPromoCodes();
    }

    @Then("user is navigated to the Subscription hub")
    public void userIsNavigatedToTheSubscriptionHub() {
        GPSubscriptionPage.verifySubscriptionHubScreen();
    }

    @And("no promo discount banner is seen")
    public void noPromoDiscountBannerIsSeen() {
        GPSubscriptionPage.verifyNoPromoDiscountBannerIsSeen();
    }

    @And("the user taps on reactivate buttons in user profile")
    public void theUserTapsOnReactivateButtonsInUserProfile() throws InterruptedException {
        GPSubscriptionPage.theUserTapsOnReactivateButtonsInUserProfile();
    }

    @And("verify gold pass landing page with EBT banner is displayed")
    public void verifyGoldPassLandingPageWithEBTBannerIsDisplayed() {
        //Assert.assertTrue(waitForElementToAppear(20, GPSubscriptionPage.getGoldPassHeader()).isDisplayed());
        Assert.assertTrue(GPSubscriptionPage.getEBTDiscountText().equalsIgnoreCase(EBT_DISCOUNT));
        Assert.assertTrue(GPSubscriptionPage.getEBTDiscountAppliedText().equalsIgnoreCase(EBT_DISCOUNT_APPLIED));
    }

    @Then("the user is redirected to the home page")
    public void theUserIsRedirectedToTheHomePage() {
      homePage.verifyHomeTab();
    }

    @And("navigate back form EBT")
    public void navigateBackFormEBT() {
        //paymentsMethod.clickNavigateFromEBT();
    }

    @And("the user goes back and closes mega menu")
    public void theUserGoesBackAndClicksHome() {
      GPSubscriptionPage.clickBackButton();
      userProfile.clickoncloseinuserprofile();
    }

    @And("the member since badge is displayed under the name")
    public void theMemberSinceBadgeIsDisplayedUnderTheName() {
            Assert.assertTrue(GPSubscriptionPage.verifyMemberSinceBadgeIsDisplayedUnderTheName());
            Assert.assertTrue(GPSubscriptionPage.verifyMemberSinceTextIsDisplayedUnderTheName());

    }

    @When("user  taps on {string} button in user profile")
    public void userTapsOnButtonInUserProfile(String buttonStatus) {
        homePage.clickonHome();
        homePage.navigateToUserProfileFromHomePage();
        if (buttonStatus.equals("Subscribe")) {
            GPSubscriptionPage.tapsOnSubscribeButton();
            CommonActions.backgroundAppForSeconds(2);
        } else if (buttonStatus.equals("Subscribed")) {
            GPSubscriptionPage.tapsOnSubscribedButton();
        } else {
            Assert.fail("Provided button status is not in the list ");
        }
    }

    @And("the user handles subscription if required with {string} plan")
    public void theUserHandlesSubscriptionIfRequired(String planType) throws InterruptedException, IOException {
        GPSubscriptionPage.UserHandlesSubscriptionIfRequired(planType);
    }
}
