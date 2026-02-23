package stepDefinitions.android;
import config.Configuration;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.bson.Document;
import org.testng.Assert;
import pageObjects.OrderDetailsPage;
import pageObjects.PageManager;
import utils.ExcelUtils;
import utils.MongoDBManager;
import utils.Reporter;
import utils.RunTimeData;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static utils.WaitUtils.waitForSeconds;

public class OrderDetailsPageStepDef {

    PageManager pages = PageManager.getInstance();
    String orderIdVariable;
    OrderDetailsPage orderDetailsPage = pages.getOrderDetailsPage();
    private Configuration config;

    @And("verify user is on the Order Details Page and user validates order details")
    public void verifyUserIsOnTheOrderDetailsPage() throws InterruptedException {
        orderDetailsPage.orderDetailsValidation();
    }

    @Then("user validates order details screen for contact number {string}")
    public void validateContactNUmberInOrderDetailsScreen(String number) throws IOException, InterruptedException {
        orderDetailsPage.orderDetailsPhoneValidation(number);
    }

    @Then("user validates order details screen for delivery instruction {string}")
    public void validateDeliveryInstructionsInOrderDetailsScreen(String deliveryInstructions) throws IOException, InterruptedException {
        orderDetailsPage.orderDetailsDeliveryInstructionValidation(deliveryInstructions);
    }

    @Then("click on close order status")
    public void clickOnCloseOrderStatus() throws InterruptedException {
        orderDetailsPage.closeOrderStatus();
        //Reporter.writeLog("Clicked on view order status");
    }

    @Then("user validates order status screen when orderType is {string} and order status {string}")
    public void userValidatesOrderStatusScreenWhenOrderTypeIs(String orderType, String orderStatus) {
        if (orderType.equalsIgnoreCase("delivery")) {
            orderDetailsPage.validateOrderStatusScreenDelivery(orderStatus);
        } else {
            orderDetailsPage.validateOrderStatusScreenPickup(orderStatus);
        }
    }

    @Then("user clicks on help icon")
    public void userClicksOnHelpIcon() {
        orderDetailsPage.clickOnHelpOrderDetails();
    }

    @Then("user clicks on help icon order details")
    public void userClicksOnHelpIconOrderDetails() {
        orderDetailsPage.clickOnHelpOrderDetailsPage();
    }

    @Then("user click on back button on help screen")
    public void userClickOnBackButtonOnHelpScreen() {
        orderDetailsPage.clickOnHelpBackButton();
    }

    @Then("user validates order details screen when orderType is {string} and order status {string} and {string} and products added {int} and country {string}")
    public void userValidatesOrderDetailsScreenWhenOrderTypeIsAndOrderStatus(String orderType, String status, String orderIdvar, int noOfProducts, String country) throws InterruptedException {
        orderIdVariable = RunTimeData.getData(orderIdvar, String.class);
        if (orderType.equalsIgnoreCase("delivery")) {
            orderDetailsPage.validateOrderDetailsScreenDelivery(status, orderIdVariable, noOfProducts, country);
        } else {
            orderDetailsPage.validateOrderDetailsScreenPickUP(status, orderIdVariable, noOfProducts, country);
        }
    }

    @Then("click on help icon on order details screen")
    public void clickOnHelpIconOnOrderDetailsScreen() {
        orderDetailsPage.clickOnHelpOrderDetails();
    }

    @Then("user clicks on View Status from homepage")
    public void userClicksOnViewStatusFromHomepage() {
        orderDetailsPage.verifyAndClickOnViewStatus();
    }

    @And("the user submit the rating")
    public void theUserSubmitTheRating() {
        orderDetailsPage.submitRating();
    }

    @Then("user is redirected to maps")
    public void userIsRedirectedToMaps() {
        orderDetailsPage.verifyMapScreen();
    }

    @Then("user click on taxes & Fees icon in Order Details page for pickup")
    public void userClickOnTaxesFeesIconInOrderDetailsPageForPickup() throws InterruptedException {
        orderDetailsPage.pickupTaxesAndFeesOrderDetails();
    }

    @Then("user closes taxes & Fees in Order Details Page")
    public void userClosesTaxesFeesInOrderDetailsPage() {
        orderDetailsPage.closeTaxesOrderDetailsPage();
    }

    @Then("user clicks on back button on order status")
    public void userClicksOnBackButtonOnOrderDetails() {
        orderDetailsPage.backButtonOnOrderStatus();
    }


