package stepDefinitions.android;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.FuelCheckoutPage;
import pageObjects.FuelPage;
import pageObjects.PageManager;

import java.io.IOException;

public class FuelPageStepDef {
//    private Configuration config;
    PageManager pages = PageManager.getInstance();
    FuelPage fuelPage = pages.getFuelPage();
    FuelCheckoutPage fuelCheckoutPage = pages.getFuelCheckoutPage();

    public FuelPageStepDef() throws IOException {
//        config = Configuration.getInstance().loadConfiguration();
    }

    @And("user select pump {string} for fueling by scrolling through the available pump options")
    public void userSelectPumpByScroll(String pumpNumber) {
       fuelPage.selectCustomePumpThroughScroll(pumpNumber);

    }

    @And("user select pump number {string} based on list fuel pumps return from stores api")
    public void userSelectPumpNumberBasedOnListFuelPumpsReturnFromStoresApi(String pumpNumber) {
        fuelPage.userSelectPumpNumberBasedOnListFuelPumpsReturnFromStoresApi(pumpNumber);
    }

    @Then("the user clicks on fuel icon")
    public void theUserClicksOnFuelIcon() {
        fuelPage.userClicksOnFuelIcon();
    }

    @And("the user clicks on PayForFuel button")
    public void theUserClicksOnPayForFuelButton() {
        fuelPage.clickOnPayForFuelButton();
    }

    @And("user clicks on get started button if present")
    public void userClicksOnGetStartedButtonIfPresent() {
        fuelPage.clickOnGetStartedButton();
    }

    @And("user choose {string} and clicks on continue button")
    public void userChooseAndClicksOnContinueButton(String amount) {
        fuelPage.choosAmountAndClickOnContinue(amount);
    }

    @And("user choose amount {string} and clicks on continue button")
    public void userChooseAmountAndClicksOnContinueButton(String amount) {
        fuelPage.chooseAmountAndClickOnContinue(amount);
    }

    @Then("user clicks on pay button on checkout page")
    public void userClicksOnPayButtonOnCheckoutPage() {
        fuelPage.clickOnPayButton();
    }

    @And("user should be able to add a new payment method or select an existing {string} and {string} to complete the transaction")
    public void userGetPayMethodEitherItsCardOrWallet(String selectPaymentMode,String cardType) {
        fuelCheckoutPage.userGetPayMethodEitherItsCardOrWallet(selectPaymentMode,cardType);
    }

    @And("user clicks on try again button on error has occurred popup")
    public void userClicksOnTryAgainButtonOnErrorHasOccurredPopup() {
        fuelPage.clickOnTryAgainButton();
    }

    @Then("user clicks on got it button on error has occurred popup")
    public void userClicksOnGotItButtonOnErrorHasOccurredPopup() {
        fuelPage.clickOnGotItButton();
    }

    @And("user clicks on select another pump on pump is busy")
    public void userClicksOnSelectAnotherPumpOnPumpIsBusy() {
        fuelPage.clickOnSelectAnotherPumpOnPumpBusy();
    }

    @Then("user verifies pump is unavailable message on select pump screen")
    public void userVerifiesPumpIsUnavailableMessageOnSelectPumpScreen()
    {
        fuelPage.verifyPumpIsUnavailableMessage();
    }

    @And("user clicks on select another pump on pump is offline")
    public void userClicksOnSelectAnotherPumpOnPumpIsOffline() {
       fuelPage.clickOnSelectAnotherPumpOnPumpOffline();
    }

    @And("user verifies start fueling screen with timer")
    public void userVerifiesStartFuelingScreenWithTimer() {
        fuelPage.verifyStartFuelingScreen();
    }

    @Then("user clicks on cancel button on start fueling screen")
    public void userClicksOnCancelButtonOnStartFuelingScreen() {
        fuelPage.clicksOnCancelButtonOnStartFuelingScreen();
    }

    @And("user clicks on dont cancel button on cancellation alert screen")
    public void userClicksOnDontCancelButtonOnCancellationAlertScreen() {
        fuelPage.clickOnDontCancelButtonOnCancelAlert();
    }

    @And("user clicks on cancel fueling button on cancellation alert screen")
    public void userClicksOnCancelFuelingButtonOnCancellationAlertScreen() {
        fuelPage.clickOnCancelFuelingButtonOnCancelAlert();
    }

    @Then("user verify {string} screen")
    public void userVerifyScreen(String screenText) {
        fuelPage.verifyScreenText(screenText);
    }

