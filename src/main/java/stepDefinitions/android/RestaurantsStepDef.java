package stepDefinitions.android;

import base.CommonActions;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.bson.Document;
import pageObjects.PageManager;
import pageObjects.RestaurantsPage;
import utils.MongoDBManager;
import utils.Reporter;
import utils.RunTimeData;

import java.io.IOException;
import java.util.Map;

import static utils.WaitUtils.waitForSeconds;

public class RestaurantsStepDef {

    PageManager pages = PageManager.getInstance();
    static final ThreadLocal<String> address = new ThreadLocal<>();
    static final ThreadLocal<String> zip = new ThreadLocal<>();
    private Map<String, String> testData;
    public CommonActions commonActions;
    RestaurantsPage restaurantsPage = pages.getRestaurantsPage();


    @And("the user taps on {string}")
    public void userScrollAndTapsOnNames(String name) throws InterruptedException, IOException {
        restaurantsPage.userScrollAndTapsOnNames(name);
    }

    @And("the user add {int} {string} products from restaurant product list page")
    public void theUserAddMultipleProductFromPLP(int count, String product) throws InterruptedException {
        restaurantsPage.theUserAddMultipleProductFromRestaurantProductListPage(count, product);
    }

    @And("the user add {int} {string} products from restaurant product detail page")
    public void theUserAddMultipleProductFromPDP(int count, String product) throws InterruptedException, IOException {
        restaurantsPage.theUserAddMultipleProductFromRestaurantProductDetailPage(count, product);
    }

    @When("user select item with modifiers")
    public void userSelectItemWithModifiers() throws InterruptedException {
        restaurantsPage.tapOnItemSelectionWithModifiers();
    }

    @Then("verify Restaurants not available for pickup message")
    public void verifyRestaurantsNotAvailableForPickupMessage() {
        restaurantsPage.verifyRestaurantsNotAvailableForPickupMessage();
    }

    @And("user taps on back arrow button")
    public void userTapsOnBackArrowButton() {

        restaurantsPage.clickOnBackArrowFromRestaurantPage();
    }

    @And("user search for closed restaurant {string} and verify next open time display")
    public void userSearchForClosedRestaurantAndVerifyNextOpenTimeDisplay(String product) throws InterruptedException {
        restaurantsPage.searchClosedRestaurantAndVerifyNextOpenTimeDisplay(product);
    }

    @And("verify banner message for closed restaurant in restaurant page")
    public void verifyBannerMessageForClosedRestaurantInRestaurantPage() {
        restaurantsPage.bannerMessageForClosedRestaurantInRestaurantPage();
    }

    @And("click on back arrow from restaurant page")
    public void clickOnBackArrowFromRestaurantPage() {
        restaurantsPage.clickBackArrowInRestaurantPage();
    }

    @And("user verifies Restaurant currently Closed in Restaurant page")
    public void userVerifiesRestaurantCurrentlyClosed() {
        restaurantsPage.verifyRestaurantClosed();
    }

    @Then("user taps on Restaurants icon in footer navigation bar for placing restaurant order")
    public void userTapsOnRestaurantsIconInFooterNavigationBarForPlacingRestaurantOrder() {
        restaurantsPage.clicksOnRestaurantIcon();
    }

    @And("user selects resulted restaurant that matches search")
    public void userSelectsResultedRestaurantMatchingSearch() {
        restaurantsPage.selectSearchedRestaurant();
    }

    @Then("verify user is on the restaurant menu listing page")
    public void verifyUserIsOnTheRestaurantMenuListingPage() {
        restaurantsPage.verifyRestaurantMenuListingPageDisplay();
    }

    @And("user clicks on back button of selected restaurant page")
    public void userClicksOnBackButtonOfSelectedRestaurantPage() {
        restaurantsPage.clickOnBackArrowFromRestaurantPage();
    }


    @And("user delete the cart of middle positioned restaurant in active cart page")
    public void userDeleteTheMiddleOfTheItemInRestarantCartSection() {

        restaurantsPage.deleteMiddlePositionedRestActiveCart();
    }


