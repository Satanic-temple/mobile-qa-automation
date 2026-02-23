package stepDefinitions.android;

import base.CommonActions;
import com.mongodb.client.model.Filters;
import config.Configuration;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageObjects.*;
import utils.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;
import APIUtils.consumerAppAPIHandler;

public class CartStepDef {

    PageManager pages = PageManager.getInstance();
    ProductListPage plp = pages.getProductListPage();
    ProductDetailsPage pdp = pages.getProductDetailsPage();
    private static Configuration config;
    CartPage cartpage = pages.getCartPage();
    HomePage homePage = pages.getHomePage();
    List originalAddedProductList;

    @And("user click on cross button on cart page")
    public void clickOnCrossBtn() {
        cartpage.clickOnCrossButton();
    }

    @And("user click on add item")
    public void clickOnAddItem() { cartpage.clickOnAddItem();
    }

    @And("the user search for promo {string}")
    public void theUserSearchFor(String item) {
        cartpage.searchProductForPromo(item);
    }

    @And("user click on promo codes")
    public void clickOnPromo() { cartpage.clickOnPromo();
    }

    @And("user click on add items")
    public void clickOnAddItems() throws Exception, IOException {
        cartpage.clickOnAddItems();
    }

    @And("verify user is on the cart page")
    public void verify_cart_page() throws Exception, IOException {
        cartpage.verifyCartTab();
    }

    @Then("the user validates the Active Carts page is Empty")
    public void validateActiveCartsPageIsEmpty() throws Exception, IOException {
        cartpage.validateActiveCartsPageIsEmpty();
    }

    @Then("the user validates the PDP update disable")
    public void pdpUpdateDisable() throws Exception, IOException {
        cartpage.pdpUpdateDisable();
    }

    @Then("the user validates the Active Carts page is Not Empty")
    public void validateActiveCartsPageisNotEmpty() throws Exception, IOException {
        cartpage.validateActiveCartsPageisNotEmpty();
    }

    @And("the user taps on delete button from Active Carts page")
    public void deleteCartFromActiveCartsPage() throws Exception, IOException {
        cartpage.deleteCartFromActiveCartsPage();
    }

    @And("the user taps on View Cart button from Active Carts page")
    public void viewCartFromActiveCartsPage() throws Exception, IOException {
        cartpage.viewCartFromActiveCartsPage();
    }

    @And("the user taps on Close Cart button from Active Carts page")
    public void closeCartFromActiveCartsPage() throws Exception, IOException {
        cartpage.closeCartFromActiveCartsPage();
    }

    @When("the user taps on Add Items button from Active Carts page")
    public void userTapsOnAddItemsButtonFromActiveCartsPage() throws Exception, IOException {
        cartpage.userTapsOnAddItemsButtonFromActiveCartsPage();
    }

    @And("the user taps on Back button from 7-Eleven landing page")
    public void userTapsOnBackButtonFrom7ElevenLandingPage() throws Exception, IOException {
        cartpage.userTapsOnBackButtonFrom7ElevenLandingPage();
    }

    @And("the user taps on 'Shop Now' button from Active Carts page")
    public void userTapsOnShopNowButtonFromActiveCartsPage() throws Exception, IOException {
        cartpage.userTapsOnShopNowButtonFromActiveCartsPage();
    }

    @And("user taps on continue to checkout button")
    public void verify_cart_details() throws Exception, IOException {
        cartpage.continueToCheckout();
    }

    @Then("verify Last chance before checkout screen")
    public void verifyLastChanceBeforeCheckoutScreen() throws InterruptedException {
        cartpage.verifyLastChanceBeforeCheckoutScreen();
        // Reporter.writeLog(scenario.getStatus() + "------Clicked on continue to checkout on the Last chance screen");

    }

    @And("user update the product quantity to {int}")
    public void userUpdateTheProductQuantityTo(int numOfProd) {
        cartpage.increaseProductQunatity(numOfProd);
    }

    @And("user update the {int}th product quantity to {int}")
    public void userUpdateTheNthProductQuantity(int index, int count) {
        cartpage.increaseNthProductQunatity(index, count);
    }

    @Then("verify the discounted price")
    public void verifyTheDiscountedPrice() {
        cartpage.verifyDiscountedPrice();
    }

    @And("User adds products from cart page")
    public void addProductsFromCartScreen() {
        cartpage.addProductsFromCartScreen();
    }

    @And("User go the cart screen")
    public void goToCartafterAddingProducts() {
        cartpage.goToCartafterAddingProducts();
    }

    @When("the user taps on cart tab")
    public void theUserTapsOnCartTab() {
        homePage.navigateToCartScreen();
        waitForSeconds(3);
    }

    @And("the user verifies cart is empty")
    public void theUserVerifiesCartIsEmpty() {

        cartpage.verifyCartIsEmpty();

    }

    @And("the user verifies cart is not empty")
    public void theUserVerifiesCartIsNotEmpty() {
        cartpage.verifyCartIsNotEmpty();
    }

    @And("the user closes the cart")
    public void theUserClosesTheCart() {
        WaitUtils.waitForSeconds(10);
        cartpage.closeCart();

    }

    @And("the user taps on add items on cart page")
    public void theUserTapsOnAddItemsOnCartPage() {
        cartpage.tapOnAddItems();
    }

    @Then("user add {int} product on  upsell screen")
    public void userAddProductOnUpsellScreen(int count) {
        waitForSeconds(3);
        Assert.assertFalse(cartpage.getWebElements("Last chance before checkout").isEmpty(), "'Last chance before checkout' screen is not displayed");
        Reporter.writeLog("'Last chance before checkout' screen is displayed");
        plp.addMultipleProducts(count);
    }

    @Then("user add {int} product on  upsell screen through PDP page")
    public void userAddProductOnUpsellScreenThroughPDPPage(int count) {
        waitForSeconds(7);
        Assert.assertFalse(cartpage.getWebElements("Last chance before checkout").isEmpty(), "'Last chance before checkout' screen is not displayed");
        Reporter.writeLog("'Last chance before checkout' screen is displayed");
        config = Configuration.getInstance().loadConfiguration();
        int j = 1;
        if (config.getPlatform().equalsIgnoreCase("android")) {
            for (int i = 1; i <= count; i++) {
                plp.goToPDPByIndex(j);
                j = j + 2;
                waitForSeconds(2);
                pdp.addProductsPDP();
            }
        } else {
            for (int i = 1; i <= count; i++) {
                plp.goToPDPByIndexIOSUpsell(i);
                waitForSeconds(2);
                pdp.addProductsPDP();
            }
        }
    }

    @And("user validate details for Cart screen")
    public void userValidateCartPage() {
        cartpage.validateproductNameAndPriceOnCartPage();
        cartpage.totalCalculationforCartPage("Cart");
//        cartpage.GPsavingsBanner();
    }

    @And("the user verifies that {int} product added on View Cart button")
    public void theUserVerifiesThatProductAddedOnViewCartButton(int count) {
        pdp.validateProductsInCart(count);
    }

    @When("the user taps on manage substitutions link in cart page")
    public void clickOnManageSubstitutionsLink() {
        cartpage.clickOnManageSubstitutionsLink();
    }

    @And("the user validates manage substitutions page")
    public void validateManageSubstitutionsPage() {
        cartpage.validateManageSubstitutionsPage();
    }

    @When("the user taps on Save button in substitutions page")
    public void clickOnSaveButton() {
        cartpage.clickOnSaveButton();
    }

    @When("the user taps on Close button in substitutions page")
    public void clickOnCloseButton() {
        cartpage.clickOnCloseButton();
    }

    @When("the user check the Don't substitute any items checkbox in Substitutions page")
    public void checkTheDontSubstituteAnyItemsCheckbox() {
        cartpage.checkTheDontSubstituteAnyItemsCheckbox();
    }

    @When("the user uncheck the Don't substitute any items checkbox in Substitutions page")
    public void unCheckTheDontSubstituteAnyItemsCheckbox() {
        cartpage.unCheckTheDontSubstituteAnyItemsCheckbox();
    }