    @Then("user lands on fuel and car wash main screen")
    public void userLandsOnFuelAndCarWashMainScreen() {
        fuelPage.verifyFuelandCarWashMainScreen();
    }

    @And("user validates Fuel time expired page is displayed")
    public void userValidatesFuelTimeExpiredPageIsDisplayed() {
        fuelPage.fuelTimeExpired();
    }

    @When("user click on cancel button in Fuel time Expired page")
    public void userClickOnCancelButtonInFuelTimeExpiredPage() {
        fuelPage.clickOnCancelFuelTimeExpired();
    }

    @Then("verifies user navigated back to fuel page")
    public void verifiesUserNavigatedBackToFuelPage() {
        fuelPage.verifyUserNavigatesBackToFuelPage();
    }

    @And("the user set location {string} and {string}")
    public void theUserSetLocation(String latitude, String longitude){
       fuelPage.setGPSLocation(latitude,longitude);
    }

    @Then("the verify title {string} of fuel hub page")
    public void theVerifyTitleOfFuelHubPage(String fuelHubTitle) {
        fuelPage.verifyTitleOfFuelHubPage(fuelHubTitle);
    }

    @And("user taps on {string} cta in fuel hub screen")
    public void userTapsOnCtaInFuelHubScreen(String cta){
        fuelPage.tapOnCtaInFuelHubScreen(cta);
    }

    @And("user tap on close CTA action sheet")
    public void userTapOnCloseCTAActionSheet(){
        fuelPage.tapOnCloseCTAActionSheet();
    }

    @Then("user verify more fuel saving feed title {string} and sub title {string} and cta button {string}")
    public void userVerifyMoreFuelSavingFeedTitleAndSubtitleAndCtaButton(String title, String subTitle, String ctaButtonText){
        fuelPage.verifyMoreFuelSavingFeedTitleAndSubtitleAndCtaButton(title, subTitle, ctaButtonText);
    }

    @And("user choose on {string} button")
    public void userChooseCTA(String serviceSlug){
        fuelPage.userChooseCTA(serviceSlug);
    }

    @And("user choose on {string} buttons")
    public void userPayForFuel(){
        fuelPage.clickOnPayForFuelButton();
    }


    @And("user change pump status to {string}")
        public void userChangePumpStatusTo(String pumpStatus){
        fuelPage.userChangePumpStatusTo(pumpStatus);
    }

    @Then("user verify fuel price changed alert appears or not")
    public void userVerifyFuelPriceChangedAlert(){
        fuelPage.verifyFuelPriceChangedAlert();
    }


    @And("user verifies {string} below fuel price")
    public void userVerifiesBelowFuelPrice(String savePerGallon) {
        fuelPage.validateSaveExtraMesssage(savePerGallon);
    }

    @And("user validates {string} below Wallet if wallet is not selected")
    public void userValidatesBelowWalletIfWalletIsNotSelected(String savePerGallWallet) {
        fuelPage.validateSavePerGallonBelowWallet();
    }

    @And("user click on {string} in fueling in progress page")
    public void userClickOnInFuelingInProgressPage(String backToHomepage) {
        fuelPage.clickOnBackToHome();
    }

    @And("user click on try again in fuel time expired page")
    public void userClickOnTryAgainInFuelTimeExpiredPage() {
        fuelPage.clickOnTryAgainInFuelTimedOut();
        
    }

    @And("user validated it lands in {string} screen")
    public void userValidatedItLandsInScreen(String selectPump) {
        fuelPage.validateSelectPumpDisplayed(selectPump);
    }

    @And("user choose {string} and clicks on continue button selecting wallet")
    public void userChooseAndClicksOnContinueButtonSelectingWallet(String amount) {
        fuelPage.selectAmountWithWallet(amount);
    }

    @And("verify unable to authorize pump after multiple attempts after all failed attempts")
    public void verifyUnableToAuthorizePumpAfterMultipleAttemptsAfterAllFailedAttemps() {
        fuelPage.UnableToAuthorizeAfterAllAttempts();
    }

    @And("user validates {string} popup appeared")
    public void userValidatesPopupAppeared(String viewReceipt) {
        fuelPage.validateViewReceipt(viewReceipt);
    }

    @And("user clicks on select another pump on pump is unauthorized")
    public void userClicksOnSelectAnotherPumpOnPumpIsUnauthorized() {
        fuelPage.selectAnotherPumpAsUnauthorized();
    }

    @And("user click on {string} after landing in pump select screen")
    public void userClickOnAfterLandingInPumpSelectScreen(String continueBtn) {
        fuelPage.selectContinueAfterLanding(continueBtn);
    }
}
