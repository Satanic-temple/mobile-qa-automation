package stepDefinitions.android;

import base.CommonActions;
import io.cucumber.java.PendingException;
import config.Configuration;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.zh_cn.假如;
import org.apache.velocity.util.introspection.VelPropertySet;
import org.testng.Assert;
import pageObjects.*;
import utils.*;


import stepDefinitions.android.HookManager;

import static utils.ScenarioContext.products;
import static utils.WaitUtils.waitForSeconds;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;

public class HomePageDef {

    PageManager pages = PageManager.getInstance();
    ProductDetailsPage pdp = pages.getProductDetailsPage();
    HomePage homePage = pages.getHomePage();
    static final ThreadLocal<String> address = new ThreadLocal<>();
    static final ThreadLocal<String> zip = new ThreadLocal<>();
    private Map<String, String> testData;
    public CommonActions commonActions;
    String deliveryAddress;
    String pickupStore;
    Configuration config;


    @And("user scroll to what's new")
    public void scrollToMyEle() throws Exception, IOException {
        homePage.scrollToMyEle();
        Reporter.writeLog("user scroll to what's new");
    }

    @And("user scroll to Deals and Top Sellers")
    public void scrollToCategory() throws Exception, IOException {
        homePage.scrollToCategory();
        Reporter.writeLog("user scroll to Deals & Top Sellers");
    }

    @And("user scroll to {string}")
    public void scrollToMyText(String text) throws Exception, IOException {
        homePage.scrollToText(text);
        waitForSeconds(2);
        homePage.elementToCenter(text);
        waitForSeconds(2);
    }

    @And("user scroll to {string} and bring it to top")
    public void scrollToTextAndBringToTop(String text) throws Exception, IOException {
        homePage.scrollToText(text);
        waitForSeconds(1);
        homePage.elementToTop(text);
        waitForSeconds(1);
    }

    @And("user clicks on offers button")
    public void tab_on_offers_btn_home_page() throws Exception, IOException {
        homePage.tapOnOffersBtn();
        Reporter.writeLog("User tap on offers btn");
    }


    @And("user clicks on deal item")
    public void tab_on_deals_item_home_page() throws Exception, IOException {
        homePage.tapOnDealsItem();
        Reporter.writeLog("User tap on deal item");
    }


    @And("user clicks on upsell item")
    public void tab_on_upsell_item_home_page() throws Exception, IOException {
        homePage.tapOnUpsellItem();
        Reporter.writeLog("user clicks on upsell item");
    }

    @And("verify user is on the home page")
    public void verify_home_page() throws Exception, IOException {
        //waitForSeconds(3);
        homePage.verifyHomeScreen();
        //Reporter.writeLog("User is on Home page");
    }

//    @And("the user taps on carousel Best Sellers")
//    public void theUserTapsOnCarousel() throws InterruptedException {
//        homePage.tapOnCategoryBestSeller();
//        Reporter.writeLog(scenario.getStatus() + "User clicked on Carousel Best Sellers");
//    }

    @And("the user taps on view cart button")
    public void clickOnViewCart() {
        homePage.navigateToCartScreen();
        Reporter.writeLog(HookManager.getScenario().getStatus() + ". User clicked on view cart button.");
    }


    @And("the user click on view cart button")
    public void clickOnViewCartButton() throws InterruptedException {
        homePage.navigateToCartScreen();
        //Reporter.writeLog(scenario.getStatus() + "User clicked on view cart button");
    }

    @And("the user search for {string}")
    public void theUserSearchFor(String item) {
        homePage.searchProduct(item);
    }

    @And("the user search on 7 eleven for {string}")
    public void theUserSearch7ElevenFor(String item) {
        homePage.searchProductFor7Eleven(item);
    }


    @And("the user adds any {string} products in the cart")
    public void theUserAddsAnyProductsInTheCart(String numberOfProducts) {
        int numberOfProductsInCart = Integer.parseInt(numberOfProducts);
        for (int i = 1; i <= numberOfProductsInCart; i++) {
            homePage.tapOnCarousel_addProducts(i);
            // Reporter.writeLog(scenario.getStatus() + "-----Products are added in the cart");
        }
    }

    @When("the user taps on category {string}")
    public void theUserTapsOnCategory(String CategoryName) throws InterruptedException {
        homePage.tapOnCategoryByAnyName(CategoryName);
    }

    @Then("the user taps on back button for category {string} in PLP page if exists")
    public void theUserTapsOnBackButtonOnPLP(String CategoryName) throws InterruptedException {
        homePage.theUserTapsOnBackButtonOnPLP(CategoryName);
    }

    @And("the user taps on {string} or any first category if not available")
    public void theUserTapsOnOtherCategoryIfNotOne(String CategoryName) throws InterruptedException {
        if (homePage.isCategoryAvailable(CategoryName)) {
            homePage.tapOnCategoryByAnyName(CategoryName);
            Reporter.writeLog(String.format("'%s' category is selected.", CategoryName));
        } else {
            String name = homePage.tapOnAnyAvailableCategory();
            Reporter.writeLog(String.format("'%s' category is not available and hence '%s' category is selected.", CategoryName, name));
        }
    }

    @And("user is navigated to user profile screen")
    public void userIsNavigatedToUserProfileScreen() {
        homePage.navigateToUserProfile();
    }

    @When("the user scroll to {string} category")
    public void theUserScrollToCategory(String CategoryName) throws InterruptedException {
        homePage.scrollToCategory(CategoryName);
    }

    @And("the user adds any {int} products in the cart from HOME > {string}")
    public void theUserAddsAnyProductsInTheCartFromHome(int productNum, String text) throws InterruptedException {
        homePage.scrollToCategory_addProduct(productNum, text);
    }

    @And("the user navigates to cart screen")
    public void theUserNavigatesToCartScreen() {
        homePage.navigateToCartScreen();
    }

    @Then("user clicks on {string} Category")
    public void userClicksOnConvenienceCategory(String CategoryName) throws InterruptedException {
        homePage.clickOnCategory(CategoryName);
    }

    @Then("user clicks on {string} category for 7Eleven app")
    public void userClicksOnCategoryOn7ElevenApp(String categoryName) throws InterruptedException {
        homePage.clickOnCategoryOn7ElevenApp(categoryName);
    }

    @Then("user select the pickup store {string}")
    public void userSelectThePickupAddress(String store) throws IOException, InterruptedException {
        address.set(ExcelUtils.getStoreAddress(store));
        zip.set(ExcelUtils.getZip(store));
        pickupStore = store;
        //System.out.println(address);
        homePage.selectPickUpAddress(address.get(), store, zip.get());
        RunTimeData.setData("pickUpAddress", address.get());
        RunTimeData.setData("pickUpStore", pickupStore);

    }

    @And("the user verifies view cart button is not visible")
    public void theUserVerifiesViewCartButtonIsNotVisible() {
        commonActions = new CommonActions();
        Assert.assertTrue(commonActions.getWebElements("View Cart").isEmpty());

    }

    @And("user close feedback popup")
    public void closeFeedbackPopup() {
        //waitForSeconds(5);
        homePage.closeFeedbackPopup();
    }


    @Then("user select the delivery address {string}")
    public void userSelectTheDeliveryAddress(String store) throws IOException {
        deliveryAddress = ExcelUtils.getDeliveryAddress(store);
        homePage.selectDeliveryAddress(store, deliveryAddress);
        RunTimeData.setData("deliveryAddress", deliveryAddress);
    }

    @Then("user select the delivery address {string} for referral code")
    public void userSelectTheDeliveryAddressforReferral(String store) throws IOException {
        deliveryAddress = ExcelUtils.getDeliveryAddress(store);
        homePage.selectDeliveryAddressForReferral(store, deliveryAddress);
        RunTimeData.setData("deliveryAddress", deliveryAddress);
    }

    @Then("user swipe and add {int} {string} product from {string}")
    public void userSwipeAndAddProductFrom(int count, String product, String categoryName) throws InterruptedException {
        waitForSeconds(3);
        homePage.swipeAndAddProduct(count, product, categoryName);
        //pdp.validateProductsInCart(count);
    }

    @Then("user swipe and go to product {string} from {string}")
    public void userSwipeAndGoToProductFrom(String product, String categoryName) throws InterruptedException {
        homePage.swipeAndGoToProduct(product, categoryName);
    }

    @Then("user swipe and go to product from {string}")
    public void userSwipeAndGoToProductFromDynamicData(String categoryName) throws InterruptedException {
        List<String> products = ScenarioContext.getProducts();
        homePage.swipeAndGoToProduct(products.get(0), categoryName);
    }

