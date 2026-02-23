package stepDefinitions.android;

import config.Configuration;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pageObjects.DealsAndRewards;
import pageObjects.PageManager;

import java.util.List;
import java.util.Map;

public class DealsAndRewardsStepDef {
    Configuration config;
    PageManager pages = PageManager.getInstance();
    DealsAndRewards dealsAndRewards= pages.getDealsAndRewards();

    @And("verify the user is on Deals hub page")
    public void verifyDealsHubPage() {
        dealsAndRewards.verifyDealsAndRewardsPage();
    }

    @Then("the user click on address displaying below Viewing Deals at text")
    public void theUserClickOnAddressDisplayingBelowViewingDealsAtText() {
        dealsAndRewards.clickOnAddress();
    }

    @And("verify change store popup")
    public void verifyChangeStorePopup() {
        dealsAndRewards.validateChangeStorePopup();
    }
    @And("the user click on {string} button")
    public void theUserClickOnNearestStoreButton(String buttonName) {
        dealsAndRewards.clickOnChangeStorePopupButton(buttonName);
    }

    @And("verify the Store address updated green toast message")
    public void verifyTheStoreAddressUpdatedGreenToastMessage() {
        dealsAndRewards.validateStoreAddressUpdtaedGreenToastMsg();
    }

    @And("the user select the store from the list")
    public void theUserSelectAnotherStore() {
        dealsAndRewards.selectStoreFromTheList();
    }

    @Then("the user click on the first address from suggestion")
    public void theUserClickOnTheFirstAddressFromSuggestion() {
        dealsAndRewards.selectFirstAddressFromList();
    }

    @And("user click on redeem now button")
    public void userClickOnRedeemNowButton() {
        dealsAndRewards.clickOnRedeemNowOption();
    }

    @And("user click on view deal in widget")
    public void userClickOnViewDealInWidget() {
        dealsAndRewards.clickOnViewDealsOption();
    }

    @Then("user clicks on return rewards in user profile")
    public void userClicksOnReturnRewardsInUserProfile() {
        dealsAndRewards.clickOnReturnReward();
    }

    @And("user click on return rewards option")
    public void userClickOnReturnRewardsOption() {
       dealsAndRewards.clickOnRewardToReturnOption();
    }

    @Then("verify user got the return reward alert appeared")
    public void verifyUserGotTheReturnRewardAlertAppeared() {
       dealsAndRewards.verifyUserGotTheReturnRewardAlert();
    }

    @Then("user click on return rewards button")
    public void userClickOnReturnRewardsButton() {
        dealsAndRewards.clickOnReturnRewardBtn();
    }

    @Then("user enter store locator {string} in the search bar and search")
    public void userEnterStoreLocatorInTheSearchBarAndSearch(String storeLocator) {
        dealsAndRewards.enterStoreLocatorInSearch(storeLocator);
    }

    @And("the user click on Redeem")
    public void theUserClickOnRedeem() {
        dealsAndRewards.clickOnRedeem();
    }

    @And("the user click on My Rewards")
    public void theUserClickOnMyRewards() {
        dealsAndRewards.clickOnMyRewards();
    }

    @And("user select any deals item in Deals & Rewards tab")
    public void userSelectAnyDealsItemInDealsRewardsTab() {
        dealsAndRewards.addAnyDealsItem();
    }
    @And("user click on down arrow to change store")
    public void userClickOnDownArrowToChangeStore() {
        dealsAndRewards.clickondownarrow();
    }

    @And("select another store")
    public void selectAnotherStore() {
        dealsAndRewards.selectastore();
    }

    @And("clicks on confirm store")
    public void clicksOnConfirmStore() {
        dealsAndRewards.cnfrm();
    }

    @And("user confirms redeem")
    public void userConfirmsRedeem() {
        dealsAndRewards.confirmRedeem();
    }

    @And("user click on Sweep stake Hero tile from Deals Screen")
    public void userClickOnSweepStakeHeroTileFromDealsScreen() {
        dealsAndRewards.userClickOnSweepStakeHeroTileFromDealsScreen();
    }

    @And("user click on Sweepstake Hero tile")
    public void userClickOnSweepStakeHeroTile() {
        dealsAndRewards.clickOnSweepstakesHeroTile();
    }

    @And("user select Purchase Sweepstake Tile")
    public void userSelectPurchaseSweepstakeTile() {
        dealsAndRewards.clickOnPurchaseSweepstakes();
    }