    @And("user searches for food item without modifiers of type {string} inside selected restaurant")
    public void userSearchesForFoodItemOfTypeInsideSelectedRestaurant(String foodItemOfType) {
        restaurantsPage.searchForRestaurantFoodItem(foodItemOfType);
    }


    @And("user navigates to Restaurants page from selected restaurant")
    public void userNavigatesBackToRestaurantsPageFromSelectedRestaurant() {
        restaurantsPage.backToRestaurantPageFromSelRestrt();
    }

    @And("user navigates to Active cart page after modifying items in first selected restaurant")
    public void userNavigatesToActiveCartPageAfterModifyingItemsInFirstSelectedRestaurant() {
        restaurantsPage.goTOActiveCartScreen();
    }

    @And("verify banner message for out of delivery range restaurant in active cart screen")
    public void verifyBannerMessageForOutOfDeliveryRangeRestaurantActiveCart() {
        restaurantsPage.bannerMessageForOutOfDeliveryRangeRestaurantActiveCart();
    }

    @And("verify banner message for out of delivery range restaurant in restaurant listing page")
    public void verifyBannerMessageForOutOfDeliveryRangeRestaurantInRestaurantListingPage() {
        restaurantsPage.bannerMessageForOutOfDeliveryRangeRestaurantInRestaurantListingPage();
    }

    @And("user select category {string} under {string} Restaurant")
    public void userSelectCategory(String category, String restaurentName) {
        restaurantsPage.selectProductCategory(category, restaurentName);
    }

    @When("user add {int} {string} product without modifier using plus icon")
    public void userAddProductWithoutModifierUsingPlusIcon(int count, String itemName) {
        restaurantsPage.clickPlusIconToSelectAnItem(count, itemName);
    }

    @And("verify details on restaurant menu listing screen for {string}")
    public void verifyDetailsOnRestaurantMenuListingScreenFor(String restaurantName) {
        restaurantsPage.verifyDetailsOnRestaurantMenuListingScreen(restaurantName);
    }


    @And("user verifies restaurant details in DB for {string} and {string}")
    public void userVerifiesRestaurantDetailsInDB(String agrregatorID, String aggregatorType) {
        MongoDBManager.connectToDatabaseForRestuarent("7MarketPlace");
        Document order = MongoDBManager.findDocument("merchant_stores", "storeId", agrregatorID);
        String aggregatorName = order.getString("aggregator");

        if (aggregatorName != null && aggregatorName.toLowerCase().contains(aggregatorType.toLowerCase())) {
            Reporter.writeLog("Aggregator present in the DB is : " + aggregatorName);
        } else {
            throw new AssertionError("Aggregator name does not contain" + aggregatorType + " Actual value: " + aggregatorName);
        }

    }

    @And("the user click up arrow of {string}")
    public void theUserClickUpArrowOfOrderDetails(String name) {
        restaurantsPage.clickUpArrowOfOrderDetails(name);
    }

    @And("the user click down arrow of {string}")
    public void theUserClickDownArrowOfOrderDetails(String name) {
        restaurantsPage.clickDownArrowOfOrderDetails(name);
    }

    @And("user clicks on Add Items Now to bundle the order")
    public void addMoreItemsToBundleTheOrder() {
        restaurantsPage.addMoreItems();
    }

    @And("user clicks on bundle button in cart screen")
    public void bundleOrder() {
        restaurantsPage.bundeleBtn();
    }


    @And("Verify that user is not seeing any Any Items Now option to Bundle")
    public void anyItemsNowButtonValidation() {

        restaurantsPage.anyItemsNowButton();
    }


    @And("user validates checkout screen for delivery address {string}")
    public void userValidatesCheckoutScreenForDeliveryAddress(String deliveryAddress) {
        restaurantsPage.validateCheckoutForDeliveryAddress(deliveryAddress);
    }

    @Then("user select restaurant {string} subcategory")
    public void userSelectRestaurantSubcategory(String subcategory) {
        waitForSeconds(5);
        restaurantsPage.clickOnRestaurantSubcategoryCategory(subcategory);
    }