    @Then("user select the {string} delivery address {string}")
    public void userSelectTheTexasDeliveryAddress(String state, String store) throws IOException {
        deliveryAddress = ExcelUtils.getDeliveryAddress(store);
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            if (config.getAppName().equalsIgnoreCase("7Now")) {
                homePage.clickonHome();
            }
        }
        homePage.selectTexasDeliveryAddress(store, deliveryAddress, state);
    }

    @Then("user select the delivery address for store {string} for store level promotion validation")
    public void userSelectTheDeliveryAddressForStoreForStoreLevelPromotionValidation(String store) throws IOException {
        deliveryAddress = ExcelUtils.getDeliveryAddress(store);
        homePage.SelectDeliveryAddressForStoreLevelPromotion(store, deliveryAddress);
    }

    @And("user close feedback screen")
    public void userCloseFeedbackScreen() {
        homePage.closeFeedback();
    }

    //Amruta

    @Then("User clicks on {string} banner")
    public void userClicksOnBanner(String bannerName) {
        homePage.clickOnBanner(bannerName);
    }

    @And("user is on the home page validation")
    public void userIsOnTheHomePageValidation() {
        waitForSeconds(3);
        homePage.verifyHomePage();
    }

    @Then("user adds the delivery address for {string}")
    public void userAddsTheDeliveryAddress(String store) throws IOException {
        homePage.addDeliveryAddress(store);
    }

    @Then("user adds the delivery address if prompted for {string}")
    public void userAddsTheDeliveryAddressIfPromptedFor(String store) throws IOException {
        homePage.addDeliveryAddressIfPrompted(store);
    }

    //Saranya

    @When("user taps on guest user profile")
    public void guestUserProfile() {
        homePage.clickOnGuestUserProfile();
    }

    @And("the user taps on back button")
    public void theUserTapsOnBackButton() {
        homePage.clickonProductBackButton();
    }

    @And("the user click on carts tab")
    public void theUserClickOnCartsTab() {
        homePage.clickonCartTab();
    }

    @And("user taps on 7Eleven from home if 7Now otherwise taps on Order")
    public void theUserTapsSevenElevenOrOrders() {
        homePage.clickOn7Eleven();
    }

    @And("user adds first random product to the cart for seven eleven")
    public void theUserAddsRandomProduct() {
        homePage.addFirstRandomProduct();

    }

    @And("user searches for {string}")
    public void userSearchesForProvidedItem(String item) {
        homePage.searchGivenItemFromHomePage(item);
    }


    @And("the user taps on 7Eleven tab")
    public void theUserTapsOn7ElevenTab() {
        homePage.theUserTapsOn7ElevenTab();
    }

    @And("user navigates to 7-Eleven tab")
    public void userNavigatesToElevenTab() {
        homePage.navigateto7ElevenTab();
    }

    @And("user navigates to 7-Eleven tab if restaurants tab is available")
    public void navigateTo7ElevenTabIfRestaurantAvailable() {
        homePage.navigateTo7ElevenTabIfRestaurantAvailable();
    }

    @And("user taps on {string} tab from home for {string} app")
    public void theUserTapsOnTabForApp(String name, String appName) {
        homePage.tapOnTabForApp(name, appName);
    }

    @And("the user navigates to Seven-Eleven screen")
    public void theUserNavigatesToSevenElevenScreen() {
        homePage.navigateTo711Screen();
    }


    @Then("User verifies Seven-Eleven landing screen is displayed.")
    public void userVerifiesSevenElevenLandingScreenIsDisplayed() {
        homePage.verifySevenElevenScreen();
    }

    @Then("user change the {string} {string}")
    public void userChangeTheDeliveryAddress(String deliveryAddress, String store) throws IOException {
//        deliveryAddress = ExcelUtils.getDeliveryAddress(store);
//        address = ExcelUtils.getStoreAddress(store);
        zip.set(ExcelUtils.getZip(store));
        homePage.changeDeliveryAddress(store, deliveryAddress, zip.get());
    }

    //amruta
    @Then("the user clicks on 7-Eleven icon in footer navigation bar")
    public void userClicksOnElevenIconInFooterNavigationBar() {
        homePage.clickOnFooterNavigationIcon();
    }

    @Then("the user taps on {string} icon in footer navigation bar")
    public void userTapsOnIconInFooterNavigationBar(String name) {
        homePage.userTapsOnIconInFooterNavigationBar(name);
    }

    @Then("the user select the address")
    public void theUserSelectTheDeliveryAddress() {
        homePage.theUserSelectTheAddress();
    }

    @Then("user select order tab as needed")
    public void selectOrderTab() throws IOException {
        homePage.selectOrderTab();

    }

    @And("user click on home page")
    public void homepage() {
        homePage.clickonHome();
    }

    @Then("user click on seveneleven tab")
    public void click7eleventab() {
        homePage.click7Eleven();

    }

    @Then("user click on back button on best seller screen")
    public void backtohomepage() {
        homePage.backtohome();
    }

    @Then("user update the delivery address {string}")
    public void updateDeliveryAddress(String store) throws IOException {
        deliveryAddress = ExcelUtils.getDeliveryAddress(store);
        homePage.updateDeliveryAddress(store, deliveryAddress);
    }

    @Then("user update the delivery address for {string}")
    public void updateDeliveryAddressFor(String deliveryAddress) throws IOException {
        homePage.updateDeliveryAddress("", deliveryAddress);
    }

    @And("the guest user select pickup store {string}")
    public void guestUserSelectPickupStore(String storeId) throws IOException {
        homePage.guestUserSelectPickupStore(storeId);
    }

    @Then("user click on cancel in search bar")
    public void searchCancel() {
        homePage.clickCancel();
    }

    @And("user clicks on SevenEleven or SevenNow icon")
    public void userClicksOnSevenElevenSevenNowIcon() {
        homePage.clickIcon();
    }

    @Then("the user adds the delivery address {string}")
    public void theUserAddsTheDeliveryAddress(String address) {
        homePage.theUserAddDeliveryAddress(address);
    }

    @And("the user navigate to Cart Page")
    public void theUserNavigateToCarPage() {
        homePage.userNavigateToCartPage();
    }

    @Then("user select the delivery address after deleting existing account details {string}")
    public void userSelectDeliveryAddressAfterDeletingAccount(String store) throws IOException {
        deliveryAddress = ExcelUtils.getDeliveryAddress(store);
        homePage.userSelectDeliveryAddress(store, deliveryAddress);
    }

    @Then("user select the pickup address for new user {string}")
    public void userSelectThePickupAddressForNewUser(String store) throws IOException, InterruptedException {
        address.set(ExcelUtils.getStoreAddress(store));
        zip.set(ExcelUtils.getZip(store));
        //System.out.println(address);
        homePage.setPickupAddressForNewUser(address.get(), store, zip.get());
    }

    @Then("the user clicks on view cart button")
    public void theUserClicksOnViewCartButton() {
        homePage.navigateToCartScreen();
    }

    @And("the user adds any {int} products in the cart from > {string}")
    public void theUserAddsAnyProductsInTheCart(int productNum, String text) throws InterruptedException {
        homePage.scrollToCategoryAndAddProduct(productNum, text);
    }

    @When("the user clicks on User profile")
    public void theUserClicksOnUserProfile() {
        homePage.navigateToUserProfile();
    }

    @And("user closes the seven-Eleven Gold Pass Benefits on Hold pop-up")
    public void userClosesTheSevenElevenGoldPassBenefitsOnHoldPopUp() {
        homePage.closeGpPopUp();
    }

    @And("user change the pickup address to {string}")
    public void userChangePickupAddress(String store) throws IOException, InterruptedException {
        address.set(ExcelUtils.getStoreAddress(store));
        zip.set(ExcelUtils.getZip(store));
        pickupStore = store;
        //System.out.println(address);
        homePage.changePickupAddress(address.get(), store, zip.get());
        RunTimeData.setData("pickUpAddress", address);
        RunTimeData.setData("pickUpStore", pickupStore);
    }

    @And("user navigates to checkout page for  pickup")
    public void userNavigatesToCheckoutPageForPickup() throws InterruptedException {
        waitForSeconds(20);
//        waitForSeconds(15);
//        homePage.navigateTo711Screen();
//        waitForSeconds(20);
        homePage.clickOnViewCartBtn();
    }

    @And("the user click on Cancel")
    public void theUserClickOnCancel() {
        homePage.clickOnCancel();
    }

    @Then("user adds products upto total cart limit")
    public void userAddsProductsUptoTotalCartLimit() {
        int totalCartLimit = LoginPage.TotalCartLimit;
        System.out.println(totalCartLimit);
        homePage.addProducts(totalCartLimit);
    }

    @Then("user select the pickup store")
    public void userSelectThePickupStore() throws IOException, InterruptedException {
        List<String> stores = ScenarioContext.getStoreIds();
        System.out.println(stores.get(0));
        address.set(ExcelUtils.getStoreAddress(stores.get(0)));
        zip.set(ExcelUtils.getZip(stores.get(0)));
        pickupStore = stores.get(0);
        //System.out.println(address);
        homePage.selectPickUpAddress(address.get(), stores.get(0), zip.get());
        RunTimeData.setData("pickUpAddress", address.get());
        RunTimeData.setData("pickUpStore", pickupStore);
        Reporter.writeLog("Selected Store :" + stores.get(0) + "and Address is " + address.get());
    }

    @Then("user subcribes and cancels GP subscription for {string}")
    public void userSubcribesAndCancelsGPSubscriptionFor(String store) throws IOException, InterruptedException {
        homePage.SubcribeAndCancelGPSubscription(store);
    }

    @And("user add the only displayed product after searched product match")
    public void userAddTheOnlyDisplayedProductInThePlpPage() {
        homePage.selectOnlyMatchedProduct();
    }

    @And("user try to increase quantity to {int}")
    public void userTryToIncreaseQuantityTo(int maxquantity) {
        homePage.addMaxquantityOfAproduct(maxquantity);

    }

    @And("the user navigate to Restaurants page")
    public void theUserNavigateToRestaurantsPage() {
        homePage.navigateToRestaurantsPage();
    }

    @And("user select the order option {string} and verify banner message")
    public void userSelectTheOrderOptionAndVerifyBannerMessage(String orderoption) {
        homePage.selectOrderOptionAndVerifyBannerMessage(orderoption);
    }

    @Then("user adds different delivery address for {string}")
    public void userAddsDifferentDeliveryAddressFor(String store) throws IOException {
        homePage.addDiffDeliveryAddress(store);
    }

    @And("the guest user select delivery address for {string}")
    public void guestUserSelectDeliveryAddress(String deliveryAddress) throws IOException {
        homePage.guestUserSelectDeliveryAddress(deliveryAddress);
    }

    @Then("user swipe and go to cuisine {string} from carousel")
    public void userSwipeAndGoToCuisineFromCarousel(String cuisineName) {
        homePage.swipeAndGoToCuisine(cuisineName);
    }

    @And("user navigates to active cart page")
    public void navigateToActiveCartScreen() {
        homePage.navigateToActiveCartScreen();
    }


    @Then("user selects the restaurent {string} under category {string}")
    public void userSelectsTheRestaurentUnderCategory(String restaurentName, String category) throws InterruptedException {
        homePage.selectRestaurent(restaurentName, category);
    }

    @Then("user goes to user profile without setting address")
    public void userGoesToUserProfileWithoutSettingAddress() {
        homePage.navigateToUserProfileWithoutSettingAddress();
    }

    @And("the user validates cart icon in the footer")
    public void theUserValidatesCartIcon() {
        homePage.UserValidatesCartIcon();
    }

    @And("user verify cart icon is displayed in footer")
    public void userVerifyCartIconIsDisplayedInFooter() {
        homePage.verifyCartIcon();
    }

    @And("user clears current search result for {string}")
    public void xuserClearsCurrentSearchResultFor(String product) {
        homePage.clearCurrentSearchResult(product);
    }

    @And("user click on search bar")
    public void userClickOnSearchBar() {
        homePage.clickOnSearchBar();
    }

    @Then("user select the delivery address")
    public void userSelectTheDeliveryStore() throws IOException, InterruptedException {
        List<String> stores = ScenarioContext.getStoreIds();
        System.out.println(stores.get(0));
        deliveryAddress = ExcelUtils.getDeliveryAddress(stores.get(0));
        homePage.selectDeliveryAddress(stores.get(0), deliveryAddress);
        RunTimeData.setData("deliveryAddress", deliveryAddress);
    }

    @And("the user click on Not Now button for 7-Eleven Gold Pass Benefits On Hold popup")
    public void theUserClickOnNotNowButtonForElevenGoldPassBenefitsOnHoldPopup() {
        homePage.clickNotNowButton();
    }

    @And("the user logs out")
    public void userLogsOut() {
        try {
            UserProfileStepDef userProfileStepDef = new UserProfileStepDef();
            closeFeedbackPopup();
            userProfileStepDef.theUserLogsOutFromTheApp();
            Reporter.writeLog("User has logged out successfully.");
        } catch (InterruptedException e) {
            Reporter.writeLog("Exception occurred during logout: " + e.getMessage());
            throw new RuntimeException("Logout process was interrupted", e);
        }
    }

    @Then("user closes title popup")
    public void userClosesTitlePopup() {
        homePage.closeTitlePopup();
    }

    @And("user close feedback popup on order status page")
    public void userCloseFeedbackPopupOnOrderStatusPage() {
        homePage.closeFeedbackPopupOnOrderStatusPage();
    }

    @And("user validates CashBack Banner with Amount on Order Page")
    public void userValidatesCashBackBannerWithAmountOnOrderPage() {
        homePage.validateSevenElevenCashBack();
    }


    @Then("user change the pickup address {string} {string}")
    public void userChangeThePickupAddress(String pickupAddress, String store) throws IOException {
        //address.set(ExcelUtils.getStoreAddress(store));
        zip.set(ExcelUtils.getZip(store));
        pickupStore = store;
        homePage.changeThePickupAddress(store, pickupAddress, zip.get());

    }


    @Then("user clicks on  close button on profile Mega Menu")
    public void userClickOnCloseButton() {
        homePage.clickOnProfileCloseButton();
    }


    @And("user taps on search bar")
    public void userTapsOnSearchBar() {
        homePage.tapOnSearch();
    }

    @Then("user enter keyword {string} in the search bar")
    public void userEnterKeywordInTheSearchBar(String item) {
        homePage.enterKeyword(item);
    }

    @And("the user click on Cancel in search bar")
    public void theUserClickOnCancelInSearchBar() {
        homePage.clickCancelOnSearchbar();
    }

    @And("user validates popular search is visible")
    public void userValidatesPopularSearchIsVisible() {
        homePage.popularSearchVisible();
    }

    @And("user validate most relevant results are displayed for {string}")
    public void userValidateMostRelevantResultsAreDisplayed(String item) {
        homePage.validateMostRelevantResultsAreDisplayed(item);
    }

    @And("user validates auto suggestion for {string}")
    public void userValidatesAutoSuggestionFor(String item) {
        homePage.validateAutoSuggestion(item);
    }


    @Then("the user validates previous address from address suggestions")
    public void theUserValidatesPreviousAddressFromAddressSuggestions() {
        homePage.userSelectDeliveryAddressForLocationFlow();
    }

    @Then("user validate search bar will show No results found")
    public void userValidateAddingSpecialCharacterInSearchBarWillShowNoResultsFound() {
        homePage.validateNoResultsFound();
    }

    @And("user validates products are searched with results for {string}")
    public void userValidatesProductsAreSearchedWithResults(String item) {
        homePage.productsAreSearchedWithResults(item);
    }

    @Then("user tap address chevron and selects {string} option")
    public void userAddressChevronAndSelectsPickupOption(String option) {
        homePage.userSelectsAddressOption(option);
    }

    @Then("user validates Location Unavailable displayed with Enable Location button")
    public void userValidatesLocationUnavailableDisplayedWithEnableLocationButton() {
        homePage.validateLocationUnavailableForPickup();
    }

    @Then("user validates delivery address selected automatically")
    public void userValidatesDeliveryAddressSelectedAutomatically() {
        homePage.validateOrderOptionsForLocationOn();
    }

    @And("user verify ETA option should not be visible")
    public void userValidateETAForDelivery() {
        homePage.userValidateETAForDelivery();
    }

    @Then("user validate the age restricted products will be shown with tags Alcohol restricted area for {string}")
    public void userValidateTheAgeRestrictedProductsWillBeShownWithTagsAlcoholRestrictedAreaFor(String item) {
        homePage.validateAgeRestrictedItemShownWithTagsAlcoholRestrictedArea(item);
    }

    @And("user validates search results with exact match will show first for {string}")
    public void userValidatesSearchResultsWithExactMatchWillShowFirstFor(String item) {
        homePage.ValidatesSearchResultsWithExactMatchWillShowFirst(item);
    }

    @And("user validates {string} results should display first in the Search results page")
    public void userValidatesResultsShouldDisplayFirstInTheSearchResultsPage(String item) {
        homePage.ValidatesResultsShouldDisplayFirstInTheSearchResultsPage(item);
    }


    @Then("user validate address suggestions {string}")
    public void verifyDeliveryAddressSuggestions(String store) throws IOException {
        homePage.verifyDeliveryAddressSuggestions(store);
    }

    @Then("user change country to {string} {string}")
    public void switchFromUSAToCADeliveryAddress(String deliveryAddress, String store) throws IOException {
        zip.set(ExcelUtils.getZip(store));
        homePage.switchFromUSAToCADeliveryAddress(store, deliveryAddress, zip.get());

    }

    @Then("user validate CountryCodePopup {string} {string}")
    public void verifyCountryCodePopup(String deliveryAddress, String store) throws IOException, InterruptedException {
        zip.set(ExcelUtils.getZip(store));
        homePage.verifyCountryCodePopup(store, deliveryAddress, zip.get());

    }

    @Then("user validates updated address on home page {string}")
    public void userValidatesUpdatedAddressOnHomePage(String expectedAddress) throws InterruptedException {
        homePage.verifyDeliveryAddress(expectedAddress);
    }

    @Then("user verify ETA option should be visible")
    public void userVerifyETAOptionShouldBeVisible() {
        homePage.verifyETAOption();
    }


    @Then("user validates pickup address with location {string}")
    public void userValidatesPickupAddressWithLocation(String LocationOption) {
        homePage.ValidatePickupAddressForLocation(LocationOption);
    }


    @When("user taps on fuel icon in footer")
    public void userTapsOnFuelIconInFooter() {
        homePage.clickOnFuelIconInFooter();
    }

    @Then("user click on sevenEleven from order")
    public void userClickOnSevenElevenFromOrder() throws InterruptedException {
        homePage.clickOn7ElevenFromOrder();
    }

    @When("users clicks on store locator icon")
    public void usersClicksOnStorelocatorIcon() {
        homePage.clickOnStoreLocatorIcon();
    }

    @Then("taps on use my location options")
    public void tapsOnUseMyLocationOptions() {
        homePage.clickOnUseMyLocation();
    }

    @Then("taps on Use My Location Option")
    public void tapsOnUSEMyLocationOptions() {
        homePage.ClickOnUseMyLocation();
    }


    @And("user is on search locator screen")
    public void userIsOnSearchLocatorScreen() {
        homePage.clickOnSearchIcon();
    }

    @Then("user enter store locator {string} in the search bar")
    public void userEnterStoreLocatorInTheSearchBar(String storeLocator) {
        homePage.enterStoreLocator(storeLocator);
    }

    @Then("user taps on Address suggestions")
    public void userTapsOnAddressSuggestions() {
        homePage.tapsOnAddressSuggestions();
    }

    @Then("user verify store list appeared")
    public void userVerifyStoreListAppeared() {
        homePage.getStoreList();
    }

    @And("user click on SnapEBTtile option")
    public void userClickOnSnapEBTtileOption() throws InterruptedException {
        homePage.clickOnSnapEBT();
    }

    @Then("user verify address suggestions will appeared")
    public void userVerifyAddressSuggestionsWillAppeared() {
        homePage.addressSuggestions();

    }