    @And("user increases {int} points by clicking on + icon to verify Not Enough Points")
    public void increasePointsByClickOnPlusIconToVerifyNotEnoughPoints(int points) {
        dealsAndRewards.clickOnIncreaseIconOnSweepstakesDetailsScreenToVerifyNotEnoughPoints(points);
        dealsAndRewards.clickOnCloseIcon();
    }

    @And("user verify after click on decrease icon from Sweepstakes details screen")
    public void verifyAfterDecreasingSweepstakesPoints() {
        dealsAndRewards.clickOnDecreaseIconOnSweepstakesDetailsScreen();
    }

    @And("user enters number of {string} points by using keyboard to verify Not Enough Points")
    public void userEntersNumberOfPointsByUsingKeyboardToVerifyNotEnoughPoints(String points) {
        dealsAndRewards.enterNumberOfEntriesUsingKeyboardToVerifyNotEnoughPoints(points);
    }

    @And("user increases {int} points by clicking on + icon to verify Daily Limit Reached")
    public void increasePointsByClickOnPlusIconToVerifyDailyLimitReached(int points) {
        dealsAndRewards.clickOnIncreaseIconOnSweepstakesDetailsScreenToVerifyDailyLimitReached(points);
        dealsAndRewards.clickOnCloseIcon();
    }

    @And("user verify after click on decrease icon from Sweepstakes details screen to verify Daily Limit Reached")
    public void verifyAfterDecreasingSweepstakesPointsToVerifyDailyLimitReached() {
        dealsAndRewards.clickOnDecreaseIconOnSweepstakesDetailsScreenToVerifyDailyLimitReached();
    }

    @And("user enters number of {string} points by using keyboard to verify Daily Limit Reached")
    public void userEntersNumberOfPointsByUsingKeyboardToVerifyDailyLimitReached(String points) {
        dealsAndRewards.enterNumberOfEntriesUsingKeyboardToVerifyDailyLimitReached(points);
    }

    @And("user select the store {string} if not selected earlier")
    public void selectStoreIfNotSelected(String storeAddress) {
        dealsAndRewards.userSelectStoreIfNotAdded(storeAddress);
    }

    @And("verify return reward error screen elements are displayed")
    public void verifyReturnRewardErrorScreenElements() {
        dealsAndRewards.isReturnRewardErrorImageDisplayed();
        dealsAndRewards.isReturnRewardErrorTitleDisplayed();
        dealsAndRewards.isReturnRewardErrorDescriptionDisplayed();
        dealsAndRewards.isReturnRewardErrorRedeemNowButtonDisplayed();
    }

    @And("user close the return reward screen")
    public void userCloseTheReturnRewardScreen() {
        dealsAndRewards.closeReturnRewardScreen();
    }

    @And("user select Points Sweepstake Tile")
    public void userSelectPointsSweepstakeTile() {
        dealsAndRewards.clickOnPointsSweepstakes();
    }


    @And("user validate the details on Sweepstakes details screen {string}")
    public void userValidateTheDetailsOnSweepstakesDetailsScreen(String mobNumber) {
        dealsAndRewards.validateThePointsDetailsOnSweepstakesDetailsScreen(mobNumber);
    }

    @And("user validate the details on Speedway Sweepstakes details screen {string}")
    public void userValidateTheDetailsOnSpeedwaySweepstakesDetailsScreen(String mobNumber) {
        dealsAndRewards.validateThePointsDetailsOnSweepstakesDetailsScreenSpeedWay(mobNumber);
    }

    @And("user validate the purchase details on Sweepstakes details screen {string}")
    public void userValidateThePurchaseDetailsOnSweepstakesDetailsScreen(String mobNumber) {
        dealsAndRewards.validateThePurchaseDetailsOnSweepstakesDetailsScreen(mobNumber);
    }

    @And("user validate the purchase details on Speedway Sweepstakes details screen {string}")
    public void userValidateThePurchaseDetailsOnSpeedwaySweepstakesDetailsScreen(String mobNumber) {
        dealsAndRewards.validateThePurchaseDetailsOnSpeedwaySweepstakesDetailsScreen(mobNumber);
    }

    @And("user scroll down and verify Active and Locked tiles in Reward Tiers")
    public void userScrollDownAndVerifyActiveAndLockedTilesInRewardTiers() {
        dealsAndRewards.userScrollDownAndVerifyActiveAndLockedTilesInRewardTiers();
    }

    @And("user verify More Points Than Highest Point Value")
    public void userVerifyMorePointsThanHighestPointsValue() {
        dealsAndRewards.userVerifyMorePointsThanHighestPointsValue();
    }
}
