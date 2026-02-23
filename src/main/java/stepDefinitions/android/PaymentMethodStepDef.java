package stepDefinitions.android;

import APIUtils.WalletAPIHandler;
import base.CommonActions;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pageObjects.*;
import utils.Reporter;
import utils.TestDataCache;

import java.io.FileNotFoundException;
import java.io.IOException;

import static utils.WaitUtils.waitForSeconds;

public class PaymentMethodStepDef {

    PageManager pages = PageManager.getInstance();
    PaymentMethods paymentMethods = pages.getPaymentMethods();
    CheckOutsPage checkOutsPage = pages.getCheckOutsPage();
    CommonActions commonActions = new CommonActions();
    HomePage homePage = pages.getHomePage();
    CartPage cartpage = pages.getCartPage();

    public PaymentMethodStepDef() throws FileNotFoundException {
    }


    @And("User makes payment with {string} card")
    public void makePaymentFromCheckoutScreen(String paymentType) {
        try {
            Reporter.writeLog("Initiating payment with payment type: " + paymentType);

            switch (paymentType.toLowerCase()) {
                case "default":
                    //waitForSeconds(2);
                    checkOutsPage.clickOnPayCTA();
                    Reporter.writeLog("Payment attempted with default card.");
                    break;

                case "change":
                    paymentMethods.addPaymentMethod();
                    paymentMethods.changePaymentMethod();
                    checkOutsPage.clickOnPayCTA();
                    Reporter.writeLog("Payment attempted with changed card.");
                    break;

                case "new":
                    paymentMethods.addPaymentMethod();
                    paymentMethods.addCardDetails();
                    checkOutsPage.clickOnPayCTA();
                    Reporter.writeLog("Payment attempted with new card.");
                    break;

                case "7eleven wallet":
                    paymentMethods.payFromWallet();
                    checkOutsPage.clickOnPayCTA();
                    Reporter.writeLog("Payment attempted with 7-Eleven Wallet.");
                    break;

                case "apple pay":
                    paymentMethods.addPaymentMethod();
                    paymentMethods.payFromApplePay();
                    checkOutsPage.clickOnPayCTA();
                    Reporter.writeLog("Payment attempted with Apple Pay.");
                    break;

                default:
                    String error = "Unsupported payment type provided: " + paymentType;
                    Reporter.writeLog("ERROR: " + error);
                    Assert.fail(error);
            }

            // Post-payment error handling
            if (!commonActions.getWebElements("Payment can't be processed").isEmpty()) {
                String errorMsg = "'Payment can't be processed' message displayed at payment page.";
                Reporter.writeLog("ERROR: " + errorMsg);
                Assert.fail(errorMsg);
            }

            if (!commonActions.getWebElements("Something Went Wrong").isEmpty()) {
                String errorMessage = "'Something went wrong' message is displayed on the cart page.";
                Reporter.writeLog("ERROR: " + errorMessage);
                Assert.fail(errorMessage);
            }

            Reporter.writeLog("User successfully made payment using: " + paymentType);

        } catch (Exception e) {
            Reporter.writeLog("ERROR: Exception occurred during payment with type [" + paymentType + "]: " + e.getMessage());
            Assert.fail("Payment failed for type [" + paymentType + "]: " + e.getMessage());
        }
    }

    @Then("user select the add payment method")
    public void userClickOnAddPaymentMethod() throws InterruptedException, IOException {
        //paymentMethods.clickOnAddPaymentMethod();  // Using elements
        paymentMethods.addPaymentMethod();  //Using Image
    }

    @Then("user verify the payment methods")
    public void userVerifyPaymentMethod() {
        paymentMethods.validatePaymentMethods();
    }

    @Then("user click on credit or debit card")
    public void userClockOnCreditOrDebitCard() {
        paymentMethods.clickOnCreditOrDebitCard();
    }

    @And("user validate the Add credit or debit Card screen")
    public void validateCreditOrDebitCardScreen() {
        paymentMethods.validateAddCreditOrDebitCardScreen();
        paymentMethods.backButton();
    }

    @Then("user add the card by entering debit card details {string} {string} {string} {string} {string}")
    public void userEntersDebitCardDetails(String cardNum, String expiry, String cvc, String zip, String name) {
        paymentMethods.addDebitCardDetails(cardNum, expiry, cvc, zip, name);
    }

    @And("verify the added {string} details in checkout page")
    public void verifyTheAddedPaymentDetails(String paymentType) {
        paymentMethods.verifyAddedPaymentDetails(paymentType);
    }

    @And("user taps on add payment method")
    public void userTapsOnAddPaymentMethod() {
        paymentMethods.tapOnAddPaymentMethod();
    }

    @And("user close the payment method screen")
    public void userCloseThePaymentMethodScreen() {
        paymentMethods.closePaymentMethod();
    }

    @And("User add the credit or Debit card")
    public void addcreditcard() throws InterruptedException {
        paymentMethods.clickOnpay();
    }

    @Then("the saved payment method be visible")
    public void savedpayment() throws InterruptedException {
        paymentMethods.thesavedpaymentmethod();
    }

    @And("Click on Payment Method")
    public void paymentmethod() {
        paymentMethods.clickonpaymentbtn();
    }