//    @Then("user verify address suggestions will appeared")
//    public void userVerifyAddressSuggestionsWillAppeared() {
//        homePage.addressSuggestions();
//    }

    @And("user navigate to storeLocator screen")
    public void userNavigateToStoreLocatorScreen() {
        homePage.setStoreLocatorScreen();
    }

    @Then("user navigates to order tab")
    public void userNavigatesToOrderTab() {
        homePage.navigateToOrderTab();
    }

    @And("user is navigated to Employee verification")
    public void userIsNavigatedToEmployeeVerification() {
        homePage.userIsNavigatedToEmployeeVerification();
    }

    @And("user clicks on while using the app")
    public void userClicksOnWhileUsingTheApp() {
        homePage.userClicksOnWhileUsingTheApp();
    }

    @Then("verify snap tag")
    public void verifySnapTaginsection() {
        homePage.verifySnapTag();
    }

    @And("the user verifies the Credits message displayed on home screen")
    public void verifyCreditsMessageOnHomeScreen() {
        homePage.verifyCreditsMessageOnHomeScreen();
    }

    @And("the user taps on the View Credits button displayed on home screen")
    public void tapsOnViewCreditsButtonOnHomeScreen() {
        homePage.tapsOnViewCreditsButtonOnHomeScreen();
    }

    @And("the user verifies the My Credits screen of Offers tab")
    public void verifyMyCreditsScreenOfOffersTab() {
        homePage.verifyMyCreditsScreenOfOffersTab();
    }

    @And("the user verifies the My Credits screen of Offers tab for No Credits")
    public void verifyMyCreditsScreenForNoCredits() {
    }

    @Then("the user should be on the Home page")
    public void theUserShouldBeOnTheHomePage() throws InterruptedException {
        homePage.verifyHomeScreen();
    }

    @And("the user verifies the My Credits screen of Offers tab for One Credit")
    public void verifyMyCreditsScreenForOneCredit() {
        homePage.verifyMyCreditsScreenForOneCredit();
    }

    @And("user add different address for {string}")
    public void userAddDifferentAddressFor(String store) throws IOException {
        homePage.addDiffAddress(store);

    }


    @And("the user select {string} option and click on apply")
    public void theUserSelectOptionAndClickOnApply(String reason) {
        homePage.userSelectCancelReason(reason);
    }

    @And("user click on AllServices on Fuel page")
    public void userClickOnAllServicesOnFuelPage() throws InterruptedException {
        homePage.userClickOnAllServices();
    }

    @And("user tap address chevron to open order options sheet and click on add address")
    public void userTapAddressChevronToOpenOrderOptionsSheetAndClickOnAddAddress() {
        homePage.openOrderOptionsSheet();
    }

    @And("user validates Enable Location")
    public void userValidatesEnableLocation() {
        homePage.verifyEnableLocation();
    }

    @And("user tap address chevron to open order options sheet and verify add address")
    public void userTapAddressChevronToOpenOrderOptionsSheetAndVerifyAddAddress() {

        homePage.openOrderOptionsSheetandVerifyAddAddress();
    }

    @Then("user select order tab for restaurant")
    public void selectOrderTabForRestaurant() throws IOException {
        homePage.selectOrderTabForRestaurant();

    }

    @And("user navigates to active cart page for restaurant")
    public void navigateToActiveCartScreenForRestaurant() {
        homePage.navigateToActiveCartScreenFor7ElevenRestaurant();
    }

    @And("user navigates to active cart page for 7 now restaurant")
    public void navigateToActiveCartScreenFor7NowRestaurant() {
        homePage.clickOnCartsTab();
    }

    @And("select any store from store locator list")
    public void selectAnyStoreFromStoreLocatorList() {
        homePage.selectanystorefromlist();
    }


    @And("user verifies homepage rewards widget")
    public void userVerifiesHomepageRewardsWidget() {
        homePage.verifyWidgetElement();
    }

    @And("user clicks on homepage rewards widget")
    public void userClicksOnHomepageRewardsWidget() {
        homePage.clickonwidgetElementonhomescreen();
    }

    @And("user verifies Get FREE stuff widget")
    public void userVerifiesGetFREEStuffWidget() {
        homePage.VerifyGetFreeStuffWidget();
    }

    @And("user click on  Get FREE stuff widget")
    public void userClickOnGetFREEStuffWidget() {
        homePage.clickonGetFreeStuff();
    }

    @And("user taps on mobile fuel pay in store location page")
    public void userTapsOnMobileFuelPayInStoreLocationPage() {
        homePage.clickonmobilefuelpay();
    }

    @And("user clicks on first result from mobile fuel pay in store location page")
    public void userClicksOnFirstResultFromMobileFuelPayInStoreLocationPage() {
        homePage.clickfirstresult();
    }

    @And("user verify Regular in fuel prices in store location page")
    public void userVerifyRegularInFuelPricesInStoreLocationPage() {
        homePage.verifyRegularinfuelprice();
    }


    @And("user clicks on first result from search location")
    public void userClicksOnFirstResultFromSearchLocation() {
        homePage.clickfirstfromsearch();
    }

    @And("verify header along with store locator and account menu")
    public void verifyHeaderAlongWithStoreLocatorAndAccountMenu() {
        homePage.verifyHeaderAlongWithStoreLocatorAndAccountMenu();
    }

    @And("then the user clicks on the close button in the map")
    public void thenTheUserClicksOnTheCloseButtonInTheMap() {
        homePage.clickonclose();
    }


    @And("verify yellow subscription banner on header with CTA button")
    public void verifyYellowSubscriptionBannerOnHeaderWithCTAButton() {
        homePage.verifyYellowSubscriptionBannerOnHeaderWithCTAButton();
    }

    @And("verify CTA button try Free for 30days or get started")
    public void verifyCTAButtonTryFreeForDaysOrGetStarted() {
        homePage.verifyCTAButtonTryFreeForDaysOrGetStarted();
    }

    @Then("the user click on the second address")
    public void theUserClickOnTheSecondAddress() {
        homePage.clickonsecondaddress();
    }

    @And("user verify the bottom navbar icons")
    public void userVerifyTheBottomNavbarIcons() {
        homePage.verifyBottomNavbarIcons();
    }

    @And("user verifies the bottom navbar icons for guest user")
    public void userVerifiesTheBottomNavbarIconsForGuestUser() {
        homePage.VerifyTheBottomNavbarIconsForGuestUser();
    }

    @Then("user clicks on Deals & Rewards tab")
    public void userClicksOnDealsRewardsTab() {
        homePage.clickOnDealsRewardsTab();
    }

    @And("user clicks on Scan, Pay, Go tab")
    public void userClicksOnScanPayGoTab() {
        homePage.clicksOnScanPayGoTab();
    }

    @And("user verifies Mobile Checkout page")
    public void userVerifiesMobileCheckoutPage() {
        homePage.verifyMobileCheckoutPage();
    }

    @And("user clicks on Dismiss button")
    public void userClicksOnDismissButton() {
        homePage.clickOnDismissButton();
    }

    @And("user clicks on back button of the Seven Eleven Gold pass page")
    public void userClicksOnBackButtonOfTheElevenGoldPassPage() {
        homePage.clickBackButtonFrom7ElevenGoldPassPage();
    }

    @And("user verify the Location off message under the Home page Headers")
    public void userVerifyTheLocationOffMessageUnderTheHomePageHeaders() {
        homePage.verifyLocationOffMessage();
    }

    @And("user click on back button from {int}-E gold pass")
    public void userClickOnBackButtonFromEGoldPass(int arg0) {
        homePage.clickBackButton();
    }

    @And("the user select any location from from list of store locations")
    public void theUserSelectAnyLocationFromFromListOfStoreLocations() {
        homePage.clickOnStoreList();
    }

    //    @And("the user verify store location details")