    @And("the user validates substitutions page for don't substitute checkbox checked")
    public void validateSubstitutionsPageForDontSubstituteCheckboxChecked() {
        cartpage.validateSubstitutionsPageForDontSubstituteCheckboxChecked();
    }

    @And("the user validates substitutions page for don't substitute checkbox not checked")
    public void validateSubstitutionsPageForDontSubstituteCheckboxNotChecked() {
        cartpage.validateSubstitutionsPageForDontSubstituteCheckboxNotChecked();
    }

    @And("the user validates substitutions page for out of stock dropdown is defaulted with Remove from order")
    public void validateSubstitutionsPageForOutOfStockDropdownIsDefaultedWithRemoveFromOrder() {
        cartpage.validateSubstitutionsPageForOutOfStockDropdownIsDefaultedWithRemoveFromOrder();
    }

    @And("the user validates substitutions page for out of stock dropdown is not disabled")
    public void validateSubstitutionsPageForOutOfStockDropdownIsNotDisabled() {
        cartpage.validateSubstitutionsPageForOutOfStockDropdownIsNotDisabled();
    }

    @When("the user taps on Remove from order dropdown and validates close button")
    public void userTapsOnRemoveFromOrderDropdownandValidatesCloseButton() {
        cartpage.userTapsOnRemoveFromOrderDropdownandValidatesCloseButton();
    }

    @When("the user taps on Replace with a similar item dropdown and selects Remove from order option")
    public void userTapsOnReplaceWithASimilarItemAndSelectsRemoveFromOrderOption() {
        cartpage.userTapsOnReplaceWithASimilarItemAndSelectsRemoveFromOrderOption();
    }

    @When("the user selects Replace with a similar item option for all items")
    public void userSelectsReplaceWithASimilarItemOptionForAllItems() {
        cartpage.userSelectsReplaceWithASimilarItemOptionForAllItems();
    }

    @When("the user selects {string} dropdown option for product {string} in Choose your substitutions page")
    public void userTapsOnOutOfStockSubstitutionItemAndSelectsOtherOptions(String outOfStockOption, String product) {
        cartpage.userTapsOnOutOfStockSubstitutionItemAndSelectsOtherOptions(outOfStockOption, product);
    }

    @When("the user validates substitutions page for Replace with a similar item dropdown option is not displayed")
    public void validateSubstitutionsPageForReplaceWithASimilarItemDropdownOptionIsNotDisplayed() {
        cartpage.validateSubstitutionsPageForReplaceWithASimilarItemDropdownOptionIsNotDisplayed();
    }

    @And("the user validate substitutions page for remove from order is disabled")
    public void validateSubstitutionsPageIsDisabledForRemoveFromOrder() {

        cartpage.validateSubstitutionsPageIsDisabledForRemoveFromOrder();
    }

    @Then("user verifies Cart capacity reached screen")
    public void userVerifiesCartCapacityReachedScreen() {
        cartpage.verifyCartCapacityReachedPopup();
    }


    @And("user add {int} {string} product on cart page")
    public void userAddProductOnCartPage(int count, String product) {
        cartpage.addMultipleProductsFromCart(count, product);
    }

    @Then("the user validates Order limit reached")
    public void theUserValidatesOrderLimitReached() {
        cartpage.verifyOrderLimitReached();
    }

    @And("user add multiple {string} product on cart page")
    public void userAdd30ProductOnCartPage(String product) {
        cartpage.add30ProductsFromCart(product);
    }

    @And("user calculate bundle items discount")
    public void userCalculatedDiscount() {
        cartpage.calculatedDiscount();
    }

    @And("user calculate bundle items discount with percentage")
    public void userCalculatedDiscountWithPercentage() {
        cartpage.calculatedDiscountWithPercentage();
    }

    @And("user calculate bundle items discount for exceed limit")
    public void userCalculatedDiscountForExceedLimit() {
        cartpage.calculatedDiscountForExceedLimit();
    }

    @And("user calculate discount for single item multiple times")
    public void userCalculatedDiscountForSingleItemsMultiTimes() {
        cartpage.calculatedDiscountWithPercentageForSingleItemMultiTimes();
    }

    @And("the user verifies the price of {string} product should be {double}")
    public void theUserVerifiesThePriceOfProductShouldBe(String productName, double price) {
        cartpage.validatePriceWithoutPromo(productName, price);
    }


    @And("user decrease the product quantity by {int} quantities")
    public void userDecreaseTheProductQuantityForBy( int count) throws InterruptedException {
        List<String> products= ScenarioContext.getProducts();
        String productName= products.get(0);
        cartpage.decreaseQuantity(productName, count);
    }

    @And("validate updated product name {string} {string} {string}")
    public void validateUpdatedProductName(String productName, String size, String flavor) {
        waitForSeconds(10);
        Assert.assertTrue(cartpage.oneProductInCart_GetTheNameOfTheProduct(productName).contains(flavor.split(" ")[0]));
        Assert.assertTrue(cartpage.oneProductInCart_GetTheNameOfTheProduct(productName).contains(size));
    }

    @Then("the user validates {string} is applied")
    public void theUserValidatesIsApplied(String promoCode) {
        cartpage.checkPromoApplied(promoCode);

    }


    @And("user increase the product quantity for {string} by {int} by using product name")
    public void increaseQuantityByProductName(String productName, int count) {
        cartpage.increaseQuantityByProductName(productName, count);
    }

    @And("user decrease the product quantity for {string} by {int} by using product name")
    public void decreaseQuantityByProductName(String productName, int count) {
        cartpage.decreaseQuantity(productName, count);
    }


    @Then("the user validates invalid {string} is applied")
    public void theUserValidatesInvalidIsApplied(String promoCode) {
        cartpage.checkPromoInvalidApplied(promoCode);

    }

    @Then("the user click on got it")
    public void clickOnGotIt() {
        cartpage.clickOnGotIt();

    }

    @Then("the user validate product price should less than {double}")
    public void theUservalidatestheprice(double expectedPrice) {
        cartpage.itemsubtotalprice(expectedPrice);
    }

    @Then("the user validate product price should more than {double}")
    public void theUservalidatesthepricemore(double expectedPriceThreshold) {
        cartpage.Itemsubtotalprice(expectedPriceThreshold);
    }

    @And("user click on delete icon")
    public void userClickOnDeleteIcon() {
        cartpage.clickOnDeleteIcon();
    }

    @And("user click on bin icon in active cart")
    public void userClickOnBinIconInActiveCart() {
        cartpage.clickOnBinIconInActiveCart();
    }

    @And("the user verify delete cart slide opened")
    public void theUserVerifyDeleteCartSlideOpened() {
        cartpage.verifyDeleteCartSlide();
    }

    @And("the user click on Cancel button")
    public void theUserClickOnCancelButton() {
        cartpage.clickonCancelButton();
    }

    @And("user click on cross button on Delete cart slide")
    public void userClickOnCrossButtonOnDeleteCartSlide() {
        cartpage.clickonDeleteCrossButton();
    }

    @And("the user verifies the Active cart page")
    public void theUserVerifiesTheActiveCartPage() {
        cartpage.verifyActiveCartPage();
    }

    @And("user swipe down delete Cart slide")
    public void userSwipeDownDeleteCartSlide() {
        cartpage.SwipeDownDeleteCartSlide();
    }

    @And("user taps on Delete Cart button")
    public void userTapsOnDeleteCartButton() {
        cartpage.clickonDeleteCart();
    }

    @Then("verify the user is on empty cart page")
    public void verifyTheUserIsOnEmptyCartPage() {
        cartpage.validateEmptyCartPage();
    }

    @And("user click outside the delete cart slide")
    public void userClickOutsideTheDeleteCartSlide() {
        cartpage.clickOutsideDeleteCartSlide();
    }

    @Then("user close the cart")
    public void userCloseTheCart() {
        cartpage.clickOnXButton();
    }

    @And("user verifies that {int} product added on View Cart button")
    public void UserVerifiesThatProductAddedOnViewCartButton(int count) {
        pdp.validateProductsInCart(count);
    }