    @And("the user taps on restaurant {string}")
    public void userScrollAndSelectRestaurant(String name) throws InterruptedException, IOException {
        RunTimeData.setData("Restaurant_Name",name);
        restaurantsPage.userScrollAndSelectRestaurant(name);
    }

    @And("the user taps on restaurant name {string}")
    public void userTapsOnRestaurantName(String name) throws InterruptedException, IOException {
        RunTimeData.setData("Restaurant_Name",name);
        restaurantsPage.tapOnRestaurantName(name);
    }

    @And("verify that user validates message on bundle cart")
    public void bundleCartMessageValidation(){
        restaurantsPage.messageValidationBundle();
    }
    @And("user clicks on got it button")
    public void bundleCartGotItBtn(){
        restaurantsPage.clickonGotItBtn();
    }

    @And("the user selects restaurant {string}")
    public void theUserSelectsRestaurant(String restaurantName) throws InterruptedException, IOException {
        restaurantsPage.selectRestaurant(restaurantName);
    }

    @And("user add product {string} with modifiers")
    public void theUserAddProductWithModifiers(String product) throws InterruptedException, IOException {
        restaurantsPage.addProductWithModifiers(product);
    }

    @And("user taps on search bar within Restaurant")
    public void userTapsOnSearchBarWithinRestaurant() throws InterruptedException, IOException {
        restaurantsPage.userTapsOnSearchBarWithinRestaurant();
    }

    @And("user click on search bar in restaurant page")
    public void userClickOnSearchBarInRestaurantPage() {
        restaurantsPage.clickOnSearch();
    }

    @And("user verifies order status bar for both restaurant and store cart")
    public void validateOrderStatusBarBothStoreAndCart(){
        restaurantsPage.orderStatusBarValidation();
    }

    @And("user validate details for restaurant in Cart screen {string}")
    public void validateRestaurantCartDetails(String restaurantName) {
        restaurantsPage.validateRestaurantCart(restaurantName);
    }
    @And("user add product {string} with {string} modifiers for restaurant")
    public void theUserAddProductWithModifiersForRestaurant(String product , String modifier) throws InterruptedException, IOException {
        restaurantsPage.addProductWithModifiersForRestaurant(product,modifier);
    }

    @And("user clicks on bundle button in cart screen after updating product quantity")
    public void userClicksOnBundleButtonInCartScreenAfterUpdatingProductQuantity() {
        restaurantsPage.bundeleBtnAfterIncreasingProductQty();
    }

    @And("user add any {int} convenience items in selected restaurant page navigating to end of category page")
    public void userAddAnyConvenienceItemInSelectedRestaurantPageNavigatingToEndOfCategoryPage(int noOfProducts) {
        restaurantsPage.add711ItemsInRestaurantPageForBundle(noOfProducts);

    }

    @Then("user select restaurant {string} subcategory if banner available")
    public void clickOnRestaurantSubcategoryCategoryWithbanner(String subcategory) {
        waitForSeconds(10);
        restaurantsPage.clickOnRestaurantSubcategoryCategoryWithbanner(subcategory);
    }

    @And("user taps on Add Items for bundle the order")
    public void tapsOnAddItemsToBundleTheOrder() {
        restaurantsPage.tapOnAddMoreItemFromCart();
    }

    @And("the user tap on restaurant again")
    public void theUserTapOnRestaurantAgain() {
        // Write code here that turns the phrase above into concrete actions
        restaurantsPage.clickRestaurantAgain();
    }

    @And("user verify bundle validation")
    public void verifyBundleValidation() {
        restaurantsPage.bundleValidationForClosedRestaurant();
    }

    @Then("user select restaurant {string} subcategory if banner not available")
    public void clickOnRestaurantSubcategoryCategoryWithouBanner(String subcategory) {
        restaurantsPage.clickOnRestaurantSubcategoryCategoryWithoutBanner(subcategory);

    }
    @And("the user search and taps on closed restaurant {string}")
    public void userSearchAndSelectClosedRestaurants(String name) throws InterruptedException, IOException {
        RunTimeData.setData("Restaurant_Name",name);
        restaurantsPage.userSearchAndSelectClosedRestaurant(name);
    }