    @Then("user close Order Status Screen")
    public void userCloseOrderStatusScreen() {
        orderDetailsPage.userCloseOrderStatusScreen();
    }

    @And("verify call from order status")
    public void verifyCallIconFromOrderStatusPage() {

        orderDetailsPage.verifyCallIconFromOrderStatusPage();
    }

    @And("verify message from order status")
    public void verifyMessageIconFromOrderStatusPage() {

        orderDetailsPage.verifyMessageIconFromOrderStatusPage();
    }

    @And("verify view map from order status")
    public void verifyViewMapIconFromOrderStatusPage() {

        orderDetailsPage.verifyViewMapIconFromOrderStatusPage();
    }

    @And("user go back from Order Details")
    public void theUserGoBackFromOrderDetails() {
        orderDetailsPage.goBackOrderDetails();
        waitForSeconds(5);
    }

    @And("verify driver is on the way")
    public void userVerifiesDriverIsOnTheWay() {
        orderDetailsPage.userVerifiesDriverIsOnTheWay();
    }

//    @And("the user validate order details page for canceled order")
//    public void orderDetailsValidationForCancelledOrder() throws InterruptedException {
//
//        orderDetailsPage.orderDetailsValidationForCancelledOrder();
//    }

    @And("user validates order details for {int} product")
    public void userValidatesOrderDetails(int prodNum) throws InterruptedException {
        orderDetailsPage.orderDetailsValidationBothPlatforms(prodNum);
    }

    @And("user cancels order")
    public void userCancelsOrder() throws InterruptedException {
        orderDetailsPage.cancelsOrder();
    }

    @And("user verifies taxAndFees orderDetails")
    public void userVerifiesTaxAndFeesOrderDetails() {
        orderDetailsPage.calculateTaxAndFeesForDeliveryOrderDetails();
    }

    @And("user verifies order status page {string}")
    public void userVerifiesOrderStatusPage(String orderStatus) {
        orderDetailsPage.validatesOrderStatus(orderStatus);
    }

    @And("user verifies status and refund from DB for {string}")
    public void userVerifiesStatusAndRefundFromDBFor(String orderIdVariable) {
        //orderDetailsPage.getOrderId(orderIdVariable);
        orderDetailsPage.userVerifiesStatusAndRefundFromDB(orderIdVariable);
    }

    @And("user click on {string} option")
    public void userClickOnOption(String option) {
        orderDetailsPage.clickOnCancelOrderOption(option);
    }

    @And("user validates Cancel order screen")
    public void userValidatesCancelOrderScreen() {
        orderDetailsPage.validateCancelOrderScreen();
    }

    @And("user click on {string} option on cancel order screen")
    public void userClickOnOptionOnCancelOrderScreen(String option) {
        orderDetailsPage.clickOnsecondOption(option);
    }

    @And("user click on Don't Cancel button")
    public void userClickOnDonTCancelButton() {
        orderDetailsPage.clickOnDontCancel();
    }

    @And("user click on Cancel order button")
    public void userClickOnCancelOrderButton() {
        //orderDetailsPage.clickOnCancel();
        orderDetailsPage.clickOn("Cancel Order");
    }

    @And("user verifies order status {string} and {string} in order details")
    public void userVerifiesOrderStatusAndInOrderDetails(String status, String oos) throws InterruptedException {
        orderDetailsPage.validateOrderstatusOutofstock(status, oos);
    }

    @Then("user validates final and initial total price after remove from order")
    public void userValidatesFinalAndInitialTotalPriceAfterRemoveFromOrder() {
        orderDetailsPage.validateFinalPriceIsLessThanInitialPrice();
    }

    @And("user validates {int} product is outOfStock")
    public void userValidatesProductIsOutOfStock(int num) {
        orderDetailsPage.validateOutOfStockNumber(num);
    }
//    @Then("user validates final and initial total price after remove from order")
//    public void userValidatesFinalAndInitialTotalPriceAfterRemoveFromOrder() {
//        orderDetailsPage.validateFinalAndInitialTotalPrice();
//    }

    @Then("user validate card details under payment methods in order details page")
    public void userValidateCardDetailsUnderPaymentMethodsInOrderDetailsPage() throws InterruptedException {
        orderDetailsPage.validatePaymentMethodInOrderDetailsPage();
    }

    @And("user verifies order details with substituted items")
    public void verifyOrderDetailPageForSubstitutedItems() throws InterruptedException {
        orderDetailsPage.verifyOrderDetailPageForSubstitutedItems();
    }