    @Then("The User click on the Payment method  and select 7-Eleven Wallet")
    public void click7eleven() {
        paymentMethods.click7elevenwallet();
    }

    @Then("click on cross on screen of 7 eleven wallet")
    public void crossbutton() {
        paymentMethods.clickcrossbtn();
    }

    @And("Click on Load with Payment method")
    public void loadpaymentmethod() {
        paymentMethods.clickloadpaymentmethod();
    }

    @Then("the user  add the any amount and click on load wallet")
    public void loadamountinwallet() {
        paymentMethods.clickloadamount();
    }

    @Then("The user close the load with payment method screen")
    public void clossloadpaymentmethodscreen() {
        paymentMethods.closssevenwalletscreen();
    }


    @And("the user click on pay button")
    public void clickonpaybutton() throws InterruptedException {
        paymentMethods.clickpaybutton();
    }

    @And("the User Click on Pay button")
    public void clickOnPaybutton() throws InterruptedException {
        paymentMethods.clickOnPaybutton();
    }

    @And("the user select payment method as credit card to load wallet")
    public void selectpaymentmethodascreditcart() {
        paymentMethods.selectcreditcardasdefault();
    }

    @Then("user click on 7Eleven wallet and close the pop up")
    public void userClickOn7ElevenWallet() {
        paymentMethods.clickOn7ElevenWallet();
    }

    @Then("user click on load with payment method")
    public void userClickOnLoadWithPaymentMethod() {
        paymentMethods.clickOnLoadWithPaymentMethod();
    }

    @Then("user add some amount to the wallet and click on Load Wallet")
    public void addAmountToTheWalletAndClickOnLoadWallet() {
        paymentMethods.userLoadWalletWithSomeAmount();
    }

    //Amruta
    @And("the user taps on pay button")
    public void theUserTapsOnPayButton() throws InterruptedException {
        paymentMethods.tapOnPayButton();
    }

    @And("user add new Credit or Debit card for account")
    public void userAddNewCreditOrDebitCardForAccount() throws InterruptedException {
        paymentMethods.AddCreditorDebitDetails();
    }

    @When("the user places the order using {string} card")
    public void userPlacestheOrderUsingCard(String paymentType) throws InterruptedException {
        homePage.navigateToCartScreen();
        cartpage.verifyCartTab();
        cartpage.continueToCheckout();
        Reporter.writeLog(HookManager.getScenario().getStatus() + ". User verified Cart Screen");

        cartpage.verifyLastChanceBeforeCheckoutScreen();
        Reporter.writeLog(HookManager.getScenario().getStatus() + ". User verified Upsell Screen");

        checkOutsPage.validateCheckoutScreenFields();
        makePaymentFromCheckoutScreen(paymentType);
        Reporter.writeLog(HookManager.getScenario().getStatus() + ". User verified Checkout Screen");

    }

    @Then("user selects an additional payment method along with the existing one")
    public void userClickOnAdditionalPaymentMethod() throws InterruptedException, IOException {
        paymentMethods.clickOnAddPaymentMethod();
    }

    @And("verify user got the alert Delete Payment Method")
    public void verifyUserGotTheAlertDeletePaymentMethod() {
        paymentMethods.verifyUserGotTheAlertDeletePayment();
    }

    @And("verify Payment Method Deleted alert displayed")
    public void verifyPaymentMethodDeletedAlertDisplayed() {
        paymentMethods.verifyPaymentMethodDeletedAlert();
    }

    @Then("click on OK")
    public void clickOnOK() {
        paymentMethods.clickOnOkButton();
    }


    //harshvardhan
//    @And("user enables the default payment method toggle")
//    public void userEnablesTheDefaultPaymentMethodToggle() {
//        // Write code here that turns the phrase above into concrete actions
//            paymentMethods.userEnableDefaultPaymentMethodToggle();
//
//    }


    @And("verify the default payment method for {string}")
    public void verifyTheDefaultPaymentMethodFor(String paymentMethod) {
        paymentMethods.verifyDefaultPaymentMethod(paymentMethod);
    }


    @And("user click on the default toggle button")
    public void userMakeTheCardPaymentMethodDefault() {
        paymentMethods.clickOnDefaultToggle();
    }

    @And("the user click on back button in nav")
    public void theUserClickOnBackButton() {
        paymentMethods.tapBackButtoninnav();
    }

    @And("user add the card by entering debit card details and default toggle should be on {string} {string} {string} {string} {string}")
    public void userAddTheCardByEnteringDebitCardDetailsAndDefaultToggleShouldBeOn(String cardNum, String expiry, String cvc, String zip, String name) {
        paymentMethods.addDebitCardDetailsAndDefaultToggleShouldBeOn(cardNum, expiry, cvc, zip, name);
    }

    @And("user click on the arrow next to auto-reload")
    public void userClickOnTheArrowNextToAutoReload() {
        paymentMethods.userClickOnAutoReload();
    }

    @And("user turn on auto-reload toggle")
    public void userTurnOnAutoReloadToggle() {
        paymentMethods.turnOnAutoReload();
    }

    @And("user taps save on auto-reload page for megamenu payment method")
    public void userTapsSaveOnAutoReloadPage() {
        paymentMethods.tapOnSaveBtn();
    }

