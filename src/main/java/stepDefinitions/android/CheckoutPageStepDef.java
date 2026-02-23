package stepDefinitions.android;

import base.CommonActions;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageObjects.CartPage;
import pageObjects.CheckOutsPage;
import pageObjects.PageManager;
import utils.Reporter;
import utils.RunTimeData;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static utils.WaitUtils.waitForSeconds;


public class CheckoutPageStepDef extends CommonActions {

    PageManager pages = PageManager.getInstance();
    CheckOutsPage checkoutsPage = pages.getCheckOutsPage();
    CartPage cartPage = pages.getCartPage();

    @Then("user click on back arrow")
    public void clickOnBackBtn() throws InterruptedException {
        checkoutsPage.clickOnBackBtn();

    }

    @Then("user input the value {string} as a driver tip")
    public void typeOnDriverTipBox(String input) throws InterruptedException {
        checkoutsPage.driverTipInputBox(input);

    }

    @Then("user click on close cart summary")
    public void clickOnCloseCartSummary() throws InterruptedException {
        checkoutsPage.clickOnCloseCartSummary();

    }

    @Then("user calculate sum of {int} item in checkout page for pickup")
    public void calculateSumOfItem(int value) throws InterruptedException {
        checkoutsPage.calculateItemsSubtotal(value);

    }

    @Then("user calculate cart summary of {int} items in checkout page")
    public void calculateCartSummary(int value) throws InterruptedException {
        checkoutsPage.calculateCartSummary(value);

    }

    @Then("user calculate sum of the item")
    public void calculateSumOfItem() throws InterruptedException {
        checkoutsPage.calculatedTheTotalPrice();

    }

    @Then("user calculate sum of two items")
    public void calculateTwoItems() throws InterruptedException {
        checkoutsPage.calculatedTwoItems();

    }

    @Then("user calculate sum of three items")
    public void calculateThreeItems() throws InterruptedException {
        checkoutsPage.calculatedThreeItems();

    }

    @Then("user click on driver tip arrow")
    public void clickOnDriverTip() throws InterruptedException {
        checkoutsPage.clickOnDriverTipArrow();

    }

    @Then("user validate partial text {string} is displayed")
    public void textIsDisplayedOrNot(String text) throws InterruptedException {
        waitForSeconds(2);
        checkoutsPage.textIsDisplayedOrNot(text);

    }

    @Then("user calculate bottle deposit fee plus convenience fee plus small basket fee and plus tax equal to taxes and fees")
    public void calculatedTaxesAndFeesForBottleConBasketAndTax() throws InterruptedException {
        checkoutsPage.calculatedTaxesAndFeesForBottleConBasketAndTax();

    }

    @Then("user calculate convenience fee plus small basket fee and plus tax equal to taxes and fees")
    public void calculateTaxesAndFeesForConBasketAndTax() throws InterruptedException {
        checkoutsPage.calculatedTaxesAndFeesForConBasketAndTax();
    }

    @Then("user close taxes and fees details")
    public void closeOnTaxesAndFeeDetails() throws InterruptedException {
        checkoutsPage.closeOnTaxesAndFeeDetails();
    }

    @Then("user click on taxes and fee icon")
    public void clickOnTaxesAndFeeIcon() throws InterruptedException {
        checkoutsPage.tapOnTaxesAndFeeIcon();
    }

    @Then("user click on taxes and fee icon for delivery")
    public void clickOnTaxesAndFeeIconForDelivery() throws InterruptedException {
        checkoutsPage.tapOnTaxesAndFeeIconForDelivery();
    }

    @And("user is navigated to checkout screen")
    public void validateCheckoutScreenFields() throws InterruptedException {
        checkoutsPage.validateCheckoutScreenFields();
    }

    @Then("click on view order status")
    public void clickOnViewOrderStatus() throws InterruptedException {
        checkoutsPage.getOrderStatus("StoreID", "OrderID");
        //Reporter.writeLog("Clicked on view order status");
    }

    @Then("click on view order status and get {string}")
    public void clickOnViewOrderStatusAndStoreOrderIdWithJavaThread(String orderIdVariable) throws InterruptedException {
        waitForSeconds(10);
        checkoutsPage.getOrderStatusWithJavaThread(orderIdVariable.trim());
        String order = RunTimeData.getData(orderIdVariable, String.class);
        Reporter.writeLog("Order Id is " + order);
    }

    @Then("click on view order status and get {string} and {string}")
    public void clickOnViewOrderStatusAndStoreOrderId(String storeIdVariable, String orderIdVariable) {

        checkoutsPage.getOrderStatus(storeIdVariable.trim(), orderIdVariable.trim());
        String order = RunTimeData.getData(orderIdVariable, String.class);
        Reporter.writeLog("Order Id is " + order);
        // Reporter.writeLog("Clicked on view order status");
    }

    @And("the user enters mobile number {string} on checkout page")
    public void theUserEntersMobileNumberOnCheckoutPage(String num) {
        checkoutsPage.changeContactNumberCheckout(num);
    }


