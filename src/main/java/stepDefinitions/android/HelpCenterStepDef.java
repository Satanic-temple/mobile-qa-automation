package stepDefinitions.android;

import config.Configuration;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pageObjects.*;
import utils.Reporter;

import static utils.WaitUtils.waitForSeconds;

public class HelpCenterStepDef {

    PageManager pages = PageManager.getInstance();
    private static Configuration config;
    HomePage homePage = pages.getHomePage();
    HelpCenter helpCenter = pages.getHelpCenter();

    @And("user validates help center screen")
    public void userValidatesHelpCenterScreen() {
        helpCenter.validateHelpCenter();
    }

    @Then("user click on active order banner")
    public void userClickOnActiveOrderBanner() {
        helpCenter.tapOnActiveOrderBanner();
    }

    @Then("user validates Help screen for active screen")
    public void validateHelpScreen() {
        helpCenter.validateHelpScreen();
    }

    @Then("user verifies {string} option is displayed")
    public void userVerifiesOption(String option) {
        switch (option.toLowerCase()) {
            case "i want to cancel my order":
                helpCenter.verifyCancelMyOrderOption();
                break;
            case "i want to track my order":
                helpCenter.verifyTrackMyOrderOption();
                break;
            case "something else":
                helpCenter.verifySomethingElseOption();
                break;
            default:
                System.out.println("invalid Option");
                break;
        }
    }

    @Then("select the order from transaction history")
    public void selectTheOrderFromTransactionHistory() {
        helpCenter.clickonOrderFromTransactionHistory();
    }

    @Then("user validates Help screen for completed order")
    public void userValidatesHelpScreenForCompletedOrder() {
        helpCenter.validateHelpScreenForCompletedOrder();
    }

    @Then("select the item user needs help with")
    public void selectTheItemUserNeedsHelpWith() {
        helpCenter.selectItemYouNeedHelpWith();
    }

    @Then("user should see list of issues and select one of them")
    public void userShouldSeeListOfIssuesAndSelectOneOfThem() {
        helpCenter.validateSelectAnIssueOptions();

    }

    @Then("user verifies Cancel Order options")
    public void userVerifiesCancelOrderOptions() {
        helpCenter.validateCancelOrderOptions();
    }

    @Then("user click on Cancel Order on confirmation popup")
    public void userClickOnOnConfirmationPopup() {
        helpCenter.validateCancelConfirmationPopup();
        helpCenter.clickCancelOrderButtonOnConfirmationPopup();

    }

    @Then("user validates if the order got cancelled")
    public void userValidatesIfTheOrderGotCancelled() {
        helpCenter.validatesIfOrderCancelled();
    }

    @And("user click on Order Changes and Issues in Help Center")
    public void userClickOnOrderChangesAndIssuesInHelpCenter() throws InterruptedException {
        helpCenter.userClickOnOrderChangesAndIssues();
    }

    @And("user click on help center from user profile")
    public void userClickOnHelpCenterFromUserProfile() {
        helpCenter.userClickOnHelpCenterFromUserProfile();
    }

    @And("user click on {string} from Order Changes and Issues")
    public void userClickOnFromOrderChangesAndIssues(String text) {
        helpCenter.userClickOn(text);
    }

    @And("the user verify access to camera popup is present and add image")
    public void theUserVerifyAccessToCameraPopupIsPresentAndAddImage() {
        helpCenter.userVerifyCameraAccessPopUp();
    }

    @And("user enters {string} on Other option in Cancel Order in Help Center")
    public void theUserVerifyAccessToCameraPopupIsPresentAndAddImage(String otherOption) {
        helpCenter.userEntersOtherOptionInCancelOrderInHelpCenter(otherOption);
    }

    @And("user scroll down to {string} be visible")
    public void userScrollDownToBeVisible(String hiddenText) throws InterruptedException {
        helpCenter.scrollToVisibleText(hiddenText);
    }

    @And("user click on view recent orders or transactions")
    public void viewRecentOrdersOrTransactions() {
        helpCenter.viewRecentOrdersOrTransactions();
    }

    @And("user click on first order from order history or transaction history")
    public void viewFirstOrderFromOrderOrTransactionHistory() {
        helpCenter.viewFirstOrderFromOrderOrTransactionHistory();
    }

    @And("user selects RECENT transaction in transaction or Order  history")
    public void userSelectsRECENTTransactionInTransactionOrOrderHistory() {
        helpCenter.userSelectRECENTTransactionInTransactionOrOrderHistory();
//         Write code here that turns the phrase above into concrete actions
    }

    @And("user click on Question icon")
    public void userClickOnQuestionIcon() {
        helpCenter.userClickOnQuestionIcon();
//        throw new PendingException();
    }

    @And("user click on Order never delivered")
    public void userClickOnOrderNeverDelivered() {
        helpCenter.userClickOnOrderNeverDelivered();
        // Write code here that turns the phrase above into concrete actions
        // throw new PendingException();
    }

    @And("user verify Help is displayed")
    public void userVerifyHelpIsDisplayed() {
        // Write code here that turns the phrase above into concrete actions
        helpCenter.userVerifyHelpIsDisplayed();
        // throw new PendingException();
    }

    @And("user verify Contact us is displayed")
    public void userVerifyContactUsIsDisplayed() {
        helpCenter.userVerfiedContactus();
        // Write code here that turns the phrase above into concrete actions
        //throw new PendingException();
    }