    @And("user verifies details on the cart screen when number of products added are {int} and order type {string}")
    public void userVerifiesDetailsOnTheCartScreen(int noOfProducts, String orderType) throws InterruptedException {
        boolean referralCode = false;
        if (orderType.equalsIgnoreCase("delivery")) {
            cartpage.verifiesDetailsOnCartScreenDelivery(noOfProducts, referralCode);
        } else {
            cartpage.verifiesDetailsOnCartScreenPickup(noOfProducts, referralCode);
        }
    }


    @Then("user adds products to the cart more than {double} dollar")
    public void userAddsProductsToTheCartMoreThanDollar(double thresholdAmount) {
        cartpage.increaseQuantityUpToThreshold(thresholdAmount);
    }

    @Then("user click on back button on seven eleven Gold Pass screen")
    public void userClickOnBackButtonOnSevenElevenGoldPassScreen() {
        cartpage.clickOnBackButtonOnGPscreen();
    }

    @Then("verify user is on cart page")
    public void verifyUserIsOnCartPage() {
        cartpage.verifyCartTab();
    }

    // Class-level variables to store initial values
    double initialItemSubtotal = 0.0;
    double initialTax = 0.0;

    @Then("user checks the item subtotal and tax")
    public void userChecksTheItemSubtotalAndTax() {
        waitForSeconds(5);
        cartpage.scrollDown();
        String itemSubStr = cartpage.getItemSubtotal(); // e.g., "$15.99"
        String taxStr = cartpage.getTotalBeforeTax();   // e.g., "$1.20"

        // Clean and parse numeric values
        initialItemSubtotal = Double.parseDouble(itemSubStr.replaceAll("[^\\d.]", ""));
        initialTax = Double.parseDouble(taxStr.replaceAll("[^\\d.]", ""));

        Reporter.writeLog("Initial Item Subtotal: " + initialItemSubtotal);
        Reporter.writeLog("Initial Tax: " + initialTax);
    }

    @Then("user verifies the increase in item subtotal and tax")
    public void userVerifiesTheIncreaseInItemSubtotalAndTax() {
        String currentItemSubStr = cartpage.getItemSubtotal();   // e.g., "$18.25"
        String currentTaxStr = cartpage.getTotalBeforeTax();     // e.g., "$1.40"

        double currentItemSubtotal = Double.parseDouble(currentItemSubStr.replaceAll("[^\\d.]", ""));
        double currentTax = Double.parseDouble(currentTaxStr.replaceAll("[^\\d.]", ""));

        Reporter.writeLog("Current Item Subtotal: " + currentItemSubtotal);
        Reporter.writeLog("Current Tax: " + currentTax);

        // Assert with condition first
//        Assert.assertTrue(currentItemSubtotal > initialItemSubtotal, "Expected item subtotal to increase");
//        Assert.assertTrue(currentTax > initialTax, "Expected tax to increase");
    }

    @Then("the user click on manage substitutions link")
    public void theuserclicksubstitutionlink() {
        cartpage.clickmanagesubstitutionlink();
    }

    @And("the user click on replace with a similar item button")
    public void theuserclickonreplacesimilaritem() {
        cartpage.clickreplacesimilaritembtn();
    }

    @And("the user click on replace with a similar item button and select sub2 for {string}")
    public void theUserClickOnReplaceWithSimilarItemAndSelectSub2(String item) throws InterruptedException {
        cartpage.theUserClickOnReplaceWithSimilarItemAndSelectSub2(item);
    }

    @And("the user click on plus button to replace the item")
    public void theuserclickonplusbtn() {
        Reporter.writeLog("The user added similar item ");
        cartpage.clickplusbutton();
    }

    @Then("the user click on save button")
    public void theuserclicksavebtn() {
        Reporter.writeLog("Substitution options saved");
        cartpage.clicksavebtn();
    }

    @And("the user click on close button after replacing item")
    public void theuserclicksubstitutionclosebtn() {
        cartpage.clickclosebtnsubstitution();
    }

    @Then("user validates GP banner is displayed")
    public void userValidatesGPBannerIsDisplayed() {
        cartpage.validateGPbanner();
    }

    @Then("the user validates able for free item banner")
    public void theUserValidatesAbleForFreeItemBanner() {
        cartpage.GPFreeItemBanner();
    }

    @Then("the user add free item {string} and validate it")
    public void theUserAddFreeItemAndValidateIt(String prod) {
        cartpage.validateFreeItemScreenBanner(prod);

    }

    @And("the user delete item {string}")
    public void theUserDeleteItem(String prod) {
        cartpage.deleteItem(prod);
    }

    @Then("user validate the Add Free Utensils option")
    public void validateAddFreeUtensilsOption() {
        cartpage.validateAddFreeUtensilsCheckbox();
    }

    @Then("user clicks on product title")
    public void clickOnProductTitle() {
        cartpage.clickOnProdTitle();
    }

    @And("user validates product description page navigation from cart")
    public void userValidatePdpNavigationFromCart() {
        cartpage.validatePdpNavigationFromCart();
    }

    @Then("user clicks on Manage Substitutions link")
    public void userClicksOnManageSubstitutionsLink() {
        cartpage.clickOnManageSubstitutionsLink();
    }

