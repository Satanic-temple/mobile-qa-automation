package stepDefinitions.android;
import APIUtils.consumerAppAPIHandler;
import Pojo.API.UserRegistration;
import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.PendingException;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.apache.logging.log4j.core.util.JsonUtils;
import org.bson.Document;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pageObjects.CartPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.PageManager;
import utils.*;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static stepDefinitions.android.HookManager.getScenario;
//import stepDefinitions.android.HookManager;
import stepDefinitions.android.HookManager;
import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;


public class CommonStepDef extends CommonActions {
    PageManager pages = PageManager.getInstance();
    LoginPage loginPage = pages.getLoginPage();
    CartPage cartPage = pages.getCartPage();
    Response response;
    private Configuration config;
    String orderIdVariable;
    HomePage homepage = pages.getHomePage();

    public CommonStepDef() throws IOException {
        config = Configuration.getInstance().loadConfiguration();
    }

    @Given("the user logs in the app")
    public void theUserLogsInTheAppUsingNewImplementation() throws Exception {
      String mobileNumber=TestDataCache.getMobileNumber();
        Reporter.writeLog(HookManager.getScenario().getStatus() + "--App launched");
        consumerAppAPIHandler.deleteCart(mobileNumber);
        loginPage.TapOnSigninOrRegister();
        loginPage.userLogin(mobileNumber);
        homepage.verifyHomeScreen();
        Reporter.writeLog("User is on Home page");
    }

    @Then("the user validates {string} text is displayed")
    public void theUserValidatesTextIsDisplayed(String text) {
        Assert.assertTrue(getWebElement(text).isDisplayed(),"Error or message"+text+ "is displayed on the screen");
        Reporter.writeLog(text+"is displayed on the screen");
    }

    @Then("user click on back button")
    public void userClickOnBackButton() {
        cartPage.clickOnBackButton();
    }

    @Then("user relaunch app")
    public void userRelaunchApp() { relaunchApp(); }

    @Then("user relaunch app alone")
    public void userRelaunchAppAlone() { relaunchAppAlone(); }

    @Then("user kills app")
    public void userKillsApp() { killApp(); }

    @When("the user enters an incorrect OTP {string} and tap on Continue")
    public void theUserEntersAnIncorrectOTPAndTapOnContinue(String incorrectOTP) {
        loginPage.enterOtpandContinue(incorrectOTP);
    }

    @Then("user verifies landing page displayed")
    public void userVerifiesLandingPageDispalyed() {
        loginPage.landingPageVerification();
    }

    @Then("the user enters {string}")
    public void theUserEntersMobNumber(String mobNumber) {
        loginPage.enterMobileNumber(mobNumber);
    }

    @Then("the user validates {string} text is present on the screen")
    public void theUserValidatesTextIsPresentOnTheScreen(String text) {
        try {
            isTextDisplayed(text);
            Reporter.writeLog(String.format("'%s' text is present on screen", text));
            config = Configuration.getInstance().loadConfiguration();
//            if (config.getPlatform().equalsIgnoreCase("android")) {
//                byte[] screenshot = ((TakesScreenshot) DriverManager.getAndroidDriver()).getScreenshotAs(OutputType.BYTES);
//                HookManager.getScenario().attach(screenshot, "image/png", "screenshot");
//            } else {
//                byte[] screenshot = ((TakesScreenshot) DriverManager.getIOSdDriver()).getScreenshotAs(OutputType.BYTES);
//                HookManager.getScenario().attach(screenshot, "image/png", "screenshot");
//            }
        } catch (Exception e) {
            e.printStackTrace(); // Optional: for debugging
            throw new AssertionError("Unexpected error", e);
        }
    }