    @And("user verifies original and substituted item status in order details")
    public void userVerifiesOriginalAndSubstitutedItemStatusInOrderDetails() throws InterruptedException {
        orderDetailsPage.verifyOriginalAndSubstitutedItemsStatus();
    }

    @And("user verifies item sub total and item price values in order details")
    public void userVerifiesItemSubTotalAndItemPriceValuesInOrderDetails() throws InterruptedException {
        orderDetailsPage.verifyItemSubtotalAndItemPriceDetails();
    }

    @And("user verifies order status {string} in order details")
    public void userVerifiesOrderStatusInOrderDetails(String status) {
        waitForSeconds(2);
        orderDetailsPage.verifyOrderStatusInOrderDetails(status);
    }

    //Amruta
//    @And("user go back from Order Details Page")
//    public void userGoBackFromOrderDetailsPage() {
//        orderDetailsPage.userGoBackFromOrderDetailsPage();
//    }

    @And("validate order status {string} and {string} in order details")
    public void validateOrderStatusAndInOrderDetails(String status, String oos) throws InterruptedException {
        orderDetailsPage.validateOrderstatusOutofstock(status, oos);
    }

    @And("user verifies original product {string} for one item")
    public void userVerifiesOriginalProductOutOfSTOCKOneItem(String oos) {
        orderDetailsPage.verifyOutOfStockOrderDetailsOneItem();

    }

    @And("user verifies order details page {string} one item with all quantities")
    public void userVerifiesOrderDetailsPageWithAllQuantities(String substitutions) {
        orderDetailsPage.verifyAllquantitiesSubstitutedOrderDetailsOneItem(substitutions);
    }

    @And("user validates order discount before and after fulfilment")
    public void userValidatesOrderDiscountBeforeAndAfterFulfilment() {
        orderDetailsPage.validatesOrderDiscountBeforeAndAfterFulfilment();
    }


    @And("user verifies order status {string} and validate the substituted item details {string} and {string} in order details")
    public void userVerifiesOrderStatusAndValidateTheSubstitutedItemDetailsAndInOrderDetails(String status, String substitution, String outofstock) throws InterruptedException {
        orderDetailsPage.orderstatus_validateSubtitutedDetails(status, substitution, outofstock);
    }

    @And("the user validates {int} product is {string}")
    public void validateItemStatusCount(int num, String status) {
        orderDetailsPage.validateItemStatusCount(num, status);
    }

    @And("user verifies price in order details page")
    public void userVerifiesPriceInOrderDetailspage() throws InterruptedException {
        orderDetailsPage.userVerifiesPriceInOrderDetailspage();
    }

    @And("user validates name {string} status {string} quantity {string} price {string} original and substituted item details in order details page")
    public void userValidatesOriginalAndSubstitutedItemDetailsStatusInOrderDetailsPage(String product, String status, String quantity, String price) throws InterruptedException {
        orderDetailsPage.userValidatesOriginalAndSubstitutedItemDetailsStatusInOrderDetailsPage(product, status, quantity, price);
    }

    @And("user validates name {string} status {string} quantity {string} original and substituted item details in order details page")
    public void userValidatesOriginalAndSubstitutedItemDetailsStatusInOrderDetailsPage(String product, String status, String quantity) throws InterruptedException {
        orderDetailsPage.userValidatesOriginalAndSubstitutedItemDetailsStatusInOrderDetailsPage(product, status, quantity, null);
    }

    //changes made in this function
    @Then("user validates final and initial total price less than or equal to initial Price")
    public void userValidatesFinalAndInitialTotalPriceIsLessOrEqual() {
        orderDetailsPage.validateFinalPriceIsLessThanOrEqualToInitialPrice();
    }

    @And("user verifies Original Substitution and Out Of Stock in order details")
    public void userVerifyOriginalSubstitutionAndOutOfStockInOrderDetails(String original, String substitution, String outOfStock) {
        orderDetailsPage.verifyOriginalSubstitutionAndOutOfStockInOrderDetails();
    }

    @Then("user validates purchased items section on order details screen")
    public void userValidatesSubstitutedItemDetails() throws InterruptedException {
        orderDetailsPage.validatePurchasedItems();
    }

    @Then("user verifies the item subtotal")
    public void userVerifiesTheItemSubtotal() throws InterruptedException {
        orderDetailsPage.verifyItemSubtotal();
    }