//    public void theUserVerifyStoreLocationDetails() {
//        homePage.verifyStoreDetails();
//    }
    @And("the user verify account menu page")
    public void theUserVerifyAccountMenuPage() {
        homePage.verifyAccountMenuPage();
    }

    @And("user verify yellow banner at the bottom of the Home page")
    public void userVerifyYellowBannerAtTheBottomOfTheHomePage() {
        homePage.verifyYellowBannerAtTheBottom();
    }

    @And("user clicks on the yellow bottom banner")
    public void userClicksOnTheYellowBottomBanner() {
        homePage.clickBottomBanner();
    }

    @And("user verify points in seven rewards widget ,equal to 800")
    public void userVerifyPointsInSevenRewardsWidget() {
        homePage.verifypointsinwidget();
    }

    @And("user click on redeem now in widget")
    public void userClickOnRedeemNowInWidget() {
        homePage.clickredeem();
    }

    @And("user verify 7-eleven wallet label")
    public void userVerifyElevenWalletLabel() {

        homePage.verifywalletlabel();
    }

    @And("user verify get 3000 points from widget")
    public void userVerifyGetPointsFromWidget() {
        homePage.verifypoints();
    }

    @And("user click on get 3000 points from widget")
    public void userClickOnGetPointsFromWidget() {
        homePage.clickpoints();
    }

    @And("user click on close in wallet")
    public void userClickOnCloseInWallet() {
        homePage.clickclose();
    }


    @And("the user clicks on back button")
    public void theUserClickOnBackButtonOnAboutUsScreen() {
        homePage.clickBackBtnOnAboutUsScreen();
    }

    @When("user click on 7eleven gold pass banner at bottom for US")
    public void userClickOnElevenGoldPassBannerAtBottomForUS() {
        homePage.userClickOnElevenGoldPassBannerAtBottomForUS();
    }

    @And("verify location denied error message at the above 7-Rewards widget tile")
    public void verifyLocationDeniedErrorMessageAtTheAboveRewardsWidgetTile() {
        homePage.verifyLocationDeniedErrorMessageAtTheAboveRewardsWidgetTile();
    }
