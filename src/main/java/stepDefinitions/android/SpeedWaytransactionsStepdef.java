package stepDefinitions.android;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import config.Configuration;
import io.cucumber.java.en.Then;
import pageObjects.PageManager;
import pageObjects.SpeedwayTransactions;

import java.io.IOException;

public class SpeedWaytransactionsStepdef {
    PageManager pages = PageManager.getInstance();
    private Configuration config;
    SpeedwayTransactions speedwayTransactions = pages.getSpeedwayTransactions();


    public SpeedWaytransactionsStepdef() throws IOException {
        config = Configuration.getInstance().loadConfiguration();
    }

    @And("user taps on account menu of speedway")
    public void userTapsOnAccountMenuOfSpeedway() {
        speedwayTransactions.selectAccountMenuSpeedWay();

    }

    @Then("the user clicks on transaction History for speedway")
    public void theUserClicksOnTransactionHistoryForSpeedway() {
        speedwayTransactions.clickOnTransactionHistorySpeedWay();
    }

    @And("user selects a transaction where deals applied")
    public void userSelectsATransactionWhereDealsApplied() {
        speedwayTransactions.selectDealsAppliedTransaction();
    }

    @Then("user taps on i button of applied deals of selected transaction")
    public void userTapsOnIButtonOfAppliedDealsOfSelectedTransaction() {
        speedwayTransactions.clickOnIButtonOfAppliedDeals();
    }

    @And("user click on close button in bottom sheet to close {string} page")
    public void userClickOnCloseButtonInBottomSheetToCloseDealsAppliedPage(String rewardType) {
        speedwayTransactions.closedealsAppliedPageusingcloseButton(rewardType);
    }

    @And("user taps outside of bottom sheet to close {string} page")
    public void userTapsOutsideOfBottomSheetToCloseDealsAppliedPage(String rewardType) {
        speedwayTransactions.closeRewardsPageeClickingOutside(rewardType);
    }

    @And("user verifies no transactions yet screen for no transaction user")
    public void userVerifiesNoTransactionsYetScreenForNoTransactionUser() {
        speedwayTransactions.verifiesNoTransactionYet();
    }


    @And("user taps back button of transaction history page to close {string} page for SpeedWay")
    public void userTapsBackButtonOfTransactionHistoryPageToCloseSavingsPageForSpeedWay(String rewardsType) {
        speedwayTransactions.closeBottomSheetBackbtn(rewardsType);
    }

    @And("user selects a transaction where points earned")
    public void userSelectsATransactionWherePontsEarned() {
        speedwayTransactions.selectPointsEarnedTransaction();
        
    }

    @Then("user taps on i button of earned points of selected transaction")
    public void userTapsOnIButtonOfEarnedPointsOfSelectedTransaction() {
        speedwayTransactions.clickOnIbuttonOfEarnedPoints();
        
    }


    @Then("user taps on i button of saved of selected transaction")
    public void userTapsOnIButtonOfSavedOfSelectedTransaction() {
        speedwayTransactions.ClickOnIButtonOfSaved();
    }

    @And("user selects a transaction where savings involved")
    public void userSelectsATransactionWhereSavingsInvolved() {
        speedwayTransactions.selectSavingsTransaction();
    }

    @And("user click on back button of help screen of transaction history for speedway")
    public void userClickOnBackButtonOfHelpScreenOfTransactionHistoryForSpeedway() {
        speedwayTransactions.clickBackBtnHelpScreenTransaction();;
    }
    @And("user should see downloaded data in transaction history for speed way")
    public void userShouldSeeDownloadedDataInTransactionHistoryForSpeedWay(){
        speedwayTransactions.downloadDataInTransactionHistory();
    }


    @And("user should see purchase transaction history table for speed way")
    public void userShouldSeePurchaseTransactionHistoryTableForSpeedWay() {
       speedwayTransactions.purchaseTransactionHistory();

    }

