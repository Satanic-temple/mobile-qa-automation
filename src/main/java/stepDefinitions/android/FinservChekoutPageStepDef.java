package stepDefinitions.android;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;
import org.testng.Assert;
import pageObjects.*;
import utils.Reporter;
import utils.TestDataCache;

import java.util.List;
import java.util.Map;

public class FinservChekoutPageStepDef {

    PageManager pages = PageManager.getInstance();
    FinservCheckoutPage finservCheckoutPage = pages.getFinservCheckoutPage();
    FinservAlertPage finservAlertPage = pages.getFinservAlertPage();
    PaymentMethods paymentMethods = pages.getPaymentMethods();
    CheckOutsPage checkoutsPage = pages.getCheckOutsPage();
    CartPage cartpage = pages.getCartPage();
    HomePage homePage = pages.getHomePage();
    SearchResultPage searchResultPage = pages.getSearchResultPage();

    @And("the user clicks on + Add Payment Method button")
    public void theUserClicksOnAddPaymentMethodButton() throws InterruptedException {
        finservCheckoutPage.clickAddPaymentMethodButton();
        Reporter.writeLog("User clicked on add payment method button");
    }

    @And("the payment methods bottom sheet is displayed")
    public void thePaymentMethodsBottomSheetIsDisplayed() {
        Assert.assertTrue(finservCheckoutPage.isPaymentMethodsBottomSheetDisplayed());
        Reporter.writeLog("Payment methods bottom sheet is displayed");
    }

    @And("the user clicks on {string} in payment methods bottom sheet")
    public void theUserClicksOnPaymentOptionInBottomSheet(String paymentMethod) {
        finservCheckoutPage.clickOnPaymentOptionInBottomSheet(paymentMethod);
        Reporter.writeLog("Clicked on payment option: " + paymentMethod);
    }

    @And("the primary payment method in the widget is {string}")
    public void thePrimaryPaymentMethodInTheWidgetIs(String paymentMethod) {
        Assert.assertTrue(finservCheckoutPage.getPrimaryPaymentMethodInWidget().contains(paymentMethod));
        Reporter.writeLog("Primary payment method in widget is: " + paymentMethod);
    }

    @And("the transaction amount is stored")
    public void theTransactionAmountIsStored() throws Exception {
        String transactionAmount = finservCheckoutPage.getOrderTotal();
        TestDataCache.set("TransactionAmount", transactionAmount);
        Reporter.writeLog("Transaction amount is : " + transactionAmount);
    }

    @And("the user clicks the order details button")
    public void theUserClicksTheOrderDetailsButton() {
        finservCheckoutPage.clickOrderDetailsButton();
        Reporter.writeLog("Clicked on order details button");
    }

    @And("the order total for single tender transaction is verified")
    public void theOrderTotalForSingleTenderTransactionIsVerified() {
        Assert.assertEquals(finservCheckoutPage.getOrderTotalForSingleTenderTransaction(), TestDataCache.get("TransactionAmount"));
        Reporter.writeLog("Verified order total for single tender");
    }

    @And("the payment method used for single tender transaction is {string}")
    public void thePaymentMethodUsedForSingleTenderTransactionIs(String payment) {
        Assert.assertTrue(finservCheckoutPage.getPaymentMethodForSingleTenderTransaction().contains(payment));
        Reporter.writeLog("Verified payment method used for single tender");
    }

    @And("the user navigates to the checkout screen")
    public void theUserNavigatesToTheCheckoutScreen() {
        Assert.assertEquals(finservCheckoutPage.isUserNavigatedToCheckoutScreen(), "Checkout");
        Reporter.writeLog("User navigated to checkout screen");
    }

    @When("the user adds the card:")
    public void theUserAddsTheCard(DataTable table) {
        List<Map<String, String>> data = table.asMaps(String.class, String.class);
        String cardNumber = data.get(0).get("cardNumber");
        String expiryDate = data.get(0).get("expiryDate");
        String cvv = data.get(0).get("cvv");
        String cardName = data.get(0).get("cardName");
        String zipCode = data.get(0).get("zipCode");
        paymentMethods.addDebitCardDetails(cardNumber, expiryDate, cvv, zipCode, cardName);
        Reporter.writeLog("Entered valid card details");
    }

    @Then("the Add Card details screen is displayed")
    public void theAddCardDetailsScreenIsDisplayed() {
        Assert.assertTrue(paymentMethods.isAddCardDetailsScreenDisplayed());
        Reporter.writeLog("Add Card details screen is displayed");
    }