    @And("verify user should be able to see Used for wallet Auto Reload is enabled")
    public void verifyUserShouldBeAbleToSeeUsedForWalletAutoReloadIsEnabled() {
        paymentMethods.userShouldBeAbleToSeeUsedForWalletAutoReloadIsEnabled();
    }

    @Then("click on NOT NOW button")
    public void clickOnNOTNOWButton() {
        paymentMethods.clickNotNow();
    }

    @And("verify auto-reload is off")
    public void verifyAutoReloadIsOff() {
        paymentMethods.verifyAutoReloadOff();
    }

    @And("verify auto-reload is On")
    public void verifyAutoReloadIsOn() {
        paymentMethods.verifyAutoReloadOn();
    }

    @And("verify auto-reload is On Hold")
    public void verifyAutoReloadIsOnHold() {
       paymentMethods.verifyAutoReloadOnHold();
    }

    @And("click on EBT card")
    public void clickOnEBTCard() {
        paymentMethods.clickOnEBT();
    }

    @And("Add EBT card number {string}")
    public void addEBTCardNumber(String cardNumber) {
        paymentMethods.addEBTcard(cardNumber);
    }

    @Then("user validate EBT Payment along with New label is present")
    public void userValidateEBTPaymentAlongWithNewLabelIsPresent() {
        paymentMethods.validateEBTPaymentAlongWithNewLabel();
    }

    @And("verifies user is on Add EBT Card Page and About SNAP is displayed")
    public void verifiesUserIsOnAddEBTCardPageAndAboutSNAPIsDisplayed() {
        paymentMethods.validateUserIsOnAddEBTCardPageAndAboutSNAPIsDisplayed();
    }

    @And("user modify expiry of card to {string}")
    public void userModifyExpiryOfCardTo(String expiry) {
        paymentMethods.modifyExpiryOfCard(expiry);
    }

    @And("verifies the modified expiry below the payment method is {string}")
    public void verifiesTheModifiedExpiryBelowThePaymentMethodIs(String expDate) {
        paymentMethods.verifyModifiedExpiry(expDate);
    }


    @Then("user click on change button")
    public void userClickOnChangeButton() {
        paymentMethods.clickOnChangeButton();
    }

    @Then("select any other payment")
    public void selectAnyOtherPayment() {
        paymentMethods.selectOtherPayment();
    }

    @Then("click on Apply button")
    public void clickOnApplyButton() {
        paymentMethods.clickApplyButton();
    }

    @And("select any other payment wallet")
    public void selectAnyOtherPaymentWallet() {
        paymentMethods.selectOtherPaymentWallet();
    }

    @And("user verifies default is showing on {string}")
    public void userVerifiesDefaultIsShowingOn(String walletName) {
        paymentMethods.verifiesDefaultIsShowingOnWallet(walletName);
    }

    @And("user clicks on PayPal")
    public void userClicksOnPayPal() {
        paymentMethods.clickOnPayPal();
    }

    @And("change the radio button of auto-reload to default card")
    public void changeTheRadioButtonOfAutoReloadToDefaultCard() {
        paymentMethods.changeRadioButtonOfAutoReload();
    }

    @And("user change payment method for auto reload")
    public void userChangePaymentMethodForAutoReload() {
        paymentMethods.changePaymentMethodForAutoReload();
    }
    @Then("user click on the Check Balance")
    public void userClickOnTheCheckBalance() {
        paymentMethods.clickOnTheCheckBalance();
    }

    @Then("Add EBT PIN number {string}")
    public void addEBTPINNumber(String ebtPin) {
        paymentMethods.ebtPinNumber(ebtPin);

    }

    @Then("user click on the Submit button")
    public void userClickOnTheSubmitButton() {
        paymentMethods.clickOnTheSubmitButton();
    }

    @Then("the user should see the available balance, date, and time correctly")
    public void theUserShouldSeeTheAvailableBalanceDateAndTimeCorrectly() {
        paymentMethods.userSeeTheAvailableBalanceDateAndTimeCorrectly();
    }


    @Then("click on GotIt")
    public void clickOnGotItButton() {
        paymentMethods.clickOnGotItButton();
    }

    @Then("verify user should be able to see PayPal Details screen")
    public void verifyUserShouldBeAbleToSeePayPalDetailsScreen() {
        paymentMethods.UserShouldBeAbleToSeePayPalDetailsScreen();
    }

    @And("PayPal payment is added to the profile as default")
    public void paypalPaymentIsAddedToTheProfileAsDefault() {
        paymentMethods.verifyPayPalPaymentIsDefault();
    }

    @And("user add the card by entering gift card details {string} {string}")
    public void userAddTheCardByEnteringDebitCardDetails(String cardNumber, String accessCode) {
        paymentMethods.addGiftCardDetails(cardNumber, accessCode);
    }


    @And("verify user got the alert gift card added on Payment Method")
    public void verifyUserGotTheAlertGiftCardAddedOnPaymentMethod() {
        paymentMethods.validateAddGiftCardAlertPopUp();
    }