    @And("user clicks on search and types {string}")
    public void userClicksOnSearchAndTypes(String text) {
        helpCenter.searchFor(text);
    }

    @And("user should see articles related to {string}")
    public void userShouldSeeArticlesRelatedTo(String keyword) {
        helpCenter.validateSuggestionsAppearFor(keyword);
    }

    @And("user click on chevron of {string}")
    public void userClickOnChevronOf(String str) throws InterruptedException {
        helpCenter.clickOnChevron(str);
    }

    @Then("user validates order number {string} in the screen")
    public void userValidatesOrderNumberInTheScreen(String orderIdVar) throws InterruptedException {
        helpCenter.userValidatesOrderNumberInTheScreen(orderIdVar);
    }

    @And("user backdate the order created date in DB for {string}")
    public void updateCreatedDateInDBFor(String orderIdVar) {
        helpCenter.updateCreatedDateInDBFor(orderIdVar);
    }

    @And("user click on message box in help center")
    public void userClickOnMessageBoxInHelpCenter() {
        helpCenter.userClickOnMessageBox();
    }

    @And("user click on recent message")
    public void userClickOnRecentMessage() {
        helpCenter.clickOnRecentMessage();
    }

    @And("user selects recent transaction in help center view all")
    public void userSelectsRecentTransactionInHelpCenterViewAll() {
       helpCenter.userSelectRecentTransactionInHelpCenterViewAll();
    }

    @And("user click on Cancel order button popup")
    public void userClickOnCancelOrderButtonPopup() {
        helpCenter.userClickOnCancelOrderButtonPopup();
    }
    @And("user click on help topics in bottom on help center page")
    public void userClickOnHelpTopicsInBottomOnHelpCenterPage() {
        helpCenter.clickOnHelpTopicsOnHelpCenterPage();
    }

    @And("user hide keyboard if opened")
    public void userHideKeyboardIfOpened() {
        helpCenter.userHideKeyboardIfOpened();
    }

    @And("user see's FAQ articles")
    public void userSeeSFAQArticles() {
        helpCenter.SeeSFAQArticles();
    }

    @And("verify {string} is display below preferences option")
    public void verifyHelpCenterIsDisplayBelowPreferencesOption(String hiddenText) throws InterruptedException {
        helpCenter.scrollToVisibleText(hiddenText);
        helpCenter.validateHelpCenterBelowPreference();
    }


    @And("user validates whether the text searched has min three characters")
    public void userValidatesWhetherTheTextSearchedHasMinThreeCharacters() {
        helpCenter.ValidatesWhetherTheTextSearchedHasMinThreeCharacters();
    }

    @And("click on CTA Btn SevenEleven Gold Pass")
    public void clickOnCTABtnSevenElevenGoldPass() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getAppName().equalsIgnoreCase("7Eleven")){
            helpCenter.CTABtnSevenElevenGoldPass();
        }else{
            Reporter.writeLog("Skip for 7Now");
        }
    }

    @And("user clicks on search and types {string} for SevenEleven")
    public void userClicksOnSearchAndTypesForSevenEleven(String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getAppName().equalsIgnoreCase("7Eleven")){
            userClicksOnSearchAndTypes(text);
        }else{
            Reporter.writeLog("Skip for 7Now");
        }
    }

    @And("user clicks on search and types {string} for SevenNow")
    public void userClicksOnSearchAndTypesForSevenNow(String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getAppName().equalsIgnoreCase("7Now")){
            userClicksOnSearchAndTypes(text);
        }else{
            Reporter.writeLog("Skip for 7Eleven");
        }
    }

    @And("user click on chevron of {string} for SevenEleven")
    public void userClickOnChevronOfForSevenEleven(String str) throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getAppName().equalsIgnoreCase("7Eleven")){
            userClickOnChevronOf(str);
        }else{
            Reporter.writeLog("Skip for 7Now");
        }
    }

    @And("user click on chevron of {string} for SevenNow")
    public void userClickOnChevronOfForSevenNow(String str) throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getAppName().equalsIgnoreCase("7Now")){
            userClickOnChevronOf(str);
        }else{
            Reporter.writeLog("Skip for 7Eleven");
        }
    }
    @And("user select Other from cancel order options")
    public void userSelectOtherFromCancelOrderOptions() {
        helpCenter.selectOtherOptionFromCancelOptions();
    }


    @And("user validate the Question Icon for Something else")
    public void userValidateTheQuestionIconForSomethingElse() {
        helpCenter.validateQuestionIconSomethingElse();
    }

    @And("verify Payment Method screen")
    public void userClickOnPaymentMethodLinkDisplyBelowFAQArticle() {
        helpCenter.validatePaymentMethodScreen();
    }

    @Then("verify active banner is not display")
    public void verifyActiveBannerIsNotDisplay() {
        helpCenter.validateActiveBannerNotDisplay();
    }

    @And("user verifies order status {string} and get the OrderID in help page")
    public void userVerifiesOrderStatusInHelpPage(String status) {
        helpCenter.verifyOrderStatusandGetOrderIDInHelpPage(status);
    }

    @And("user click on Payment Methods")
    public void userClickOnPaymentMethods() {
        helpCenter.clickOnPaymentMethodOnHelpScreen();
    }
}
