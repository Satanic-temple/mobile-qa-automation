package pageObjects;
import APIUtils.AuthApiHandler;
import FuelAPIUtils.PumpReserved;
import base.CommonActions;
import config.Configuration;

import java.io.IOException;

public class FuelPage extends  CommonActions {
    private final FuelHubPage fuelHubPage;
    private final FuelPayPage fuelPayPage;
    private final FuelLocationActions fuelLocationActions;
    private final FuelCheckoutPage fuelCheckoutPage;

    FuelPage() throws IOException {
        Configuration.getInstance().loadConfiguration();
        this.fuelHubPage = new FuelHubPage();
        this.fuelPayPage = new FuelPayPage();
        this.fuelLocationActions = new FuelLocationActions();
        this.fuelCheckoutPage = new FuelCheckoutPage();
    }

    // Fuel Hub screen delegates
    public void userClicksOnFuelIcon() {
        fuelHubPage.userClicksOnFuelIcon();
    }

    public void clickOnPayForFuelButton() {
        fuelHubPage.clickOnPayForFuelButton();
    }

    public void verifyUserNavigatesBackToFuelPage() {
        fuelHubPage.verifyUserNavigatesBackToFuelPage();
    }

    public void verifyTitleOfFuelHubPage(String fuelhubTitle) {
        fuelHubPage.verifyTitleOfFuelHubPage(fuelhubTitle);
    }

    public void tapOnCtaInFuelHubScreen(String elementText) {
        fuelHubPage.tapOnCtaInFuelHubScreen(elementText);
    }

    public void tapOnCloseCTAActionSheet() {
        fuelHubPage.tapOnCloseCTAActionSheet();
    }

    public void verifyMoreFuelSavingFeedTitleAndSubtitleAndCtaButton(String title, String subTitle, String ctaButtonText) {
        fuelHubPage.verifyMoreFuelSavingFeedTitleAndSubtitleAndCtaButton(title, subTitle, ctaButtonText);
    }

    // Pay for fuel flow delegates
    public void selectCustomePumpThroughScroll(String pumpNumber) {
        fuelPayPage.selectCustomePumpThroughScroll(pumpNumber);
    }

    public void clickOnGetStartedButton() {
        fuelPayPage.clickOnGetStartedButton();
    }

    public void choosAmountAndClickOnContinue(String amount) {
        fuelPayPage.choosAmountAndClickOnContinue(amount);
    }

    public void clickOnPayButton() {
        fuelPayPage.clickOnPayButton();
    }

    public void clickOnTryAgainButton() {
        fuelPayPage.clickOnTryAgainButton();
    }

    public void clickOnGotItButton() {
        fuelPayPage.clickOnGotItButton();
    }

    public void clickOnSelectAnotherPumpOnPumpBusy() {
        fuelPayPage.clickOnSelectAnotherPumpOnPumpBusy();
    }

    public void verifyPumpIsUnavailableMessage() {
        fuelPayPage.verifyPumpIsUnavailableMessage();
    }

    public void clickOnSelectAnotherPumpOnPumpOffline() {
        fuelPayPage.clickOnSelectAnotherPumpOnPumpOffline();
    }

    public void verifyStartFuelingScreen() {
        fuelPayPage.verifyStartFuelingScreen();
    }

    public void clicksOnCancelButtonOnStartFuelingScreen() {
        fuelPayPage.clicksOnCancelButtonOnStartFuelingScreen();
    }

    public void clickOnDontCancelButtonOnCancelAlert() {
        fuelPayPage.clickOnDontCancelButtonOnCancelAlert();
    }

    public void clickOnCancelFuelingButtonOnCancelAlert() {
        fuelPayPage.clickOnCancelFuelingButtonOnCancelAlert();
    }

    public void verifyScreenText(String screenText) {
        fuelPayPage.verifyScreenText(screenText);
    }

    public void verifyFuelandCarWashMainScreen() {
        fuelPayPage.verifyFuelandCarWashMainScreen();
    }

    public void fuelTimeExpired() {
        fuelPayPage.fuelTimeExpired();
    }

    public void clickOnCancelFuelTimeExpired() {
        fuelPayPage.clickOnCancelFuelTimeExpired();
    }

    // Location delegates
    public void setGPSLocation(String latitude, String longitude) {
        fuelLocationActions.setGPSLocation(latitude, longitude);
    }

    public void userChooseCTA(String serviceSlug){
        fuelPayPage.userChooseCTA(serviceSlug);
    }

    public void userChangePumpStatusTo(String pumpStatus) {
        PumpReserved.getPumpReserved(pumpStatus);
    }

    public void verifyOnboardingActionSheet(String serviceSlug) {
        fuelPayPage.verifyOnboardingActionSheet(serviceSlug);
    }

    public void validateSaveExtraMesssage(String savePerGallon) {
        fuelPayPage.saveExtraMessagePerGallon(savePerGallon);
    }

    public void validateSavePerGallonBelowWallet() {
        fuelPayPage.savePerGallonBelowWallet();
    }

    public void clickOnBackToHome() {
        fuelHubPage.clickOnBackToHomePage();
    }

    public void clickOnTryAgainInFuelTimedOut() {
        fuelHubPage.clickOnTryAgain();
    }

    public void validateSelectPumpDisplayed(String selectPump) {
        fuelHubPage.VerifyselectPumpScreen(selectPump);
    }

    public void selectAmountWithWallet(String amount) {
        fuelPayPage.selectAmountWithWallet(amount);
    }

    public void userSelectPumpNumberBasedOnListFuelPumpsReturnFromStoresApi(String pumpNumber) {
        fuelPayPage.userSelectPumpNumberBasedOnListFuelPumpsReturnFromStoresApi(pumpNumber);
    }

    public void chooseAmountAndClickOnContinue(String amount) {
        fuelPayPage.chooseAmountAndClickOnContinue(amount);
    }

    public void userGetPayMethodEitherItsCardOrWallet(String selectPaymentMode,String cardType) {
        fuelCheckoutPage.userGetPayMethodEitherItsCardOrWallet(selectPaymentMode,cardType);
    }

    public void verifyFuelPriceChangedAlert() {
        fuelPayPage.verifyFuelPriceChangedAlert();
    }

    public void UnableToAuthorizeAfterAllAttempts() {
        fuelPayPage.verifyUnableToAuthorizeAllAttempts();
    }

    public void validateViewReceipt(String viewReceipt) {
        fuelPayPage.validateViewReceiptPopup(viewReceipt);
    }

    public void selectAnotherPumpAsUnauthorized() {
        fuelPayPage.clickOnSelectAnotherPumpOnPumpUnathorized();
    }

    public void selectContinueAfterLanding(String continueBtn) {
        fuelPayPage.clickOnContinueAfterSelectAnotherPump(continueBtn);
    }

}