    @And("user verifies order details for substitution in Order Details Page")
    public void userVerifiesOrderDetailsForSubstitutionInOrderDetailsPage() throws InterruptedException {
        orderDetailsPage.VerifyOrderDetailsForSubstitution();
    }

    @And("user verifies product details on the order details page")
    public void verifyAllItemNamesOnOrderDetailsPage() throws InterruptedException {
        orderDetailsPage.validateProductNamesOnOrderDetailsPage();
    }

    @Then("user validate the driver tip on order details page")
    public void uservalidatedrivertip() throws InterruptedException {
        orderDetailsPage.validatedrivertip();
    }

    @And("user validates {int} dollars order discount in order details page")
    public void userValidatesDollarsOrderDiscountInOrderDetailsPage(int order_discount) {
        orderDetailsPage.validatesExpectedOrderDiscount();

    }

    @And("user verifies original product {string} for one item one quantity")
    public void userVerifiesOriginalProductForOneItemOneQuantity(String oos) {
        orderDetailsPage.VerifyOneQuantityOutOfStock();

    }


    @And("user close the order status screen")
    public void userCloseTheOrderStatusScreen() {
        orderDetailsPage.userCloseTheOrderStatusScreen();
    }


    @And("user verifies order status is canceled")
    public void userVerifiesOrderStatusIsCanceled() {
        orderDetailsPage.userVerifiesOrderStatusIsCanceled();
    }


    @And("verify the convenience fee on order detail page")
    public void verifyTheConvenienceFeeOnOrderDetailPage() throws InterruptedException {
        orderDetailsPage.verifyConvenienceFeeOrderDetailPage();
    }

    @And("user click on order details collapsible button on order details page for order details")
    public void checkCollapsibleButtonsForOrderDetails() {
        orderDetailsPage.checkCollapsibleButtonsForOrderDetails();
    }

    @And("user click on order details collapsible button on delivery details page for delivery details")
    public void checkCollapsibleButtonsForDeliveryDetails() {
        orderDetailsPage.checkCollapsibleButtonsForDeliveryDetails();
    }

    @And("user click on order details collapsible button on order details page for purchased items {string}")
    public void checkCollapsibleButtonsForPurchasedItem(String itemName) {
        orderDetailsPage.checkCollapsibleButtonsForPurchasedItems(itemName);
    }


    @Then("user validates order details screen when orderType is {string} and order status {string} and {string} and products added {int} and country {string} {string} {string}")
    public void userValidatesOrderDetailsScreenWhenOrderTypeIsAndOrderStatus(String orderType, String status, String orderIdvar, int noOfProducts, String country, String address, String restaurant) throws InterruptedException {
        orderIdVariable = RunTimeData.getData(orderIdvar, String.class);
        if (orderType.equalsIgnoreCase("delivery")) {
            orderDetailsPage.validateOrderDetailsScreenForDeliveryRestaurant(status, orderIdVariable, noOfProducts, country, address, restaurant);
        }
    }

    @And("validate order status {string} and {string} in order details and substituted item price is same")
    public void validateOrderStatusAndInOrderDetailsAndSubstitutedItemPriceIsSame(String status, String oos) throws
            InterruptedException {
        orderDetailsPage.validateOrderstatusOutofstockAndPriceIsSame(status, oos);
    }


    @And("verify user is on the Order Details Page and user validates order details page for {int} products")
    public void verifyUserIsOnTheOrderDetailsPageAndUserValidatesOrderDetailsPage(int noOfProd) throws InterruptedException {
        orderDetailsPage.orderDetailsValidationPage(noOfProd);
    }



        @And("user verifies updated driver instructions in order details")
        public void userVerifiesUpdatedDriverTipInOrderDetails () {
            orderDetailsPage.verifyUpdatedDriverInstructionOrderDetails();

        }

        @Then("user validate payment method in order details page")
        public void userValidatePaymentMethodInOrderDetailsPage () throws InterruptedException {
            orderDetailsPage.validatePaymentMethodFor7ElevenWallet();
        }

        @Then("user validates Restaurent order details for {int} product")
        public void userValidatesRestaurentOrderDetailsForProduct ( int product) throws InterruptedException {
            orderDetailsPage.orderDetailsValidationForRestaurentsOrder(product);
        }

        @And("the user want to perform following action on help page {string}")
        public void userTapsOnGivenActionOnHelpPage (String action) throws InterruptedException {
            orderDetailsPage.userTapsOnGivenActionOnHelpPage(action);
        }

