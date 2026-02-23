package stepDefinitions.api;

import APIUtils.LoadCashBack;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;

import java.io.IOException;

public class SplitTenderAPIStepDef {
    private static ThreadLocal<Response> response = new ThreadLocal<>();

    // Utility methods
    private Response getResponse() {
        return response.get();
    }

    private void setResponse(Response threadResponse) {
        response.set(threadResponse);
    }


    @Given("the user loads full cashBack for {string} to place 7-11 Order")
    public void theUserLoadsFullCashBackFor7_11(String mobileNumber) throws Exception {
        LoadCashBack.loadFullCashBackBalanceToTestAccount();
    }


    @Given("the user loads Partial cashBack balance given {string}")
    public void theUserLoadsPartialCashBackBalanceGiven(String mobileNumber) throws Exception {
        LoadCashBack.loadPartialCashBackBalanceToTestAccount();
    }

    @Given("User loads full cashback balance for {string} to pay a 7-11 driver tip")
    public void theUserLoadsFullCashBackToPayDriverTipFor7_11(String mobileNumber) throws Exception {
        LoadCashBack.loadCashBackBalanceToPayDriverTipFor7_11();
    }

    @Given("User loads partial cashback for {string} to make combined 7_11 payments")
    public void userLoadsPartialCashbackToMakeCombinationOfPayments(String mobileNumber) throws Exception {
        LoadCashBack.loadPartialCashBackBalanceFor7_11Order();
    }

    @Given("the user loads full cashBack balance for QSR accounts {string}")
    public void theUserLoadsFullCashBackBalanceForQSRAccounts(String mobileNumber) throws Exception {
        LoadCashBack.loadCashBackBalanceToQSROrders();
    }

    @Given("User loads full cashback balance for {string} to pay a QSR driver tip.")
    public void userLoadsFullCashbackBalanceForToPayAQSRDriverTip(String mobileNumber) throws Exception {
        LoadCashBack.loadCashBackBalanceToPayDriverTipForQSR();
    }

    @Given("User loads partial cashback for {string} to make combined QSR payments")
    public void userLoadsPartialCashbackToMakeCombinationOfPaymentsForQSR(String mobileNumber) throws Exception {
        LoadCashBack.loadPartialCashBackBalanceForQSROrder();
    }

    @Given("User loads full cashback balance for {string} to pay a bundle driver tip.")
    public void userLoadsFullCashbackBalanceForToPayBundleDriverTip(String mobileNumber) throws Exception {
        LoadCashBack.loadCashBackBalanceToPayDriverTipForBundle();
    }

    @Given("the user loads full cashBack balance for Bundle accounts {string}")
    public void theUserLoadsFullCashBackBalanceForBundleAccounts(String mobileNumber) throws Exception {
        LoadCashBack.loadCashBackBalanceToBundleOrders();
    }

    @Given("User loads full cashback balance for {string} to pay tax on Ineligible items.")
    public void userLoadsFullCashbackBalanceForToPayTaxOnIneligibleItems(String mobileNumber) throws Exception {
        LoadCashBack.loadCashBackBalanceToBundleOrdersForIneligibleItems();
    }

    @Given("User loads partial cashback for {string} to make combined Bundle payments")
    public void userLoadsPartialCashbackToMakeCombinationOfPaymentsForBundle(String mobileNumber) throws Exception {
        LoadCashBack.loadPartialCashBackBalanceForBundleOrder();
    }

    @Given("the user loads full cashBack for {string} to place 7-11 Ineligible Order")
    public void theUserLoadsFullCashBackFor7_11IneligibleOrder(String mobileNumber) throws Exception {
        LoadCashBack.loadFullCashBackBalance();
    }


    @Given("the user loads Partial cashBack balance for {string} to cancel conv Order")
    public void theUserLoadsPartialCashBackBalanceForToCancelOrder(String arg0) throws IOException {
        LoadCashBack.LoadsPartialCashBackBalanceToCancelOrder();
    }

    @Given("the user loads cashBack balance for conv order for age restricted item {string} for cashback wallet and card payment")
    public void theUserLoadsCashBackBalanceForConvOrderForAgeRestrictedItemCashbackWalletAndCardPayment(String mobileNumber) throws IOException {
        LoadCashBack.theUserLoadsCashBackBalanceForConvOrderForAgeRestrictedItemCashbackWalletAndCardPayment(mobileNumber);
    }

    @Given("the user loads cashBack balance for conv order {string} for cashback")
    public void theUserLoadsCashBackBalanceForConvOrderForCashback(String mobileNumber) throws IOException {
        LoadCashBack.theUserLoadsCashBackBalanceForConvOrderForCashback(mobileNumber);
    }

    @Given("the user loads cashBack balance for Bundle order {string} for cashback wallet and card payment")
    public void theUserLoadsCashBackBalanceForBundleOrderForCashbackWalletAndCardPayment(String mobileNumber) throws IOException {
        LoadCashBack.theUserLoadsCashBackBalanceForBundleOrderForCashbackWalletAndCardPayment(mobileNumber);
    }

    @Given("the user loads cashBack balance for conv order for age restricted item {string} for cashback")
    public void theUserLoadsCashBackBalanceForConvOrderForAgeRestrictedItemForCashback(String mobileNumber) throws IOException {
        LoadCashBack.theUserLoadsCashBackBalanceForConvOrderForAgeRestrictedItemForCashback(mobileNumber);
    }

    @Given("the user loads cashBack balance for conv order for Substitute with Lower Price {string} for cashback wallet and card payment")
    public void theUserLoadsCashBackBalanceForConvOrderForSubstituteWithLowerPriceForCashbackWalletAndCardPayment(String mobileNumber) throws IOException {
        LoadCashBack.theUserLoadsCashBackBalanceForConvOrderForSubstituteWithLowerPriceForCashbackWalletAndCardPayment(mobileNumber);
    }

    @Given("the user loads Partial cashBack balance for {string} for Bundle order")
    public void theUserLoadsPartialCashBackBalanceForForBundleOrder(String arg0) throws IOException {
       LoadCashBack.theUserLoadsPartialCashBackBalanceForForBundleOrder();
    }

    @Given("the user loads Partial cashBack balance for {string} for Substitute with higher price")
    public void theUserLoadsPartialCashBackBalanceForForSubstituteWithHigherPrice(String arg0) throws IOException {
        LoadCashBack.theUserLoadsPartialCashBackBalanceForForSubstituteWithHigherPrice();
    }

    @Given("the user loads cashback for {string} to make payments for pickup order")
    public void theUserLoadsCashbackToMakePaymentsForPickupOrder(String mobileNumber) throws IOException {
        LoadCashBack.LoadsCashbackToMakePaymentsForPickupOrder(mobileNumber);
    }

    @Given("the user loads cashBack balance for conv order {string} for cashback and card payment")
    public void theUserLoadsCashBackBalanceForConvOrderForCashbackAndCardPayment(String mobileNumber) throws IOException {
        LoadCashBack.theUserLoadsCashBackBalanceForConvOrderForCashbackAndCardPayment(mobileNumber);
    }

    @Given("the user loads Partial cashBack balance for {string} to cancel bundle Order")
    public void theUserLoadsPartialCashBackBalanceForToCancelBundleOrder(String arg0) throws IOException {
        LoadCashBack.LoadsPartialCashBackBalanceToCancelBundleOrder();
    }

    @Given("the user loads cashBack balance for {string} with LIE Substitute")
    public void theUserLoadsCashBackBalanceWithLIESubstitute(String arg0) throws IOException {
        LoadCashBack.LoadsCashBackBalanceWithLIESubstitute();
    }
}