    @Then("Declined card alert displayed")
    public void declinedCardAlertDisplayed() {
        finservAlertPage.waitForAlert(FinservAlertPage.AlertKey.DECLINED);
        Reporter.writeLog("Declined card alert is displayed");
    }

    @Then("verify declined card alert")
    public void verifyDeclinedCardAlert() {
        finservAlertPage.verifyAlert(FinservAlertPage.AlertKey.DECLINED);
        Reporter.writeLog("Declined card alert content verified");
    }

    @Then("dismiss declined card alert")
    public void dismissDeclinedCardAlert() {
        finservAlertPage.dismissAlert();
        Reporter.writeLog("Declined card alert dismissed");
    }

    @And("verify expired card message displayed")
    public void verifyExpiredCardMessage() {
        String expectedMessage = "Your selected card has expired. Please select another payment method.";
        String actualMessage = finservCheckoutPage.getExpiredCardMessageText();
        Assert.assertEquals(actualMessage, expectedMessage, "Expired card message does not match expected text");
        Reporter.writeLog("Verified expired card message: " + actualMessage);
    }

    @And("verify Pay CTA is disabled")
    public void verifyPayCTAIsDisabled() {
        String actualState = finservCheckoutPage.getPayCTAState();
        Assert.assertEquals(actualState, "disabled", "Pay CTA is not disabled");
        Reporter.writeLog("Verified Pay CTA is disabled");
    }

    @Then("click on default payment method")
    public void clickOnDefaultPaymentMethod() {
        finservCheckoutPage.clickOnDefaultPaymentMethod();
        Reporter.writeLog("Clicked on default payment method");
    }

    @Then("verify Payment Method bottom sheet")
    public void verifyPaymentMethodBottomSheet() {
        Assert.assertTrue(finservCheckoutPage.isPaymentMethodsBottomSheetDisplayed(), "Payment Method bottom sheet not displayed");
        Assert.assertTrue(finservCheckoutPage.isExpiredCardDisabledInBottomSheet(), "Expired card (4444) is not disabled in bottom sheet");
        Reporter.writeLog("Verified Payment Method bottom sheet with expired card disabled");
    }

    @Then("Select {string} payment method from bottom sheet")
    public void selectPaymentMethodFromBottomSheet(String paymentMethod) {
        finservCheckoutPage.clickOnPaymentOptionInBottomSheet(paymentMethod);
        Reporter.writeLog("Selected " + paymentMethod + " payment method from bottom sheet");
    }

    @And("Pay CTA is enabled")
    public void verifyPayCTAIsEnabled() {
        String actualState = finservCheckoutPage.getPayCTAState();
        Assert.assertEquals(actualState, "enabled", "Pay CTA is not enabled");
        Reporter.writeLog("Verified Pay CTA is enabled");
    }

    @Then("Insufficient funds alert displayed")
    public void insufficientFundsAlertDisplayed() {
        finservAlertPage.waitForAlert(FinservAlertPage.AlertKey.INSUFFICIENT_FUNDS);
        Reporter.writeLog("Insufficient funds alert is displayed");
    }

    @Then("verify Insufficient funds alert")
    public void verifyInsufficientFundsAlert() {
        finservAlertPage.verifyAlert(FinservAlertPage.AlertKey.INSUFFICIENT_FUNDS);
        Reporter.writeLog("Insufficient funds alert content verified");
    }

    @Then("dismiss Insufficient funds alert")
    public void dismissInsufficientFunds() {
        finservAlertPage.dismissAlert();
        Reporter.writeLog("Insufficient funds alert dismissed");
    }

    @Then("Duplicate Payment method alert displayed")
    public void duplicatePaymentMethodAlertDisplayed() {
        finservAlertPage.waitForAlert(FinservAlertPage.AlertKey.DUPLICATE_PAYMENT_METHOD);
        Reporter.writeLog("Duplicate Payment method alert is displayed");
    }

    @Then("verify Duplicate Payment method alert")
    public void verifyDuplicatePaymentMethodAlert() {
        finservAlertPage.verifyAlert(FinservAlertPage.AlertKey.DUPLICATE_PAYMENT_METHOD);
        Reporter.writeLog("Duplicate Payment method alert content verified");
    }

    @Then("dismiss Duplicate Payment method alert")
    public void dismissDuplicatePaymentMethodAlert() {
        finservAlertPage.dismissAlert();
        Reporter.writeLog("Duplicate Payment method alert dismissed");
    }