//    @And("user clicks on back button of the Seven Eleven Gold pass page")
//    public void userClicksOnBackButtonOfTheElevenGoldPassPage() {
//        homePage.clickBackButtonFrom7ElevenGoldPassPage();
//    }

    @And("user redeems to take points below 500")
    public void userRedeemsToTakePointsBelow() {
        homePage.clickredeemtotakepointsdown();
    }

    @And("user confirms redeem of product")
    public void userConfirmsRedeemOfProduct() {
        homePage.clickconfirm();
    }

    @And("user click on view deals button")
    public void userClickOnViewDealsButton() {
        homePage.clickonviewDeals();
    }

    @And("user enables location")
    public void userEnablesLocation() {
        homePage.enablelocation();
    }


    @And("the user clicks on the back button")
    public void theUserClickOnBackButton() {
        homePage.clicksOnBackButton();
    }

    @And("user verify points in seven rewards widget ,equal to 2000")
    public void userVerifyPointsInSevenRewardsWidgetEqualTo() {
        homePage.verifywidget2000point();
    }

    @And("user verify points in seven rewards widget ,equal to {string}")
    public void userVerifyPointsInSevenRewardsWidgetEqualTo(String points) {
        homePage.verifyPointsIn7ERewardsWidget(points);
    }

    @And("user verify 7-eleven wallet label with {string} for already loaded wallet")
    public void userVerifyElevenWalletLabelWithForAlreadyLoadedWallet(String amount) {
        homePage.VerifyElevenWalletLabelWithForAlreadyLoadedWallet(amount);
    }

    @And("user click on 7-Eleven wallet on homepage")
    public void userClickOn7ElevenWalletOnHomepage() {
        homePage.click7ElevenWallet();
    }

    @And("user verify redeem now button is displayed")
    public void userVerifyRedeemNowButtonIsDisplayed() {
        homePage.verifyRedeemNowBtn();
    }

    @And("verify user is on Redeem tab on Deals & Rewards page")
    public void verifyUserIsOnRedeemTabOnDealsRewardsPage() {
        homePage.verifyRedeemTabAndDealsRewardsPage();
    }

    @And("user verify search-bar and location unavailable text with Enable Location CTA")
    public void userVerifySearchBarAndLocationUnavailableTextWithEnableLocationCTA() {
        homePage.verifySearchBarAndLocationUnavailableTextWithEnableLocationCTA();
    }

    @And("the user click on Cancel button on redeem page")
    public void theUserClickOnCancelButtonOnRedeemPage() {
        homePage.clickCancelonRedeemPage();
    }

    @And("user verify view deals button is displayed")
    public void userVerifyViewDealsButtonIsDisplayed() {
        homePage.verifyViewDealButtonDisplayed();
    }

    @And("verify user is on Deals tab on Deals & Rewards page")
    public void verifyUserIsOnDealsTabOnDealsRewardsPage() {
        homePage.verifyUserIsOnDealsTabAndDealsRewardsPage();
    }

    @Then("the user click on Deals And Rewards")
    public void theUserClickOnDealsAndRewards() {
        homePage.clickOnDealsAndRewards();
    }

    @And("user validates extra fuel Savings")
    public void userValidatesExtraFuelSavings() {
        homePage.validatesextrafuelsaving();
    }

    @And("user redeems to take points below 1000")
    public void userRedeemsToTakePointsBelow1000() throws InterruptedException {
        homePage.userRedeemsToTakePointsBelow1000points();
    }

    @And("user confirms redeem of product for CA")
    public void userConfirmsRedeemOfProductForCA() {
        homePage.redeemProductForCA();
    }

    @And("user verify get 2000 points from widget")
    public void userVerifyGet2000PointsFromWidget() {
        homePage.verify2000points();
    }

    @And("user click on get 2000 points from widget")
    public void userClickOnGet2000PointsFromWidget() {
        homePage.clickOn2000PointsFromWidget();
    }

    @And("then the user clicks on the close button in the map for location off")
    public void thenTheUserClicksOnTheCloseButtonInTheMapForLocationOff() {
        homePage.userClicksOnTheCloseButtonInTheMapForLocationOff();
    }

    @And("user verify sparkle tile")
    public void userVerifySparkleTile() {
        homePage.verifysparkle();
    }

    @And("user click on sparkle tile")
    public void userClickOnSparkleTile() {
        homePage.clicksparkletile();
    }

    @And("user click on back in sparkle tile")
    public void userClickOnBackInSparkleTile() {
        homePage.clickbackinsparkle();
    }

    @And("user verify 1dollar coffee all sizes widget")
    public void userVerifyDollarCoffeeAllSizesWidget() {
        homePage.verifyonedollar();
    }

    @Then("user validate MP only home page have QSR Restaurants")
    public void userValidateMPOnlyHomePageHaveQSRRestaurants() {
        homePage.verifyMPOnlyHomePageHasQSRRestaurants();

    }

    @Then("user validates that Bottom Navigation bar includes Home, Restaurant, Offers and Cart icons")
    public void userValidatesThatBottomNavigationBarIncludesHomeRestaurantOffersAndCartIcons() {
        homePage.userValidatesBottomNavigationBarIcons();
    }

    @Then("user validates that Home page has a search bar with lens icon, placeholder {string}, a list of Popular Searches")
    public void userValidatesThatHomePageHasASearchBarWithLensIconPlaceholderAListOfPopularSearches(String placeholderText) {
        homePage.verifyHomePageSearchBarPopularSearchesAndRecent(placeholderText);
    }

    @Then("user validates QSR Restaurants and Seven eleven store")
    public void userValidatesQSRRestaurantsAndSevenElevenStore() {
        homePage.validatesQSRRestaurantsAndSevenElevenStore();
    }

    @Then("user validates that Bottom Navigation bar includes Home, Seven eleven, Restaurant, Offers and Cart icons")
    public void userValidatesThatBottomNavigationBarIncludesHomeSevenElevenRestaurantOffersAndCartIcons() {
        homePage.userValidatesBottomNavigationBarIncludesHomeSevenElevenRestaurantOffersAndCartIcons();
    }

    @Then("user validate home page Seven eleven store")
    public void userValidateHomePageSevenElevenStore() {
        homePage.validateHomePageSevenElevenStore();
    }

    @Then("user validates that Bottom Navigation bar includes Home seven eleven, Browse, Offers and Orders icons")
    public void userValidatesThatBottomNavigationBarIncludesHomeSevenElevenBrowseOffersAndOrdersIcons() {
        homePage.ValidatesThatBottomNavigationBarIncludesHomeSevenElevenBrowseOffersAndOrdersIcons();
    }

    @And("user click 1dollar coffee all sizes widget")
    public void userClickDollarCoffeeAllSizesWidget() {
        homePage.clickdollarcoffeewidget();
    }

    @And("user click on get 3000 points from widget in guest")
    public void userClickOnGetPointsFromWidgetInGuest() {
        homePage.clickon3000points();
    }

    @And("user change the pickup address new flow to {string}")
    public void userChangePickupAddressNewFlow(String store) throws IOException, InterruptedException {
        address.set(ExcelUtils.getStoreAddress(store));
        zip.set(ExcelUtils.getZip(store));
        pickupStore = store;
        //System.out.println(address);
        homePage.changePickupAddressNewFlow(address.get(), store, zip.get());
        RunTimeData.setData("pickUpAddress", address);
        RunTimeData.setData("pickUpStore", pickupStore);
    }

    @And("verify location unavailable message on store locator screen")
    public void verifyLocationUnavailableMessageOnStoreLocatorScreen() {
        homePage.verifyLocationUnavailableMessageOnStoreLocatorScreen();
    }

    @And("user verify points in seven rewards widget ,greater than {int}")
    public void userVerifyPointsInSevenRewardsWidgetGreaterThan(int pts) {
        homePage.userVerifyPointsInSevenRewardsWidgetGreaterThan(pts);
    }

    @And("user click on redeem now CTA in widget")
    public void userClickOnRedeemNowCTAInWidget() {
        homePage.userClickOnRedeemNowCTAInWidget();
    }

    @And("verify user is on redeem tab on deals and rewards page")
    public void verifyUserIsOnRedeemTabOnDealsAndRewardsPage() {
        homePage.verifyUserIsOnRedeemTabOnDealsAndRewardsPage();
    }

    @And("verify 7-Eleven Wallet label with already loaded wallet amount")
    public void verifyElevenWalletLabelWithAlreadyLoadedWalletAmount() {
        homePage.verifyElevenWalletLabelWithAlreadyLoadedWalletAmount();
    }

    @And("the user click on Start Free Trail")
    public void theUserClickOnStartFreeTrail() {
        homePage.clickOnStartFreeTrail();
    }

    @And("the user click back button from Deals")
    public void theUserClickBackButtonFromDeals() {
        homePage.clickBackBtnFromDealsPage();
    }

    @And("the user close map page")
    public void theUserCloseMapPage() {
        homePage.closeMapPage();
    }

    @And("user click on first collection tile")
    public void userClickOnFirstCollectionTile() {
        homePage.userClickOnFirstCollectionTile();
    }

    @And("user click on second collection tile")
    public void userClickOnSecondCollectionTile() {
        homePage.userClickOnSecondCollectionTile();
    }

    @And("the user scroll up till last feed card on home screen")
    public void theUserScrollUpTillLastFeedCardOnHomeScreen() {
        homePage.scrollUpTillLastCard();

    }

    @And("the user scroll down till top on home screen")
    public void theUserScrollDownTillTopOnHomeScreen() {
        homePage.scrollDownTillFirstCard();
    }

    @And("the user click on start scanning tile")
    public void theUserClickOnStartScanningTile() {
        homePage.clickOnStartScanning();
    }

    @And("user click on get {string} points from widget")
    public void userClickOnGetPointsFromWidget(String pts) {
        homePage.userClickOnGetPointsFromWidget(pts);
    }

    @And("the user verify Mobile Checkout page")
    public void theUserVerifyMobileCheckoutPage() {
        homePage.userVerifyMobileCheckout();
    }


    @And("user click on first collection Tile for CA")
    public void theUserVerifyCollectionTileForCA() {
        homePage.verifyTile1ForCA();
    }

    @And("user click on second collection Tile for CA")
    public void userClickOnSecondCollectionTileForCA() {
        homePage.verifyTile2ForCA();
    }

    @And("the user click on Delivery Deals")
    public void theUserClickOnDeliveryDeals() throws InterruptedException {
        homePage.clickOnDeliveryDeals();
    }

    @And("the user click any item from Delivery Deals")
    public void theUserClickAnyItemFromDeliveryDeals() throws InterruptedException {
        homePage.clickItemFromDeliveryDeals();
    }

    @And("user click on close button in Barcode screen")
    public void userClickOnCloseButtonInBarcodeScreen() {
        homePage.closeBarcodeScreen();
    }

    @And("user validates products are searched with results auto correct")
    public void userValidatesProductsAreSearchedWithResultsAutoCorrect() {
        homePage.productsAreSearchedWithResultsForAutoCorrect();
    }

    @Then("user validate the age restricted products will be shown with tags Limited sale hours for {string}")
    public void userValidateTheAgeRestrictedProductsWillBeShownWithTagsLimitedSaleHoursFor(String item) {
        homePage.validateLimitedSalesHoursTagIsDisplayed(item);

    }

    @And("verify user is on the home page without navigating to orders tab")
    public void verifyUserIsOnTheHomePageWithoutNavigatingToOrdersTab() {
        homePage.VerifyHomePageWithoutNavigatingToOrders();
    }

    @And("user verifies the home page elements")
    public void userVerifiesTheHomePageElements() throws InterruptedException {
        homePage.verifyTheHomePageElements();
    }

    @And("user validates restaurant and convenience is displayed")
    public void userValidatesRestaurantAndConvenienceIsDisplayed() throws InterruptedException {
        homePage.validatesRestaurantAndConvenienceIsDisplayed();
    }

    @And("user update the delivery address for change country {string} {string}")
    public void userUpdateTheDeliveryAddressChangeCountry(String store, String country) throws IOException {
        deliveryAddress = ExcelUtils.getDeliveryAddress(store);
        zip.set(ExcelUtils.getZip(store));
        homePage.updateDeliveryAddressForCountryChange(store, deliveryAddress, zip.get(), country);
    }

    @And("user verifies the address is unified address")
    public void userVerifiesTheAddressIsUnifiedAddress() {
        homePage.verifyUnifiedAddress();
    }

    @And("user verifies categories are scrollable in convenience section")
    public void userVerifiesCategoriesAreScrollableInConvenienceSection() {
        homePage.verifyCategoriesAreScrollableInConvenienceSection();
    }

    @And("user verifies seven-eleven store details on the homepage")
    public void userVerifiesSevenElevenStoreDetailsOnTheHomepage() throws InterruptedException {
        homePage.verifiesSevenElevenStoreDetailsOnTheHomepage();
    }

    @When("the user clicks on User profile for android")
    public void theUserClicksOnUserProfileForAndroid() {
        homePage.navigateToUserProfileforAndroid();
    }

    @And("user swipe restaurants on the 7N homepage")
    public void userSwipeRestaurantsOnThe7NHomepage() {
        homePage.swipeRestaurantsOnThe7NHomepage();
    }

    @Then("verify Essentials Anytime, Anywhere section is displayed")
    public void verifyEssentialsAnytimeAnywhereSectionIsDisplayed() throws InterruptedException {
        homePage.validateEssentialsAnytimeAnyehereText();
    }

    @Then("the user click on back button from New to delivery section")
    public void theUserClickOnBackButtonFromNewToDeliverySection() {
        homePage.clickOnBackButtonFromNewToDelivery();
    }

    @And("verify convenience only page is displayed")
    public void verifyConvenienceOnlyPageIsDisplayed() {
        homePage.verifyConvenienceOnlyPage();

    }

    @And("user verifies the MP homepage")
    public void userVerifiesTheMPHomepage() {
        homePage.validateTheMPHomepage();
    }

    @And("user verify convenience only page")
    public void userVerifyConvenienceOnlyPage() {
        homePage.validateConvenienceHomePage();
    }

    @And("user scroll to {string} section on homepage")
    public void userScrollToFastestNearYouSectionOnHomepage(String sec) throws InterruptedException {
        homePage.scrollToFastestNearYouSectionOnHomepage(sec);
    }

    @And("user verify restaurants logo,name,ETA,distance and offers in the Fastest near you section")
    public void userVerifyRestaurantsLogoNameETADistanceAndOffersInTheFastestNearYouSection() {
        homePage.verifyRestaurantsLogoNameETADistanceAndOffersInTheFastestNearYouSection();
    }