    @Then("following fees should be displayed")
    public void verifyFeesDisplayed(DataTable dataTable) throws InterruptedException {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> row : rows) {
            String feeName = row.get("Fee Name");
            String expectedValue = row.get("Expected Value");
            String valueText = checkoutsPage.getFeeAmountByText(feeName);

            String cleanedValue = valueText.replaceAll("[^\\d.]", "");
            try {
                double value = Double.parseDouble(cleanedValue);
                System.out.println(value);
                switch (expectedValue.toLowerCase()) {
                    case "equal_to_0":
                        Assert.assertEquals(value, 0.00);
                        Reporter.writeLog(feeName + " is displayed and is equal to 0");
                        break;
                    case "greater_than_0":
                        Assert.assertTrue(value > 0.00, "Expected fee '" + feeName + "' to be greater than 0");
                        Reporter.writeLog(feeName + " is displayed and is greater than 0");
                        break;
                    default:
                        Assert.fail("Invalid expected type for '" + feeName + "': " + expectedValue);
                }
            } catch (NumberFormatException e) {
                Assert.fail("Invalid number format for fee '" + feeName + "': " + valueText);
            }
        }
        checkoutsPage.closeOnTaxesAndFeeDetails();
    }

    @And("user validate tax available for {string}")
    public void userValidateEcoFeeOrNoTaxFee(String typeFee) {
        checkoutsPage.validateEcoFeeAndNoTaxFee(typeFee);
    }

    @And("the user navigates to Order Details")
    public void theUserNavigatesToOrderDetails() {
        checkoutsPage.navigateToOrderDetails();
    }

    @And("the user taps on Cart Summary")
    public void theUserTapsOnCartSummary() {
        checkoutsPage.openCartSummary();
    }

    @And("the user close cart summary")
    public void theUserCloseCartSummary() {
        checkoutsPage.closeCartSummary();
    }

    @And("the user go back from Order Details")
    public void theUserGoBackFromOrderDetails() {
        checkoutsPage.goBackOrderDetails();
    }


    @And("verify order details on checkout page {string}")
    public void verifyOrderDetailsOnCheckoutPage(String mobile_No) throws InterruptedException, IOException {
        checkoutsPage.delivery_checkOutPage_Validation(mobile_No);
    }

    @And("verify order details on pickup checkout page")
    public void verifyOrderDetailsOnPickupCheckoutPage() throws InterruptedException, IOException {
        checkoutsPage.checkOutPage_Validation();
    }

    @And("Validate Order Discount section with {string} value on checkout screen")
    public void validateOrderDiscountSectionWith$ValueOnCheckoutScreen(String orderDiscoountValueAtualText) throws InterruptedException {
        checkoutsPage.validateOrderDiscountSectionWithValueOnCheckoutScreen(orderDiscoountValueAtualText);

    }

    @Then("user validates checkout screen for {string},{string},{string}")
    public void userValidatesCheckoutScreenFor(String mobileNUmber, String type, String storeId) throws IOException, InterruptedException {
        waitForSeconds(2);
        checkoutsPage.verifyCheckoutHeader();
        if (type.equalsIgnoreCase("delivery")) {
            checkoutsPage.validateDeliveryTime();
            checkoutsPage.validateDeliveryAddress(storeId);
            checkoutsPage.validateMobNumCheckout(mobileNUmber);
            checkoutsPage.validateContactNumberOverlayCheckout();
            checkoutsPage.validateMobNumCheckout(mobileNUmber);
            checkoutsPage.validateDriverInstructions("Leave at door", "");
            checkoutsPage.scrollDown();
            checkoutsPage.validateTotalDelivery();
            checkoutsPage.validateDriversTip();
        } else if (type.equalsIgnoreCase("pickup")) {
            checkoutsPage.validatePickUpTime();
            checkoutsPage.validatePickUpStore(storeId);
            checkoutsPage.validateMobNumCheckout(mobileNUmber);
            checkoutsPage.validateContactNumberOverlayCheckout();
            checkoutsPage.validateMobNumCheckout(mobileNUmber);
            checkoutsPage.scrollDown();
            checkoutsPage.validateTotalPickup();
        }
        checkoutsPage.scrollUp();
        checkoutsPage.openCartSummary();
        checkoutsPage.closeCartSummary();
        checkoutsPage.scrollDown();
        checkoutsPage.getItemSubTotalValue();
        checkoutsPage.scrollDown();
        checkoutsPage.tapOnTaxesAndFeeIconForDelivery();
        checkoutsPage.validateTaxesAndFeesPopup();
        checkoutsPage.closeOnTaxesAndFeeDetails();
        // checkoutsPage.validatePaymentMethod();
    }

    @And("user click on back btn from the Checkout page")
    public void userClickOnBackBtnOnTheCheckoutPage() {
        checkoutsPage.clickOnBackBtn();
    }

    @And("user verifies checkout page when OrderType is {string}, store is {string}")
    public void userVerifiesCheckoutPageWhenOrderTypeIsStoreIs(String orderType, String storeID) throws IOException, InterruptedException {
        checkoutsPage.verifiesCheckoutPage(orderType, storeID);
    }

    @And("user validates price Summary on checkout screen when products added are {int} for {string} and country {string}")
    public void userValidatesItemSubtotalOnCheckoutScreen(int noOFProducts, String orderType, String country) throws InterruptedException {
        checkoutsPage.verifiesCartSummaryAndPriceSummary(noOFProducts, orderType, country);

    }

    @Then("user updates contact number in checkout screen to {string}")
    public void userUpdatesContactNUmberInChecktoutScreen(String updateNumber) throws IOException, InterruptedException {
        checkoutsPage.changeContactNumberCheckout(updateNumber);
    }

    @Then("user validates checkout screen for contact number {string}")
    public void validateContactNUmberInChecktoutScreen(String number) throws IOException, InterruptedException {
        checkoutsPage.validateMobNumCheckout(number);
    }

    @And("user validates driver instructions in checkout screen for {string} and message {string}")
    public void validateDriverInstructionsInChecktoutScreen(String driverInstruction, String instructionMessage) throws IOException, InterruptedException {
        checkoutsPage.validateDriverInstructions(driverInstruction, instructionMessage);
    }

    @And("user validates no update of driver instructions in checkout screen for {string} and message {string}")
    public void validateNoUpdateOfDriverInstructionsInChecktoutScreen(String driverInstruction, String instructionMessage) throws IOException, InterruptedException {
        checkoutsPage.validateNoUpdateOfDriverInstructions(driverInstruction, instructionMessage);
    }

    @And("user validates update of driver instructions in checkout screen for {string} and message {string}")
    public void validateUpdateOfDriverInstructionsInChecktoutScreen(String driverInstruction, String instructionMessage) throws IOException, InterruptedException {
        checkoutsPage.validateUpdateOfDriverInstructions(driverInstruction, instructionMessage);
    }

    @When("User clicks on pay button")
    public void pay() throws InterruptedException, IOException {
        waitForSeconds(2);
        checkoutsPage.ClickonPay();
        waitForSeconds(2);
    }

    @And("user clicks on close button")
    public void clickClosebutton() {
        checkoutsPage.clickonClose();
    }

    @Then("user verifies order status in home page")
    public void orderstatus() {
        checkoutsPage.orderstatus();
    }


    @Then("user verifies item subtotal on checkout")
    public void itemsubtotal() throws InterruptedException {
        scrollToText("Total");
        Double itemSubTotalValue = checkoutsPage.itemsubotal();
        RunTimeData.setData("ItemSubTotal", itemSubTotalValue);
       // scrollDown();
        Double totalPrice = checkoutsPage.totalPrice();
        RunTimeData.setData("TotalPrice", totalPrice);
        Assert.assertTrue(getWebElements("Payment Methods not available at the moment.").isEmpty(),"'Payment Methods not available at the moment.' message is displayed at the checkout page.");
    }

    @Then("convenience fees should be displayed")
    public void verifyConvenienceFeesDisplayed(DataTable dataTable) throws InterruptedException {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        String feeName = null;
        String expectedValue = null;
        for (Map<String, String> row : rows) {
            feeName = row.get("Fee Name");
            expectedValue = row.get("Expected Value");
        }
        checkoutsPage.verifyConvenienceFeesDisplayed(feeName, expectedValue);
    }

    @Then("the user updates incorrect contact number {string} and cancels")
    public void theUserUpdatesIncorrectContactNumberAndCancels(String mobileNumber) {
        checkoutsPage.updateContactNumber(mobileNumber);
        checkoutsPage.clickOnCrossBtn();
    }

    @Then("the user updates correct contact number {string} and done")
    public void theUserUpdatesCorrectContactNumberAndDone(String mobileNumber) {
        checkoutsPage.updateContactNumber(mobileNumber);
        checkoutsPage.clickOnDoneBtn();
    }

    @And("verify the bag fee should be {double}")
    public void verifyTheBagFeeShouldBe(double expectedValue) {
        checkoutsPage.validateBagFee(expectedValue);
    }

    @Then("user click on x icon")
    public void userClickOnXIcon() {
        checkoutsPage.clickCrossButton();
    }

    @Then("the user taps on i button in the Taxes and Fees")
    public void theUserTapsOnIButtonInTheTaxesAndFees() throws InterruptedException {
        // checkoutsPage.tapOniButtonInTaxesandFees_();
        checkoutsPage.tapOniButtonInTaxesAndFees_();

    }

    @And("verify pickup elements on checkout screen are visible for section {string}")
    public void verifyPickupElementsOnCheckoutScreenAreVisibleForSection(String elementType) throws InterruptedException {
        switch (elementType.toLowerCase()) {
            case "pickup time":
                checkoutsPage.validateCheckOutScreenForPickup_PickupTimeSectionIsDisplayed();
                break;
            case "cart summary":
                checkoutsPage.validateCheckOutScreenForPickup_CartSummarySectionIsDisplayed();
                break;
            case "item subtotal":
                checkoutsPage.validateCheckOutScreenForPickup_ItemSubTotalSectionIsDisplayed();
                break;
            case "taxes and fees":
                checkoutsPage.validateCheckOutScreenForPickup_TaxesAndFeesPopupSectionIsDisplayed();
                break;
            case "total":
                checkoutsPage.validateCheckOutScreenForPickup_TotalSectionIsDisplayed();
                break;
            case "pay button":
                checkoutsPage.validateCheckOutScreenForPickup_PayButtonIsDisplayed();
                break;
            default:
                throw new IllegalArgumentException("Unknown element type: " + elementType);
        }
    }

    @And("verify pickup elements on checkout screen are visible for section {string} with {string}")
    public void verifyPickupElementsOnCheckoutScreenAreVisibleForSectionWith(String elementType, String value) {
        switch (elementType.toLowerCase()) {
            case "pickup store":
                checkoutsPage.validateCheckOutScreenForPickup_PickupStoreAddressSectionIsDisplayed(value);
                break;
            case "your contact number":
                checkoutsPage.validateCheckOutScreenForPickup_ContactNumberSectionIsDisplayed(value);;
                break;
            case "update contact number":
                checkoutsPage.validateCheckOutScreenForPickup_UpdateContactNumber(value);;
                break;
            default:
                throw new IllegalArgumentException("Unknown element type: " + elementType);
        }
    }

    @And("verify pickup elements on checkout screen are visible for section {string} {string}")
    public void verifyPickupElementsOnCheckoutScreenAreVisibleForSection(String elementType, String country) {
        if (elementType.equalsIgnoreCase("payment method") && country.equals("US")) {
            checkoutsPage.validateCheckOutScreenForPickup_PaymentMethodSectionIsDisplayed(country);
        }
    }

    @Then("user verify checkout page for {string} {string}")
    public void verifyCheckOutPage(String order, String store) throws IOException, InterruptedException {

        checkoutsPage.verifiesCheckoutPage(order, store);
    }

    @And("verify delivery elements are not visible on checkout screen for pickup")
    public void verifyDeliveryElementsAreNotVisibleOnCheckoutScreenForPickup() {
        checkoutsPage.checkOutScreenForPickup_ValidateDeliveryElementsAreNotVisible();

    }

    //Amruta
    @Then("the user taps on i button in the Taxes & Fees")
    public void theUserTapsOnIButtonInTheTaxesFees() throws InterruptedException {
        checkoutsPage.tapOniButtonInTaxesAndFees();
    }

    @And("verify the convenience fee should be {double}")
    public void verifyTheConvenienceFeeShouldBe(double value) {
        checkoutsPage.validateConvenienceFee(value);
    }

    @Then("verify the convenience fee should be 14.7% of cart subtotal")
    public void verifyTheConvenienceFeeShouldBeOfCartSubtotal() throws InterruptedException {

        checkoutsPage.calculateTheConvenienceFee();
    }

    @And("the user close taxes and fees popup")
    public void theUserCloseTaxesAndFeesPopup() {
        checkoutsPage.closeTaxesAndFeesPopup();
    }

    @And("user click on back button on checkout page")
    public void userClickOnBackButtonOnCheckoutPage() {
        checkoutsPage.clickOnBackBtnOnCheckout();
    }

    @And("user verifies that the delivery time is between {int} and {int} minutes")
    public void verifyDeliveryTime(int minRange, int maxRange) throws InterruptedException {
        checkoutsPage.verifyDeliveryTime(minRange, maxRange);
    }

    @When("user click on delivery time i button")
    public void clickOnDeliveryTimeiButton() {

        checkoutsPage.clickOnDeliveryTimeiButton();
    }

    @Then("user verify delivery time i button information")
    public void verifyEstimatedDeliveryInfo() {
        checkoutsPage.verifyEstimatedDeliveryMessage();
    }

    @Then("user verifies delivery time i button close buttons")
    public void verifyBothCloseButtonForEstimatedDeliveryPopup() {
        checkoutsPage.verifyBothCloseButtonForEstimatedDeliveryPopup();
    }

    @Then("verify user is on Last Chance Before Checkout page")
    public void verifyUserIsOnLastChanceBeforeCheckoutPage() {
        checkoutsPage.VerifyUpsellPage();
        waitForSeconds(5);
    }

    @And("user click on back button from upsell page")
    public void userClickOnBackButtonFromUpsellPage() {
        checkoutsPage.clickOnBackButton();

    }

    @And("verify user is on Checkout page")
    public void verifyUserIsOnCheckoutPage() {
        waitForSeconds(10);
        checkoutsPage.verifyCheckoutHeader();
    }

    @Then("user click on back button from Checkout page")
    public void userClickOnBackButtonFromCheckoutPage() {
        checkoutsPage.clickOnBackButtonFromCheckout();

    }

    @Then("verify user is on the checkout screen")
    public void verifyUserIsOnTheCheckoutScreen() {
        checkoutsPage.verifyCheckoutHeader();
    }

    @And("verify no of items in the cart summary")
    public void verifyNoOfItemsInTheCartSummary() {
        checkoutsPage.verifyNoOfitemsInCartSummary();

    }

    @Then("verify cart summary details when added products are {int}")
    public void verifyCartSummaryDetails(int noOFProducts) throws InterruptedException {
        checkoutsPage.verifyCartSummaryDetails(noOFProducts);
    }

    @And("click on back button in the checkout page")
    public void clickOnBackButtonInTheCheckoutPage() {
        checkoutsPage.clickOnBackBtnOnCheckout();
    }

    @And("user close cart summary by scrolling the page")
    public void userCloseCartSummaryByScrollingThePage() {
        checkoutsPage.closeCartSummaryByScrollingThePage();
    }

    @And("user verify pickup time should be {string}")
    public void verifyPickUpTime(String time) {
        scrollUp();
        checkoutsPage.validatePickUpTimeText(time);

    }

    @And("verify taxes and fees popup appeared with details")
    public void verifyTaxesAndFeesPopup() {
        checkoutsPage.verifyTaxesAndFeesPopup();
    }

    @Then("verify small basket fee is {string}")
    public void verifySmallBasketFee(String fee) {
        checkoutsPage.verifySmallBasketCharges(fee);
    }

    @Then("verify the Convenience fee")
    public void validateConvenienceFee() throws InterruptedException {
        checkoutsPage.calculateConvenienceFeesForNonSubscribedUser();
    }


    @Then("the default tip selected should be {string}")
    public void drivertipvalidationonscreen(String defaultTip) {
        checkoutsPage.drivertipvalidation(defaultTip);
    }


    @And("the available tip options should be {string} and {string}")
    public void drivertipvalidationforavailabletip(String first, String last) {
        checkoutsPage.drivertipvalidationAvaiableTip(first, last);
    }


    @Then("user click on back button of DriverTip")
    public void clickonbackbtndrivertip() throws InterruptedException {
        checkoutsPage.Clickondrivertipbackbtn();
    }

    @And("user click on pay button to navigate to processing page")
    public void userClickOnPayButtonToNavigateToProcessingPage() throws InterruptedException {
        checkoutsPage.clicksOnPayToProcess();
    }

    @And("User clicks on cancel order button")
    public void userClicksOnCancelOrderButton() {
        checkoutsPage.clickonCancelOrder();
    }

    @And("user validates details on processing page")
    public void userValidatesDetailsOnProcessingPage() {
        checkoutsPage.validatesDetailsinprocessingPage();
    }

    @Then("user verifies checkout screen for delivery for this {string}")
    public void userVerifiesCheckoutScreenForDeliveryforThis(String mobileNumber) throws IOException, InterruptedException {
        checkoutsPage.validateDetailsInCheckoutPage(mobileNumber);
    }

    @And("user clicks on view order status button for delivery")
    public void userClicksOnViewOrderStatusButtonForDelivery() {
        checkoutsPage.clickOnviewOrderStatus();
    }



    @And("user verifies updated address in processing page")
    public void userVerifiesUpdatedAddressInProcessingPage() {
        checkoutsPage.verifyUpdatedAddress();

    }

    @And("user navigates to home screen from checkout page")
    public void userNavigatesToHomeScreenFromCheckoutPage() {
        checkoutsPage.goBackToHomeAfterCheckout();

    }

    @And("user click on pay button for pickup")
    public void userClickOnPayButtonForPickup() throws InterruptedException {
        checkoutsPage.clickOnPayForPickup();

    }

    @And("user clicks on order details to verify updated address")
    public void userClicksOnOrderDetailsToVerifyUpdatedAddress() {
        checkoutsPage.verifyUpdatedPickupInOrderDetails();
    }

    @And("user click on pay button for delivery after cancelling order")
    public void userClickOnPayButtonForDeliveryAfterCancellingOrder() throws InterruptedException {
        checkoutsPage.clickOnPayAgainAfterCancel();
    }

    @And("user validates details on pickup checkout page for {string} {string}")
    public void userValidatesDetailsOnPickupCheckoutPageFor(String storeID, String mobileNumber) throws
            IOException, InterruptedException {
        checkoutsPage.validatePickUpTime();
        checkoutsPage.validatePickUpStore(storeID);
        checkoutsPage.validateMobNumCheckout(mobileNumber);
        checkoutsPage.validateCheckOutScreenForPickup_CartSummarySectionIsDisplayed();
        checkoutsPage.validateCheckOutScreenForPickup_ItemSubTotalSectionIsDisplayed();
        checkoutsPage.validateCheckOutScreenForPickup_TaxesAndFeesPopupSectionIsDisplayed();
//        checkoutsPage.validatePaymentMethod();
//        checkoutsPage.validateCheckOutScreenForPickup_PayButtonIsDisplayed();


    }


    //Amruta
    @Then("the user clicks on i button of Hand it to me")
    public void theUserClicksOnIButtonOfHandItToMe() throws InterruptedException {
        checkoutsPage.clickOnIbuttonOfHandItToMe();
    }

    @And("verify Delivery of Restricted Items popup")
    public void verifyDeliveryOfRestrictedItemsPopupTitleWithMessage() {
        checkoutsPage.validateDeliveryOfRestrictedItemsPopupTitleWithMes();
    }

    @And("the user taps on Close button")
    public void theUserTapsOnCloseButtonOfDeliveryOfRestrictedItemsPopup() {
        checkoutsPage.tapOnCloseButtonOfDeliveryOfRestrictedItemsPopup();
    }

    @Then("the user clicks on Hand it to me field arrow")
    public void theUserClicksOnHandItToMeFieldArrow() {
        checkoutsPage.clickOnHandItToMeArrow();
    }

    @And("verify Driver Instructions popup message and Add a note for the driver fields")
    public void validateDriverInstructionsPopupWithMessageAndAddANoteForTheDriverFields() {
        checkoutsPage.validateDriverInstructionsPopup();
    }

    @And("the user adds the text {string} in Add a note field")
    public void theUserAddTheTextUptoCharactersInAddANoteField(String noteText) {
        checkoutsPage.addTextInAddNoteField(noteText);
    }

    @And("the user taps on Done button")
    public void theUserTapsOnDoneButton() throws InterruptedException {
        checkoutsPage.clickOnDoneButton();
    }

    @Then("user validates checkout screen {string},{string},{string}")
    public void userValidatesCheckoutScreen(String mobileNUmber, String type, String storeId) throws IOException, InterruptedException {
        checkoutsPage.verifyCheckoutHeader();
        if (type.equalsIgnoreCase("delivery")) {
            checkoutsPage.validateDeliveryTime();
            checkoutsPage.validateDeliveryAddress(storeId);
            checkoutsPage.validateMobNumCheckout(mobileNUmber);
            checkoutsPage.verifyDriverInstructionTextOnCheckout();
            checkoutsPage.verifyHandItToMeFieldIsSelectedByDefault();
            checkoutsPage.scrollInCheckout();
            checkoutsPage.validateTotalDelivery();
            checkoutsPage.validateDriversTip();
        } else {
            checkoutsPage.scrollUp();
            checkoutsPage.openCartSummary();
            checkoutsPage.closeCartSummary();
            checkoutsPage.getItemSubTotalValue();
            checkoutsPage.scrollInCheckout();
            checkoutsPage.validateTaxesAndFeeIconForDelivery();
//            checkoutsPage.validatePaymentMethodSection();
        }
    }


    @And("user clicks on view order status button for pickup")
    public void userClicksOnViewOrderStatusButtonForPickup() {
        checkoutsPage.clickOnviewOrderStatus();
    }



    @Then("verify delivery fee is {string}")
    public void verifyDeliveryFee(String fee) throws InterruptedException, IOException {
//        Assert.assertTrue(checkoutsPage.isDeliveryFeeZero(), "$0.00");
        checkoutsPage.verifyDeliveryFeeOnOrderDetailsPage(fee);
    }

    @Then("verify delivery fee")
    public void verifyDeliveryFees() throws InterruptedException {
        Assert.assertEquals(checkoutsPage.getDeliveryFee2(), "3.99");
    }

    @Then("the user go back to previous page from checkout page")
    public void theUserGoBackToPreviousPageFromCheckoutPage() {
        checkoutsPage.pressBackButtonFromCheckout();
    }

    @And("validate order has been canceled on order status page")
    public void validateOrderCancelledStatus() {
        checkoutsPage.validateOrderCancelledStatus();
    }


    @And("verify the ID Verification Required message for pickup")
    public void verifyTheIDVerificationRequiredMessageforpickup() {
        checkoutsPage.validateTheIdVerificationRequiredMessageforpickup();
    }

    @And("user scrolls up and enters new mobile number {string} {string} on checkout page")
    public void userScrollsUpAndEntersNewMobileNumberOnCheckoutPage(String num, String newNum) throws InterruptedException {
        checkoutsPage.scrollUpAndEnterMobNumCheckout(num, newNum);
    }

    @And("user validates updated contact number {string} on order details page")
    public void userValidatesUpdatedContactNumber(String num) throws InterruptedException {
        checkoutsPage.userValidateUpdatedContactNumber(num);
    }

    @And("verify order details on checkout for delivery {string}")
    public void verifyOrderDetailsOnCheckoutForDelivery(String num) throws InterruptedException {
        checkoutsPage.validateCheckoutDelivery(num);
    }

    @And("user makes payment")
    public void userMakesPayment() throws InterruptedException {
        checkoutsPage.payWithDefault();
    }

    @And("get order id for db validation {string}")
    public void getOrderIdForDbValidation(String orderIdVariable) {
        checkoutsPage.getOrderIdForDBValidation(orderIdVariable);
    }

    @And("user verifies for pickup delivery details are not present in checkout")
    public void userVerifiesForPickupDeliveryDetailsAreNotPresentInCheckout() {
        checkoutsPage.verifiesDeliveryDetailsNotPresent();
    }

    @And("capture the total cart price")
    public void captureTheTotalCartPrice() {
        checkoutsPage.captureTotalCartPrice();
    }

    @And("Click on i in the Taxes & Fees and verify popup screen")
    public void clickOnIInTheTaxesFeesAndVerifyPopupScreen() {
        checkoutsPage.clickOnIInTheTaxesFeesAndVerifyPopupScreen();
    }

    @And("Verify the Convenience fee")
    public void verifyTheConvenienceFee() {
        checkoutsPage.verifyTheConvenienceFee();
    }

    @And("Verify the Small Basket fee")
    public void verifyTheSmallBasketFee() {
        checkoutsPage.verifyTheSmallBasketFee();
    }

    @Then("close Taxes & Fees pop up screen")
    public void closeTaxesFeesPopUpScreen() {
        checkoutsPage.closeTaxesFeesPopUpScreen();
    }

    @Then("Go back to the Cart Page and add the Items")
    public void goBackToTheCartPageAndAddTheItems() {
        checkoutsPage.goBackToTheCartPageAndAddTheItems();
    }

    @And("Verify the Small Basket fee after adding items")
    public void verifyTheSmallBasketFeeAfterAddingItems() {
        checkoutsPage.verifyTheSmallBasketFeeAfterAddingItems();
    }

    @And("Verify the Small Basket fee for CA")
    public void verifyTheSmallBasketFeeForCA() {
        checkoutsPage.verifyTheSmallBasketFeeForCA();
    }

    @And("instruction message upto {int} characters long")
    public void instructionMessageUptoCharactersLong(int count) {
        checkoutsPage.instructionMessageUptoCharacters(count);
    }

    @And("capture the order discount")
    public void captureTheOrderDiscount() {
        checkoutsPage.captureOrderDiscountPrice();
    }

    @And("verify Driver Instruction text")
    public void validateDriverInstructionTextOnCheckout() {
        checkoutsPage.verifyDriverInstructionTextOnCheckout();
    }

    @And("verify Leave at door field is selected by default")
    public void validateLeaveAtDoorFieldIsSelectedByDefault() {
        checkoutsPage.verifyLeaveAtDoorFieldIsSelectedByDefault();
    }

    @And("the user clicks on Leave at door field arrow")
    public void theUserClicksOnLeaveAtDoorFieldArrow() {
        checkoutsPage.clicksOnLeaveAtDoorFieldArrow();
    }

    @And("verify Driver Instructions popup details")
    public void validateDriverInstructionsPopupWithAllTheDetails() {
        checkoutsPage.verifyDriverInstructionsPopupDetails();
    }

    @And("verify Hand it to me option is selected by default")
    public void verifyHandItToMeOptionIsSelectedByDefault() {
        checkoutsPage.verifyHandItToMeFieldIsSelectedByDefault();
    }

    @And("verify Leave at door option is not available")
    public void verifyLeaveAtDoorOptionIsNotAvailable() {
        checkoutsPage.leaveAtDoorFieldIsNotDisplay();
    }

    @And("verify the ID Verification Required message")
    public void verifyTheIDVerificationRequiredMessage() {
        checkoutsPage.validateTheIdVerificationRequiredMessage();
    }


    @And("verify added note display correct below Hand it to me section and inside Add Note section")
    public void verifyAddedNoteDisplayCorrectBelowHandItToMeSectionAndInsideAddNoteSection() {
        checkoutsPage.addedNoteDisplayOnCheckoutAndInAddNote();
    }

    @And("user updates contact number {string} and click on close Button")
    public void userUpdatesContactNumberAndClickOnCloseButton(String updateNumber) {
        checkoutsPage.changeContactNumberCheckoutAndClickOnCloseButton(updateNumber);
    }



    @Then("user verifies driver tip")
    public void userVerifiesDriverTip() {
        checkoutsPage.userVerifiesDriverTip();
    }

    @Then("user clicks on i button")
    public void userClicksOn_iButton() {
        checkoutsPage.userClicksOn_iButton();
    }

    @Then("user clicks on arrow beside Driver tip")
    public void userClicksOnArrowBesideDriverTip() {
        checkoutsPage.userClicksOnArrowBesideDriverTip();
    }

    @Then("user selecting  and clicks on Add Tip")
    public void userSelecting$4AndClicksOnAddTip() {
        checkoutsPage.userSelecting$4AndClicksOnAddTip();
    }

    @Then("user clicks on the arrow button again  and clicks on option")
    public void userClicksOnTheArrowButtonAgainAndClicksOnOption() {
        checkoutsPage.userClicksOnTheArrowButtonAgainAndClicksOnOption();
    }

    @Then("user will update tip accordingly ")
    public void userWillUpdateTipAccordingly() {
        checkoutsPage.userWillUpdateTipAccordingly();
    }

    @Then("user clicks on Add Tip again")
    public void userClicksOnAddTipAgain() {
        checkoutsPage.userClicksOnAddTipAgain();
    }

    @Then("user  will go inside the Driver's tip")
    public void userWillGoInsideTheDriverSTip() {
        checkoutsPage.userWillGoInsideTheDriverSTip();
    }

    @Then("user clicks on")
    public void userClicksOn() {
        checkoutsPage.userClicksOn();
    }

    @Then("user clicks on pay button")
    public void userClicksOnPayButton() throws InterruptedException {
        checkoutsPage.userClicksOnPayButton();
    }

    @Then("user clicks on Not Now button")
    public void userClicksOnNotNowButton() {
        checkoutsPage.userClicksOnNotNowButton();
    }

    @Then("user selecting $4")
    public void userSelecting$4() {
        checkoutsPage.userSelecting$4();
    }

    @Then("clicks on Add Tip")
    public void clicksOnAddTip() {
        checkoutsPage.clicksOnAddTip();
    }

    @Then("user clicks on the arrow button again")
    public void userClicksOnTheArrowButtonAgain() {
        checkoutsPage.userClicksOnTheArrowButtonAgain();
    }

    @Then("clicks on option Other")
    public void clicksOnOptionOther() {
        checkoutsPage.clicksOnOptionOther();
    }

    @Then("user will update tip accordingly $20")
    public void userWillUpdateTipAccordingly$20() {
        checkoutsPage.userWillUpdateTipAccordingly$20();
    }

    @Then("user clicks on X")
    public void userClicksOnX() {
        checkoutsPage.userClicksOnX();
    }

    @Then("user clicks on addTip to confirm Tip")
    public void userClicksOnAddTipToConfirmTip() {
        checkoutsPage.userClicksOnAddTipToConfirmTip();
    }

    @Then("user clicks on View Order Staus")
    public void userClicksOnViewOrderStaus() {
        checkoutsPage.userClicksOnViewOrderStaus();
    }

    @Then("user clicks on order details to see driver Tip Added")
    public void userClicksOnOrderDetailsToSeeDriverTipAdded() throws InterruptedException {
        checkoutsPage.userClicksOnOrderDetailsToSeeDriverTipAdded();

    }

    @Then("verify small basket fee in order details Page")
    public void verifySmallBasketFeeInOrderDetailsPage() throws InterruptedException {
        checkoutsPage.verifySmallBasketFeeInOrderDetailsPage();
    }

    @And("user close the driver tip popup")
    public void closedrivertippopup(){
        checkoutsPage.drivertipclosepopup();
    }

    @And("verify the convenience fee should be {double} of cart subtotal")
    public void verifyTheConvenienceFeeShouldBeOfCartSubtotal(double value) throws InterruptedException {
        checkoutsPage.calculateTheConvenienceFee_10(value);
    }
    @And("user navigates to home screen from checkout page for qsr")
    public void userNavigatesToHomeScreenFromCheckoutPageForQsr() {
        checkoutsPage.goBackToHomeAfterCheckoutForQsr();

    }

    @Then("user validates checkout screen for {string},{string}")
    public void userValidatesCheckoutScreenFor(String mobileNumber, String type) throws IOException, InterruptedException {
      checkoutsPage.verifyCheckoutHeader();
            checkoutsPage.validateDeliveryTime();
            checkoutsPage.validateMobNumCheckout(mobileNumber);
            checkoutsPage.validateContactNumberOverlayCheckout();
            checkoutsPage.validateMobNumCheckout(mobileNumber);
            checkoutsPage.validateDriverInstructions("Leave at door", "");
            checkoutsPage.validateDriversTip();
            checkoutsPage.openCartSummary();
            checkoutsPage.closeCartSummary1();
            checkoutsPage.scrollDown();
            checkoutsPage.validateTotalDelivery();


        //checkoutsPage.scrollUp();

        //checkoutsPage.scrollDown();
        checkoutsPage.getItemSubTotalValue();
        checkoutsPage.tapOnTaxesAndFeeIconForDelivery();
        checkoutsPage.validateTaxesAndFeesPopup();
        checkoutsPage.closeOnTaxesAndFeeDetails();
        // checkoutsPage.validatePaymentMethod();
    }


    @And("user click on mobile number checkout")
    public void userClickOnMobileNumberCheckout() {
        checkoutsPage.clickOnMobileCheckout();

    }


    @And("user validates default selected driver instruction Leave at door")
    public void userValidatesDefaultSelectedDriverDip() {
        scrollUp();
        checkoutsPage.verifyLeaveAtDoorFieldIsSelectedByDefault();

    }

    @And("user updates driver instructions to {string}")
    public void userUpdatesDriverInstructionsTo(String handtome) throws InterruptedException {
        checkoutsPage.clicksOnLeaveAtDoorFieldArrow();
        checkoutsPage.verifyDriverInstructionsPopupDetails();
        checkoutsPage.updateDelInstructionHandtome(handtome);
    }

    @And("user verifies able to exit from Driver instructions")
    public void userVerifiesAbleToExitFromDriverInstructions() {
        checkoutsPage.verifyUserExitDriverInstructions();


    }

    @And("user validates checkout page for {string},{string}")
    public void userValidatesCheckoutPageFor(String mobileNumber, String type) throws InterruptedException {
        checkoutsPage.verifyCheckoutHeader();
        checkoutsPage.validateDeliveryTime();
        checkoutsPage.validateMobNumCheckout(mobileNumber);
        checkoutsPage.validateContactNumberOverlayCheckout();
        checkoutsPage.validateMobNumCheckout(mobileNumber);
        checkoutsPage.validateDriverInstructions("Leave at door", "");
        checkoutsPage.scrollDown();
        checkoutsPage.validateDriversTip();

        checkoutsPage.scrollUp();
        checkoutsPage.openCartSummary();
        checkoutsPage.closeCartSummary1();
        checkoutsPage.scrollDown();
        checkoutsPage.getItemSubTotalValue();
        checkoutsPage.scrollDown();
//        checkoutsPage.tapOnTaxesAndFeeIconForDelivery();
//        checkoutsPage.validateTaxesAndFeesPopup();
//        checkoutsPage.closeOnTaxesAndFeeDetails();
    }

    @And("user validate order status page after out for delivery status for restaurant {string}")
    public void verifyOrderStatusPageWhenDriverOutForDeliveryForRestaurant(String restaurantName) {
        checkoutsPage.verifyOrderStatusPageWhenDriverOutForDeliveryForRestaurant(restaurantName);
    }

    @And("user close Bonus offer popup")
    public void userCloseBonusOfferPopup() {
        checkoutsPage.userCloseBonusOfferPopups();
    }

    @And("user validates price Summary on checkout screen with applicable discount when products added are {int} for {string} and country {string}")
    public void verifiesCartSummaryAndPriceSummaryWithDiscountValidation(int noOFProducts, String orderType, String country) throws InterruptedException {
        checkoutsPage.verifiesCartSummaryAndPriceSummaryWithDiscountValidation(noOFProducts, orderType, country);

    }

    @And("user Select the payment method charvon")
    public void userSelectThePaymentMethodCharvon() throws IOException, InterruptedException {
        checkoutsPage.addPaymentMethodinCheckout();
    }

    @Then("verify the convenience fee should be {double} of the cart subtotal")
    public void verifyTheConvenienceFeeShouldBeOfCartSubtotal_(double percentage) throws InterruptedException {
        Double convenienceFeeValue = checkoutsPage.calculateAndValidateConvinienceFee(percentage);
        RunTimeData.setData("ConvenienceFeeCheckout", convenienceFeeValue);
    }

    @Then("user verifies under driver tip of item subtotal")
    public void userVerifiesUnderDriverTipOfItemSubtotal() {
        checkoutsPage.userVeriesItemSubTotal();
    }

    @And("verify the Checkout page for {string}")
    public void verifyCheckoutPageFields(String checkoutField) {
        checkoutsPage.validateCheckoutPageIndividualElement(checkoutField);

    }

    @And("verify order details on checkout for delivery {string} for {string}")
    public void verifyOrderDetailsOnCheckoutForDeliveryFor(String mobilenum, String restrt) throws InterruptedException {
        checkoutsPage.validateCheckoutPageRestrt(mobilenum,restrt);
    }

    @Then("click on i button of Taxes & Fees and verify the screen")
    public void verifyIButtonOfTaxesFees() throws InterruptedException {
        checkoutsPage.tapOniButtonInTaxesAndFees();
        checkoutsPage.calculatedTaxesAndFeesForConBasketAndTax();
        checkoutsPage.closeTaxesAndFeesPopup();
    }

    @Then("user Click again on Add payment Chevron")
    public void userClickAgainOnAddPaymentChevron() {
        checkoutsPage.clickAddChevron();
    }

    @And("the user Click On CashBack Toggle Button in Cart")
    public void theUserClickOnCashBackToggleButtonInCart(){
        checkoutsPage.validateCashBackToggleButton();
    }

    @When("the user validates cashBack and Wallet Amount {string}")
    public void theUserToValidateCashBackAndWalletAmount(String paymentOption) throws InterruptedException {
        checkoutsPage.calculateAndValidateTotalPayAmount(paymentOption);
    }

    @Then("user validates Price summary on checkout screen")
    public void userValidatesPriceSummary() throws  InterruptedException {
        waitForSeconds(2);
        checkoutsPage.scrollUp();
        checkoutsPage.openCartSummary();
        checkoutsPage.closeCartSummary();
        checkoutsPage.scrollDown();
        checkoutsPage.getItemSubTotalValue();
        checkoutsPage.scrollDown();
        checkoutsPage.tapOnTaxesAndFeeIconForDelivery();
        checkoutsPage.validateTaxesAndFeesPopup();
        checkoutsPage.closeOnTaxesAndFeeDetails();
    }


    @And("user verifies driver tip is {string}")
    public void userVerifiesDriverTipIs(String tip) {
        checkoutsPage.verifyDriverTip(tip);
    }

    @Then("verify delivery fee is zero")
    public void verifyDeliveryFeeIsZero() {
        checkoutsPage.varifyDeliveryFeeIsZero();
    }


    @And("user close delivery time i button in checkout")
    public void userCloseDeliveryTimeIButtonInCheckout() throws InterruptedException {
        checkoutsPage.closeiButtonDeliveryTime();
    }

    @Then("user verifies under driver tip of item subtotal for convenience items for bundle order")
    public void userVerifiesUnderDriverTipOfItemSubtotalForConvenienceItemsForBundleOrder() throws IOException {
        checkoutsPage.calclulateDriverTipValuesConvenienceInBundle();
    }

    @Then("user verifies under driver tip of item subtotal for {string} items for bundle order")
    public void userVerifiesUnderDriverTipOfItemSubtotalForRestaurantItemsForBundleOrder(String restaurant) {
        checkoutsPage.calculateDriverTipValuesRestrtItemsInBundle(restaurant);
    }

    @Then("user driver verifies maximum tip for bundle when max tip for convenience order {double} and restaurant order {double}")
    public void userDriverVerifiesMaximumTipForBundleWhenMaxTipForConvenienceOrderAndRestaurantOrder(double maxtip711, double maxtipbundle) {
        checkoutsPage.validatemaxtipbundle(maxtip711,maxtipbundle);
    }


    @Then("user verify driver tip text {string} is displayed")
    public void userVerifyDriverTipTextIsDisplayed(String text) throws InterruptedException {
        checkoutsPage.verifyDeliveryFeeTextMsg(text);
    }


    @Then("the user validates cashBack On InEligible Items")
    public void userValidatesCashBackOnInEligibleItems() throws InterruptedException {
        checkoutsPage.calculateCashBackOnIneligibleItems();
    }

    @Then("the user validates split Payment types On Canada Order")
    public void userValidatesSplitPaymentTypesOnCanadaOrder() throws InterruptedException {
        checkoutsPage.validateSplitOnCanadaOrders();
    }

    @Then("the user validates Whether cashBack is applied after increasing Driver tip")
    public void userToValidateCashBackAppliedAfterIncrementOfTip() throws InterruptedException {
        checkoutsPage.validateCashBackDeductedAfterIncrementOfDriverTip();
    }


    @And("user click on > icon of sevenEleven from Cart Summary")
    public void userClickOnIconOfSevenElevenFromCartSummary() {
        checkoutsPage.rightChivronOfCartSummaryforSevenEleven();
    }



    @And("user click on > icon of {string} from Cart Summary")
    public void userClickOnIconOfFromCartSummary(String restaurant) {
        checkoutsPage.rightChivronOfCartSummaryforRestaurant(restaurant);
    }



    @And("verify subtotal of sevenEleven from Cart Summary of {int} items")
    public void verifySubtotalOfSevenElevenFromCartSummaryOfIntItems(int value) {
        checkoutsPage.verifySubtotalOfSevenElevenFromCartSummaryOfIntItems(value);

    }


    @And("verify subtotal of restaurant from Cart Summary of {int} items")
    public void verifySubtotalOfRestaurantFromCartSummaryOfItems(int value) {
        checkoutsPage.verifySubtotalOfRestaurantFromCartSummaryOfIntItems(value);
    }

    @Then("user gets {string} from order status screen")
    public void clickOnViewOrderStatusForBundleWithJavaThread(String bundleOrderID) throws InterruptedException {
        checkoutsPage.getOrderStatusWithJavaThreadForBundle(bundleOrderID);
        Reporter.writeLog("Restaurant Cart Order Id is : " + RunTimeData.getData("BundleOrderID", String.class));
    }
    @Then("user selecting third tip option for first cart")
    public void userSelectingThirdTipOptionForFirstCart() {
        checkoutsPage.userSelectingThirdTipOptionForFirstCart();
    }

    @Then("user selecting third tip option for second cart")
    public void userSelectingThirdTipOptionForSecondCart() {
        checkoutsPage.userSelectingThirdTipOptionForSecondCart();
    }

    @Then("user click on element Other for first cart in Driver Tip")
    public void userClickOnElementOtherForFirstCartInDriverTip() {
        checkoutsPage.userClickOnElementOtherForFirstCartInDriverTip();
    }

    @Then("user click on element Other for second cart in Driver Tip")
    public void userClickOnElementOtherForSecondCartInDriverTip() {
        checkoutsPage.userClickOnElementOtherForSecondCartInDriverTip();
    }

    @Then("the user click back button on SubCategory for ios only")
    public void userclickbackonsubcategory(){
        checkoutsPage.clickbackonsubcategory();
    }