    @And("user taps on screen to close popup")
    public void tapAnyPartOfTheScreenRandomlyToClosePopup() {
        restaurantsPage.tapAnyPartOfTheScreenRandomlyToClosePopup();
    }
    @And("user clicks on burger food button")
    public void userClicksOnBurgerFoodButton() {
        restaurantsPage.clicksOnBurgerFoodButton();
    }

    @Then("verify sorting order of restaurants")
    public void verifySortingOrderOfRestaurants() {
        restaurantsPage.verifySortingOrderOfRestaurants();
    }
    @And("user verifies restaurant is currently closed and also verifies the opening time")
    public void userVerifiesRestaurantIsCurrentlyClosedAndAlsoVerifiesTheOpeningTime() throws InterruptedException {
            restaurantsPage.verifiesRestaurantIsCurrentlyClosedAndAlsoVerifiesTheOpeningTime();

    }

    @Then("verify New Delivery section is displayed")
    public void verifyNewDeliverySectionIsDisplayed() {
        restaurantsPage.verifyNewDeliverySection();
    }
    @And("verify {string} restaurant is available in search result")
    public void verifyRestaurantIsAvailableInSerachResult(String restaurantName) {
        restaurantsPage.verifyRestaurentIsAvailableInSearchResult(restaurantName);
    }

    @And("user verify category list on the top in restaurant tap")
    public void userVerifyCategoryListOnTheTopInRestaurantTap() {
        restaurantsPage.verifycategorylist();
    }

    @And("user verify restaurant card")
    public void userVerifyRestaurantCard() {
        restaurantsPage.verifyrestaurantcard();
    }

    @And("user verify restaurant card details {string} , {string} , {string}")
    public void userVerifyRestaurantCardDetails(String image, String name, String offer) {
        restaurantsPage.verifyrestaurantcardDetails(image , name , offer );
    }

    @And("user verify time next day for restaurant {string}")
    public void userVerifyTimeNextDayForRestaurant(String time) {
       restaurantsPage.verifynexttime(time);
    }



    @Then("user verifies swipe functionality for restaurant categories")
    public void userVerifiesSwipeFunctionalityForRestaurantCategories() {
        restaurantsPage.verifiesSwipeFunctionalityForRestaurantCategories();
    }

    @And("user verify scroll function for restaurants on restaurant landing page")
    public void userVerifyScrollFunctionForRestaurantsOnRestaurantLandingPage() {
        restaurantsPage.verifyScrollFunctionForRestaurantsOnRestaurantLandingPage();
    }


    @Then("the user click on all restaurant")
    public void theUserClickOnAllRestaurant() {
        restaurantsPage.clickOnOtherRestaurant();
    }

    @And("user validates {string} is present in {string} screen")
    public void userValidatesScreen(String name, String title) {
        restaurantsPage.validateScreen(name,title);
    }

    @And("user taps on {string} item present in {string} screen")
    public void userTapsOnItemPresentInTheScreen(String name, String title) {
        restaurantsPage.tapOnItemPresentInTheScreen(name,title);
    }

    @And("user taps on {string} item present in {string} screen if exists")
    public void userTapsOnItemPresentInTheScreenIfExists(String name, String title) {
        restaurantsPage.tapOnItemPresentInTheScreenIfExists(name,title);
    }

    @And("user clicks on product {string} added")

    @And("verify details on restaurant menu listing screen")
    public void verifyDetailsOnRestaurantMenuListingScreen() {
        restaurantsPage.validateDetailsOnRestaurantMenuPage();
    }

    @And("user verify Restaurant carousel on the homepage")
    public void userVerifyRestaurantCarouselOnTheHomepage() {
        restaurantsPage.verifyRestaurantCarouselOnTheHomepage();
    }

    @And("user verify Restaurants are having distance and delivery ETA on the homepage")
    public void userVerifyRestaurantsAreHavingDistanceAndDeliveryETAOnTheHomepage() {
        restaurantsPage.verifyRestaurantsAreHavingDistanceAndDeliveryETAOnTheHomepage();
    }