    @And("verify user should be able to see saved payment method")
    public void verifyUserShouldBeAbleToSeeSavedPaymentMethod() throws InterruptedException {
        paymentMethods.verifySavedPaymentMethod();
    }


    @And("user clicks on custom amount in load with payment method")
    public void userClicksOnCustomAmountInLoadWithPaymentMethod()
    {
        paymentMethods.clickOnCustomAmount();
    }

    @And("verify user is on custom amount screen")
    public void verifyUserIsOnCustomAmountScreen()
    {
        paymentMethods.verifyCustomAmountScreen();
    }

    @Then("user validates custom amount screen")
    public void userValidatesCustomAmountScreen()
    {
        paymentMethods.validateCustomAmountScreen();
    }

    @Then("user validates custom amount screen for less than $1.00")
    public void userValidatesCustomAmountScreenForLessThan$1()
    {
        paymentMethods.validatesCustomAmountScreenForLessThan$1();
    }

    @Then("user validates custom amount screen for more than $100.00")
    public void userValidatesCustomAmountScreenForMoreThan$100()
    {
        paymentMethods.validatesCustomAmountScreenForMoreThan$100();
    }

    @Then("user enter custom amount between $1.00 and $100.00 as {string}")
    public void userEnterCustomAmountBetween$1And$100(String customAmount)
    {
        paymentMethods.enterCustomAmountBetween$1And$100(customAmount);
    }

    @And("user load the wallet and verifies toast message for {string}")
    public void userLoadTheWalletAndVerifiesToastMessage(String customAmount)
    {
        paymentMethods.loadWalletAndVerifiesToastMessage(customAmount);
    }

    @Then("user clicks on payment method from auto reload screen to select card")
    public void userClicksOnPaymentMethodFromAutoReloadScreenToSelectCard()
    {
        paymentMethods.clickOnPaymentMethodsToSelectCard();
    }

    @Then("user change the card from payment methods and validate in auto reload screen")
    public void userChangeTheCardFromPaymentMethodsAndValidateInAutoReloadScreen()
    {
        paymentMethods.changeCardAndValidateInAutoReloadScreen();
    }

    @And("user validates the toast message as auto reload settings updated")
    public void userValidatesTheToastMessageAsAutoReloadSettingsUpdated()
    {
        paymentMethods.validatesToastMessageAsAutoReloadSettingsUpdated();
    }

    @And("user validates auto reload screen")
    public void userValidatesAutoReloadScreen()
    {
        paymentMethods.validateAutoReloadScreen();
    }

    @And("user verify load wallet default amount is set as {string}")
    public void userVerifyLoadWalletDefaultSetAmount(String defaultAmount)
    {
        paymentMethods.verifyLoadWalletDefaultSetAmount(defaultAmount);
    }

    @Then("user validates the display to set up Auto Reload")
    public void userValidatesTheDisplayToSetUpAutoReload()
    {
        paymentMethods.validatesTheDisplayToSetUpAutoReload();
    }

    @And("user close the set auto reload popup")
    public void userCloseTheSetAutoReloadPopup()
    {
        paymentMethods.closeSetAutoReloadPopup();
    }

    @And("user verifies the set auto reload popup is not displayed")
    public void userVerifiesTheSetAutoReloadPopupIsNotDisplayed()
    {
        paymentMethods.verifySetAutoReloadPopupIsNotDisplayed();
    }

    @Then("verifies user is on manage wallet screen")
    public void verifiesUserIsOnManageWalletScreen()
    {
        paymentMethods.verifyManageWallet();
    }

    @Then("User clicks on add payment method")
    public void userClicksOnAddPaymentMethod()
    {
        paymentMethods.addPaymentMethodInLoadWallet();
    }

    @Then("user add credit card details from auto reload screen")
    public void userAddCreditCardDetailsFromAutoReloadScreen()
    {
        paymentMethods.addCardDetailFromAutoReloadScreen();
    }

    @And("click on saved payment method")
    public void clickOnSavedPaymentMethod() throws InterruptedException {
        paymentMethods.clickSavedPaymentMethod();

    }

    @And("verify saved payment method details")
    public void verifySavedPaymentMethodDetails() {
        paymentMethods.verifySavedPaymentDetails();

    }

    @Then("verify user should be able to see add payment method")
    public void verifyUserShouldBeAbleToSeeAddPaymentMethod() throws InterruptedException {
        paymentMethods.verifyAddPaymentMethod();
    }

    @And("verify user got the alert gift card already saved on Payment Method")
    public void verifyUserGotTheAlertGiftCardAlreadySavedOnPaymentMethod() throws InterruptedException {
        paymentMethods.verifyGiftCardAlreadySaved();
    }

    @And("user taps save on auto-reload page for megamenu payment method for non-default card")
    public void userTapsSaveOnAutoReloadPageForMegamenuPaymentMethodForNonDefaultCard() {
        paymentMethods.tapSaveButtonNonDefault();
    }

    @And("user clicked on paypal in saved payment methods")
    public void userClickedOnPaypalInSavedPaymentMethods() {
        paymentMethods.clickOnPaypalInSavedPayment();
    }

    @And("click on back button from EBT")
    public void clickOnBackButtonFromEBT() {
        paymentMethods.clickOnBackFromEBT();
    }