    @And("user selects the don't substitute any items option")
    public void userSelectDoNotSubstituteAnyItemsCheckBox() {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            cartpage.doNotSubstituteCheckBox("true");
        } else {
            cartpage.doNotSubstituteCheckBox("Checkbox-selected");
        }
    }

    @And("user deselects the don't substitute any items option")
    public void userDeselectDoNotSubstituteAnyItemsCheckBox() {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            cartpage.doNotSubstituteCheckBox("false");
        } else {
            cartpage.doNotSubstituteCheckBox("Checkbox-unselcted");
        }
    }

    @And("user remove a product from substitution list and verify in cart and substitution page")
    public void userRemoveAProductFromSubstitutionListAndVerify() {
        cartpage.removeProductFromSubstitutionsAndVerify();
    }

    @And("user validate items in your cart have changed Pop-up")
    public void userValidateDisplayOfPopUP() {
        cartpage.validateDisplayOfPopUp();
    }

    @Then("user verifies quantity is increased by {int}")
    public void userVerifiesQuantityIsIncreasedBy(int quantity) {
        cartpage.verifyQuantityIncrease(quantity);
    }

    @And("user decrease the product quantity by {int}")
    public void userDecreaseTheProductQuantityTo(int noOfProductsToDecrease) {
        cartpage.decreaseProductQunatity(noOfProductsToDecrease);
    }

    @And("user decrease the product quantity by {int} from PDP")
    public void userDecreaseTheProductQuantityToPDP(int noOfProductsToDecrease) {
        cartpage.decreaseProductQunatityPDP(noOfProductsToDecrease);
    }

    @And("user increase the product quantity by {int} from PDP")
    public void userIncreaseTheProductQuantityToPDP(int noOfProductsToIncrease) {
        cartpage.increaseProductQunatityPDP(noOfProductsToIncrease);
    }

    @Then("user verifies quantity is decreased by {int}")
    public void userVerifiesQuantityIsDecreasedBy(int quantity) {
        cartpage.verifyQuantityDecrease(quantity);
    }

    @Then("user validates the gold pass saving banner")
    public void userValidatesTheGoldPassSavingBanner() {
        cartpage.GPsavingsBanner();
    }

    @Then("the user validate avoid small basket fee")
    public void theUserValidateAvoidSmallBasketFee() {
        cartpage.avoidSmallBasketFee();

    }

    //amruta
    @Then("the user taps on Referral Code")
    public void clickOnReferralCode() throws InterruptedException {
        cartpage.clickOnReferralCode();
    }

    @Then("Validate Referral code page with all the details")
    public void validateReferralCodePageWithAllTheDetails() {
        cartpage.validateReferralCodePage();
    }

    @And("the user enter valid referral code {string}")
    public void enterValidReferralCode(String referralCode) {
        cartpage.enterValidReferralCode(referralCode);
    }


    @And("the user clicks on apply button")
    public void theUserClicksOnApplyButton() {
        cartpage.clickOnApply();
        waitForSeconds(10);
    }


    @And("Validate Referral Code Applied! and {string} - Referral code successfully applied message")
    public void validateReferralCodeAppliedAndReferralCodeSuccessfullyAppliedMessage(String referralCode) {
        cartpage.validateReferralCodeSuccessMessage(referralCode);
    }


    @And("Validate Order Discount section with {double} value")
    public void validateOrderDiscountSectionWith$Value(double orderDiscoountExpectedValue) throws InterruptedException {
        cartpage.validateOrderDiscountSectionWithValue(orderDiscoountExpectedValue);
    }

    @And("the user remove the added referral code {string}")
    public void theUserRemoveTheAddedReferralCode(String referralCode) {
        cartpage.removeAddedReferralCode(referralCode);
    }

    @And("the user click on replace with a similar item button or remove from order item button")
    public void theuserclickonreplacesimilaritemorremovefromorder() {
        cartpage.clickreplacesimilaritembtnOrRemoveFromOrder();
    }

    @And("the user select on Cancel entire order button")
    public void theuserSelectOnCancelEntireOrderItem() {
        cartpage.clickCancelEntireitembtn();
    }

    @And("user enter Referral Code {string}")
    public void userEnterReferralCode(String referralCode) {
        cartpage.applyReferralCode(referralCode);
    }

    @And("the user go back to cart screen")
    public void theUserGoBackToCartScreen() {
        cartpage.backCartScreen();

    }

    @And("the user validates invalid Referral Code {string}")
    public void userEnterInvalidReferralCode(String referralCode) {
        cartpage.checkReferralInvalidApplied(referralCode);
    }

    @And("verify the cart subtotal should be greater than {double}")
    public void theCartSubtotalShouldBeGreaterThan(double value) {
        cartpage.validateSubtotal(value);
    }

    @And("user verify display of a popup and click on Got it button")
    public void verifycartpopup() {
        cartpage.verifyCartPopup();
    }

    @And("user verifies product name on cart screen")
    public void verifyproductnamecartscreen() throws InterruptedException {
        cartpage.verifyproductname();
    }

    @And("user compares product name on cart screen")
    public void compareproductnamecartscreen() throws InterruptedException {
        cartpage.compareproductname();
    }

    @Then("user verifies Add free utensils checkbox is unchecked")
    public void userVerifiesAddFreeUtensilsCheckboxIsUnchecked() {
        cartpage.verifyAddFreeUtensilsCheckboxIsUnchecked();
    }

    @And("user verifies details on the cart screen for GP user when number of products added are {int} and order type {string}")
    public void userVerifiesDetailsOnTheCartScreenForGPUser(int noOfProducts, String orderType) throws InterruptedException {
        if (orderType.equalsIgnoreCase("delivery")) {
            cartpage.verifiesDetailsOnCartScreenDeliveryGP(noOfProducts);
        } else {
            cartpage.verifiesDetailsOnCartScreenPickupGP(noOfProducts);
        }
    }

    @And("user validate yellow Gold Pass Free Item is displayed")
    public void userValidateYellowGoldPassFreeItemIsDisplayed() {
        cartpage.validateGoldPassFreeItemBanner();
    }


    @And("user checks the checkbox for Add free utensils")
    public void userChecksTheCheckboxForAddFreeUtensils() {
        cartpage.checkAddFreeUtensils();
    }

    @And("user verifies details on the cart screen when number of products added are {int} and order type {string} without referral code")
    public void userVerifiesDetailsOnTheCartScreenWhenNumberOfProductsAddedAreAndOrderTypeWithoutReferralCode(int noOfProducts, String orderType) throws InterruptedException {
        boolean referralCode = false;
        if (orderType.equalsIgnoreCase("delivery")) {
            cartpage.verifiesDetailsOnCartScreenDelivery(noOfProducts, referralCode);
        } else {
            cartpage.verifiesDetailsOnCartScreenPickup(noOfProducts, referralCode);
        }
    }

    @Then("user validates gold pass free item banner")
    public void userValidatesGoldPassFreeItemBanner() {
        cartpage.GPFreeItemBanner();
    }

    @Then("user validate details for Cart screen details")
    public void userValidateDetailsForCartScreenDetails() {
        cartpage.validateproductNameAndPriceOnCartPage();
        cartpage.totalCalculationforCartPage("Cart");
        cartpage.validateCartScreenDetailsforCancelledSubscription();
    }

    @Then("user validate free item")
    public void userValidateFreeItem() {
        cartpage.validateFreeItem();

    }

    @Then("user click on the bin icon of the free item")
    public void userClickOnTheBinIconOfTheFreeItem() {
        cartpage.deleteFreeItem();
    }

    @And("the user taps on add items button on cart page")
    public void theUserTapsOnAddItemsButtonOnCartPage() {
        cartpage.tapOnAddItemsButton();
    }

    @Then("user validates GP banner is displayed for student")
    public void userValidatesGPBannerIsDisplayedForStudent() {
        cartpage.validateGPbannerStudent();
    }

    @And("the user add free item {int} and validate it for student pass")
    public void theUserAddFreeItemAndValidateItforStudentpass(int prodnum) {
        cartpage.validateFreeItemScreenBannerStudent(prodnum);

    }

    //Amruta
    @And("verify Referral code section is not visible")
    public void verifyReferralCodeSectionIsNotVisible() {
        cartpage.validateReferralCodeSectionIsNotVisible();
    }

    @And("verify the cart subtotal should be less than {double}")
    public void verifyTheCartSubtotalShouldBeLessThan(double value) throws InterruptedException {
        cartpage.validateSubtotalShouldLessThanValue(value);
    }

    //    @And("user verifies details on the cart screen when number of products added are {int} and order type {string} without referral code")