        @And("user closes the Cancel Order popup")
        public void userClosedCancelOrderPopup () {

            orderDetailsPage.userClosedCancelOrderPopup();
        }

        @And("the user select {string} option and click on continue")
        public void userSelectCancelReason (String reason){

            orderDetailsPage.userSelectCancelReason(reason);
        }

        @And("user select the option from popup {string}")
        public void userSelectOptionForCancelOrderPopup (String option) throws InterruptedException {

            orderDetailsPage.userSelectOptionForCancelOrderPopup(option);
        }

        @And("the user close the order details page using cross button")
        public void userClosesOrderDetailsPageUsingCrossButton () {
            orderDetailsPage.userClosesOrderDetailsPageUsingCrossButton();

        }

        @And("user verifies transaction detail in DB for status {string} and {string}")
        public void userVerifiesStatusAndRefundFromDB (String status, String orderIdVariable){
            waitForSeconds(2);

            String orderId = RunTimeData.getData(orderIdVariable, String.class);
            System.out.println("Fetched order ID: " + orderId);

            MongoDBManager.connectToDatabase("digital_delivery_uat");

            // Fetch the order orderDocument
            Document orderDoc = MongoDBManager.findDocument("consumer_orders", "order_id", orderId);
            Assert.assertNotNull(orderDoc, "Order not found in 'orders' collection");

            // Fetch and validate order status
            String orderStatus = orderDoc.getString("order_status");
            Assert.assertNotNull(orderStatus, "Order status is null");
            Reporter.writeLog("Order status: " + orderStatus);
            Assert.assertEquals(orderStatus, status);

            // Fetch and validate carts type
            String cartsType = orderDoc.getString("carts_type");
            Assert.assertNotNull(cartsType, "carts type is null");
            Reporter.writeLog("carts type: " + cartsType);
            Assert.assertEquals(cartsType, "QSR");


            Document paymentDetails = orderDoc.get("payment_details", Document.class);
            if (paymentDetails != null) {
                List<Document> detailsList = (List<Document>) paymentDetails.get("details");
                if (detailsList != null && !detailsList.isEmpty()) {
                    Document firstDetail = detailsList.get(0);
                    Long amountRefunded = firstDetail.getLong("amount_refunded");

                    if (amountRefunded != null && amountRefunded == 0) {
                        System.out.println("✅ amount_refunded is 0 as expected.");
                    } else {
                        System.out.println("❌ Unexpected amount_refunded: " + amountRefunded);
                    }
                } else {
                    System.out.println("❌ 'details' list is empty or missing.");
                }
            } else {
                System.out.println("❌ 'payment_details' is missing.");
            }
        }




    @And("user validate order details page after navigating to order history when order status {string} and {string} and products added {int} and country {string} {string} {string}")
    public void userValidateOrderDetailsPageAfterNavigatingToOrderHistoryWhenOrderStatusAndAndProductsAddedAndCountry
            (String orderType, String status, String orderIdvar, int noOfProducts, String country, String address, String
                    restaurant) throws InterruptedException {
        orderIdVariable = RunTimeData.getData(orderIdvar, String.class);
        if (orderType.equalsIgnoreCase("delivery")) {
            orderDetailsPage.validateOrderDetailsScreenForDeliveryRestaurant(status, orderIdVariable, noOfProducts, country, address, restaurant);
        }

    }

    @And("user validates details on view order status page for {string} and order status {string}")
    public void userValidatesDetailsOnViewOrderStatusPageForAndOrderStatus(String restaurant, String ordStatus) {
        orderDetailsPage.validateRestrtOrderDetailsPage(restaurant, ordStatus);

    }

    @And("user validates details on view order status page")
    public void userValidatesDetailsOnViewOrderStatusPage() {
        orderDetailsPage.verifyOrderStatusPage();
    }

    @And("user rates the order as 1 star")
    public void userRatesTheOrderAsStar() throws InterruptedException {
        orderDetailsPage.rateYourOrder1Star();
        RunTimeData.setData("RatingNumber", 1);
        Reporter.writeLog("Provided rating is 1");
    }

    @And("user submits rating")
    public void userSubmitsRating() {
        orderDetailsPage.submitAccuracyRating();
    }

    @And("user validates Order Details page for {int} products added")
    public void userValidatesOrderDetailsPageForProductsAdded(int count) {
        int actualCount= orderDetailsPage.countTotalProductList(count);
        Assert.assertEquals(actualCount,count,"count mismatch "+ actualCount);
    }