    @And("user verifies Paypal accounts Limit Reached alert")
    public void userVerifiesPaypalAccountsLimitReachedAlert() {
        paymentMethods.verifiesPaypalAccountsLimitAlert();
    }

    @And("select any other payment from above")
    public void selectAnyOtherPaymentFromAbove() {
        paymentMethods.selectOtherPaymentfromabove();
    }

    @And("verify user got the alert gift card limit reached on Payment Method")
    public void verifyUserGotTheAlertGiftCardLimitReachedOnPaymentMethod() {
        paymentMethods.verifyGiftCardLimitReached();
    }

    @And("verify user got the alert gift card not found on payment method")
    public void verifyUserGotTheAlertGiftCardNotFoundOnPaymentMethod() {
        paymentMethods.verifyGiftCardNotFound();

    }
    @And("user click on edit gift card details screen")
    public void userClickOnEditGiftCardDetailsScreen() {
        paymentMethods.clickOnAddGiftCardOption();
    }

    @And("Verify balance as zero under gift card option")
    public void verifyBalanceAsZeroUnderGiftCardOption() {
        paymentMethods.verifiesGiftCardZeroBalance();

    }
    @Then("verify green toast message {string}")
    public void verifyGreenToastMessage(String message) {
        paymentMethods.verifyGreenToastMessage(message);
    }


    @And("user click on back button in manage wallet screen")
    public void userClickOnBackButtonInManageWalletScreen() {
        paymentMethods.clickBackButtonInManageWalletScreen();
    }

    @Then("verify tool tip messages for minimum balance and reload amount")
    public void verifyToolTipMessagesForMinimumBalanceAndReloadAmount() {
        paymentMethods.verifyToolTipMessagesForMinimumBalanceAndReloadAmount();
    }

    @Then("verify 7-Eleven Wallet is displayed")
    public void verify7ElevenWalletIsDisplayed() {
        paymentMethods.verify7ElevenWalletIsDisplayed();
    }

    @Then("verify wallet not supported banner")
    public void verifyWalletNotSupportedBanner() {
        paymentMethods.verifyWalletNotSupportedBanner();
    }

    @And("user load amount {string} to the wallet and click on load wallet")
    public void userLoadAmountToTheWalletAndClickOnLoadWallet(String amount) {
        paymentMethods.userLoadAmountToTheWalletAndClickOnLoadWallet(amount);
    }

    @And("user load amount {string} to the wallet and verify green toast message {string}")
    public void userLoadAmountToTheWalletAndVerifyGreenToastMessage(String amount, String greenToastMessage) {
        paymentMethods.userLoadAmountToTheWalletAndVerifyGreenToastMessage(amount,greenToastMessage);

    }

    @Then("validate learn more hyperlink in manage wallet")
    public void validateLearnMoreHyperlinkInManageWallet() {
        paymentMethods.validateLearnMoreHyperlinkInManageWallet();
    }

    @Then("validate 7-eleven wallet terms & conditions hyperlink in auto reload page")
    public void validate7ElevenWalletTermsConditionsHyperlinkInAutoReloadPage() {
        paymentMethods.validate7ElevenWalletTermsAndConditionsHyperlinkInAutoReloadPage();
    }

    @Then("verify wallet is disabled banner")
    public void verifyWalletIsDisabledBanner() {
        paymentMethods.verifyWalletIsDisabledBanner();
    }

    @And("verify wallet is disabled in profile")
    public void verifyWalletIsDisabledInProfile() {
        paymentMethods.verifyWalletIsDisabledInProfile();
    }

    @And("verify 7-eleven wallet payment state is grayed out")
    public void verify7ElevenWalletPaymentStateIsGrayedOut() {
        paymentMethods.verify7ElevenWalletPaymentStateIsGrayedOut();

    }

    @Then("verify in-line error message for card about to expire")
    public void verifyInLineErrorMessageForCardAboutToExpire() {
        paymentMethods.verifyInlineErrorMessageForCardAboutToExpire();
    }

    @And("user modify expiry of card to current month & year")
    public void userModifyExpiryOfCardToCurrentMonthYear() {
        paymentMethods.modifyExpiryOfCardToCurrentMonthAndYear();
    }

    @And("verify modified expiry is displayed below the payment method")
    public void verifyModifiedExpiryIsDisplayedBelowThePaymentMethod() {
        paymentMethods.verifyModifiedExpiryIsDisplayedBelowThePaymentMethod();
    }

    @Then("verify in-line error message for expired card")
    public void verifyInLineErrorMessageForExpiredCard() {
        paymentMethods.verifyInlineErrorMessageForExpiredCard();
    }

    @And("user selects $20 to load wallet")
    public void userSelects$ToLoadWallet() {
        paymentMethods.select$20ToLoadWallet();
    }

    @Then("verify paypal user email format")
    public void verifyPaypalUserEmailFormat() {
        paymentMethods.verifyPaypalEmailFormat();
    }

    @And("the user taps on delete gift card button")
    public void theUserTapsOnDeleteGiftCardButton() {
        paymentMethods.clickOnDeleteGiftCardButton();
    }

    @And("user makes visa card as default")
    public void userMakesVisaCardAsDefault() {
        paymentMethods.clickVisaasDefault();
    }