    @Then("the user validates {string} text is present on the page")
    public void theUserValidatesTextIsPresentOnTheSearchResults(String text) {
        try {
            String[] splittedTexts = text.split("\\|");
            boolean textFound = false;
            for (String splittedText : splittedTexts) {
                if (isTextDisplayedOnScreen("NO RESULTS FOUND")) {
                    Assert.fail("'NO RESULTS FOUND' text is displayed on screen.");
                }
                if (isTextDisplayedOnThePLPView(splittedText)) {
                    textFound = true;
                    break;
                }
            }
            if (textFound) {
                Reporter.writeLog(String.format("'%s' text is present on screen", text));
                config = Configuration.getInstance().loadConfiguration();
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    byte[] screenshot = ((TakesScreenshot) DriverManager.getAndroidDriver()).getScreenshotAs(OutputType.BYTES);
                    HookManager.getScenario().attach(screenshot, "image/png", "screenshot");
                } else {
                    byte[] screenshot = ((TakesScreenshot) DriverManager.getIOSdDriver()).getScreenshotAs(OutputType.BYTES);
                    HookManager.getScenario().attach(screenshot, "image/png", "screenshot");
                }
            } else {
                Assert.fail(String.format("'%s' text is not present on screen.", text));
            }
        } catch (Exception e) {
            e.printStackTrace(); // Optional: for debugging
            throw new AssertionError("Unexpected error", e);
        }
    }

    @Then("the user validates {string} text is not present on the screen")
    public void theUserValidatesTextIsNotPresentOnTheScreen(String text) {
        try {
            config = Configuration.getInstance().loadConfiguration();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getAndroidDriver()).getScreenshotAs(OutputType.BYTES);
                HookManager.getScenario().attach(screenshot, "image/png", "screenshot");
            } else {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getIOSdDriver()).getScreenshotAs(OutputType.BYTES);
                HookManager.getScenario().attach(screenshot, "image/png", "screenshot");
            }
            Assert.assertFalse(isTextDisplayedOnScreen(text), String.format("'%s' text is present on screen", text));
        }
        catch (Exception e){
            e.printStackTrace(); // Optional: for debugging
            throw new AssertionError("Unexpected error", e);
        }
    }

    @Then("the user validates {string} text is present in the PLP view")
    public void theUserValidatesTextIsPresentOnThePLPView(String text) {
        try {
            config = Configuration.getInstance().loadConfiguration();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getAndroidDriver()).getScreenshotAs(OutputType.BYTES);
                HookManager.getScenario().attach(screenshot, "image/png", "screenshot");
            } else {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getIOSdDriver()).getScreenshotAs(OutputType.BYTES);
                HookManager.getScenario().attach(screenshot, "image/png", "screenshot");
            }
            Assert.assertTrue(isTextDisplayedOnThePLPView(text), String.format("'%s' text is not present on screen", text));
            Reporter.writeLog(String.format("'%s' text is present on screen", text));
        } catch (Exception e) {
            e.printStackTrace(); // Optional: for debugging
            throw new AssertionError("Unexpected error", e);
        }
    }

    @Then("the user validates {string} text is not present in the PLP view")
    public void theUserValidatesTextIsNotPresentOnThePLPView(String text) {
        try {
            config = Configuration.getInstance().loadConfiguration();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getAndroidDriver()).getScreenshotAs(OutputType.BYTES);
                HookManager.getScenario().attach(screenshot, "image/png", "screenshot");
            } else {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getIOSdDriver()).getScreenshotAs(OutputType.BYTES);
                HookManager.getScenario().attach(screenshot, "image/png", "screenshot");
            }
            Assert.assertFalse(isTextDisplayedOnThePLPView(text), String.format("'%s' text is present on screen", text));
        } catch (Exception e) {
            e.printStackTrace(); // Optional: for debugging
            throw new AssertionError("Unexpected error", e);
        }
    }

    @Then("the user validates {string} text or content is present on the screen")
    public void theUserValidatesContentDescOrTextIsPresentOnTheScreen(String text) {
        try {
            Assert.assertTrue(isContentOrTextDisplayedOnScreen(text), String.format("'%s' text is not present on screen", text));
            Reporter.writeLog(String.format("'%s' text is present on screen", text));
        } catch (Exception e) {
            e.printStackTrace(); // Optional: for debugging
            throw new AssertionError("Unexpected error", e);
        }
    }

    @Then("the user validates {string} text or content is present on the page")
    public void theUserValidatesContentDescOrTextIsPresentOnThePage(String text) {
        try {
            String[] splittedTexts = text.split("\\|");
            boolean textFound = false;
            for (String splittedText : splittedTexts) {
                if (isContentOrTextDisplayedOnScreen(splittedText)) {
                    textFound = true;
                    break;
                }
            }
            if (textFound) {
                Reporter.writeLog(String.format("'%s' text or content is present on the page", text));
            } else {
                Assert.fail(String.format("'%s' text or content is not present on the page.", text));
            }
        } catch (Exception e) {
            e.printStackTrace(); // Optional: for debugging
            throw new RuntimeException("Unexpected error validating page.", e);
        }
    }

    @Then("the user validates {string} content is present on the screen")
    public void theUserValidatesContentDescIsPresentOnTheScreen(String text) {
        try {
            Assert.assertTrue(isContentDisplayedOnScreen(text), String.format("'%s' text is not present on screen", text));
            Reporter.writeLog(String.format("'%s' text is present on screen", text));
        } catch (Exception e) {
            e.printStackTrace(); // Optional: for debugging
            throw new AssertionError("Unexpected error", e);
        }
    }

    @Then("the user validates {string} content is present on the page")
    public void theUserValidatesContentDescIsPresentOnThePage(String text) {
        try {
            String[] splittedTexts = text.split("\\|");
            boolean textFound = false;
            for (String splittedText : splittedTexts) {
                if (isContentDisplayedOnScreen(splittedText)) {
                    textFound = true;
                    break;
                }
            }
            if (textFound) {
                Reporter.writeLog(String.format("'%s' content is present on the page", text));
            } else {
                Assert.fail(String.format("'%s' content is not present on the page.", text));
            }
        } catch (Exception e) {
            e.printStackTrace(); // Optional: for debugging
            throw new RuntimeException("Unexpected error validating page.", e);
        }
    }

    @Then("user verifies Continue button is {string}")
    public void userVerifiesContinueButtonIs(String notDisplayed) {
        waitForSeconds(5);
        loginPage.isContinueButtonNotDispalyed(notDisplayed);
    }

    @And("user enter partial OTP")
    public void userEnterPartialOTP() {
        loginPage.enterPartialOTP();
    }

    @Then("user enters random email id")
    public void userEntersRandomEmailId() {
        loginPage.enterRandomEmailId();
    }

    @Then("the user enters {string} emailID")
    public void theUserEntersEmailID(String email) {
        loginPage.enterEmailId(email);
    }

    @Then("user enters reenter new email id")
    public void userEntersReenterNewEmailId() {
        loginPage.reenterRandomEmailId();
    }

    @And("the user scroll down")
    public void theUserScrollDown() {
        scrollDown();
    }

    @And("the user bring {string} element to top")
    public void bringElementToTop(String text) {
         elementToTop(text);
    }

    @And("the user scroll up")
    public void theUserScrollUp() {
        scrollUp();
    }

    @And("validate the order info in Order collection in DB for {string} with below details")
    public void validateTheOrderInfoInOrderColllectionInDBFor(String orderIdVar, DataTable dataTable) {
        List<Map<String, String>> ordersInfo = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> orderInfo : ordersInfo) {
            String prodName = orderInfo.get("itemName").trim();
            String prodNumber = orderInfo.get("itemNumber");
            String orderStatus = orderInfo.get("OrderStatus");
            String substitution_eligible = orderInfo.get("substitution_eligible");
            String product_oos_option = orderInfo.get("product_oos_option");

            MongoDBManager.validateOrderInfo(orderIdVar,orderStatus,substitution_eligible,product_oos_option);
        }
    }

    @And("verifies the {string} attribute is shown correctly as {string} in {string} collection in DB for {string}")
    public void verifiesTheAttributeIsShownCorrectlyAsInCollectionInDBFor(String attribute, String expectedValue, String collectionName, String orderIdVar) {
        waitForSeconds(5);
        orderIdVariable = RunTimeData.getData(orderIdVar, String.class);
        MongoDBManager.connectToDatabase("digital_delivery_uat");
        Document order = MongoDBManager.findDocument(collectionName,"order_id",orderIdVariable);
        if(expectedValue.equalsIgnoreCase("true") || expectedValue.equalsIgnoreCase("false")){
            Boolean actualAttribute = order.getBoolean(attribute);
            Assert.assertEquals(actualAttribute,Boolean.parseBoolean(expectedValue));
        }else if(expectedValue.matches("-?\\d+")){
            Integer actualAttribute=order.getInteger(attribute);
            Assert.assertEquals(actualAttribute,Integer.valueOf(expectedValue));
        }else{
            String actualAttribute=order.getString(attribute);
            Assert.assertEquals(actualAttribute,expectedValue);
        }
    }



    @And("user close order status screen")
    public void userCloseOrderStatusScreen() {
        homepage.closeOrderStatus();
        waitForSeconds(2);
    }

    @Then("the user scroll down till {string} reached")
    public void theUserScrollDownTillReached(String element) {
        while(true){
            if(!getWebElements(element).isEmpty()){
                Reporter.writeLog("element reached..");
                break;
            }else{
                config = Configuration.getInstance().loadConfiguration();
                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollDownBit();
                }else{
                    scrollToWebElementiOS(element);
                }
            }
        }
    }

    @And("user tap on product category {string}")
    public void userTapOnProductCategory(String productCategory) throws InterruptedException {
        tapOnProductCategory(productCategory);
    }

    @And("user clicks on {string} screen banner")
    public void userClicksOnScreenBanner(String screenName) {
        homepage.clickOnBanners(screenName);
    }

    @And("user clicks on banner")
    public void userClicksOnBanner() {
        homepage.bannerClick();
    }

    @Then("user closes welcome screen")
    public void userClosesWelcomeScreen() {
        homepage.closeWelcomeScreen();
    }

    @Then("user delete the app data")
    public void userDeleteTheAppData() {
        deleteAppData();
    }

    @And("user kills app for Speedway")
    public void userKillsAppForSpeedyway() {
        killAppSpeedWay();

    }

    @Then("user relaunch Speedway app alone")
    public void userRelaunchSpeedwayAppAlone() {
              relaunchSpeedWayApp();
         }

    @Then("user relaunch app for Speedway")
    public void userRelaunchAppForSpeedway() {
        relaunchAppSpeedWay();
    }


    @Then("user verifies welcome screen is displayed")
  public void userVerifiesWelcomeScreenIsDisplayed() {
        waitForSeconds(12);
        loginPage.signInOrRegisterButtonIsVisible();
    }

    @Given("the user logs in the app for homescreen")
    public void theUserLogsInTheAppForHomescreen() throws Exception {
        String mobileNumber=TestDataCache.getMobileNumber();
//         response = consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber);
//        if(response.getStatusCode()==423){
//            consumerAppAPIHandler.unlockAccount(mobileNumber);
//        }
//        loginPage.userLogin(mobileNumber);
//        waitForSeconds(5);
//        Reporter.writeLog("User is logged in with mobileNumber : " +mobileNumber);

        Reporter.writeLog(HookManager.getScenario().getStatus() + "--App launched");
        waitForSeconds(5);
        consumerAppAPIHandler.deleteCart(mobileNumber);
        loginPage.TapOnSigninOrRegister();
        loginPage.userLogin(mobileNumber);
        homepage.verifyHomeScreenAndDontGoToOrderTab();
        Reporter.writeLog("User is on Home page");
    }

    @And("user waits explicitly {int} seconds max for element {string} to appear")
    public void userWaitsForElement(int seconds, String name) {
        waitForElementToAppear(seconds,getWebElement(name));
    }

    @And("user clicks on {string}")
    public void theUserClicksOn(String name) throws InterruptedException, IOException {
        userClicksOn(name);
    }

    @And("user kills app for PLP on IOS")
    public void userKillsAppForPLPOnIOS() {
        if(config.getPlatform().equalsIgnoreCase("ios")) {
            killApp();
        }else{
            Reporter.writeLog(config.getPlatform() + " is not supported");
        }
    }
    @And("the user click on {string}")
    public void theUserClickOnExactName(String name) {
        userClickOnExactName(name);
    }

    @And("the user validates {string} text is displayed for SevenEleven")
    public void theUserValidatesTextIsDisplayedForSevenEleven(String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getAppName().equalsIgnoreCase("7Eleven")){
            theUserValidatesTextIsDisplayed(text);
        }else{
            Reporter.writeLog("Skip for 7Now");
        }
    }

    @And("the user validates {string} text is displayed for SevenNow")
    public void theUserValidatesTextIsDisplayedForSevenNow(String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getAppName().equalsIgnoreCase("7Now")){
            theUserValidatesTextIsDisplayed(text);
        }else{
            Reporter.writeLog("Skip for 7Eleven");
        }
    }

    @Then("the user validates {string} or {string} text is present on the screen")
    public void theUserValidatesOrTextIsPresentOnTheScreen(String textSevenE, String textSevenN) {
        try {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                isTextDisplayed(textSevenE);
                Reporter.writeLog(String.format("'%s' text is present on screen", textSevenE));
            } else {
                isTextDisplayed(textSevenN);
                Reporter.writeLog(String.format("'%s' text is present on screen", textSevenN));
            }
        } catch (Exception e) {
            e.printStackTrace(); // Optional: for debugging
            throw new AssertionError("Unexpected error", e);
        }
    }
}