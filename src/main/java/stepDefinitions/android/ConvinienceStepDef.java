package stepDefinitions.android;

import config.Configuration;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pageObjects.ConviniencePage;
import pageObjects.GoldPassSubscriptionPage;
import pageObjects.PageManager;
import pageObjects.ProductDetailsPage;
import utils.Reporter;

import stepDefinitions.android.HookManager;

public class ConvinienceStepDef {
    PageManager pages = PageManager.getInstance();
    ConviniencePage conviniencePage = pages.getConviniencePage();
    private Configuration config;
    ProductDetailsPage pdp = pages.getProductDetailsPage();
    GoldPassSubscriptionPage gpPage = pages.getGoldPassSubscriptionPage();


    @Then("user is on convenience SevenEleven screen")
    public void userIsOnConvenienceElevenScreen() {

    }

    @Then("user select {string} subcategory")
    public void userSelectFreshFoodSubcategory( String subcategory) {
        conviniencePage.clickOnSubcategoryCategory(subcategory);
//          conviniencePage.swipeUntilVisibleText(subcategory);
    }
    @Then("user click on element {string}")
    public void clickOnTextElement( String text) {
        conviniencePage.clickOnTextElement(text);
    }

    @Then("user verify text {string} is displayed")
    public void userVerifyText( String text) throws InterruptedException {
        conviniencePage.validateText(text);
    }
    @Then("user verify full or partial text {string} is displayed")
    public void userVerifyPartialText( String text) {
        conviniencePage.validatePartialText(text);
    }

    @Then("user verify text {string} is not displayed")
    public void userVerifyTextIsNotDisplaye( String text) {
        conviniencePage.validateTextIsDisplayedOrNot(text);
    }

    @Then("user adds {int} products from the subcategory")
    public void userAddsProductsFromTheSubcategory(int count) throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")){
            conviniencePage.addProducts_SwipeAndroid(count);

        }else{
            conviniencePage.addProducts_SwipeiOS(count);

        }
    }
    @And("the user add {int} product from PDP convenience category page")
    public void theUserTheAddProductFromPDPConvenienceCategoryPage(int count) throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")){
            conviniencePage.addProducts_PDPAndroid(count);
            pdp.validateProductsInCart(count);

        }else{
            conviniencePage.addProducts_PDPiOS(count);
//            pdp.validateProductsInCart(count);
        }
    }

    @And("the user add {int} product from PDP convenience category page only")
    public void UserTheAddProductFromPDPConvenienceCategoryPage(int count) throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")){
            conviniencePage.addProducts_PDP(count);
        }else{
            conviniencePage.addProducts_PDP(count);
        }
    }

    @Then("user adds {int} products from PDP page from {string}")
    public void userAddsProductsFromPDPPageFrom(int count, String subategoryName) throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            conviniencePage.addProducts_PDPAndroidWithScroll(count, subategoryName);
        }
        else{
            conviniencePage.addProducts_PDPiOSWithScroll(count, subategoryName);
        }
    }
    @Then("user validates count on view cart button")
    public void userValidatesCountOnViewCartButton() throws InterruptedException {
        conviniencePage.validateAndAddProducts();
    }

    @And("user verifies text {string} is also not displayed")
    public void userVerifiesTextIsAlsoNotDisplayed(String carts) {
        conviniencePage.verifiescartIconIsNotDisplayed(carts);

    }
    @Then("user verify alert text {string} is displayed")
    public void userVerifyAlertTextIsDisplayed(String arg0) {
        conviniencePage.verifyTextMaxTipIsThirty();

    }

    @And("user click on search bar on convenience page")
    public void userClickOnSearchBarOnConvenienceCategory() {
        conviniencePage.clickSearch();
    }

    @Then("user select {string} subcategory for age restricted item")
    public void userSelectSubcategoryForAgeRestrictedItem(String subcategory) {
        conviniencePage.clickOnSubcategoryCategoryForAgeRestrictedItem(subcategory);
        //  conviniencePage.swipeUntilVisibleText(subcategory);
    }

    @Then("user verify {string} message is displayed")
    public void userVerifyMessage( String text) throws InterruptedException {
        gpPage.validateMessage(text);
    }

    @Then("User should be able to see the list of age restricted items under the menu")
    public void userShouldBeAbleToSeeTheListOfAgeRestrictedItemsUnderTheMenu() {
        conviniencePage.userAbleToSeeTheListOfAgeRestrictedItemsUnderTheMenu();

    }


    @And("user click on element {string} for SevenEleven")
    public void userClickOnElementForSevenEleven(String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getAppName().equalsIgnoreCase("7Eleven")){
            clickOnTextElement(text);
        }else{
            Reporter.writeLog(
                    "CTA click action not executed for 7Now as the CTA label is case-sensitive with inconsistent capitalization.");
        }
    }

    @And("user click on element {string} for SevenNow")
    public void userClickOnElementForSevenNow(String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getAppName().equalsIgnoreCase("7Now")){
            clickOnTextElement(text);
        }else{
            Reporter.writeLog(
                    "CTA click action not executed for 7Eleven as the CTA label is case-sensitive with inconsistent capitalization.");
        }
    }
}