    @And("select any other card payment")
    public void selectAnyOtherCardPayment() {
        paymentMethods.selectAnyCardPayment();
    }

    @And("user verify giftcard added top {string}")
    public void userVerifyGiftcardAddedTop(String expectedGiftcard) throws InterruptedException {
        paymentMethods.verifyGiftCardAppearedTop(expectedGiftcard);
    }

    @And("verify user got the alert Delete Payment Method for Giftcard")
    public void verifyUserGotTheAlertDeletePaymentMethodForGiftcard() {
        paymentMethods.verifyUserGotTheAlertDeletePaymentForGiftCard();
    }

    @And("user verifies 7-Eleven Wallet bottom sheet with dismiss button and Get Started CTA")
    public void userVerifies7ElevenWalletBottomSheetWithDismissButtonAndGetStartedCTA() {
        paymentMethods.verify7ElevenWalletBottomSheetWithDismissButtonAndGetStartedCTA();
    }

    @And("user verifies auto reload bottom action sheet")
    public void userVerifiesAutoReloadBottomActionSheet() {
        paymentMethods.verifyAutoReloadBottomActionSheet();
    }

    @And("user add new Credit or Debit card with {string} for account")
    public void userAddNewCreditOrDebitCardWithForAccount(String crdNm) {
        paymentMethods.userAddNewCreditOrDebitCardWithCardNmForAccount(crdNm);
    }

    @And("user click on back button from Add Credit or Debit card page")
    public void userClickOnBackButtonFromAddCreditOrDebitCardPage() {
        paymentMethods.userClickOnBackButtonFromAddCreditOrDebitCardPage();
    }

    @And("user verify prepaid cards are not verified pop up")
    public void userVerifyPrepaidCardsAreNotVerifiedPopUp() {
        paymentMethods.userVerifyPrepaidCardsAreNotVerifiedPopUp();
    }

    @And("user verify Payment can't be proceed pop up")
    public void userVerifyPaymentCanTBeProceedPopUp() {
        paymentMethods.userVerifyPaymentCanTBeProceedPopUp();
    }

    @And("user clicked Manage Wallet")
    public void userClickedManageWallet() {
        paymentMethods.userClickedManageWallet();
    }

    @And("user click on the non-default card arrow")
    public void userClickOnTheNonDefaultCardArrow() {
        paymentMethods.clickOnNonDefaultCard();
    }

    @And("user add the visa card if the precondition required and default toggle should be on")
    public void userAddTheVisaCardIfThePreconditionRequired() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.addTheVisaCardIfThePreconditionRequired();
        paymentMethods.tapBackButton();
    }

    @And("user add the visa card if the precondition required and default toggle should be off for {string}")
    public void userAddTheVisaCardIfThePreconditionRequiredAndDefaultToggleShouldBeOff(String country) {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.addTheVisaCardIfThePreconditionRequiredDefaultToggleOff(country);
        paymentMethods.tapBackButton();
    }

    @And("user add the visa card if the precondition required and default toggle should be on and auto reload should be on")
    public void userAddTheVisaCardIfThePreconditionRequiredAndDefaultToggleShouldBeOnAndAutoReloadShouldBeOn() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        //if card is already there then delete first
        paymentMethods.checkIfCreditCardPresent();
        paymentMethods.addTheVisaCardIfThePreconditionRequiredAndAutoReloadShouldBeOn();
        paymentMethods.tapBackButton();
        paymentMethods.userClickedManageWallet();
        paymentMethods.userClickOnAutoReload();
        paymentMethods.addDefaultCardAndTapOnSaveBtn();
        paymentMethods.tapBackButton();
    }

    @And("user add the visa card if the precondition required for only one card and default toggle should be on and auto reload should be on")
    public void userAddTheVisaCardIfThePreconditionRequiredForOnlyOneCardAndDefaultToggleShouldBeOnAndAutoReloadShouldBeOn() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.addTheVisaCardIfThePreconditionRequiredAndAutoReloadShouldBeOn();
        paymentMethods.tapBackButton();
        paymentMethods.userClickedManageWallet();
        paymentMethods.userClickOnAutoReload();
        paymentMethods.turnOnAutoReload();
        paymentMethods.tapOnSaveBtn();
        paymentMethods.tapBackButton();
    }

    @Then("user click on delete card icon")
    public void userClickOnDeleteCardIcon() {
        paymentMethods.userClickOnDeleteIcon();
    }

    @And("user click on delete button")
    public void userClickOnDeleteButton() {
        paymentMethods.clickOnDeleteButton();
    }


//  EBT