//    @And("user click on restaurant from the Fastest near you section and verify restaurant offer")
//    public void userClickOnRestaurantFromTheFastestNearYouSection() {
//        homePage.clickOnRestaurantFromTheFastestNearYouSectionAndVerifyRestaurantOffer();
//    }

    @And("user click on try something new")
    public void userClickOnTrySomethingNew() {
        homePage.clickontrysomethingnew();
    }


    @And("user swipe horizontally in fastest near you section")
    public void userSwipeHorizontallyInFastestNearYouSection() {
        homePage.swipeHorizontallyFastestNearYouSection();
    }

    @And("user verify feedback popup is not visible on order details screen")
    public void userVerifyFeedbackPopupIsNotVisibleOnOrderDetailsScreen() {
        homePage.feedbackPopupIsNotDisplayedOnOrderDetailsScreen();
    }

    @Then("the user navigate to New to Delivery page")
    public void theUserNavigateToNewToDeliveryPage() {
        homePage.clickOnNewToDelivery();
    }


    @And("user checks for app")
    public void userChecksForApp() {
        homePage.checkapp();
    }

    @And("user checks for app{int}")
    public void userChecksForApp2() {
        homePage.checkapp2();
    }

    @And("user validate promotion tag {string}")
    public void userValidatePromotionTag(String deal) {
        homePage.validatepromotion2(deal);
    }

    @And("dynamic categories appear after Fastest near you in home page")
    public void dynamicCategoriesAppearAfterFastestNearYouInHomePage() throws InterruptedException {
        homePage.dynamicCategoriesAfterFasterNearYou();
    }

    @And("the user taps on Restaurants tab visible")
    public void theUserTapsOnRestaurantsTabVisible() {
        homePage.tapsRestaurantVisibleTab();
    }

    @And("the user counts dynamic categories on home page for normal address")
    public void DynamicCategoriesHomePageNormalAddress() {
        homePage.DynamicCategoriesCountNormalAddress();
    }

    @And("the user counts dynamic categories on home page for MP address")
    public void DynamicCategoriesHomePageMPAddress() {
        homePage.DynamicCategoriesCountMPAddress();
    }

    @And("user verify restaurants ETA,distance in the Restaurant page and clicks")
    public void userVerifyRestaurantsLogoNameETADistanceAndOffersInTheRestaurantPage() throws InterruptedException {
        homePage.verifyRestaurantsETADistanceInRestaurantPage();
    }

    @And("user verify restaurants ETA and distance in the Home page")
    public void userVerifyRestaurantsLogoNameETADistanceAndOffersInTheHomePage() throws InterruptedException {
        homePage.verifyRestaurantsETADistanceInHomePage();
    }

    @And("user validate dynamic search suggestion on search bar")
    public void userValidateDynamicSearchSuggestion() throws InterruptedException {
        homePage.validateDynamicSearchSuggestions();
    }

    @And("user validate dynamic search suggestion stopped on search bar")
    public void userValidateDynamicSearchSuggestionStoppedOnSearchBar() throws InterruptedException {
        homePage.hasRotationStoppedOnSearch();
    }

    @And("Search 7-Eleven is displayed in the search bar")
    public void searchElevenIsDisplayedInTheSearchBar() {
        homePage.Search7ElevenDisplayedOnSearch();
    }

    @And("user swipe horizontally in dynamic categories")
    public void userSwipeHorizontallyInDynamicCategories() {
        homePage.swipeHorizontallyInDynamicCategory();
    }

    @And("user clicks on view all in Dynamic Category and views all restaurants")
    public void userClicksOnViewAllInDynamicCategoryAndViewsAllResturants() {
        homePage.clicksViewAllAndViewsAllRestaurantsInDynamicCategory();
    }

    @And("user navigate to Cart Page")
    public void UserNavigateToCarPage() {
        homePage.userNavigateToCart();
    }

    @And("change the time to non restricted hours")
    public void changeTheTimezoneToNonRestrictedHours() {
        homePage.changeTimeToNRHours();
    }

    @And("change the time to restricted hours")
    public void changeTheTimezoneToRestrictedHours() {
        homePage.changeTimeToRHours();
    }

    @And("the user navigate to Cart Page from view cart and active cart")
    public void theUserNavigateToCartPage() {
        homePage.userNavigateToCartPagefromviewandactivecart();
    }

    @And("user verifies limited sale tag on beer and seltzer section")
    public void userVerifiesLimitedSaleTagOnBeerAndSeltzerSection() {
        homePage.verifyLimitedSaleTagOnBeerAndSeltzerSection();
    }

    @And("user validates landing on {string} tab by default when wallet is disabled or not enabled yet")
    public void userValidatesLandingOnTabByDefaultWhenWalletIsDisabled(String tabname) {
        homePage.validateScanOnlyDisplayedByDefault(tabname);

    }

    @And("user validates yellow banner as wallet is disabled for security purposes")
    public void userValidatesYellowBannerAsWalletIsDisabledForSecurityPurposes() {
        homePage.validateWalletDisabledYellowBanner();
    }

    @And("user validates {string} text inside the wallet as wallet is disabled")
    public void userValidatesTextInsideTheWalletAsWalletIsDisabled(String disabled) {
        homePage.validateWalletDisabledInsideWallet(disabled);

    }

    @And("user validates landing on {string} tab by default when wallet is created for the account")
    public void userValidatesLandingOnTabByDefaultWhenWalletIsCreatedForTheAccount(String tabname) {
        homePage.validateScanAndPayTabwhenWalletCreated(tabname);

    }

    @And("user validate close button on top of barcode page")
    public void userValidateCloseButtonOnTopOfBarcodePage() {
        homePage.validateCloseButtonOnBarcodePage();
    }

    @And("user clicks on close button of barcode page")
    public void userClicksOnCloseButtonOfBarcodePage() {
        homePage.clickOnCloseButtonBarcodePage();
    }

    @And("user validates presence of wallet below the points with {string} amount")
    public void userValidatesPresenceOfWalletBelowThePoints(String walletamount) {
        homePage.validatePresenceOfWalletBelowPoints(walletamount);

    }

    @And("user click on wallet and navigate to manage wallet screen")
    public void userClickOnWalletAndNavigateToManageWalletScreen() {
        homePage.clickOnWalletAndNavigateToManageWallet();
    }

    @And("user click on auto reload in manage wallet screen")
    public void userClickOnAutoReloadInManageWalletScreen() {
        homePage.clickOnAutoReload();
    }

    @And("user try to click on {string} button and validate unable to navigate to {string} tab")
    public void userTryToClickOnButtonAndValidateUnableToNavigateToTab(String tabName, String tabNames) {
    }

    @And("user checks for tobacco in the category list")
    public void userChecksForTobaccoInTheCategoryList() {
        homePage.verifytobaccoincatlist();
    }

    @And("verify dynamic terms are not repeated in one cycle")
    public void verifyDynamicTermsAreNotRepeatedInOneCycle() throws InterruptedException {
        homePage.dynamicSearchTermsAreNotRepeatedInOneCycle();
    }

    @And("the user verifies restaurant logo is visible")
    public void theUserVerifiesRestaurantLogoIsVisible() {
        homePage.verifiesRestaurantLogoIsVisible();
    }

    @And("user verfies whether the current location is entered or not")
    public void userVerfiesWhetherTheCurrentLocationIsEnteredOrNot() {
        homePage.VerfiesWhetherTheCurrentLocationIsEnteredOrNot();
    }

    @And("user clicks on clear search")
    public void userClicksOnClearSearch() {
        homePage.ClicksOnClearSearch();
    }
    @And("user click on {string} button")
    public void userClickOnButton(String tabname) {
        homePage.clickOnScanAndPay(tabname);

    }

    @And("user click on points card in Barcode screen")
    public void userClickOnPointsCardInBarcodeScreen() {
        homePage.clickOnPointsBarcodeScreen();
    }

    @And("user verifies yellow banner wallet not supported at this location")
    public void userVerifiesYellowBannerElevenNotSupportedAtThisLocation() {
        homePage.verifyYellowBannerWalletNotSupports();

    }

    @And("user click on add to google wallet")
    public void userClickOnAddToGoogleWallet() {
        homePage.clickOnAddToGoogleWallet();
    }

    @And("user click on barcode floating screen in homescreen")
    public void userClickOnBarcodeFloatingScreenInHomescreen() {
        homePage.clickOnBarcodeFloating();

    }

    @And("user verifies welcome to us as a canada user")
    public void userVerifiesWelcomeToUsAsACanadaUser() {
        homePage.verifyWelcomeToUsBanner();
    }

    @And("user click on {string} and ensure navigates to loyalty card page")
    public void userClickOnAndEnsureNavigatesToLoyaltyCardPage(String applewallet) {
        homePage.addToAppleWalletAndVerifyLoyaltyPage();
    }

    @And("user click on {string} button in apple wallet")
    public void userClickOnButtonInAppleWallet(String add) {
        homePage.clickOnAddButtonAppleWallet();
    }

    @And("user scroll store details into expanded mode for iOS")
    public void userScrollStoreDetailsIntoExpandedModeForIOS() {
        homePage.userScrollStoreDetailsIntoExpandedModeForIOS();
    }

    @And("click on enable location on store locator and close")
    public void clickOnEnableLocationOnStoreLocatorAndClose() {
        homePage.clickOnEnableLocationOnStoreLocatorAndClose();
    }

    @And("taps on use my location options and close")
    public void tapsOnUseMyLocationOptionsAndClose() {
        homePage.tapsOnUseMyLocationOptionsAndClose();
    }

    @And("then the user clicks on the back button in the store location details")
    public void thenTheUserClicksOnTheBackButtonInTheStoreLocationDetails() {
        homePage.thenTheUserClicksOnTheBackButtonInTheStoreLocationDetails();
    }

    @And("verify {string} size of bottom sheet on store locator screen of store list view")
    public void verifySizeOfBottomSheetOnStoreLocatorScreenOfStoreListView(String size) {
        homePage.verifySizeOfBottomSheetOnStoreLocatorScreenOfStoreListView(size);
    }

    @And("verify scrolling Functionality for Collection tiles")
    public void verifyScrollingFunctionalityForCollectionTiles() {
        homePage.verifyScrollingFunctionalityForCollectionTiles();
    }

    @And("validate first hero Tile for CA")
    public void validateFirstHeroTileForCA() {
        homePage.validateFirstHeroTileForCA();
    }

    @And("validate second hero Tile for CA")
    public void validateSecondHeroTileForCA() {
        homePage.validateSecondHeroTileForCA();
    }


    @And("user change the device time for limited sale hour tag")
    public void userChangeTheDeviceTimeForLimitedSaleHourTag() {
        homePage.ChangeTheDeviceTimeForLimitedSaleHourTag();
    }

