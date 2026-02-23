package stepDefinitions.android;


import base.CommonActions;
import config.Configuration;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.*;
import utils.Reporter;

import java.io.IOException;
import java.util.Map;


public class storeAppStepDef {


    static final ThreadLocal<String> address = new ThreadLocal<>();
    static final ThreadLocal<String> zip = new ThreadLocal<>();
    private Map<String, String> testData;
    public CommonActions commonActions;
    private static Configuration config;
    PageManager pages = PageManager.getInstance();
    iPadRegistrationPage iPad = pages.getiPadRegistrationPage();


    @When("user is on Store App Registration Page with {string}")
    public void userIsOnStoreAppRegistrationPageWith(String Store) throws InterruptedException {
        iPad.storeDetails_RegistrationPage(Store);
    }

    @Then("user validates the Store Details Page in iPad {string}")
    public void userValidatesTheStoreDetailsPage(String Store) {
        iPad.verifyStoreDetails(Store);
    }


    @Then("user validates the Order HandeOver Successful for OrderType {string}")
    public void userValidatesTheOrderHandeOverSuccessfulForOrderType(String OrderType) {
        iPad.verifyOrderHandeOverDetails(OrderType);
    }

    @Then("user validates the Order Details {string} and OrderType {string} On checkOut Page")
    public void userValidatesTheOrderDetailsAndOrderTypeOnCheckOutPage(String OrderId, String OrderType) {
        iPad.clickOnCheckOutBasedOnOrderId(OrderId, OrderType);
    }



}