//    @And("user verifies message below hand it to me for driver instruction")
//    public void userVerifiesMessageBelowHandItToMeForDriverInstruction() {
//        checkoutsPage.verifiesMessageBelowHandItToMeForDriverInstruction();
//    }
//
//    @And("the user verifies message after clicking i button of hand it to me")
//    public void theUserVerifiesMessageAfterClickingIButtonOfHandItToMe() {
//        checkoutsPage.VerifiesMessageAfterClickingIButtonOfHandItToMe();
//    }
//
//    @And("user taps on arrow button of hand it to me and verifies messages")
//    public void userTapsOnArrowButtonOfHandItToMeAndVerifiesMessages() {
//        checkoutsPage.tapsOnArrowButtonOfHandItToMeAndVerifiesMessages();
////    }


@Then("user validates checkout screen for bundle {string},{string}")
public void userValidatesCheckoutScreenForBundle(String mobileNumber, String type) throws IOException, InterruptedException {
    checkoutsPage.verifyCheckoutHeader();
    checkoutsPage.validateDeliveryTime();
    checkoutsPage.validateMobNumCheckout(mobileNumber);
    checkoutsPage.validateContactNumberOverlayCheckout();
    checkoutsPage.validateMobNumCheckout(mobileNumber);
    checkoutsPage.validateDriverInstructions("Leave at door", "");
    checkoutsPage.scrollDown();
    checkoutsPage.validateTotalDelivery();
    checkoutsPage.validateDefaultDriversTipForBundle();

    checkoutsPage.scrollUp();
    checkoutsPage.openCartSummary();
    checkoutsPage.closeCartSummary1();
    checkoutsPage.scrollDown();
    checkoutsPage.getItemSubTotalValue();
    checkoutsPage.tapOnTaxesAndFeeIconForDelivery();
    checkoutsPage.validateTaxesAndFeesPopup();
    checkoutsPage.closeOnTaxesAndFeeDetails();
    // checkoutsPage.validatePaymentMethod();
}

    @Then("verify the convenience fee should be {double} of the item subtotal")
    public void verifyTheConvenienceFeeShouldBeOfTheItemSubtotal(double percentage) throws InterruptedException {
        
        Double convenienceFeeValue = checkoutsPage.calculateAndValidateConvinienceFeeOfItemSubtotal(percentage);
        RunTimeData.setData("ConvenienceFeeCheckout", convenienceFeeValue);

    }


    @Then("verify delivery fee is {string} for selected address {string}")
    public void verifyDeliveryFeeIsForBundled(String deliveryfee,String deliveryaddress) throws InterruptedException {
        Assert.assertEquals(checkoutsPage.getDeliveryFee2(), deliveryfee);
        Reporter.writeLog("Validated delivery fee for non subscribed user");

    }

    @And("the user verify the promo code discount on checkout page {string}")
    public void userValidatesPromoCodeDiscountOnCheckout(String discountValue){
        checkoutsPage.userValidatesPromoCodeDiscountOnCheckout(discountValue);
    }

    @And("user verify promo code label on checkout screen {string} and {string}")
    public void promoCodeLabelVerify(String promoLabel , String promoCode){
        checkoutsPage.promoCodeLabelVerify(promoLabel,promoCode);
    }

    @And("user validates EBT Bottom sheet is visible")
    public void userValidatesEBTBottomSheetIsVisible() {
        checkoutsPage.userValidatesEBTBottomSheet();
    }

    @And("snap item subtotal should match with eligible amount in ebt")
    public void itemSubtotalShouldMatchWithEligibleAmountInEbt() {
        checkoutsPage.itemSubtotalMatchesEBTEligibleAmount();
    }

    @Then("user stores snap item prices in checkout")
    public void userStoresSnapItemPricesInCheckout() {
        checkoutsPage.userStoresSNAPItemPrices();
    }

    @And("7-Eleven cashback toggle is off by default")
    public void sevenElevenCashbackToggleIsOffByDefault() {
        boolean isOffByDefault = checkoutsPage.isCashbackToggleOff();
        Assert.assertTrue(isOffByDefault, "Cashback toggle is NOT off by default");
        Reporter.writeLog("Cashback toggle off by default: " + isOffByDefault);
    }

    @And("user clicks on chevron of EBT card in checkout")
    public void userClicksOnChevronOfEBTCardInCheckout() {
        checkoutsPage.userClicksEBTCevronCheckout();
    }

    @And("matches EBT balance from profile payment method with checkout")
    public void matchesEBTBalanceFromProfilePaymentMethodWithCheckout() {
        checkoutsPage.matchesEBTBalanceFromProfilePaymentWithCheckout();
    }

    @And("user close EBT Bottom sheet in checkout")
    public void userCloseEBTBottomSheetInCheckout() {
        checkoutsPage.closeEBTBottomSheet();
    }

    @And("user enters dollar {string} in EBT custom amount")
    public void userEnters$InEBTCustomAmount(String custAmount) {
        checkoutsPage.userEntersCustomAmountEBT(custAmount);
    }
}