//    @And("user redeems to take points below {int}_{int}")
//    public void userRedeemsToTakePointsBelow_(int arg0, int arg1) {
//        homePage.clickredeemtotakepointsdown2();
//    }
    @And("user verify bentobox feed items")
    public void userVerifyBentoboxFeedItems() throws InterruptedException {
        homePage.verifyBentoBoxFeedItems();
    }

    @And("user validates horizontal swiping of Bentobox")
    public void userValidatesHorizontalSwipingOfBentobox() {
        homePage.validateHorizontalSwipingOfBentobox();
    }

    @And("user verify Scroll functionality for homescreen")
    public void userVerifyScrollFunctionalityForHomescreen() {
        homePage.verifyScrollFunctionalityForHomescreen();
    }

    @And("user clicks on sparkle pass")
    public void userClicksOnSparklePass() {
        homePage.clicksOnSparklePass();
    }

    @And("user verifies that user is on New Sparkle Pass page with Try Free for 30 days CTA")
    public void userVerifiesThatUserIsOnNewSparklePassPageWithTryFreeForDaysCTA() {
        homePage.verifyThatUserIsOnNewSparklePassPageWithTryFreeForDaysCTA();
    }

    @And("user clicks on Scan, Pay, Go tile")
    public void userClicksOnScanPayGoTile() {
        homePage.clicksOnScanPayGoTile();
    }

    @And("user verifies collection tiles on the homescreen")
    public void userVerifiesCollectionTilesOnTheHomescreen() {
        homePage.verifyCollectionTilesOnTheHomescreen();
    }

    @Then("user verifies scan,sip and score tile")
    public void userVerifiesScanSipAndScoreTile() {
        homePage.verifyScanSipAndScoreTile();
    }

    @And("user verifies all the CTA buttons")
    public void userVerifiesAllTheCTAButtons() {
        homePage.verifyAllTheCTAButtons();
    }

    @And("the user clicks on back button on Help Screen")
    public void theUserClickOnBackButtonOnHelpScreen() {
        homePage.clickBackBtnOnHelpScreen();
    }

    @And("user confirms redeem of product on Deals and rewards")
    public void clickConfirmOnDealsAndRewardPopup(){
        homePage.clickConfirmOnDealsAndRewardPopup();
    }

    @And("user redeems second product to take points below {int}")
    public void userRedeemsSecondProductToTakePointsBelow(int arg0) {
        homePage.redeemSecondProductCA();
    }

    @And("user verify 7-eleven wallet label with for already loaded wallet amount")
    public void userVerify7ElevenWalletLabelWithForAlreadyLoadedWalletAmount() {
        homePage.verify7ElevenWalletLabelWithForLoadedAmount();
    }

    @And("user click on {string} CTA in welcome to Us as a Canada user page")
    public void userClickOnChangeCTAInWelcomeToUsAsACanadaUserPage(String name) {
        homePage.clickOnChangeCountryAndNavigateToZipCode(name);
    }

    @And("user click on {string} in welcome to us as a canada user page")
    public void userClickOnInWelcomeToUsAsACanadaUserPage(String cancelCTA ) {
       // homePage.clickOnCancelAndBackToHomePage(cancelCTA);
    }

    @And("user click on {string} in welcome to Canada as a user user page")
    public void userClickOnInWelcomeToCanadaAsAUserUserPage(String cancel) {
        homePage.welcomeToCanadaCancel(cancel);
    }

    @And("user click on {string} CTA in welcome to Canada as a user page")
    public void userClickOnCTAInWelcomeToCanadaAsAUserPage(String name) {
        homePage.welcomeToCanadaChangeCountry(name);
    }

    @And("user verifies welcome to canada  as a us user")
    public void userVerifiesWelcomeToCanadaAsAUsUser() {
        homePage.welcomeToCanadaAsUs();
    }

    @And("user adds the {string} delivery address in the 7NOW channel within the 7‑Eleven app")
    public void userAddsTheDeliveryAddressInThe7NOWChannelWithinThe7ElevenApp(String storeID) throws IOException {
        Assert.assertTrue(homePage.addAddressFor7NowWithin7ElevenApp(storeID));
        Reporter.writeLog("Delivery address added successfully");
    }

    @And("user verifies {string} screen is displayed")
    public void userVerifiesScreenIsDisplayed(String fuelRating) {
        homePage.verifyRateMobileFuel();

    }

    @And("user select {string} as rating for fuel transaction")
    public void userSelectAsRatingForFuelTransaction(String stars) {
        homePage.validateRatingPageForStarsGiven(stars);
    }

    @And("user click on {string} and verify user navigated to Fuel page")
    public void userClickOnAndVerifyUserNavigatedToFuelPage(String sendfeedback) {
        homePage.sendFeedbackAndNavigateToFuelHub();

    }

    @And("user search for {string} delivery address in Order option page")
    public void userSearchForDeliveryAddressInOrderOptionPage(String store) throws IOException {
        deliveryAddress = ExcelUtils.getDeliveryAddress(store);
        homePage.userSearchForDeliveryAddressInOrderOptionPage(store,deliveryAddress);
        RunTimeData.setData("deliveryAddress", deliveryAddress);
    }

    @And("the user tap address chevron for pickup address")
    public void theUserTapAddressChevronForPickupAddress() {
        homePage.tapOnAddressFromHomePage();
        homePage.tapOnPickUpFromOrderOptionScreen();
    }

    @And("user search for pickup store {string} address")
    public void userSearchForPickupStoreAddress(String store) throws IOException {
        address.set(ExcelUtils.getStoreAddress(store));
        zip.set(ExcelUtils.getZip(store));
        pickupStore = store;
        //System.out.println(address);
        homePage.searchPickupAddress(address.get(), store, zip.get());
        RunTimeData.setData("pickUpAddress", address.get());
        RunTimeData.setData("pickUpStore", pickupStore);
    }

    @And("user validate current address for {string} from address suggestions")
    public void userValidateCurrentAddressForFromAddressSuggestions(String addressType) {
       homePage.userValidateCurrentAddressForFromAddressSuggestions(addressType);
    }

    @Then("user change country to {string} {string} for pickup")
    public void userChangeCountryToForPickup(String deliveryAddress, String store) throws IOException {
        zip.set(ExcelUtils.getZip(store));
       homePage.userChangeCountryToForPickup(store, deliveryAddress, zip.get());
    }

    @And("user taps on use my location for pickup address")
    public void userTapsOnUseMyLocationForPickupAddress() {
        homePage.tapOnAddressFromHomePage();
        homePage.tapOnPickUpFromOrderOptionScreen();
        homePage.ClickOnUseMyLocationForPickup();
    }

    @And("user enter value {string} in building type")
    public void userEnterValueInBuildingType(String value) {
      homePage.userEnterValueInBuildingType(value);
    }


    @And("the user clicks left arrow in 7Now search results screen")
    public void theUserClicksLeftArrowIn7NowSearchResultsScreen() {
        homePage.clickLeftArrowInSearchResults();
        Reporter.writeLog("Clicked left arrow in 7Now search results screen");
    }

    @And("user click on Sweep stake Hero tile from homescreen")
    public void userClickOnSweepStakeHeroTile() {
        homePage.userClickOnSweepStakeHeroTile();
    }

    @And("user changed the location")
    public void userChangedTheLocation() {
        homePage.userChangedLocation();
    }

    @And("user search for product {string} in 7eleven app")
    public void userSearchForIn7eleven(String productName) {
        homePage.searchProductIn7Eleven(productName);
    }

}