    @Then("the user taps on i button in the Taxes and Fees on Order Details page")
    public void theUserTapsOnIButtonInTheTaxesAndFeesOnOrderDetailsPage() throws InterruptedException {
        orderDetailsPage.tapOniButtonInTaxesAndFeesOnOrderDetailsPage();
    }
    @And("user verify the convenience fee should be {double} on order details page")
    public void verifyTheConvenienceFeeOnOrderDetailspage(double value) throws InterruptedException {
        orderDetailsPage.verifyConvenienceFeeSpecific(value);
    }

    @And("user click on TaxAndFee on OrderDetails page")
    public void userclicktaxandfee() throws InterruptedException {
        orderDetailsPage.clickOnTaxesFeesiIconOnOrders();
    }

    @Then("verify the convenience fee should be {double}% of cart subtotal in order details page")
    public void verifyTheConvenienceFeeShouldBeOfCartSubtotalInOrderDetailsPage(double percentage) throws InterruptedException {
        orderDetailsPage.calculateTheConvenienceFeeInOrderDetailsPage(percentage);
    }

    //Amruta
    @Then("verify the Convenience fee on the Order Details page")
    public void verifyTheConvenienceFeeOnTheOrderDetailsPage() throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            orderDetailsPage.tapOniButtonInTaxesAndFeesOnOrderDetailsPage();
            orderDetailsPage.validateConvenienceFeeOnOrderDeatils();
            orderDetailsPage.closeTaxesOrderDetailsPage();
        }
    }

    @And("user click on back button on help screen in order details")
    public void userClickOnBackButtonOnHelpScreenInOrderDetails() {
        orderDetailsPage.clickOnHelpBackButtonInOrderDetails();
    }

    @Then("user verifies the delivery address from order details page {string}")
    public void userVerifiesTheDeliveryAddressFromOrderDetailsPage(String deliveryAddress) {
        orderDetailsPage.verifyDeliveryAddressOnOrderDetailsPage(deliveryAddress);
    }

    @Then("user click on continue button from Cancel Order")
    public void userClickOnContinueButtonFromCancelOrder() {
        orderDetailsPage.clickOn("Continue");
    }

    @Then("verify delivery fee is {string} for subscribed user")
    public void verifyDeliveryFeeIsForSubscribedUser(String tip) {
        orderDetailsPage.verifyDeliveryFeeForSubUser(tip);
    }

    @Then("user verify order status for order placed")
    public void userVerifyOrderStatusForOrderPlaced() {
        orderDetailsPage.orderPlaced();

    }

    @Then("user verify Payment methods for order placed {string}")
    public void userVerifiesPaymentMethodForOrderPlaced(String paymentTypes) throws InterruptedException {
//        orderDetailsPage.validatePaymentMethodWithAmountsInOrderDetailsPage(paymentTypes);
    }

    @And("user click on order details of seven eleven section for bundle order")
    public void userClickOnOrderDetailsForSevenElevenSectionForBundleOrder() {
        orderDetailsPage.clickOnOrderDetails711Bundle();
    }

    @And("user click on order details of {string} section for bundle order")
    public void userClickOnOrderDetailsOfSectionForBundleOrder(String restaurant) {
        orderDetailsPage.clickOnOrderDetailsRestrtBundle(restaurant);
    }

    @Then("verify delivery fee is {string} for subscribed user of restaurant items bundle order")
    public void verifyDeliveryFeeIsForSubscribedUserOfRestaurantItemsBundleOrder(String deliveryfee) {
        orderDetailsPage.validateDeliveryFeeRestrtInBundle(deliveryfee);
    }

    @And("user validate the driver tip on order details page of {string} items for bundle order")
    public void userValidateTheDriverTipOnOrderDetailsPageForOfRestaurantItemsBundleOrder(String orderType) throws InterruptedException {
        orderDetailsPage.validateDriverTipRestrtInBundle(orderType);
    }

    @And("user verifies updated driver instructions in order details for {string}")
    public void userVerifiesUpdatedDriverInstructionsInOrderDetailsFor(String typeoforder) {
        orderDetailsPage.verifiesUpdatedDriverInstructionsBundleOrder(typeoforder);
    }

    @And("user validate order has been canceled")
    public void userValidateOrderHasBeenCanceled() {
        orderDetailsPage.validateRefundMessage();
    }

    @And("verify order details page for cancelled order")
    public void verifyOrderDetailsPageForCancelledOrder() {
        orderDetailsPage.orderCancelled();
    }

    @And("user click on help icon in order status screen of bundle order")
    public void userClickOnHelpIconInOrderStatusScreenOfBundleOrder() {
        orderDetailsPage.clickOnHelpOrderstatusBundle();
    }

    @And("user validates Get Help screen for bundle order")
    public void userValidatesGetHelpScreenForBundleOrder() {
        orderDetailsPage.validateGetHelpScreen();
    }

    @And("user select help of {string} section for bundle order in Get Help page")
    public void userSelectHelpOfRestaurantSectionForBundleOrderInGetHelpPage(String restaurant) {
        orderDetailsPage.selectRestaurantHelpINGetHelp(restaurant);
    }

    @And("user select help of Seven-Eleven store section for bundle order in Get Help page")
    public void userSelectHelpOfElevenStoreSectionForBundleOrderInGetHelpPage() {
        orderDetailsPage.select711StoreHelpINGetHelp();

    }

    @And("verify order details page for completed order")
    public void verifyOrderDetailsPageForCompletedOrder() {
        orderDetailsPage.orderCompleted();

    }


    @And("user validates details on view order status page for {string}")
    public void userValidatesDetailsOnViewOrderStatusPageForRestaurant(String restaurant) {
        orderDetailsPage.verifyOrderStatusPageForRestaurant(restaurant);
    }


    @And("user validate order was delivered")
    public void userValidateOrderWasDelivered() {
        orderDetailsPage.orderDelivered();
    }


    @Then("validate order status is out for delivery")
    public void validateOrderStatusIsOutForDelivery() {
        String status = orderDetailsPage.getStatus();
        Assert.assertTrue(status.equals("Out for delivery") || status.equals("Complete") || status.equals("Delivered") || status.equals("Completed"));
    }

    @And("user rates the order as {int} star for bundle {string}")
    public void userRatesTheOrderAsStarForBundle(int numOfStars, String restaurant) {
        orderDetailsPage.rateYourOrder5Star(numOfStars,restaurant);
    }


    @And("verify user is on the Order Details Page and user validates order details from order history")
    public void verifyUserIsOnTheOrderDetailsPageAndUserValidatesOrderDetailsFromOrderHistory() throws InterruptedException{
        orderDetailsPage.verifyOrderDetailsOnOrderHistory();
    }

    @Then("user click on back button on order details screen")
    public void userClickOnBackButtonOnOrderDetailsScreen() {
       orderDetailsPage.clickOnBackArrowOnOrderDetailsPage();
    }


    @And("user verifies updated default driver instructions in order details for {string}")
    public void userVerifiesUpdatedDefaultDriverInstructionsInOrderDetailsFor(String typeoforder) {
        orderDetailsPage.verifiesUpdatedDefaultDriverInstructionsBundleOrder(typeoforder);
    }

    @And("the user verify the promo code discount on order details page {string}")
    public void userValidatesPromoCodeDiscountOnOrderDetails(String discountValue) {
        orderDetailsPage.userValidatesPromoCodeDiscountOnOrderDetails(discountValue);
    }

    @And("the user select {string} option and verify continue button is enabled")
    public void theUserSelectOption(String reason) {
        orderDetailsPage.userSelectCancelOption(reason);
    }


    @Then("verify the order status is {string}")
    public void verifyTheOrderStatusIsCanceled(String orderStatus) {
        orderDetailsPage.verifyOrderStatus(orderStatus);
    }

    @And("verify Delivery address and Order items are not display")
    public void verifyDeliveryAddressAndOrderItemsAreNotDisplay() {
        orderDetailsPage.deliveryAddressOrderItemsNotDisplayInHelp();
    }

    @And("the user clicks on back from help screen")
    public void theUserClicksOnBackFromHelpScreen() {
        orderDetailsPage.clickBackHelpScreen();
    }


    @And("user verifies Unified address {string} orders are visible in {string} order tab")
    public void userVerifiesUnifiedAddressOrdersAreVisibleInMPOrderTab(String unifiedAddress,String UIType) {
        orderDetailsPage.verifyUnifiedAddressOrders(unifiedAddress,UIType);

    }

    @And("user validates order history visible in seven now application for recently played seven eleven app convenience orders")
    public void userValidatesOrderHistoryVisibleInSevenNowApplicationForRecentlyPlayedSevenElevenAppConvenienceOrders() {
        orderDetailsPage.verifyOrders711AppDisplayedIn7nowApp();
    }

    @And("user validates Transaction history visible in seven Eleven application for recently played seven Now app orders")
    public void userValidatesTransactionHistoryVisibleInSevenElevenApplicationForRecentlyPlayedSevenNowAppOrders() {
        orderDetailsPage.verify7NowAppOrdersDisplayedIn7ElevenApp();
    }
    @And("user validates bundle order as seperate entries for {string} order in seven eleven transaction history")
    public void userValidatesBundleOrderAsSeperateEntriesForOrderInSevenElevenTransactionHistory(String status) {
        orderDetailsPage.validateBundleOrderDisplayedIn711TransactionHistory(status);


    }

    @And("user validates convenience {string} {string} order as {string} in seven eleven transaction history")
    public void userValidatesConvenienceOrderAsInSevenElevenTransactionHistory( String addressType, String orderType, String orderStatus) {
        orderDetailsPage.validateConvenienceOrdersIn711TransactionHistory(addressType,orderType,orderStatus);

    }

    @And("user validates  {string} {string} order as {string}")
    public void userValidatesOrderAs( String qsrAddress, String restaurant , String orderstatus) {
        orderDetailsPage.validateQSROrderIn711TransactionHistory(qsrAddress,restaurant,orderstatus);
    }

    @And("user validates the promo tags and cashBack should Not appear in Rewards and savings section on order details page")
    public void userValidatesThePromoTagsAndCashBackShouldNotAppearInRewardsAndSavingsSectionOnOrderDetailsPage() {
        orderDetailsPage.validatePromoTagsAndCashBackShouldNotAppearInRewardsAndSavingsSectionOnOrderDetailsPage();
    }

    @And("user notes the quantity and name and item amount from the purchased items section")
    public void userNotesTheQuantityAndNameAndItemAmountFromThePurchasedItemsSection() {
        orderDetailsPage.noteQuantityAmtandNameonOrderDetailsPage();
    }

    @And("user checks whether the item name and item amount and item quantity is same as the order details page on reorder")
    public void userChecksWhetherTheItemNameAndItemAmountAndItemQuantityIsSameAsTheOrderDetailsPageOnReorder() {
        orderDetailsPage.ChecksWhetherTheItemNameAndItemAmountAndItemQuantityIsSameAsTheOrderDetailsPageOnReorder();
    }

    @And("user verify text SevenEleven Gold Pass Free Item is displayed")
    public void userVerifyTextElevenGoldPassFreeItemIsDisplayed() {
        orderDetailsPage.VerifyTextElevenGoldPassFreeItemIsDisplayed();
    }

    @And("verify feedback popup and give rating {int}")
    public void userValidatesFeedbackPopupIsDisplayed(int ratingNumber) {
        orderDetailsPage.validatesFeedbackPopupIsDisplayed(ratingNumber);
        RunTimeData.setData("RatingNumber", ratingNumber);
        Reporter.writeLog("Provided rating is: "+ratingNumber);
    }

    @And("the user click on rating {int}")
    public void theUserClickOnRating(int rating){
        orderDetailsPage.clickOnRating(rating);
        RunTimeData.setData("RatingNumber", rating);
        Reporter.writeLog("User didnt submitted the rating");
    }


    @And("user clicks on help icon order details from order status")
    public void userClicksOnHelpIconOrderDetailsFromOrderStatus() {
        orderDetailsPage.userClicksOnHelpIconOrderDetailsFromOrderStatus();
    }

    @And("user click on back button on help screen in order details from order status")
    public void userClickOnBackButtonOnHelpScreenInOrderDetailsFromOrderStatus() {
        orderDetailsPage.userClickOnBackButtonOnHelpScreenInOrderDetailsFromOrderStatus();
    }

    @And("user click on back button on order details screen from order status")
    public void userClickOnBackButtonOnOrderDetailsScreenFromOrderStatus() {
        orderDetailsPage.userClickOnBackButtonOnOrderDetailsScreenFromOrderStatus();
    }

    @And("user click on i button of taxes & Fees")
    public void userClickOnIButtonOfTaxesFees() throws InterruptedException {
        orderDetailsPage.userClickOnIButtonOnTaxesFees();
    }


    @And("user clicks on close button of transaction detail page of fuel")
    public void userClicksOnCloseButtonOfTransactionDetailPageOfFuel() {
        orderDetailsPage.closeFuelTransactionDetail();
    }

    @Then("user validates payment methods in order details page")
    public void userValidatesPaymentMethodsInOrderDetailsPage() {
        orderDetailsPage.validatePaymentsInOrderDetails();
    }
}