    @And("user taps on arrow beside restaurant name")
    public void userTapsOnArrowBesideRestaurantName() {
       restaurantsPage.clickarrowbesideres();
    }

    @And("back arrow is clicked")
    public void backArrowIsClicked() {
        restaurantsPage.clickback();
    }
    @And("user clicks on product {string}")
    public void userClicksOnProduct(String prodName) {
        restaurantsPage.clickOnProductToViewPDP(prodName);
    }

    @And("user clicks on edit icon in pdp of restaurant item {string}")
    public void userClicksOnEditIconInPdpOfRestaurantItem(String prodName1) {
        restaurantsPage.clicksOnEditIconInPdpOfRestaurantItem(prodName1);
    }

    @Then("user verifies name, image, description and modifiers for product {string} and for modifier {string}")
    public void userVerifyImageOfItemNameDescriptionAndModifiersFor(String prodName, String modifierName) {
        restaurantsPage.verifyImageOfItemNameDescriptionAndModifiersFor(prodName, modifierName);
    }



    @And("user click on back button of new to delivery")
    public void userClickOnBackButtonOfNewToDelivery() {
        restaurantsPage.newToDeliveryBack();
    }



    @And("user scroll till closed restraurant {string}")
    public void userScrollTillClosedRestraurant(String store) throws InterruptedException {
       restaurantsPage.verifyclosed(store);
    }

//    @Then("the user click on got it for bundle")
//    public void clickOnGotIt() {
//        restaurantsPage.clickOnGotItForBundle();
//
//    }

    @And("user click on restaurant from the Fastest near you section")
    public void userClickOnRestaurantFromTheFastestNearYouSection() {
        restaurantsPage.clickOnRestaurantOnFastestNearYouSection();
    }

    @Then("verify Ranking-Sorting order of restaurants")
    public void verifyRankingSortingOrderOfRestaurants() {
        restaurantsPage.validateRankingSortingOrderOfRestaurants();
    }

    @And("user add item to cart")
    public void userAddItemToCart() {
        restaurantsPage.userAddItemToCart();
    }

    @And("user click on bundle button when available")
    public void userClickOnBundleButtonWhenAvailable() {
        restaurantsPage.userClickOnBundleButtonWhenAvailable();
    }

    @And("user clicks on New Filter on the MLP page")
    public void userClicksOnNewFilterOnTheMLPPage() {
        restaurantsPage.clickOnNewFilterOnTheMLPPage();
    }

    @And("user verifies New results are appeared with clear filter option")
    public void userVerifiesNewResultsAreAppearedWithClearFilterOption() {
        restaurantsPage.verifiesNewResultsAreAppearedWithClearFilterOption();
    }

    @And("user clicks on Deals Filter on the MLP page")
    public void userClicksOnDealsFilterOnTheMLPPage() {
        restaurantsPage.clickOnDealFilterOnTheMLPPage();
    }

    @And("user verify promo details displayed when it is on deals filter on the MLP")
    public void userVerifyPromoDetailsDisplayedWhenItIsOnDealsFilterOnTheMLP() {
        restaurantsPage.verifyPromoDetailsDisplayedWhenItIsOnDealsFilterOnTheMLP();
    }

    @And("verify that deals filter is unselected")
    public void verifyThatDealsFilterIsUnselected() {
        restaurantsPage.validateThatDealsFilterIsUnselected();
    }

    @And("user clicks on Price Filter on the MLP page")
    public void userClicksOnPriceFilterOnTheMLPPage() {
        restaurantsPage.clickOnPriceFilterOnTheMLPPage();
    }

    @Then("Filter By Price bottomsheet will open with clear filter and apply option")
    public void filterByPriceBottomsheetWillOpenWithClearFilterAndApplyOption() {
        restaurantsPage.verifyfilterByPriceBottomsheetWithClearFilterAndApplyOption();
    }

    @Then("user verifies price options and also validate user can multi-select those options")
    public void userVerifiesPriceOptionsAndAlsoValidateUserCanMultiSelectThoseOptions() {
        restaurantsPage.verifyPriceOptionsAndAlsoValidateUserCanMultiSelectThoseOptions();
    }
}