//    @And("user deletes the EBT card if the precondition required and default toggle should be off")
//    public void userDeletesTheEBTCardIfThePreconditionRequiredAndDefaultToggleShouldBeOff() {
//        paymentMethods.navigateToUserProfile();
//        paymentMethods.clickOnPaymentMethod();
////        paymentMethods.deleteNonDefaultEBTPrecondition();
//        paymentMethods.clickOnNonDefaultCard();
//        paymentMethods.userClickOnDeleteIcon();
//        paymentMethods.clickOnDeleteButton();
//    }

    @And("user add the visa card if the precondition required for only one card and non-default toggle should be on and auto reload should be on")
    public void userAddTheVisaCardIfThePreconditionRequiredForOnlyOneCardAndNonDefaultToggleShouldBeOnAndAutoReloadShouldBeOn() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.addTheNonDefaultVisaCardIfThePreconditionRequiredAndAutoReloadShouldBeOn();
        paymentMethods.tapBackButton();
        paymentMethods.userClickedManageWallet();
        paymentMethods.userClickOnAutoReload();
        paymentMethods.turnOnAutoReload();
        paymentMethods.tapOnSaveBtn();
        paymentMethods.tapBackButton();
    }

    @And("user add the non-visa card if the precondition required for only one card and non-default toggle should be on and auto reload should be on")
    public void userAddTheNonVisaCardIfThePreconditionRequiredForOnlyOneCardAndNonDefaultToggleShouldBeOnAndAutoReloadShouldBeOn() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.addTheNonDefaultVisaCardNotVisaIfThePreconditionRequiredAndAutoReloadShouldBeOn();
        paymentMethods.tapBackButton();
        paymentMethods.userClickedManageWallet();
        paymentMethods.userClickOnAutoReload();
        paymentMethods.turnOnAutoReload();
        paymentMethods.selectDinersCardPayment();
        paymentMethods.tapBackButton();
    }

    @And("user add paypal if the precondition required and paypal should be default")
    public void userAddPaypalIfThePreconditionRequiredAndPaypalShouldBeDefault() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.addPaypalAndShouldBeDefault();
        paymentMethods.tapBackButton();
    }

    @And("user add paypal if the precondition required and paypal should be non-default")
    public void userAddPaypalIfThePreconditionRequiredAndPaypalShouldBeNonDefault() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.addPaypalAndShouldBeNonDefault();
        paymentMethods.tapBackButton();
    }

    @Then("verify paypal user email format after clicking paypal payment")
    public void verifyPaypalUserEmailFormatAfterClickingPaypalPayment() {
        paymentMethods.verifyPaypalUserEmailFormatAfterClickingPaypal();
    }

    @And("user make the visa card default if the precondition required")
    public void userMakeTheVisaCardDefaultIfThePreconditionRequired() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.clickVisaasDefault();
        paymentMethods.tapBackButton();
    }

    @And("user login with paypal credentials into Paypal app {string} {string}")
    public void userLoginWithPaypalCredential(String email, String password) {
        paymentMethods.userLoginWithPaypalCredential(email, password);
    }

    @And("user add credit card if the precondition required and credit card should be default")
    public void userAddCreditCardIfThePreconditionRequiredAndCreditCardShouldBeDefault() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.addCreditAndShouldBeDefault();
        paymentMethods.tapBackButton();
    }

    @And("user add EBT card if the precondition required")
    public void userAddEBTCardIfThePreconditionRequired() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.userAddEBTIfRequired();
        paymentMethods.tapBackButton();
    }

    @And("user click on the non-default card diners")
    public void userClickOnTheNonDefaultCardDiners() {
        paymentMethods.clickOnNonDefaultDiners();
    }

    @And("user click on the default card arrow")
    public void userClickOnTheDefaultCardArrow() {
        paymentMethods.clickDeafultCardArrow();
    }

    @And("user add credit card if the precondition required and credit card should not be default")
    public void userAddCreditCardIfThePreconditionRequiredAndCreditCardShouldNotBeDefault() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.addCreditAndShouldNotBeDefault();
        paymentMethods.tapBackButton();
    }

    @And("user deletes the EBT card if the precondition required and default toggle should be off")
    public void userDeletesTheEBTCardIfThePreconditionRequiredAndDefaultToggleShouldBeOff() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.checkIfEBTCardPresent();