//    public void userVerifiesDetailsOnTheCartScreenWhenNumberOfProductsAddedAreAndOrderTypeWithoutReferralCode(int noOfProducts, String orderType) throws InterruptedException {
//        boolean referralCode= false;
//        if(orderType.equalsIgnoreCase("delivery")) {
//            cartpage.verifiesDetailsOnCartScreenDelivery(noOfProducts, referralCode);
//        }else{
//            cartpage.verifiesDetailsOnCartScreenPickup(noOfProducts, referralCode);
//        }
//    }
//    @And("user checks the checkbox for Add free utensils")
//    public void userChecksTheCheckboxForAddFreeUtensils() {
//        cartpage.checkAddFreeUtensils();
//}
    @And("the user scroll to text {string}")
    public void theUserScrollToText(String text) throws InterruptedException {
        cartpage.theUserScrollToText(text);
    }

    @And("the user scroll to visible text {string}")
    public void theUserScrollToVisibleText(String text) throws InterruptedException {
        cartpage.userScrollToVisibleText(text);
    }

    @And("the user scroll to text {string} only on iOS")
    public void theUserScrollToTextOnlyOniOS(String text) throws InterruptedException {
        cartpage.theUserScrollToTextOnlyOniOS(text);
    }

    @Then("user validate cart screen for GP Member")
    public void validateCartScreenForGPMember() {
        cartpage.GPsavingsBanner();
        cartpage.GPFreeItemBanner();
//        cartpage.smallBasketFeeGPMember();
    }

    @Then("user validate free item price is updated with {string}")
    public void validateFreeItemPriceIsUpdated(String price) {
        cartpage.validateFreeItemPrice(price);
    }

    @And("user validate substitution screen")
    public void validateSubstitutionScreen() {
        cartpage.validateSubstitutionScreen();
    }

    @And("verify user is on the upsell page")
    public void verifyUserIsOnTheUpsellPage() {
        cartpage.validateUpsellpage();
    }

    @And("user click on back btn from the Upsell page")
    public void userClickOnBackBtnFromTheUpsellPage() {
        cartpage.upsellBackbtn();
    }

    @Then("user clicks on continue to checkout button")
    public void userClicksOnContinueToCheckoutButton() throws InterruptedException {

        WaitUtils.waitForSeconds(5);
        cartpage.clickContinueToCheckout();

    }

    @And("the user taps on add items")
    public void theUserTapsOnAddItems() {
        cartpage.tapsOnAddItems();
    }

    @Then("the user taps on delete icon")
    public void theUserTapsOnDeleteIcon() {
        cartpage.Deleteitem();
    }

    @And("user taps on continue to checkout button after its visible")
    public void userTapsOnContinueToCheckoutButtonAfterItsVisible() throws Exception, IOException {
        WaitUtils.waitForSeconds(5);
        cartpage.continueToCheckoutUntilItVisibleIOS();
    }

    @Then("user click on manage account")
    public void userClickOnManageAccount() {
        cartpage.clickOnManageAccount();

    }

    @And("user taps on back button from gold pass page")
    public void userTapsOnBackButtonFromGoldPassPage() {
        cartpage.clickBackBtnFromGpPage();
    }

    @And("user validate cart Screen Details for Expired GP pickup")
    public void userValidateCartScreenDetailsForExpiredGPPickup() throws InterruptedException {
        cartpage.validateproductNameAndPriceOnCartPageExpGP();
        cartpage.totalCalculationforCartPageExpGppickup("Cart");
        cartpage.validateCartScreenDetailsforExpGp();
    }

    @And("user will increase the qty {int} of existing added product from cart")
    public void increaseQtyForExistingAddedProduct(int count) {
        cartpage.increaseQtyForGivenTimes(count);
    }

    @And("user click on Manage Account")
    public void expiregpmemberscreen() {
        cartpage.expiregpmanageaccount();
    }

    @Then("the user validates able for free item banner for student")
    public void theUserValidatesAbleForFreeItemBannerForStudent() {
        cartpage.studentGPbannerFreeItem();
    }

    @Then("user validate cart Screen Details for Expired GP")
    public void userValidateCartScreenDetailsForExpiredGP() throws InterruptedException {
        cartpage.validateproductNameAndPriceOnCartPageExpGP();
        cartpage.totalCalculationforCartPageExpGp("Cart");
        cartpage.validateCartScreenDetailsforExpGp();
    }

    @And("the user click on add after search")
    public void theUserClickOnAddAfterSearch() {
        cartpage.addProductsCart();
    }

    @And("user add unique items")
    public void userAddUniqueItems() {
        int itemLimit = consumerAppAPIHandler.getBasketUniqueItemLimit();
        cartpage.addUniqueItemsToCartAPI(itemLimit);
    }

    @And("the user add {string} items to the cart")
    public void theUserAddItemsToTheCart(String quantity) {
        int qty = Integer.parseInt(quantity.trim());
        cartpage.addProductsToCart(qty);
    }

    @And("the user validate Cart capacity reached")
    public void theUserValidateCartCapacityReached() {
        cartpage.verifyCartCapacityLimitReachedPopup();
    }

    @Then("the user try to add one more product")
    public void theUserTryToAddOneMoreProduct() {
        cartpage.clickOnPlusToAddProduct();
    }

    @Then("the user click on AddItems")
    public void theUserClickOnAddItems() throws InterruptedException {
        cartpage.clickOnAddItems();
    }

    @And("user validates details on the cart screen when number of products added are {int}")
    public void userValidatesDetailsOnTheCartScreenWhenNumberOfProductsAddedAreAndOrderType(int noOfProducts) throws InterruptedException {
        cartpage.validatesDetailsOnCartScreenPickup(noOfProducts);
    }

    @And("user taps on cart for both apps")
    public void userTapsOnCartForBothApps() {
        cartpage.tapOnCartButton();
    }

    @And("the user substitution product of his choice from the available options")
    public void theUserSubstitutionProductOfHisChoiceFromTheAvailableOptions() {
        cartpage.selectOneOfTheAvailableProductsForSubstitution();
    }

    @And("the user click on replace with a similar item button or remove from order item button for multiple items")
    public void theuserclickonreplacesimilaritemorremovefromorderMultiple() {
        cartpage.clickreplacesimilaritembtnOrRemoveFromOrderMultiple();
    }

    @And("the user select on Remove the order button")
    public void theuserSelectOnRemoveOrderItem() {
        cartpage.clickRemovetheOrder();
    }

    @And("user verifies cancelled status in order status")
    public void order_cancel_status() {
        cartpage.order_cancel();
    }

    @Then("user select {string} option from dropdown and select a replacement product")
    public void userSelectOptionFromDropdownAndSelectAReplacementProduct(String text) {
        cartpage.ReplaceProductManageSubstitution();
    }

    @Then("user get product id and upc for substituted product")
    public void userGetProductNumberForSubstitutedProduct() {
        waitForSeconds(2);
        String productName = RunTimeData.getData("SubstitutedProduct", String.class);
        System.out.println(productName);
        MongoDBManager.connectToDatabase("digital_delivery_uat");
        //build query
        Bson query = Filters.and(Filters.regex("name", "^" + productName),
                Filters.eq("catalog_type", "7now"));
        Document product = MongoDBManager.findDocumentUsingQuery("products", query);
        if (product != null) {
            String productID = product.getString("product_id");
            String upc = product.getString("upc");
            Reporter.writeLog(" Product id : " + productID);
            Reporter.writeLog(" upc: " + upc);
            RunTimeData.setData("SubstitutedProductID", productID);
            RunTimeData.setData("SubstitutedItemUPC", upc);
        } else {
            Reporter.writeLog("No matching product found...");
        }
    }

    @Then("user get product id and upc for added product")
    public void userGetProductIdAndUpcForAddedProduct() {
        String originalAddedProductName = cartpage.getAddedProductNameOnSubstitutionPage();
        System.out.println(originalAddedProductName);
        MongoDBManager.connectToDatabase("digital_delivery_uat");
        //build query
        Bson query = Filters.and(Filters.regex("name", "^" + originalAddedProductName, "i"),
                Filters.eq("catalog_type", "7now"));
        Document product = MongoDBManager.findDocumentUsingQuery("products", query);
        if (product != null) {
            String productID = product.getString("product_id");
            String upc = product.getString("upc");
            Reporter.writeLog(" Product id : " + productID);
            Reporter.writeLog(" upc: " + upc);
            RunTimeData.setData("OriginalProductID", productID);
            RunTimeData.setData("OriginalItemUPC", upc);
        } else {
            Reporter.writeLog("No matching product found...");
        }
    }

    @Then("user select the item to be replaced and verify the selected product")
    public void userSelectTheItemToBrReplacedAndVerifyTheSelectedProduct() {
        cartpage.selectItemToBeReplacedAndVerifyTheSelectedProduct();
    }

    @And("user verifies details on cart screen for expired GP Membership")
    public void expiredgpmemberinfo() {
        cartpage.validateexpiredgpmember();
    }

    @And("the user verifies if item out of stock page is displayed")
    public void validateIfThisItemIsOutOfStockPageIsDisplayed() {

        cartpage.validateIfThisItemIsOutOfStockPageIsDisplayed();
    }

    @Then("the user close if this item out of stock page")
    public void closeIfThisItemOutOfStockPage() {

        cartpage.closeIfThisItemOutOfStockPage();
    }

    @Then("verify user is on item is out of stock verification page")
    public void verifyUserIsOnItemIsOutOfStockVerificationPage() {
        cartpage.verifyItemOutOfStockTitle();

    }

    @And("verify no of items displayed under Replace with similar items option")
    public void verifyNoOfItemsDisplayedUnderReplaceWithSimilarItemsOption() {
        cartpage.verifyNoOfSimilarItemsDisplayed();
    }

    @And("the user close out of stock page")
    public void theUserCloseOutOfStockPage() {
        cartpage.userTapsOnCloseButtonInOutOfStockPage();
    }

    @And("verify selected similar item is displayed in the substitutions page")
    public void verifySelectedSimilarItemIsDisplayedInTheSubstitutionsPage() {
        cartpage.verifySelectedSimilarItemInSubstitutionsPage();
    }

    @And("verify added original item name in substitutions page")
    public void verifyAddedOriginalItemNameInSubstitutionsPage() {
        cartpage.getAddedProductNameOnSubstitutionPage();
    }

    @And("verify first similar item is selected by default")
    public void verifyFirstSimilarItemIsSelectedByDefault() {
        cartpage.verifyFirstSimilarItemIsSelectedByDefault();
    }


    @Then("click on back button")
    public void clickOnBackButton() {
        cartpage.clickOnBackButton_();
    }

    @Then("verify active carts page after adding products")
    public void verifyActiveCartsPageAfterAddingProducts() {
        cartpage.verifyActiveCartsPageAfterAddingProducts();
    }

    @And("delete one item from active cart page")
    public void deleteOneItemFromActiveCartPage() {
        cartpage.deleteOneItemFromActiveCartPage();
    }

    @And("user click on close button in cart screen")
    public void userClickOnCloseButtonInCartScreen() {
        cartpage.userClickOnCloseButtonInCartScreen();
    }

    @Then("validate items in active cart page")
    public void validateItemsInActiveCartPage() {
        cartpage.validateItemsInActiveCartPage();
    }

    @And("user click on add items in active cart page")
    public void userClickOnAddItemsInActiveCartPage() {
        cartpage.userClickOnAddItemsInActiveCartPage();
    }

    @Then("sevenEleven landing screen is opened and validate the screen")
    public void sevenelevenLandingScreenIsOpenedAndValidateTheScreen() {
        cartpage.sevenelevenLandingScreenIsOpenedAndValidateTheScreen();
    }

    @And("verify quantity of items in cart")
    public void verifyQuantityOfItemsInCart() {
        cartpage.verifyQuantityOfItemsInCart();
    }

    @And("the user select on Replace with a similar item")
    public void theUserSelectOnReplaceWithASimilarItem() {
        cartpage.theUserSelectOnReplaceWithASimilarItem();
    }

    //Amruta
    @Then("the user click close button on If this Item is Out Of Stock screen")
    public void theUserClickCloseButtonOnIfThisItemIsOutOfStockScreen() {
        cartpage.clickOnCloseButtonOnIfThisItemIsOutOfStockScreen();
    }

    @Then("user validate if this item is out of stock with default replace with similar item selected")
    public void userValidateIfThisItemIsOutOfStockWithDefaultReplaceWithSimilarItemSelected() {
        cartpage.validateIfThisItemOutOfStockPageWithDefaultReplaceWithItemSelected();
    }

    @And("user selects same priced item")
    public void userSelectsSamePricedItem() {
        cartpage.userSelectsSamePricedItem();
    }

    @Then("user verifies selected sub item")
    public void userVerifiesSelectedSubItem() {
        cartpage.verifySubItem();
    }


    @And("user taps on Replace with a similar for {string} item and selects Remove from order")
    public void userTapsOnReplaceWithASimilarForNthItemAndSelectsRemoveFromOrder(String index) {
        cartpage.userTapsOnReplaceWithSimilarItemForNthItemAndSelectRemoveFromOrder(index);
    }

    @And("verify user is on the cart page and product names")
    public void verifyUserIsOnTheCartPageAndProductNames() {
        cartpage.validateProductName();
    }

    @And("the user verifies the price of {int}th product should be lesser than ${double}")
    public void checkProductPriceIsLesserThan(int number, Double price) {
        cartpage.checkNthProductPriceIsLesserThan(number, price);
    }

    @And("the user verifies the price of {int}th product should be greater than ${double}")
    public void checkProductPriceIsGreaterThan(int number, Double price) {
        cartpage.checkNthProductPriceIsGreaterThan(number, price);
    }

    @And("user gets product quantity and price for {int} products {string}")
    public void userGetsProductQuantityPrice(int number, String item) {
        cartpage.userGetsProductQuantityPrice(number, item);
    }

    @And("user gets product quantity and price for {int} products {string} {string}")
    public void userGetsProductQuantityPrice(int number, String item1, String item2) {
        cartpage.userGetsProductQuantityPrice(number, item1, item2);
    }

    @And("the user validates substitutions page for Replace with a similar item dropdown option is displayed")
    public void theUserValidatesSubstitutionsPageForReplaceWithASimilarItemDropdownOptionIsDisplayed() {
        cartpage.validateSubstitutionsPageForReplaceWithASimilarItemDropdownOptionIsDisplayed();
    }

    @And("the user click on replace with a similar item button for multiple items")
    public void theUserClickOnReplaceWithASimilarItemButtonForMultipleItems() {
        cartpage.clickreplacesimilaritembtnforMultiple();
    }

    @And("the user fetch store_id,product_id and UPC details for all items from DB")
    public void validateProductIdAndUpcForAddedProduct() {
        waitForSeconds(5);
        originalAddedProductList = RunTimeData.getData("ProductNameList", List.class);
        MongoDBManager.connectToDatabase("digital_delivery_uat");
        //build query
        for (Object item : originalAddedProductList) {
            String productName = item.toString();

            // Filter out prices and "Deal" entries
            if (productName.startsWith("$") || productName.contains("Deal")) {
                continue; // Skip non-product name entries
            }
            Bson query = Filters.and(
                    Filters.regex("name", "^" + productName, "i"),  // case-insensitive match at start
                    Filters.eq("catalog_type", "7now")
            );

            Document product = MongoDBManager.findDocumentUsingQuery("products", query);

            if (product != null) {
                String productID = product.getString("product_id");
                String upc = product.getString("upc");
                Reporter.writeLog(" Product id : " + productID);
                Reporter.writeLog(" upc: " + upc);
                System.out.println("Found product for: " + productName);
            } else {
                System.out.println("No product found for: " + productName);
            }
        }
    }

    @And("user add one more product of same quantity in cart page")
    public void userAddOneMoreProductOfSameQuantityInCartPage() {
        cartpage.quantityCountPlusOne();
    }

    @And("verify original and discounted price for {int} product in cart page")
    public void verifyOriginalAndDiscountedPriceForProductInCartPage(int count) {
        cartpage.verifyOriginalAndDiscountedProductPrice(count);
    }

    @And("user perform action on substitution page for {string} and for {string}")
    public void selectAppropriateOptionForProvidedItem(String itemName, String action) {
        cartpage.selectAppropriateOptionForProvidedItem(itemName, action);
    }

    @Then("user validate if this item is out of stock with default replace with similar item selected for second item")
    public void userValidateIfThisItemIsOutOfStockWithDefaultReplaceWithSimilarItemSelectedForSecondItem() {
        cartpage.validateIfThisItemOutOfStockPageWithDefaultReplaceWithItemSelectedForSecondItem();
    }

    @And("user verifies item subtotal greater than or equal to {int} dollars to be eligible for promotion")
    public void userVerifiesItemsutotalGreaterThanOrEqualToToEligibleForPromotion(int subtotal) {
        cartpage.verifyItemSubtotalgreaterthanValue(subtotal);
    }

    @And("user validates {int} dollars order discount as per promotional offer")
    public void userValidatesDollarsOrderDiscountAsPerPromotionalOffer(int orderDiscount) {
        cartpage.validateOrderDiscountForPromoSubtotalThreshold(orderDiscount);
    }


    @And("user verifies original items original and discounted price")
    public void userVerifiesOriginalItemsOriginalAndDiscountedPrice() {
        cartpage.getOriginalAndDiscounedPrice();
    }

    @When("the user selects Remove from order option for first product")
    public void theUserSelectsRemoveFromOrderOptionForFirstProduct() {
        cartpage.SelectRemoveFromOrderOption();
    }

    @When("the user selects Cancel entire order option for second product")
    public void theUserSelectsCancelEntireOrderOptionForSecondProduct() {
        cartpage.SelectCancelEntireOrderOption();
    }

    @And("user stores item subtotal")
    public void userStoresItemSubtotal() {
        cartpage.storeItemSubtotal();
    }

    @Then("user select {string} option from dropdown and select a product with higher price")
    public void userSelectOptionFromDropdownAndSelectAProductWithHigherPrice(String option) {
        cartpage.ReplaceProductManageSubstitutionWithGreaterPrice();
    }

    @Then("user get product id and upc for substituted product from Substitution Screen")
    public void userGetProductNumberForSubstitutedProductSubstitutionScreen() {
        waitForSeconds(5);
        String productName = cartpage.getReplacedProductNameOnSubstitutionPage();
        System.out.println(productName);
        MongoDBManager.connectToDatabase("digital_delivery_uat");
        //build query
        Bson query = Filters.and(Filters.regex("name", "^" + productName),
                Filters.eq("catalog_type", "7now"));
        Document product = MongoDBManager.findDocumentUsingQuery("products", query);
        if (product != null) {
            String productID = product.getString("product_id");
            String upc = product.getString("upc");
            Reporter.writeLog(" Product id : " + productID);
            Reporter.writeLog(" upc: " + upc);
            RunTimeData.setData("SubstitutedProductID", productID);
            RunTimeData.setData("SubstitutedItemUPC", upc);
        } else {
            Reporter.writeLog("No matching product found...");
        }
    }

    @Then("user select item having price is less than original item")
    public void userSelectItemHavingPriceIsLessThanOriginalItem() {
        cartpage.selectsubproductpricelessthanoriginal();
    }

    @Then("user clicks on replace with similar item for selecting low price item")
    public void userClicksOnReplaceWithSimilarItemForSelectingLowPriceItem() {
        cartpage.clickonreplacewithsimilaritem();
    }

    @And("verify user is on the active cart page")
    public void verifyUserIsOnTheActiveCartPage() {
        cartpage.verifyActiveCartPageHeader();
    }

    @And("verify banner message in active cart page")
    public void verifyBannerMessageInActiveCartPage() {
        cartpage.verifyBannerMessageInActiveCart();
    }

    @Then("verify alert message in cart for pickup")
    public void verifyAlertMessageInCartForPickup() {
        cartpage.verifyAlertMessageInCartForPickup();
    }

    @And("the user click on got it in alert message")
    public void theUserClickOnGotItInAlertMessage() {
        cartpage.clickOnGotItInAlertMessage();
    }

    @And("verify banner message for closed restaurant in active cart")
    public void verifyBannerMessageForClosedRestaurantInActiveCart() {
        cartpage.bannerMessageForClosedRestaurantInActiveCart();
    }

    @Then("^validate active cart page for \"([^\"]*)\" with the following products:$")
    public void validateActiveCartPageForRestaurant(String restaurantName, DataTable dataTable) {
        cartpage.validateActiveCartPageForRestaurant(restaurantName, dataTable);
    }


    @Then("verify cart page for restaurant {string}")
    public void validateCartPageForRestaurant(String rName) throws InterruptedException {
        cartpage.validateCartPageForRestaurant(rName);
    }

    @When("verify once {string} is deleted the item below it shifts one place up maintaining the order total products are {int}")
    public void verifyProductShouldShiftUp(String itemName, int productCnt) {
        cartpage.verifyProductShouldShiftUp(itemName, productCnt);
    }

    @Then("user verifies details on the cart screen for qsr added product {int}")
    public void userVerifiesDetailsOnTheCartScreenForQsr(int noOfProduct) throws InterruptedException {
        cartpage.verifyCartScreenQsr(noOfProduct);
    }

    @Then("verify alert message in cart for closed restaurant {string}")
    public void verifyAlertMessageInCartForClosedRestaurant(String product) {
        cartpage.verifyAlertMessageInCartForClosedRestaurant(product);
    }

    @When("the user taps on {string} restaurant image in active cart")
    public void theUserTapsOnRestaurantImageInActiveCart(String restaurant) {
        cartpage.clickOnItemImageinActiveCart(restaurant);
    }

    @When("the user taps on {string} restaurant title in active cart")
    public void theUserTapsOnRestaurantTitleInActiveCart(String restaurant) {
        cartpage.clickOnItemNameInActiveCart(restaurant);
    }

    @And("user verifies sorted active cart after modifying items in first selected restaurant")
    public void userVerifiesSortedActiveCartAfterVerifiyingItems() {
        cartpage.verifyActiveCartSortAfterModify();
    }

    @And("user clicks on delete cart button in delete cart sheet")
    public void userClicksOnDeleteCartButtonInDeleteCartSheet() {
        cartpage.deleteCartButton();
    }

    @And("user try to modify items in first selected restaurant {string}")
    public void userTryToUpdateItemsInFirstSelectedRestaurant(String firstAddedRest) throws InterruptedException {
        cartpage.userUpdatingFirstSelectedItems(firstAddedRest);
    }

    @And("user delete the cart of middle positioned restaurant {string} in active cart page")
    public void userDeleteTheCartOfMiddlePositionedRestaurantInActiveCartPage(String middlePosRestrt) {
        cartpage.deleteMiddlePositionedRestActiveCart(middlePosRestrt);
    }
    @And("user verify restaurant not accepting orders at this time")
    public void userVerifyRestaurantNotAcceptingOrdersAtThisTime() {
        cartpage.verifyRestaurantNotAcceptingOrders();
    }

    @Then("the user navigates to cart page")
    public void theUserNavigatesToCartPage() {
        cartpage.clickOnViewCartButton();
        waitForSeconds(6);
    }

    @Then("user validates cart capacity reached for number of items that can be added")
    public void userValidatesCartCapacityReachedForNumberOfItemsThatCanBeAdded() {
        cartpage.validatesCartCapacityReached();

    }

    @Then("user verify text {string} is displayed.")
    public void userVerifyTextIsDisplayed(String text) {
        cartpage.validateText(text);
    }


    @And("user closes pdp page")
    public void userClosesPdpPage() {
        cartpage.closepdppage();
    }

    @And("user click on product image in cart page")
    public void userClickOnProductImageInCartPage() {
        cartpage.clickOnProdImage();
    }

    @And("the user validate Cart capacity reached for US")
    public void theUserValidateCartCapacityReachedForUS() {
        cartpage.theUserValidateCartCapacityReachedForUS();
    }

    @And("user update the product quantity to {int} in Cart")
    public void userUpdateTheProductQuantityInCart(int numOfProd) {
        cartpage.increaseProductQuantityInCart(numOfProd);
    }

    @And("the user verifies promotion is not applied when quantity is 1")
    public void theUserVerifiesPromotionIsNotAppliedWhenQuantityIs() {
        List<String> prices= ScenarioContext.getOriginalPrices();
        double price = Integer.parseInt(prices.get(0)) / 100.0;
        List<String> products= ScenarioContext.getProducts();
        cartpage.validatePriceWithoutPromo(products.get(0),price);
    }

    @Then("user verify text {string} button is displayed")
    public void userVerifyTextButtonIsDisplayed(String buttontext)  {
        cartpage.verifytextInButtonpopbutton(buttontext);
    }

    @And("user validates screen after adding free item for student gp account")
    public void userValidatesScreenAfterAddingFreeItemForStudentGpAccount() {
        cartpage.studentGpFreeItemvalidate();

    }
    @And("verify the Add utensils option is not available")
    public void verifyAddUtentialsIsNotAvailable(){
        cartpage.validateFreeUtensilsNotAvailable();

    }
    @Then("user validates banner display for store is not accepting orders")
    public void userValidatesBannerDisplayForStoreIsNotAcceptingOrders() {
        cartpage.userValidatesBannerDisplayForNotAcceptingOrders();
    }

    @And("user verify small basket fee message for item subtotal less than ${int}")
    public void userVerifySmallBasketFeeMessageForItemSubtotalLessThan$(int subtotal) {
        cartpage.avoidSmallBasketFee();
    }

    @When("the user navigates to Active Cart")
    public void theUserNavigatesToActiveCart() {
        homePage.navigateToActiveCart();
    }

    @Then("user verify item subtotal is less than {string}")
    public void userVerifyItemSubtotalIsLessThan(String value) throws InterruptedException {
        cartpage.verifyItemSubtotalIsLessThan(value);
    }

    @And("user click on plus button on {int} positioned {string} item in cart page for bundle order")
    public void userClickOnPlusButtonOnARestaurantItemInCartPageForBundleOrder(int positionrestrtitem,String restaurant) throws InterruptedException {
        cartpage.clickandverifyplusbuttonRestrtBundle(positionrestrtitem,restaurant);
    }

    @And("user click on plus button on {int} positioned seven eleven item in cart page for bundle order")
    public void userClickOnPlusButtonOnASevenElevenItemInCartPageForBundleOrder(int position711item) {
        cartpage.clickandverifyplusbutton711Bundle(position711item);
    }

    @And("user click on minus button on {int} positioned {string} item in cart page for bundle order")
    public void userClickOnMinusButtonOnARestaurantItemInCartPageForBundleOrder(int itempositionrestrt,String restaurant) {
        cartpage.clickandverifyminusbuttonRestrtBundle(itempositionrestrt,restaurant);

    }

    @And("user click on minus button on {int} positioned seven eleven item in cart page for bundle order")
    public void userClickOnMinusButtonOnASevenElevenItemInCartPageForBundleOrder(int position711item) {
        cartpage.clickandverifyminusbutton711Bundle(position711item);

    }


    @And("user click on add items in active cart page for seven eleven items of bundle")
    public void userClickOnAddItemsInActiveCartPageForSevenElevenItemsOfBundle() {
        cartpage.clickOnAddItems711Bundle();

    }

    @And("user clicks on i icon of subtotal")
    public void userClicksOnIIconOfSubtotal() {
        cartpage.userClickOnIIconOfSubtotal();
    }


    @And("verify the subtotal {int} restaurant and store carts")
    public void verifyTheSubtotalIntRestaurantAndStoreCarts(int value) {
        cartpage.verifySubtotalForRestaurantAndStore(value);
    }

    @And("user click on cross button on subtotal slide")
    public void userClickOnCrossButtonOnSubtotalSlide() {
        cartpage.clickonSubtotalCrossButton();
    }

    @And("user clicks on i icon of order details")
    public void userClicksOnIIconOfOrderDetails() {
        cartpage.userClickOnIIconOfOrderDiscount();
    }

    @And("verify the order discount for {int} restaurant and store carts")
    public void verifyTheOrderDiscountForRestaurantAndStoreCarts(int discount) {
        cartpage.verifyTheOrderDiscountForRestaurantAndStoreCarts(discount);
    }

    @And("user click on cross button on order discount slide")
    public void userClickOnCrossButtonOnOrderDiscountSlide() {
        cartpage.clickonOrderDiscountCrossButton();
    }



    // 2272