    @And("And user navigates back and returns to checkout screen for updated balances")
    public void userNavigatesBackAndReturnsToCheckoutScreenForUpdatedBalances() throws InterruptedException{
        checkoutsPage.clickOnBackBtn();
        cartpage.continueToCheckout();
        Reporter.writeLog("Navigated back and returned to checkout screen for updated balances");
    }

    @And("user verifies display of cashback component")
    public void userVerifiesDisplayOfCashbackComponent() throws Exception {
        Assert.assertTrue(finservCheckoutPage.isCashbackComponentDisplayed(), "Cashback component is not displayed");
        Reporter.writeLog("Cashback component is displayed");
    }

    @And("verify low wallet balance banner is displayed")
    public void verifyLowWalletBalanceBannerIsDisplayed() {
        Assert.assertTrue(finservCheckoutPage.isLowWalletBalanceBannerDisplayed(), "Low wallet balance banner is not displayed");
        Reporter.writeLog("Low wallet balance banner is displayed");
    }

    @And("verify Additional payment button is displayed")
    public void verifyAdditionalPaymentButtonIsDisplayed() {
        Assert.assertTrue(finservCheckoutPage.isAdditionalPaymentButtonDisplayed(), "Additional payment button is not displayed");
        Reporter.writeLog("Additional payment button is displayed");
    }

    @And("user enables cashback toggle")
    public void userEnablesCashbackToggle() {
        boolean isEnabled = finservCheckoutPage.enableCashbackToggle();
        Assert.assertTrue(isEnabled, "Cashback toggle could not be enabled");
        Reporter.writeLog("Cashback toggle enabled: " + isEnabled);
    }

    @And("user clicks on Additional payment button")
    public void userClicksOnAdditionalPaymentButton() {
        finservCheckoutPage.clickAdditionalPaymentButton();
        Reporter.writeLog("Clicked on Additional payment button");
    }

    @And("verify order total in order details")
    public void verifyOrderTotalInOrderDetails() throws Exception{
        String orderTotalInDetails = finservCheckoutPage.getOrderTotalFromOrderDetails();
        String expectedOrderTotal = TestDataCache.get("TransactionAmount").replace("$", "").trim();
        String actualOrderTotal = orderTotalInDetails.replace("$", "").trim();
        Assert.assertEquals(actualOrderTotal, expectedOrderTotal, "Order total in order details doesn't match expected");
        Reporter.writeLog("Order total verified in order details: " + orderTotalInDetails);
    }

    @And("user stores the order number")
    public void userStoresTheOrderNumber() {
        String orderNumber = finservCheckoutPage.get7NowOrderIDWithIn7ElevenApp().replace(" ", "");;
        TestDataCache.set("OrderID", orderNumber.replace(" ", ""));
        Reporter.writeLog("Order number stored: " + orderNumber.replace(" ", ""));
    }

    @And("user close rate your order bottom sheet")
    public void userCloseRateYourOrderBottomSheet() {
        finservCheckoutPage.closeRateYourOrderBottomSheet();
        Reporter.writeLog("Clicked close button on rate your order bottom sheet");
    }

    @And("the user clicks the back button in the order details screen")
    public void theUserClicksTheBackButtonInTheOrderDetailsScreen() {
        finservCheckoutPage.clickBackButtonInOrderDetails();
        Reporter.writeLog("Clicked the back button in the order details screen");
    }

    @And("the user verifies that the order is delivered")
    public void theUserVerifiesThatTheOrderIsDelivered() {
        Assert.assertTrue(finservCheckoutPage.isOrderDelivered(), "Order is not delivered");
        Reporter.writeLog("Verified that the order is delivered");
    }

    @And("the user clicks the close button in the order status screen")
    public void theUserClicksTheCloseButtonInTheOrderStatusScreen() {
        finservCheckoutPage.clickCloseButtonInOrderStatus();
        Reporter.writeLog("Clicked the close button in the order status screen");
    }

    @And("the user add product {string} with quantity {int} selection and navigates to checkout")
    public void theUserAddProductWithQuantitySelectionAndNavigatesToCheckout(String item, int qty) throws Exception {
        homePage.searchProductIn7Eleven(item);
        searchResultPage.addproductFromProductListPage();
        cartpage.goToCartafterAddingProducts();
        cartpage.verifyCartTab();
        cartpage.increaseProductQunatity(qty);
        cartpage.continueToCheckout();
        cartpage.verifyLastChanceBeforeCheckoutScreen();
        Assert.assertEquals(finservCheckoutPage.isUserNavigatedToCheckoutScreen(), "Checkout");
        Reporter.writeLog("User completed product selection and navigated to checkout");
    }

}