//        paymentMethods.tapBackButton();
    }

    @And("user deletes the paypal if the precondition required")
    public void userDeletesThePaypalIfThePreconditionRequired() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.checkIfPaypalPresent();
        paymentMethods.tapBackButton();
    }

    @And("user deletes credit card if the precondition required")
    public void userDeletesCreditCardIfThePreconditionRequired() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.checkIfCreditCardPresent();
    }

    @And("if the current expiry date is not {string} then update it to {string}")
    public void ifTheCurrentExpiryDateIsNotThenUpdateItTo(String expectedExpiry, String fallbackExpiry) {
        paymentMethods.ensureCardExpiry(expectedExpiry, fallbackExpiry);
    }

    @And("user add the visa card if the precondition required and default toggle should be on for speedway")
    public void userAddTheVisaCardIfThePreconditionRequiredAndDefaultToggleShouldBeOnForSpeedway() {
        paymentMethods.selectAccountMenuSpeedWay();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.addTheVisaCardIfThePreconditionRequiredSpeedway();
//        paymentMethods.tapBackButton();
    }

    @And("user deletes credit card if the precondition required for speedway")
    public void userDeletesCreditCardIfThePreconditionRequiredForSpeedway() {
        paymentMethods.selectAccountMenuSpeedWay();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.checkIfCreditCardPresent();
    }

    @And("user add the visa card if the precondition required and default toggle should be off for {string} speedway")
    public void userAddTheVisaCardIfThePreconditionRequiredAndDefaultToggleShouldBeOffForSpeedway(String country) {
        paymentMethods.selectAccountMenuSpeedWay();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.addTheVisaCardIfThePreconditionRequiredDefaultToggleOff(country);
        paymentMethods.addTheVisaCardIfThePreconditionRequired();
//        paymentMethods.tapBackButton();
    }

    @And("user add credit card if the precondition required and credit card should not be default for speedway")
    public void userAddCreditCardIfThePreconditionRequiredAndCreditCardShouldNotBeDefaultForSpeedway() {
        paymentMethods.selectAccountMenuSpeedWay();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.addCreditAndShouldNotBeDefault();
        paymentMethods.tapBackButton();
    }

    @And("user deletes the gift card if the precondition required")
    public void userDeletesTheGiftCardIfThePreconditionRequired() {
        paymentMethods.selectAccountMenuSpeedWay();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.checkIfGiftCardPresent();
        paymentMethods.tapBackButton();
    }

    @And("select credit or debit card option from payment methods bottom sheet In Auto Reload Screen")
    public void selectCreditOrDebitCardOptionFromPaymentMethodsBottomSheetInAutoReloadScreen() {
        paymentMethods.selectCreditOrDebitCardOptionFromPaymentMethodsBottomSheetInAutoReloadScreen();
    }

    @Then("select any other payment method")
    public void selectAnyOtherPaymentMethod() {
        paymentMethods.selectAnyOtherPaymentMethod();
    }

    @And("user add the visa card if the precondition required and default toggle should be on for speedway for 3 cards")
    public void userAddTheVisaCardIfThePreconditionRequiredAndDefaultToggleShouldBeOnForSpeedwayForCards() {
        paymentMethods.selectAccountMenuSpeedWay();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.add3CardsIfPreconditionRequired();
    }

    @And("user add the visa card if the precondition required for only one card and default toggle should be on and auto reload should be on for card")
    public void userAddTheVisaCardIfThePreconditionRequiredForOnlyOneCardAndDefaultToggleShouldBeOnAndAutoReloadShouldBeOnForCard() {
        paymentMethods.navigateToUserProfile();
        paymentMethods.clickOnPaymentMethod();
        paymentMethods.addTheVisaCardIfThePreconditionRequiredAndAutoReloadShouldBeOn();
        paymentMethods.tapBackButton();
        paymentMethods.userClickedManageWallet();
        paymentMethods.userClickOnAutoReload();
        paymentMethods.turnOnAutoReload();
        paymentMethods.addDefaultCardForAutoReloadAndTapOnSaveBtn();
        paymentMethods.tapBackButton();
    }

    @And("user click on ebt card")
    public void userClickOnEbtCard() {
        paymentMethods.userClickOnEBTCard();
    }

    @And("user checks for added EBT card if not then add")
    public void userChecksForAddedEBTCardIfNotThenAdd() {
        paymentMethods.userChecksEBTIfRequired();
    }

    @And("user click on added ebt card in payment methods in user profile")
    public void userClickOnAddedEbtCardInPaymentMethodsInUserProfile() {
        paymentMethods.userClickOnAddedEBTCardInPaymentMethodsUserProfile();
    }

    @And("click on Payment Methods in user profile")
    public void clickOnPaymentMethodsInUserProfile() {
        paymentMethods.userClickOnPaymentMethodUserProfile();
    }

    @And("user checks pay btn {string} in checkout")
    public void userChecksPayBtnDisabledInCheckout(String state) throws InterruptedException {
        boolean expectedEnabled = state.equalsIgnoreCase("enabled");
        paymentMethods.userCheckPayBtnDisabled(expectedEnabled);
    }


    @And("And user click on added credit card in payment methods in user profile")
    public void andUserClickOnAddedCreditCardInPaymentMethodsInUserProfile() {
        paymentMethods.checkIfCreditCardPresent();
    }

    @And("the system ensures the gift card {string} has sufficient balance")
    public void theSystemEnsuredTheGiftCardHasSufficientBalance(String giftCardNumber) throws Exception {
        WalletAPIHandler.authorizeFirstData();
        double balance = WalletAPIHandler.checkBalance(giftCardNumber);
        double orderTotal = Double.parseDouble(TestDataCache.get("TransactionAmount").replaceAll("[₹$]", "").trim());
        if (balance < orderTotal) {
            double toAdd = orderTotal - balance;
            WalletAPIHandler.reloadCard(giftCardNumber, toAdd);
        }
        Reporter.writeLog("Gift card balance ensured for " + giftCardNumber + ", balance: " + balance + ", order total: " + orderTotal);
    }

    @And("user closes the wallet onboarding sheet")
    public void userClosesTheWalletOnboardingSheet() {
        paymentMethods.closeWalletOnboardingSheet();
    }

    @Then("user captures used payment methods on checkout page")
    public void userCapturesUsedPaymentMethodsOnCheckoutPage() {
        paymentMethods.captureUsedPayments();
    }

    @And("ebt card is not present as a payment method in checkout")
    public void ebtCardIsNotPresentAsAPaymentMethodInCheckout() {
        paymentMethods.checksEBTCardNotPresent();
    }
}