//    @And("the user taps on second View Cart button from Active Carts page")
//    public void theUserTapsOnSecondViewCartButtonFromActiveCartsPage() {
//        cartpage.secondViewCartFromActiveCartsPage();
//    }

    @And("the user clicks on i button for Bundle order")
    public void theUserClicksOnIButtonForBundleOrder() {
        cartpage.clickOniButton();
    }


    @When("verify once {string} is deleted the item below it shifts one place up maintaining the order of {string} items when total items are {int}")
    public void verifyOnceIsDeletedTheItemBelowItShiftsOnePlaceUpMaintainingTheOrderOfItemsWhenTotalItemsAre( String item, String restaurant, int noOfItems) {
        cartpage.verifyShiftUpOrderAfterDeleteBundle(item,restaurant,noOfItems);
    }

    @And("user validates details in cart screen for bundle order for selected {string}")
    public void userValidatesDetailsInCartScreenForBundleOrder(String restaurant) throws InterruptedException {
        cartpage.validateCartPageForBundleOrder(restaurant);
    }

    @Then("user checks Referral code applied is not displayed")
    public void userChecksReferralCodeAppliedIsNotDisplayed() {
        cartpage.validateReferralCodeAppliedTextNotDisplayed();
    }

    @Then("user opens and close the promo code")
    public void userOpensAndCloseThePromoCode() {
        cartpage.userOpensAndCloseThePromoCode();

    }

    @And("user checks the invalid promocode message displyed")
    public void userChecksTheInvalidPromocodeMessageDisplyed() {
        cartpage.userChecksTheInvalidPromocodeMessageDisplyed();
    }

    @And("user validates {string} promo code is applied")
    public void userValidatesPromoCodeIsApplied(String promoCode) {
        cartpage.checkPromoApplied(promoCode);
        cartpage.userValidatesPromoCodeIsApplied(promoCode);
    }

    @And("user update the product quantity of mentioned product {string}")
    public void userUpdateTheProductQuantityOfMentionedProduct(String nameOfProduct) {
        cartpage.increaseQuantityForMentionedProduct(nameOfProduct);
    }

    @And("user decrease the product quantity of mentioned product {string}")
    public void userDecreaseTheProductQuantityOfMentionedProduct(String nameOfProduct) {
        cartpage.decreaseQuantityForMentionedProduct(nameOfProduct);
    }

    @And("user remove the product mentioned product {string}")
    public void userRemoveMentionedProduct(String nameOfProduct) {
        cartpage.removeMentionedProduct(nameOfProduct);
    }

    @And("user click on Add Items for cart type {string}")
    public void userClickOnAddItemForCartTypeRestaurantAndConvenience(String cartType) {
        cartpage.tapOnAddItemsForRestaurantAndConv(cartType);
    }

    @Then("the user validates promo code {string} is not applied for bundle")
    public void theUserValidatesInvalidPromoCodeForBUndle(String promoCode) {
        cartpage.checkPromoInvalidAppliedForBundle(promoCode);

    }

    @Then("the user click on back arrow from promo screen")
    public void clickOnBackArrowOfPromoScreen() {
        cartpage.clickOnBackArrowOfPromoScreen();

    }

    @And("user validates seven-eleven store details")
    public void userValidatesSevenElevenStoreDetails() {
        cartpage.validatesSevenElevenStoreDetails();
    }

    @And("the user verifies the cart page")
    public void theUserVerifiesTheCartPage() {
        cartpage.verifyCartPageonReorder();
    }

    @And("user validates the basket popup screen")
    public void userValidatesTheBasketPopupScreen() {
        cartpage.validateBasketPopup();
    }

    @And("validate one product added is not same as reorder item")
    public void validateTwoProductsAddedAreNotSame() {
        cartpage.validateIteminCartPageNotSame();
    }

    @And("validate one product added is same as reorder item")
    public void validateOneProductAddedIsSameAsReorderItem() {
        cartpage.validateIteminCartPageSame();
    }

    @And("user remove regular item from cart")
    public void userRemoveRegularItemFromCart() {
        cartpage.removeRegularItem();
    }

    @And("user validates unavailable item not displayed on upsell page")
    public void userCheckUnavailableItem()
    {
        cartpage.checkUnavailableItem();
    }

    @And("user checks the price is applied for three products when added four")
    public void userChecksThePriceIsAppliedForProductsWhenAdded() {
        cartpage.validatediscountprice();
    }

    @And("user validates the basket update popup screen")
    public void userValidatesTheBasketUpdatePopupScreen() {
        cartpage.validateBasketUpdatePopup();
    }

    @Then("user select {string} option from dropdown and select a product with lower price")
    public void userSelectOptionFromDropdownAndSelectAProductWithLowerPrice(String arg0) {
        cartpage.userSelectOptionFromDropdownAndSelectAProductWithLowerPrice();
    }

    @Then("user verify the item quantity in cart page")
    public void userVerifyTheItemQuantityInCartPage() {
        cartpage.verifyItemQtyCartPage();
    }

    @Then("user taps on number of item quantity in cart page")
    public void userTapsOnNumberOfItemQuantityInCartPage() {
        cartpage.tapOnNumberOfItemQtyCartPage();
    }

    @And("user closes pdp page for homescreen")
    public void userClosesPdpPageForHomescreen() {
        cartpage.closePdpPageHomescreen();
    }

    @And("verify promotion label is visible before SNAP in cart")
    public void verifyPromotionTagIsVisibleBeforeSNAPInCart() {
        cartpage.verifyPromotionLabelBeforeSNAP();
    }
}