    @And("user should see plus icon on reward earned transaction for speed way")
    public void userShouldSeePlusIconOnRewardEarnedTransactionForSpeedWay() {
       speedwayTransactions.minusSignOnPointsRedeemedTransaction();
    }

    @And("user taps on filter icon in transaction history page of speed way")
    public void userTapsOnFilterIconInTransactionHistoryPageOfSpeedWay() {
        speedwayTransactions.clickOnFilterInTransactionHistory();
    }

    @And("user checks {string} checkbox to select related transaction of speed way")
    public void userChecksCheckboxToSelectRelatedTransactionOfSpeedWay(String typeoftransaction) {
        speedwayTransactions.checkCheckboxForRelatedTransaction(typeoftransaction);
    }

    @And("user click on view results for filtered transaction type through checkbox for speed way")
    public void userClickOnViewResultsForFilteredTransactionTypeThroughCheckbox() {
       speedwayTransactions.clickOnViewResultsOfFilter();
    }


    @And("user verifies {string} related transactions are visible for speed way")
    public void userVerifiesRelatedTransactionsAreVisible(String typeoftransaction) {
    speedwayTransactions.verifyRelatedTransactionsAreVisible(typeoftransaction);
    }

    @And("user click on back button of transaction detail screen for speedway")
    public void userClickOnBackButtonOfTransactionDetailScreenForSpeedway() {
    speedwayTransactions.clickOnBackBtnTransacDetails();
    }

    @And("user taps on filter icon in transaction history page of seven eleven for speedway")
    public void userTapsOnFilterIconInTransactionHistoryPageOfSevenElevenForSpeedway() {
       speedwayTransactions.clickOnFilterTransactionHistorySpeedway();
    }

    @And("user taps on close icon in filter screen to close filter screen for speedway")
    public void userTapsOnCloseIconInFilterScreenToCloseFilterScreenForSpeedway() {
        speedwayTransactions.CloseFilterScreenTransacHistorySpeedway();
    }

    @And("user selects a transaction in transaction history for speedway")
    public void userSelectsATransactionInTransactionHistoryForSpeedway() {
      speedwayTransactions.selectTransactionsFromTransactionHistorySpeedway();
    }

    @And("user taps on Help icon in Transaction Details screen for speedway")
    public void userTapsOnHelpIconInTransactionDetailsScreenForSpeedway() {
      speedwayTransactions.clickOnHelpTransacDetailsSpeedway();
    }

    @And("user click on back button of transaction history screen for speedway")
    public void userClickOnBackButtonOfTransactionHistoryScreenForSpeedway() {
        speedwayTransactions.clickOnBackBtnTransactionHistory();
    }

    @Then("user taps on Help icon validate Help icon in Transaction Details screen for speedway")
    public void userTapsOnHelpIconValidateHelpIconInTransactionDetailsScreenForSpeedway() {
        speedwayTransactions.clickOnHelpOnTransactionDetailsSpeedway();
    }

    @And("user navigates to help center page for speedway")
    public void userNavigatesToHelpCenterPageForSpeedway() {
      speedwayTransactions.verifyHelpCenterPage();
    }

    @And("user taps On SendFeedback Button By clicking Rate your Experience")
    public void userTapsOnSendFeedbackButtonByClickingRateyourExperience() throws InterruptedException {
        speedwayTransactions.userClickOnSendFeedBackButton();
    }

    @And("user taps On Cancel Button After Clicking On Rate Your Experience Without Submitting SendFeedBack")
    public void userTapsOnCancelButtonAfterClickingOnRateYourExperienceWithoutSubmittingSendFeedBack() throws InterruptedException {
        speedwayTransactions.userClickOnCancelButtonInSendFeedbackForm();
    }


    @And("verifies purchase receipt visible in transaction history of filtered {string} transaction for speedway")
    public void verifiesPurchaseReceiptVisibleInTransactionHistoryOfFilteredTransaction(String transactionType) throws InterruptedException {
        speedwayTransactions.verifiesReceiptForFilteredTransaction(transactionType);

    }


}
