package stepDefinitions.android;

import APIUtils.consumerAppAPIHandler;
import Pojo.API.UserRegistration;
import base.CommonActions;
import browserstack.shaded.com.google.common.collect.ImmutableMap;
import config.ConfigReader;
import config.Configuration;
import driver.DriverManager;
import driver.Drivers;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pageObjects.*;
import utils.*;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

import static utils.WaitUtils.waitForSeconds;

public class LoginStepDef extends CommonActions {

    private static final Logger log = LoggerFactory.getLogger(LoginStepDef.class);
    PageManager pages = PageManager.getInstance();
    LoginPage loginPage = pages.getLoginPage();
    private Map<String, String> testData;
    public static final ThreadLocal<String> mobileNumber = new ThreadLocal<>();
    private static final ThreadLocal<Response> response = new ThreadLocal<>();
    private static final ThreadLocal<String> orderIdVariable = new ThreadLocal<>();
    private static final ThreadLocal<String> BundleOrderIdVariable = new ThreadLocal<>();
    private static final ThreadLocal<String> orderIdVar = new ThreadLocal<>();
    private Configuration config;
    CartPage cartpage = pages.getCartPage();
    //    public HomePage homePage;
    HomePage homePage = pages.getHomePage();
    UserProfile userProfile = pages.getUserProfile();
    LocationFlow locationFlow = pages.getLocationFlow();

    public LoginStepDef() throws IOException {
        config = Configuration.getInstance().loadConfiguration();
    }


    @Given("^The app is launched using testData (.*)$")
    public void launchApp(String fileName) throws Exception {
        //    testData = JsonReader.getJsonData(fileName);
        Reporter.writeLog(HookManager.getScenario().getStatus() + "--App launched");
    }

    @Given("^The app is launched")
    public void launchApp_() throws Exception {
        Reporter.writeLog(HookManager.getScenario().getStatus() + "--App launched");
        waitForSeconds(5);
    }


    @And("the user waits for {string} seconds")
    public void the_user_waits_seconds(String sec) throws InterruptedException {
        int s = Integer.parseInt(sec);
        int second = s * 1000;
        Thread.sleep(second);
        System.out.println("User waits for screen to load completely");
    }


    @And("user verifies transaction details in DB for {string}")
    public void uesrVerifiesTransactionDetailsInDB(String orderIdVar) {
//        long total=0;
//        long tranTotal=0;
//        waitForSeconds(5);
//        orderIdVariable.set(RunTimeData.getData(orderIdVar, String.class));
//        System.out.println("order id is " +orderIdVariable.get());
//        MongoDBManager.connectToDatabase("digital_delivery_uat");
//
//        for(int i =0; i<10; i++) {//retry
//            Document transaction = MongoDBManager.findDocument("consumer_orders", "order_id", orderIdVariable.get());
//            System.out.println("transaction is "+transaction);
//            waitForSeconds(2);
//            Document transaction1 = MongoDBManager.findDocument("transaction_details", "OrderId", orderIdVariable.get());
//            System.out.println("transaction1 is "+transaction1);
//
//            total = ((Number) transaction.get("total")).longValue();
//            System.out.println("order total is "+total);
//            tranTotal = ((Number) transaction1.get("TranTotal")).longValue();
//            System.out.println("Tran total is "+tranTotal);
//            if(total==tranTotal){
//                break;
//            }
//            waitForSeconds(2);
//        }
//        Assert.assertEquals(total, tranTotal,"Mismatch in transaction details and orders");
//        Reporter.writeLog("validated total from orders collection:" + total);
//        Reporter.writeLog("validated tranTotal from transaction_details collection:" + tranTotal);
    }

    @When("the user taps on SignInOrRegister")
    public void theUserTapsOnSignInOrRegister() throws InterruptedException {
        loginPage.TapOnSigninOrRegister();
    }

    @Then("the user logs in the app using {string}")
    public void theUserLogsInTheAppUsingMobileNumber(String mobileNumber) throws Exception {
        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));

        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobileNumber);
        }
        loginPage.userLogin(mobileNumber);
        waitForSeconds(10);
    }

    @Then("the user logs in the app for location flow using {string}")
    public void theUserLogsInTheAppUsingMobileNumberForLocation(String mobileNumber) throws Exception {
        consumerAppAPIHandler.unlockAccount(mobileNumber);
        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));

        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobileNumber);
        }
        loginPage.userLoginLocation(mobileNumber);
        waitForSeconds(10);
    }


    @Then("the user land in email page using {string}")
    public void theUserLogsInEmailOtpPage(String mobileNumber) throws IOException, InterruptedException {
        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));
        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobileNumber);
        }
        loginPage.userLoginEmailOtpPage(mobileNumber);
        waitForSeconds(3);
    }

    @And("verify user is on new device detected screen")
    public void verifyUserIsOnNewDeviceDetectedScreen() {
        loginPage.verifyNewDeviceDetectedText();
    }

    @Then("the user land in home page using {string}")
    public void theUserLogsInHomePage(String mobileNumber) throws IOException, InterruptedException {
        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));
        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobileNumber);
        }
        loginPage.userLoginHomePage(mobileNumber);
        waitForSeconds(3);
    }

    String actualAddress;

    @And("user gets the delivery address")
    public void userGetsTheDeliveryAddress() throws InterruptedException {
        actualAddress = loginPage.getDeliveryAddress();
        RunTimeData.setData("deliveryAddress", actualAddress);
    }


    @And("user should see the added address")
    public void verifyTheDeliveryAddress() throws InterruptedException {
        loginPage.verifyDeliveryAddress(actualAddress);

    }

    @And("user launches sevenEleven app")
    public void userLaunchesElevenApp() {
        config = Configuration.getInstance().loadConfiguration();
        String currentApp = config.getAppName();
        Reporter.writeLog("-------------" + currentApp);
        String desiredApp = "7Eleven";

        if ("7Eleven".equalsIgnoreCase(currentApp) && "7Eleven".equalsIgnoreCase(desiredApp)) {
            System.out.println("7Eleven is already launched. Skipping launch.");
            return; // exit method, no need to launch again
        }

        if ("7Now".equalsIgnoreCase(currentApp) && "7Eleven".equalsIgnoreCase(desiredApp)) {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                System.out.println("Terminating 7Now app on Android before launching 7Eleven");
                DriverManager.getAndroidDriver().terminateApp("com.seven.eleven.phoenix.uat");
            } else {
                System.out.println("Terminating 7Now app on iOS before launching 7Eleven");
                DriverManager.getIOSdDriver().terminateApp("com.sei.enterprise.sherman");
            }
            waitForSeconds(3);
        }

        config = Configuration.getInstance().loadConfiguration();
//        ConfigReader.setAppNameProperty("7Eleven");
        config.setAppName("7Eleven");
        if (config.getPlatform().equalsIgnoreCase("android")) {
            if (config.getBrowserStack().equalsIgnoreCase("true")) {
                DriverManager.getAndroidDriver().executeScript("mobile: backgroundApp", Map.of("seconds", -1));
                DriverManager.getAndroidDriver().executeScript("mobile: installApp", ImmutableMap.of("appPath", "bs://99906fb49a55312ddad6ce9a4abd365cf78420d1"));
                HashMap<String, String> startActivityArgs = new HashMap<>();
                startActivityArgs.put("intent", "com.sei.android/com.sei.android.MainActivity");
                startActivityArgs.put("package", "com.sei.android");
                DriverManager.getAndroidDriver().executeScript("mobile:startActivity", startActivityArgs);
                Drivers.acceptAndroidAllowPopup(DriverManager.getAndroidDriver());
            } else {
                String deviceName = config.getDeviceName();
                String appName = config.getAppName();
                Reporter.writeLog("----new app name is------" + appName);
                Drivers.createAndroidDriver(appName, System.getProperty("user.dir") + "/apps/android/7E.apk", deviceName, "com.sei.android", "com.sei.android.MainActivity", "http://127.0.0.1:4723", "com.sei.android");

            }

        } else {
            if (config.getBrowserStack().equalsIgnoreCase("true")) {
                DriverManager.getIOSdDriver().executeScript("mobile: backgroundApp", Map.of("seconds", -1));
                DriverManager.getIOSdDriver().executeScript("mobile: installApp", ImmutableMap.of("appPath", "bs://e40bfd6893fad214bd66b222c8838d73c1ddbb2f"));
                HashMap<String, String> startActivityArgs = new HashMap<>();
                startActivityArgs.put("bundleId", "com.sei.enterprise.sherman");
                DriverManager.getIOSdDriver().executeScript("mobile:launchApp", startActivityArgs);
                Drivers.acceptIOSAllowPopup(DriverManager.getIOSdDriver());
            } else {
                String deviceName = config.getDeviceName();
                String appName = config.getAppName();
                Drivers.createIOSDriver(appName, System.getProperty("users.dir") + "/apps/ios/7E.ipa", deviceName, "com.sei.sherman", "com.seven.eleven.phoenix.MainActivity", "http://127.0.0.1:4723", "com.sei.sherman", "Don't Allow");
            }
        }
        ConfigReader.setAppNameProperty("7Now");
    }

    @When("user launches sevenNow app")
    public void userLaunchesNowApp() {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getAppName().equalsIgnoreCase("7Now")) {
            Reporter.writeLog("Nothing to do");
        } else {
            ConfigReader.setAppNameProperty("7Now");
        }

        if (config.getPlatform().equalsIgnoreCase("android")) {
            if (config.getBrowserStack().equalsIgnoreCase("true")) {
                DriverManager.getAndroidDriver().executeScript("mobile: backgroundApp", Map.of("seconds", -1));
                DriverManager.getAndroidDriver().executeScript("mobile: installApp", ImmutableMap.of("appPath", "bs://ebaf7127792c28a43153f10388d2e13566a4ca07"));
                HashMap<String, String> startActivityArgs = new HashMap<>();
                startActivityArgs.put("intent", "com.seven.eleven.phoenix.uat/com.seven.eleven.phoenix.MainActivity");
                startActivityArgs.put("package", "com.seven.eleven.phoenix.uat");
                DriverManager.getAndroidDriver().executeScript("mobile:startActivity", startActivityArgs);
            } else {
                String deviceName = config.getDeviceName();
                String appName = config.getAppName();
                Drivers.createAndroidDriver(appName, System.getProperty("user.dir") + "/apps/android/7N.apk", deviceName, "com.seven.eleven.phoenix.uat", "com.seven.eleven.phoenix.MainActivity", "http://127.0.0.1:4723", "com.seven.eleven.phoenix.uat");
            }

        } else {
            if (config.getBrowserStack().equalsIgnoreCase("true")) {
                DriverManager.getIOSdDriver().executeScript("mobile: backgroundApp", Map.of("seconds", -1));
                DriverManager.getIOSdDriver().executeScript("mobile: installApp", ImmutableMap.of("appPath", "bs://8a096f33277af5dad89b31d602502a10eeabc62b"));
                HashMap<String, String> startActivityArgs = new HashMap<>();
                startActivityArgs.put("bundleId", "com.sevennowuat.PhoenixiOS");
                DriverManager.getIOSdDriver().executeScript("mobile:launchApp", startActivityArgs);
            } else {
                String deviceName = config.getDeviceName();
                String appName = config.getAppName();
                Drivers.createIOSDriver(appName, System.getProperty("user.dir") + "/apps/ios/7N.ipa", deviceName, "com.7ElevenNow.uat.PhoenixiOS", "com.seven.eleven.phoenix.MainActivity", "http://127.0.0.1:4723", "com.7ElevenNow.uat.PhoenixiOS", "Don't Allow");
            }

        }
        waitForSeconds(10);
    }

    @When("the user taps on ContinueAsGuest")
    public void theUserTapsOnContinueAsGuest() {
        loginPage.UserTapsOnContinueAsGuest();
    }


    @Then("Order Type or Homepage Page should displayed to set the address for delivery or Pickup")
    public void orderTypePageShouldDisplayedToSetTheAddressForDeliveryOrPickup() throws InterruptedException {
        loginPage.verifyOrderTypeOrHomePage();

    }

    @When("User clicks on User profile to check the transaction or Order History.")
    public void userClicksOnUserProfileToCheckTheTransactionOrOrderHistory() throws InterruptedException {
        loginPage.clickOnUserProfileAndCheckTransactionOrOrderHistory();
    }

    @When("user clicks on transaction or order history in user profile")
    public void userClicksOnTransactionOrOrderHistoryInUserProfile() {
        loginPage.clickTransactionOrOrderHistoryInUserProfile();
    }

    @Then("Consumer app will ask user to sign in")
    public void consumerAppWillAskUserToSignIn() {
        loginPage.verifySignInOrRegisterPage("Sign In or Register");
    }


    @And("the user clicks on SignInOrRegister")
    public void theUserClicksOnSignInOrRegister() throws InterruptedException {
        loginPage.TapOnSigninOrRegister();

    }

    @And("user adds one product to cart")
    public void userAddsProductToCart() {
        loginPage.AddProductToCart();
    }


    @And("the user logs in the app using {string} to enter wrong otp")
    public void theUserLogsInTheAppUsingToEnterWrongOtp(String mobileNumber) throws IOException, InterruptedException {
        loginPage.userLoginToEnterWrongOtp(mobileNumber);
    }

    @And("the user enter wrong mobile otp for {string}")
    public void userEnterWrongMobileOtp(String mobileNumber) throws IOException, InterruptedException {
        loginPage.userEnterWrongMobileOtp("111111");
    }

    @Then("verify error message for {string}")
    public void verifyErrorMessage(String phoneNumber) {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            loginPage.VerifyErrorMessage("That code's not right. Try again.");
        } else {
            loginPage.verifyWrongMobileOtpScreen(phoneNumber);
        }
    }


    @And("Application will prompt to add the address")
    public void applicationWillPromptToAddTheAddress() throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                loginPage.navigateToTab("Order Options");

            } else {
                loginPage.navigateToTab("Select Address");
            }
        } else {
            loginPage.navigateToTab("Order Options");//verifying user is on Order tab or not
        }


    }

    @And("Verify that the app prompts the user to add the address before proceeding to the home page")
    public void verifyThatTheAppPromptsTheUserToAddTheAddressBeforeProceedingToTheHomePage() throws InterruptedException {
        loginPage.navigateToTab("Order Options");
    }


    @Then("the user taps on dont locate me")
    public void theUserTapsOnDontLocateMe() {
        loginPage.tapsOnDontLocateMe();
    }

    @Then("verify user is on Referral code section")
    public void verifyUserIsOnReferralCodeSection() {
        loginPage.verifyReferralCodeSection();
    }

    @And("user click on Yes button")
    public void userClickOnYesButton() {
        loginPage.UserClickOnYesButton();
    }

    @Then("Verify You’re All Set! page is display")
    public void verifyYouReAllSetPageIsDisplay() {
        loginPage.verifyYouAllSetText();
    }

    @And("the user enter the referral code {string}")
    public void theUserEnterTheReferralCode(String referralCode) {
        loginPage.userEnterTheReferralCode(referralCode);
    }

    @And("the user taps on apply button")
    public void theUserTapsOnApplyButton() {
        loginPage.userTapsOnApplyButton();
    }

    @Then("Verify user is on Congratulations page")
    public void verifyUserIsOnCongratulationsPage() {
        loginPage.verifyCongratulationPage();
    }

    @And("verify \"You just got \\$10 off your first order of %15\" is display$")
    public void verifyYouJustGotOffYourFirstOrder() {
        loginPage.verifyYouJustGotOffYourFirstOrder();
    }

    @Then("the user click on Start Shopping")
    public void theUserClickOnStartShopping() {
        loginPage.userClickOnStartShopping();
    }


    @Then("Enter mobile number screen should be displayed")
    public void enterMobileNumberScreenShouldBeDisplayed() {

        loginPage.verifyEnterMobileNumberScreen();
    }

    @When("user enter {string} and click on continue")
    public void userEnterValidNumberAndClickOnContinue(String mobileNumber) {
        loginPage.enterMobileNumber(mobileNumber);
        loginPage.clickContinue();
    }

    ;

    @Then("App should be navigates to Verify Account phone number OTP screen for {string}")
    public void appShouldBeNavigatesToVerifyAccountPhoneNumberOTPScreen(String phoneNumber) {
        loginPage.verifyMobileOtpScreen(phoneNumber);
    }

    @When("user enters otp for {string} and click on continue")
    public void userEntersOtpAndClickOnContinue(String mobileNumber) throws IOException, InterruptedException {
        loginPage.EnterOtp(mobileNumber);
    }

    @Then("Successfully Verified the Mobile number and the app should prompt the What's your email ? screen.")
    public void successfullyVerifiedTheMobileNumberAndTheAppShouldPromptTheWhatSYourEmailScreen() {
        loginPage.verifyWhatsYourEmailScreen();
    }

    @Then("The app should prompt the What's your email ? screen.")
    public void successfullyAppShouldPromptTheWhatSYourEmailScreen() {
        loginPage.verifyWhatsYourEmailScreen();
    }

    @And("user {string} the checkbox to receive news and promotions by email")
    public void userChecksOrUnchecksTheCheckboxToReceiveNewsAndPromotions(String checkOrUncheck) {
        loginPage.userChecksOrUnchecksTheCheckboxToReceiveNewsAndPromotions(checkOrUncheck);
    }

    @When("user enters correct {string}")
    public void userEntersCorrectEmailIdAndOtpAndClickOnContinue(String email) {
        loginPage.enterEmailId(email);
        loginPage.clickContinue();
    }

    @Then("App validates the email address OTP and app navigates to what's your name screen.")
    public void appValidatesTheEmailAddressOTPAndAppNavigatesToWhatSYourNameScreen() {
        loginPage.verifyWhatsYourNameScreen();
    }

    @And("Close Order Type Page and Navigate to User Profile")
    public void CloseOrderTypePageAndNavigateToUserProfile() {
        loginPage.ClickOnProfile();
    }

    @When("User will try to navigate to the User profile to go to the Account Details.")
    public void userWillTryToNavigateToTheUserProfileToGoToTheAccountDetails() {
        loginPage.clickOnTheUserProfileToGoToTheAccountDetails();
    }


    @Then("taps on Didn't get a code")
    public void tapsOnDidnTGetACode() {
        loginPage.tapsOnDidnTGetACode();
    }

    @Then("User should be able to get a popup option saying Email the Code")
    public void userShouldBeAbleToGetAPopupOptionSayingEmailTheCode() {
        loginPage.GetAPopupOptionSayingEmailTheCode();
    }

    @Then("the user enters the email OTP for {string}")
    public void theUserEntersTheEmailOTPFor(String mobileNumber) throws IOException, InterruptedException {
        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));
        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobileNumber);
        }
        loginPage.enterEmailOtpAndSubmit(mobileNumber);
    }


    @Then("user enters a {string} to Login")
    public void userEntersAToLoginAndTapsOnContinue(String landLineNumber) {
        loginPage.enterMobileNumber(landLineNumber);
        waitForSeconds(3);
    }

    @Then("the user enters {string} and clicks on Continue button")
    public void theUserEntersAndClicksOnContinueButton(String mobileNumber) throws IOException, InterruptedException {
        loginPage.EnterMobileNumberAndContinue(mobileNumber);
    }


    @Then("verify user is on OTP page")
    public void verifyUserIsOnOTPPage() {
        loginPage.ValidateOtpPage();
    }

    @And("the user taps on Didn't Get a code")
    public void theUserTapsOnDidnTGetACode() {

        loginPage.ClickOnDintGetCode();
    }

    @Then("verify the popup saying Text Code or Call with Code fields")
    public void verifyThePopupSayingTextCodeOrCallWithCodeFields() {
        loginPage.ValidateDidntGetCodePopup();
    }

    @Then("the user taps on Text Code")
    public void theUserTapsOnTextCode() {
        loginPage.TapsOnTextCode();
    }

    @Then("verify the text \"Request Again in 29 secs\"$")
    public void verifyTheRequestAgainInSecsText() {
        loginPage.ValidateRequestAgainInSecsText();
    }

    @Then("the user enters the new OTP {string}")
    public void theUserEntersTheNewOTP(String mobileNumber) throws IOException, InterruptedException {
        loginPage.EnterResendMobileOtp(mobileNumber);
    }

    @Then("the user enters mobile OTP {string}")
    public void theUserEntersMobileOTP(String mobileNumber) throws IOException, InterruptedException {
        loginPage.UserEntersMobileOTP(mobileNumber);
    }

    @Then("verify user email address screen")
    public void verifyUserEmailAddressScreen() {
        loginPage.VerifyEmailAddressScreen();
    }

    @And("the user click on back button")
    public void theUserClickOnBackButton() {
        loginPage.tapBackButton();
    }

    @Then("verify enter mobile number screen is display")
    public void verifyEnterMobileNumberScreenIsDisplay() {
        loginPage.verifyEnterMobileNumberScreen();
    }


    @Then("the user register the new user with unique email {string}, {string}, {string}, {string}, {string}, {string}")
    public void userRegisterWithRandomMailId(String mobileNumber, String unusedEmail, String firstName, String lastName, String country, String zipCode) throws IOException, InterruptedException {
        String email = loginPage.returnRandomMailId();
        loginPage.UserRegisterTheNewUser(mobileNumber, email, firstName, lastName, country, zipCode, null);
    }

    @Then("the user register the new user {string}, {string}, {string}, {string}, {string}, {string}")
    public void theUserRegisterTheNewUser(String mobileNumber, String email, String firstName, String lastName, String country, String zipCode) throws IOException, InterruptedException {
        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));
        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobileNumber);
        }
        loginPage.UserRegisterTheNewUser(mobileNumber, email, firstName, lastName, country, zipCode, null);
    }

    @Then("the user register the new user {string}, {string}, {string}, {string}, {string}, {string}, {string}")
    public void theUserRegisterTheNewUser(String mobileNumber, String email, String firstName, String lastName, String country, String zipCode, String changeEmail) throws IOException, InterruptedException {
        loginPage.UserRegisterTheNewUser(mobileNumber, email, firstName, lastName, country, zipCode, changeEmail);
    }

    @Then("the user taps on dont locate me and No thanks start shopping")
    public void rotheUserTapsOnDontLocateMeAndNoThanksStartShopping() {
        loginPage.tapsOnDontLocateMeAndNoThanksStartShopping();
    }

    @Then("the user handles popup")
    public void theUserHandlesPopup() {
        loginPage.popupsHandled();
    }


    @Then("the user successfully log in to the app using {string}")
    public void UserSuccessfullyLogInToTheAppUsing(String mobileNumber) throws IOException, InterruptedException {
        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));
        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobileNumber);
        }
        loginPage.userLoginSuccessfully(mobileNumber);
        waitForSeconds(5);
    }


    @And("verify error message for invalid mobile number")
    public void verifyErrorMessageForInvalidMobileNumber() {
        loginPage.verifyErrorMessageForInvalidMobileNumber();
    }

    @When("the user taps on SignInOrRegister from guest user")
    public void theUserTapsOnSignInOrRegisterFromGuestUser() {
        loginPage.tapOnSigninOrRegisterFromGuestUser();

    }

    @And("the user enters incorrect email OTP {string}")
    public void theUserEntersIncorrectEmailOTP(String incorrectOTP) {
        loginPage.enterIncorrectOTP(incorrectOTP);
    }

    @Then("user taps on send new code from email OTP page")
    public void userTapsOnSendNewCodeFromEmailOTP() {
        loginPage.clickOnSendNewCode();
    }

    @Then("user taps on create new account on incorrect email OTP")
    public void userTapsOnCreateNewAccountOnIncorrectEmailOTP() {
        loginPage.clickOnCreateNewAccountFromSendNewCode();
    }

    @Then("click on create new account from remove mobile number screen")
    public void clickOnCreateNewAccountFromRemoveMobNumScreen() {
        loginPage.clickOnCreateNewAccountFromRemoveMobNumScreen();
    }


    @And("verify user is on send new code option page")
    public void verifySendNewCodeText() {
        loginPage.verifySendNewCode();
    }
//Mahesh

    @Then("the user logs in the app using Mobile number {string}")
    public void theUserLogsInTheAppUsing_MobileNumber(String mobileNumber) throws IOException, InterruptedException {

        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));
        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobileNumber);
        }
        waitForSeconds(1);
        loginPage.enterMobileNumber(mobileNumber);
        waitForSeconds(5);

        //loginPage.clickElement(ContinueButton);
    }

    @When("the user taps on Continue")
    public void theUserTapsOnContinue() {
        loginPage.clickContinue();
    }

    @When("the user enters an incorrect OTP and tap on Continue {string}")
    public void theUserEntersAnIncorrectOTPAndTapOnContinue(String incorrectOTP) {
        loginPage.enterOtpandContinue(incorrectOTP);

        for (int i = 0; i < 7; i++) {
            waitForSeconds(2);
            loginPage.OTPfieldclear();
            waitForSeconds(2);
            loginPage.enterOtpandContinue(incorrectOTP);
            waitForSeconds(3);
        }

    }

    @Then("user get a popup option saying Login Failed. Contact Support")
    public void userGetAPopupOptionSaying() {
        loginPage.verify_Login_Failed_popUp();

    }

    @Then("the user taps on call with Code")
    public void theUserTapsOnCallWithCode() {
        loginPage.TapsOnCallWithCode();
    }

    @Then("User unlock account {string}")
    public void userUnlockAcc(String mobNumber) throws IOException, InterruptedException {
        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobNumber));
        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobNumber);
        }
    }


    @And("the user verifies the {string} screen for {string}")
    public void theUserVerifiesTheScreenFor(String screenName, String mobileNumber) throws IOException, InterruptedException {
        loginPage.verifyEmailOTPScreen(screenName, mobileNumber);
    }

    @Then("login using a valid{string} and go to Verify Account screen")
    public void loginUsingAValidAndGoToVerifyAccountScreen(String mobileNumber) {
        loginPage.enterMobileNumber(mobileNumber);
        loginPage.clickContinue();
    }

    @And("user validates back button of {string} screen")
    public void userValidatesBackButtonOfScreen(String screenName) {
        loginPage.tapBackButton();
        switch (screenName) {
            case "Verify Account":
                loginPage.verifyEnterMobileNumberScreen();
                break;
            case "Enter mobile number":
                loginPage.verifyWelcomeScreen();
                break;

        }
    }

    @And("Verify Account details {string} {string}, {string}, {string}, {string}")
    public void verifyAccountDetails(String mobileNumber, String email, String firstName, String lastName, String ZipCode) {
        loginPage.verifyAccountDetails(mobileNumber, email, firstName, lastName, ZipCode);
    }

    @And("user go to account details section")
    public void userGoToAccountDetailsSection() {
        waitForSeconds(5);
        loginPage.navigateToAccountDetails();
    }

    @Then("verify error message for wrong email OTP for {string}")
    public void verifyErrorMessageForWrongEmailOTP(String email) {
        config = Configuration.getInstance().loadConfiguration();

        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            loginPage.VerifyErrorMessage("That code's not right. Try again.");
        } else {
            loginPage.verifyWrongEmailOtpScreen(email);
        }
    }

    @Then("verify error message for wrongotp for email {string}")
    public void verifyErrorMessageForWrongotpFormEmail(String email) {
        config = Configuration.getInstance().loadConfiguration();

        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            waitForSeconds(2);
            loginPage.VerifyErrorMessage("That code's not right. Try again.");
        } else {
            loginPage.verifyWrongEmailOtpScreenWhileRegistration(email);
        }
    }

    @And("the user enters an incorrect email OTP and tap on Continue")
    public void theUserEntersAnIncorrectOTPAndTapOnContinue() {
        loginPage.userenterOtpandContinue("111111");
    }

    @And("user enters valid zipCode {string}")
    public void userEntersValid(String value) {
        loginPage.enterUnitedStatesZipCode(value);
    }

    @And("the user clicks on continue button")
    public void theUserClicksOnContinueButton() {
        loginPage.clickContinue();
    }

    @And("the user verify continue button is not displayed")
    public void verifyContinueButtonIsNotDisplayed() {
        loginPage.verifyContinueButtonIsNotDisplayed();
    }

    @And("the user verify continue button is displayed")
    public void verifyContinueButtonIsDisplayed() {
        loginPage.verifyContinueButtonIsDisplayed();
    }

    @And("user clicks on privacy policy link")
    public void userClicksOnPrivacyPolicyLink() {
        loginPage.clickOnPrivacyPolicyLink();
    }

    @And("validates privacy policy section for US and CA")
    public void validatesPrivacyPolicySectionForUSAndCA() {
        loginPage.isUSandCanadaPrivacyPolicyLinksAreVisible();
        Reporter.writeLog("USA Privacy Policy link is displayed");
        Reporter.writeLog("Canada Privacy Policy link is displayed");
        loginPage.isUSandCanadaPrivacyPolicyLinksAreClickable();
    }

    @And("user clicks on back button on privacy policy and terms of use screen")
    public void userClicksOnBackButtonOnPrivacyPolicyAndTermsOfUseScreen() {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            loginPage.clickBackBtn_privacyPolicyAndTermsOfUseScreen();
        } else {
            CommonActions commonActions = new CommonActions();
            commonActions.fingerSwipe_ToCloseCompleteScreenDownFromLeftCornerIOS(196, 70, 705);
        }
    }

    @And("the user clicks on terms of use link")
    public void theUserClicksOnTermsOfUseLink() {
        loginPage.clickOnTermsOfUseLink();
    }

    @And("validates terms and conditions links for US and CA")
    public void validatesTermsAndConditionsLinksForUSAndCA() {
        loginPage.isUSandCanadaTermsAndConditionLinksAreVisible();
        Reporter.writeLog("USA Terms and condition link is displayed");
        Reporter.writeLog("Canada Terms and condition link is displayed");
        loginPage.isUSandCanadaTermsAndConditionLinksAreClickable();
    }

    @Then("the user register the new user with invalid zipcode {string}, {string}, {string}, {string}, {string}")
    public void theUserRegisterTheNewUserWithInvalidZipcode(String mobileNumber, String email, String firstName, String lastName, String invalidZipCode) throws IOException, InterruptedException {
        loginPage.registerTheNewUserWithInvalidZipCode(mobileNumber, email, firstName, lastName, invalidZipCode);
    }

    @Then("the user register the new user with invalid zipcode on QA build {string}, {string}, {string}, {string}, {string}")
    public void theUserRegisterTheNewUserWithInvalidZipcodeOnQABuild(String mobileNumber, String email, String firstName, String lastName, String invalidZipCode) throws IOException, InterruptedException {
        loginPage.registerTheNewUserWithInvalidZipCodeOnQABuild(mobileNumber, email, firstName, lastName, invalidZipCode);
    }

    @And("the user taps on Do not locate me")
    public void theUserTapsOnDoNotLocateMe() {
        loginPage.clickOnDoNotLocateMe();
    }


    @And("the user click on Email Code")
    public void theUserclickonEmailCode() {
        loginPage.ClickonEmailcode();

    }

    @Then("the user login in the app using {string}")
    public void theUserLoginInTheAppUsingMobileNumber(String mobileNumber) throws IOException, InterruptedException {
        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));
        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobileNumber);
        }
        loginPage.userLogintoupdate(mobileNumber);
        waitForSeconds(3);
    }

    @And("the user click on Contact Support")
    public void theUSerClickOnContactSupport() {
        loginPage.clickContactSupport();
    }

    @And("user should be landed on the welcome screen")
    public void userLandedOntheWelcomePage() throws Exception {
        loginPage.ClickOnBackButton();
    }

    @When("the user enters an incorrect Email OTP and tap on Continue {string}")
    public void incorrectEmailOtp(String incorrectOTP) {
        loginPage.enterOtpandContinue(incorrectOTP);
    }


    @Then("the User enter {string} to Login new landline number and click On continue")
    public void theuserupdatemobilenumber(String newlandlineNumber) {
        loginPage.Updatemobilenumber(newlandlineNumber);

    }

    @Then("login using a valid{string} and wait for continue button in otp screen")
    public void loginUsingAValidAndWaitForContinueInOtpScreen(String mobileNumber) throws IOException, InterruptedException {
        loginPage.enterMobileOtpAndWaitForContinueButton(mobileNumber);
    }

    @And("Verify account screen")
    public void verifyAccountScreen() {
        loginPage.verifyAccountScreen();
    }

    @Then("User enter wrong OTP")
    public void userEnterWrongOTP() throws IOException, InterruptedException {
        loginPage.enterWrongEmailOtpAndSubmit(mobileNumber.get());
    }

    @Then("verify error message in OTP Screen")
    public void verifyErrorMessageInOTPScreen() {
        loginPage.verifyErrorMessageInOTPScreen();

    }

    @And("Tap on send new code link")
    public void tapOnSendNewCodeLink() {
        loginPage.tapOnSendNewCodeLink();
    }

    @Then("Click on Email new code")
    public void clickOnEmailNewCode() {
        loginPage.clickOnEmailNewCode();

    }

    @Then("login using a valid {string} and Click On continue")
    public void loginUsingNUmAndClickOnContinue(String mobileNumber) throws Exception {
        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));
        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobileNumber);
        }
        loginPage.loginUsingNumAndClickOnContinue(mobileNumber);
        waitForSeconds(3);
    }


    @Then("App should navigate to email OTP code screen")
    public void appShouldNavigateToEmailOTPCodeScreen() {
        loginPage.appShouldNavigateToEmailOTPCodeScreen();
    }

    @Then("enter invalid emailId {string} and Click On continue")
    public void enterInvalidEmailIdAndClickOnContinue(String email) {
        loginPage.enterInvalidEmailIdAndClickOnContinue(email);
    }

    @And("Never received OTP message  in the email")
    public void neverReceivedOTPMessageInTheEmail() throws IOException, InterruptedException {
        loginPage.neverReceivedOTPMessageInTheEmail();
    }


    @Then("the user taps on User profile")
    public void theUserTapsOnUserProfile() {
        waitForSeconds(5);
        homePage.navigateToGuestUserProfile();
    }

    @Then("the user taps on SevenNOW Gold Pass")
    public void theUserTapsOnSevenNOWGoldPass() {
        userProfile.clickOn7NOWGoldPass();
    }

    @Then("the Guest user taps on SignInOrRegister")
    public void theGuestUserTapsOnSignInOrRegister() {
        loginPage.tapOnSigninOrRegisterFromGuestUser();
    }


    @When("the user clicks on transaction History")
    public void theUserClicksOnTransactionHistory() throws InterruptedException {
        loginPage.clickOnTransactionHistory();
    }

    @Given("validate cart limit sending api request")
    public void validateCartLimitSendingApiRequest() throws Exception {
        loginPage.validateCartLimitFromAPIRequest();
    }


    @Then("user close the location access popup")
    public void userCloseTheLocationAccessPopup() {
        loginPage.closeLocationPopup();
    }

    @Then("user close location popup")
    public void userCloseLocationPopup() {
        loginPage.closeLocatonPopupInBS();
    }


    @And("user validates the back button of {string} screen")
    public void userValidatesBackTheButtonOfScreen(String screenName) {
//        loginPage.tapBackButton();
        switch (screenName) {
            case "Verify Account":
                loginPage.verifyEnterMobileNumberScreen();
                break;
            case "Enter mobile number":
                loginPage.verifyWelcomeScreen();
                break;
        }
    }


    @Then("user verify {string} {string} added to the account")
    public void userVerifyRewardPointsAddedToTheAccount(String expectedRewardPoints, String tabName) {
        loginPage.verifyRewardPoints(expectedRewardPoints, tabName);
    }

    @Given("the user logs in with {string}")
    public void theUserLogsInWith(String mobileNumber) throws Exception {
        Reporter.writeLog(HookManager.getScenario().getStatus() + "--App launched");
        consumerAppAPIHandler.deleteCart(mobileNumber);
        loginPage.TapOnSigninOrRegister();
        loginPage.userLogin(mobileNumber);
        homePage.verifyHomeScreen();
        Reporter.writeLog("User is on Home page");
    }

    @Given("the user logs in with {string} and add product when order type is {string}, store is {string}, country is {string} and mobileNumber is {string}")
    public void theUserLogsInWithAndAddProductWhenOrderTypeIsStoreIsCountryIsAndMobileNumberIs(String mobileNumber, String orderType, String store, String country, String mobileNum, DataTable dataTable) throws Exception {
        Reporter.writeLog(HookManager.getScenario().getStatus() + "--App launched");
        consumerAppAPIHandler.deleteCart(mobileNumber);
        loginPage.TapOnSigninOrRegister();

        //List<String> productNames=dataTable.column(0);
        List<String> productNames = dataTable.cells().stream()
                .skip(1) // skip header
                .map(row -> row.get(0))
                .collect(Collectors.toList());

        List<Map<String, Object>> items = new ArrayList<>();

        for (String productName : productNames) {
            Map<String, Object> item = MongoDBManager.getProductDetailsByName(productName, store);
            if (item == null) {
                throw new RuntimeException("Test Data : product not found in DB: " + productName);
            }
            items.add(item);
        }
        Map<String, Object> payload = new HashMap<>();
        payload.put("country", country);
        payload.put("items", items);
        payload.put("merchant_type", "retail");
        payload.put("order_type", orderType.toLowerCase());
        payload.put("store_id", store);

        consumerAppAPIHandler.addProductsToCart(payload, mobileNum);

        List<String> prices = items.stream()
                .map(item -> {
                    Object priceObj = item.get("price");
                    if (priceObj instanceof Number) {
                        String price = String.format("%.2f", ((Number) priceObj).doubleValue() / 100.0);
                        return price; // Convert cents to dollars here
                    } else {
                        return "0.0"; // fallback if "price" is missing or invalid
                    }
                })
                .collect(Collectors.toList());

        RunTimeData.setData("PRODUCT_PRICES", prices);
        RunTimeData.setData("PRODUCT_NAMES", productNames);

        Reporter.writeLog("Product/s added");

        loginPage.userLogin(mobileNumber);
        homePage.verifyHomeScreen();
        Reporter.writeLog("User is on Home page");

    }

    @Given("the user logs in with {string} and add product with quantity when order type is {string}, store is {string} and country is {string}")
    public void theUserLogsInWithAndAddProductWithQuantityWhenOrderTypeIsStoreIsCountryIsAndMobileNumberIs(String mobileNumber, String orderType, String store, String country, DataTable dataTable) throws Exception {
        Reporter.writeLog(HookManager.getScenario().getStatus() + "--App launched");
        consumerAppAPIHandler.deleteCart(mobileNumber);
        loginPage.TapOnSigninOrRegister();

        //List<String> productNames=dataTable.column(0);
        List<String> productNames = dataTable.cells().stream()
                .skip(1) // skip header
                .map(row -> row.get(0))
                .collect(Collectors.toList());
        List<String> productQuantities = dataTable.cells().stream()
                .skip(1) // skip header
                .map(row -> row.get(1))
                .collect(Collectors.toList());

        List<Map<String, Object>> items = new ArrayList<>();
        int productsCount = productNames.size();
        for (int i = 0; i < productsCount; i++) {
            Map<String, Object> item = MongoDBManager.getProductDetailsByNameWithQuantity(productNames.get(i), store, Integer.parseInt(productQuantities.get(i)));
            if (item == null) {
                throw new RuntimeException("Test Data : product not found in DB: " + productNames.get(i));
            }
            items.add(item);
        }
        Map<String, Object> payload = new HashMap<>();
        payload.put("country", country);
        payload.put("items", items);
        payload.put("merchant_type", "retail");
        payload.put("order_type", orderType.toLowerCase());
        payload.put("store_id", store);

        consumerAppAPIHandler.addProductsToCart(payload, mobileNumber);

        List<String> prices = items.stream()
                .map(item -> {
                    Object priceObj = item.get("price");
                    if (priceObj instanceof Number) {
                        String price = String.format("%.2f", ((Number) priceObj).doubleValue() / 100.0);
                        return price; // Convert cents to dollars here
                    } else {
                        return "0.0"; // fallback if "price" is missing or invalid
                    }
                })
                .collect(Collectors.toList());

        RunTimeData.setData("PRODUCT_PRICES", prices);
        RunTimeData.setData("PRODUCT_NAMES", productNames);

        Reporter.writeLog("Product/s added");

        loginPage.userLogin(mobileNumber);
        homePage.verifyHomeScreen();
        Reporter.writeLog("User is on Home page");
    }

    @Given("the user logs in and add {string} products when order type is {string}, country is {string}")
    public void theUserLogsInWithAndAddProductFromExcel(String noOfProduct, String orderType, String country) throws Exception {
        List<String> productNames = ScenarioContext.getProducts();
        List<String> offeredProducts = ScenarioContext.getOfferedProducts();
        List<String> stores = ScenarioContext.getStoreIds();
        String mobileNumber = TestDataCache.getMobileNumber();

        int productLimit = Integer.parseInt(noOfProduct.trim());
        List<Map<String, Object>> items = new ArrayList<>();


        for (int i = 0; i < productLimit; i++) {
            String productName = productNames.get(i);
            Map<String, Object> item = MongoDBManager.getProductDetailsByName(productName, stores.get(0));
            if (item == null) {
                throw new RuntimeException("Product not found in DB: " + productName);
            }
            //check if offered product exists
            if (offeredProducts != null && i < offeredProducts.size() && offeredProducts.get(i) != null && !offeredProducts.get(i).isEmpty() && !offeredProducts.get(i).equalsIgnoreCase("Unavailable")) {
                String offeredProductsName = offeredProducts.get(i);
                Map<String, Object> offeredItem = MongoDBManager.getProductDetailsByName(offeredProductsName, stores.get(0));
                if (offeredItem == null) {
                    throw new RuntimeException("Offered Product not found in DB: " + offeredProductsName);
                }

                items.add(offeredItem);
            }

            items.add(item);
        }

        Reporter.writeLog(HookManager.getScenario().getStatus() + "--App launched");
        waitForSeconds(5);
        consumerAppAPIHandler.deleteCart(mobileNumber);
        loginPage.TapOnSigninOrRegister();


        Map<String, Object> payload = new HashMap<>();
        payload.put("country", country);
        payload.put("items", items);
        payload.put("merchant_type", "retail");
        payload.put("order_type", orderType.toLowerCase());
        payload.put("store_id", stores.get(0));

        consumerAppAPIHandler.addProductsToCart(payload, mobileNumber);

        List<String> prices = items.stream()
                .map(item -> {
                    Object priceObj = item.get("price");
                    if (priceObj instanceof Number) {
                        String price = String.format("%.2f", ((Number) priceObj).doubleValue() / 100.0);
                        return price; // Convert cents to dollars here
                    } else {
                        return "0.0"; // fallback if "price" is missing or invalid
                    }
                })
                .collect(Collectors.toList());

        RunTimeData.setData("PRODUCT_PRICES", prices);
        RunTimeData.setData("PRODUCT_NAMES", productNames);

        Reporter.writeLog("Product/s added");

        loginPage.userLogin(mobileNumber);
        homePage.verifyHomeScreen();
        Reporter.writeLog("User is on Home page");

    }

    @Given("the user logs in and add {string} products when order type is {string}, country is {string},store is {string} from Excel sheet category {string}")
    public void theUserLogsInAndAddProductsWhenOrderTypeIsCountryIsFromExcelSheetCategory(String noOfProduct, String orderType, String country, String storeid, String category) throws Exception {
        ProductDAO.getProductByCategoryFromExcel(category);
        List<String> productNames = ScenarioContext.getProducts();
        String mobileNumber = TestDataCache.getMobileNumber();

        int productLimit = Integer.parseInt(noOfProduct.trim());
        List<Map<String, Object>> items = new ArrayList<>();


        for (int i = 0; i < productLimit; i++) {
            String productName = productNames.get(i);
            Map<String, Object> item = MongoDBManager.getProductDetailsByName(productName, storeid);
            if (item == null) {
                throw new RuntimeException("Product not found in DB: " + productName);
            }
            items.add(item);
        }

        Reporter.writeLog(HookManager.getScenario().getStatus() + "--App launched");
        waitForSeconds(5);
        consumerAppAPIHandler.deleteCart(mobileNumber);
        loginPage.TapOnSigninOrRegister();


        Map<String, Object> payload = new HashMap<>();
        payload.put("country", country);
        payload.put("items", items);
        payload.put("merchant_type", "retail");
        payload.put("order_type", orderType.toLowerCase());
        payload.put("store_id", storeid);

        consumerAppAPIHandler.addProductsToCart(payload, mobileNumber);

        List<String> prices = items.stream()
                .map(item -> {
                    Object priceObj = item.get("price");
                    if (priceObj instanceof Number) {
                        String price = String.format("%.2f", ((Number) priceObj).doubleValue() / 100.0);
                        return price; // Convert cents to dollars here
                    } else {
                        return "0.0"; // fallback if "price" is missing or invalid
                    }
                })
                .collect(Collectors.toList());

        RunTimeData.setData("PRODUCT_PRICES", prices);
        RunTimeData.setData("PRODUCT_NAMES", productNames);

        Reporter.writeLog("Product/s added");

        loginPage.userLogin(mobileNumber);
        homePage.verifyHomeScreen();
        Reporter.writeLog("User is on Home page");

    }

    @Given("user relaunches the same app")
    public void userRelaunchesTheSameApp() {
        if (CommonActions.RunningAPP.equalsIgnoreCase("7Now")) {
            config = Configuration.getInstance().loadConfiguration();
            ConfigReader.setAppNameProperty("7Now");
            if (config.getPlatform().equalsIgnoreCase("android")) {
                if (config.getBrowserStack().equalsIgnoreCase("true")) {
                    DriverManager.getAndroidDriver().executeScript("mobile: backgroundApp", Map.of("seconds", -1));
//                    DriverManager.getAndroidDriver().executeScript("mobile: installApp", ImmutableMap.of("appPath", "bs://8d9d605de4e9d9b3fdea995d5c3336a3701b2056"));
                    HashMap<String, String> startActivityArgs = new HashMap<>();
                    startActivityArgs.put("intent", "com.seven.eleven.phoenix.uat/com.seven.eleven.phoenix.MainActivity");
                    startActivityArgs.put("package", "com.seven.eleven.phoenix.uat");
                    DriverManager.getAndroidDriver().executeScript("mobile:startActivity", startActivityArgs);
                } else {
                    String deviceName = config.getDeviceName();
                    String appName = config.getAppName();
                    Drivers.createAndroidDriver(appName, System.getProperty("user.dir") + "/apps/android/7N.apk", deviceName, "com.seven.eleven.phoenix.uat", "com.seven.eleven.phoenix.MainActivity", "http://127.0.0.1:4723", "com.seven.eleven.phoenix.uat");
                }

            } else {
                if (config.getBrowserStack().equalsIgnoreCase("true")) {
                    DriverManager.getIOSdDriver().executeScript("mobile: backgroundApp", Map.of("seconds", -1));
//                    DriverManager.getIOSdDriver().executeScript("mobile: installApp", ImmutableMap.of("appPath", "bs://2bc9309da33c77a0a83dd6ca7ca2d1c6c547bc0d"));
                    HashMap<String, String> startActivityArgs = new HashMap<>();
                    startActivityArgs.put("bundleId", "com.sevennowuat.PhoenixiOS");
                    DriverManager.getIOSdDriver().executeScript("mobile:launchApp", startActivityArgs);
                } else {
                    String deviceName = config.getDeviceName();
                    String appName = config.getAppName();
                    Drivers.createIOSDriver(appName, System.getProperty("user.dir") + "/apps/ios/7N.ipa", deviceName, "com.7ElevenNow.uat.PhoenixiOS", "com.seven.eleven.phoenix.MainActivity", "http://127.0.0.1:4723", "com.7ElevenNow.uat.PhoenixiOS", "Don't Allow");
                }

            }
            waitForSeconds(10);
            ConfigReader.setAppNameProperty("7Now");
        } else {
            config = Configuration.getInstance().loadConfiguration();
            ConfigReader.setAppNameProperty("7Eleven");
            if (config.getPlatform().equalsIgnoreCase("android")) {
                if (config.getBrowserStack().equalsIgnoreCase("true")) {
                    DriverManager.getAndroidDriver().executeScript("mobile: backgroundApp", Map.of("seconds", -1));
//                    DriverManager.getAndroidDriver().executeScript("mobile: installApp", ImmutableMap.of("appPath", "bs://99906fb49a55312ddad6ce9a4abd365cf78420d1"));
                    HashMap<String, String> startActivityArgs = new HashMap<>();
                    startActivityArgs.put("intent", "com.sei.android/com.sei.android.MainActivity");
                    startActivityArgs.put("package", "com.sei.android");
                    DriverManager.getAndroidDriver().executeScript("mobile:startActivity", startActivityArgs);
                    Drivers.acceptAndroidAllowPopup(DriverManager.getAndroidDriver());
                } else {
                    String deviceName = config.getDeviceName();
                    String appName = config.getAppName();
                    Drivers.createAndroidDriver(appName, System.getProperty("user.dir") + "/apps/android/7N.apk", deviceName, "com.seven.eleven.phoenix.uat", "com.seven.eleven.phoenix.MainActivity", "http://127.0.0.1:4723", "com.seven.eleven.phoenix.uat");
                }

            } else {
                if (config.getBrowserStack().equalsIgnoreCase("true")) {
                    DriverManager.getIOSdDriver().executeScript("mobile: backgroundApp", Map.of("seconds", -1));
//                    DriverManager.getIOSdDriver().executeScript("mobile: installApp", ImmutableMap.of("appPath", "bs://48a96697ca9552070e836d5944642a467d44295b"));
                    HashMap<String, String> startActivityArgs = new HashMap<>();
                    startActivityArgs.put("bundleId", "com.sei.enterprise.sherman");
                    DriverManager.getIOSdDriver().executeScript("mobile:launchApp", startActivityArgs);
                    Drivers.acceptIOSAllowPopup(DriverManager.getIOSdDriver());
                } else {
                    String deviceName = config.getDeviceName();
                    String appName = config.getAppName();
                    Drivers.createIOSDriver(appName, System.getProperty("users.dir") + "/apps/ios/7E.ipa", deviceName, "com.sei.sherman", "com.seven.eleven.phoenix.MainActivity", "http://127.0.0.1:4723", "com.sei.sherman", "Don't Allow");
                }
            }
            ConfigReader.setAppNameProperty("7Eleven");
        }
        if (config.getPlatform().equalsIgnoreCase("android")) {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setCapability("autoGrantPermissions", "false");
        } else {
            XCUITestOptions options = new XCUITestOptions();
            options.setCapability("permissions", Map.of("location", "deny"));
        }
    }


    @Then("user register the new user for speed way login {string}, {string}, {string}, {string}, {string}")
    public void userRegisterTheNewUserForSpeedWayLogin(String mobileNumber, String email, String firstName, String lastName, String country) throws IOException, InterruptedException {
        loginPage.EnterMobileNumberAndContinueSpeedWayWithRegisteredUser(mobileNumber);
        loginPage.userEntersMobileOTPForSpeedWay(mobileNumber);
        loginPage.enterEmailId(email);
        loginPage.clickContinue();
        loginPage.userEntersEmailOTPForSpeedWay(mobileNumber);
        loginPage.enterFirstName(firstName);
        loginPage.enterLastName(lastName);
        loginPage.clickContinue();
        loginPage.enterPasscode();
        loginPage.clickOnDoNotLocateMe();

        Reporter.writeLog(" User is registered with details:" + mobileNumber + email + firstName + lastName + country + "Passcode");
    }

    @And("user enter {string}, {string} and click on continue")
    public void userEnterFirstNameLastNameAndClickOnContinue(String firstName, String lastName) {
        loginPage.enterFirstName(firstName);
        loginPage.enterLastName(lastName);
        loginPage.clickContinue();
    }

    @And("user enters the passcode")
    public void userEntersThePasscode() {
        loginPage.enterPasscode();
    }

    @And("user verify reward points to be awarded")
    public void userVerifyRewardPointsToBeAwarded() {
        loginPage.userVerifyRewardPoints();
    }

    @Then("user close reward points popup")
    public void userCloseRewardPointsPopup() {
        loginPage.closeRewardpointsPopup();
    }

    @Then("the user logs in the speedway app using {string}")
    public void theUserLogsInTheSpeedWayAppUsingMobileNumber(String mobileNumber) throws Exception {
        loginPage.EnterMobileNumberAndContinueSpeedWay(mobileNumber);
        loginPage.userEntersMobileOTPForSpeedWay(mobileNumber);
        loginPage.userEntersEmailOTPForSpeedWay(mobileNumber);
    }

    @Then("the user enters {string} and click on continue for Speedway")
    public void userEntersMobileNumberAndClickOnContinueForSpeedWay(String mobileNumber) throws Exception {
        loginPage.EnterMobileNumberAndContinueSpeedWay(mobileNumber);
    }

    @Then("the user enters {string} and click on continue for Speedway of registered user")
    public void userEntersMobileNumberAndClickOnContinueForSpeedWayOfRegisteredUser(String mobileNumber) throws Exception {
        loginPage.EnterMobileNumberAndContinueSpeedWayWithRegisteredUser(mobileNumber);
    }

    @Then("the user enters mobile otp for speedway using {string}")
    public void userEntersMobileOTPForSpeedWay(String mobileNumber) throws Exception {
        loginPage.userEntersMobileOTPForSpeedWay(mobileNumber);
    }

    @Then("the user enters email otp for speedway using {string}")
    public void userEntersEmailOTPForSpeedWay(String mobileNumber) throws Exception {
        loginPage.userEntersEmailOTPForSpeedWay(mobileNumber);
    }

    @Then("user navigate back in speedway app")
    public void navigateBackInSpeedWayApp() {
        loginPage.navigateUp();
    }

    @And("validates privacy policy section for speedway")
    public void validatesPrivacyPolicySectionForSpeedWay() {
        loginPage.isPrivacyPolicyLinksAreVisibleForSpeedWay();
        Reporter.writeLog("Privacy Policy link is displayed");
    }

    @And("validates terms and condition section for speedway")
    public void validatesTermsAndConditionSectionForSpeedWay() {
        loginPage.isTermsAndConditionLinksAreVisibleForSpeedWay();
        Reporter.writeLog("Terms and Conditions link is displayed");
    }

    @Then("user verify the welcome screen of speedway app")
    public void verifyWelcomeScreenOfSpeedwayApp() {
        waitForSeconds(12);
        loginPage.signInOrRegisterButtonIsVisible();
        loginPage.continueAsGuestButtonIsVisible();
        loginPage.verifyByContinutingToAgreeText();
        loginPage.clickOnPrivacyPolicyLink();
        loginPage.isPrivacyPolicyLinksAreVisibleForSpeedWay();
        loginPage.navigateUp();
        loginPage.clickOnTermsOfUseLink();
        loginPage.isTermsAndConditionLinksAreVisibleForSpeedWay();
        loginPage.navigateUp();
    }


    @And("user verify that {string} is already in use and click on change mail")
    public void userVerifyThatEmailIsAlreadyInUseAndClickOnChangeMail(String blockedEmail) {
        loginPage.VerifyThatEmailIsAlreadyInUse(blockedEmail);
        loginPage.clickOnChangeMail();
    }

    @Then("user verify that email is already in use and click on change email button")
    public void verifyEmailAlreadyInUseModalAndClickChangeEmail() {
        loginPage.verifyEmailAlreadyInUseModalAndClickChangeEmail();
    }

    @Then("user verify that email is already in use and click on change email button in speedway")
    public void verifyEmailAlreadyInUseModalAndClickChangeEmailInSpeedway() {
        loginPage.verifyEmailAlreadyInUseModalAndClickChangeEmailInSpeedway();
    }



    @And("verify user is on what's your name screen")
    public void verifyUserIsOnWhatsYourNameScreen() {
        loginPage.verifyWhatYourNameScreen();
    }

    @Then("the user validate update mobile number screen")
    public void userValidateUpdateMobileNumberScreen() {
        loginPage.validateUpdateMobileNumberScreen();
    }

    @Then("user enters {string} into update mobile number screen")
    public void userEntersNewMobileNumberIntoUpdateMobileNumberScreen(String mobileNumber) throws IOException {
        loginPage.enterMobileNumberInUpdateMobileNumberScreen(mobileNumber);
    }

    @Then("the user enters mobile otp for speedway using update {string}")
    public void userEntersMobileOTPForSpeedWayUpdateMobileNumber(String mobileNumber) throws Exception {
        loginPage.userEntersMobileOTPForSpeedWayUpdateMobileNumber(mobileNumber);
    }

    @And("user enters email OTP for speedway in update existing email OTP field using {string}")
    public void userEntersUpdateEmailOTPForSpeedWay(String mobileNumber) throws IOException, InterruptedException {
        loginPage.userEntersUpdateEmailOTPForSpeedWay(mobileNumber);
    }

    @Then("user verify first name and last name field with invalid inputs")
    public void userVerifyFirstNameAndLastNameFieldWithInvalidInputs() {
        loginPage.verifyFirstAndLastNameFieldWithInvalidInputs();
    }

    @Then("the user logs in the app using {string} for speed way")
    public void theUserLogsInTheAppUsingMobileNumberForSpeedWay(String mobileNumber) throws Exception {
        loginPage.userLoginSpeedWay(mobileNumber);
//        locationFlow.selectOptionForLocationPopup("Don't Allow");
    }

    @And("verify user is on Email new code option page for speedway")
    public void verifyUserIsOnEmailNewCodeOptionPage() {
        loginPage.VerifyEmailNewCodeSpeedWay();

    }

    @Then("user login to app if login screen appeared")
    public void userLoginToAppIfLoginScreenAppeared() throws Exception {
        Reporter.writeLog(HookManager.getScenario().getStatus() + "--App relaunched");
        waitForSeconds(5);
        loginPage.tapOnSignInOrRegisterAfterRelaunch();

    }

    @And("usr clicks on no button")
    public void usrClicksOnNoButton() {
        loginPage.clickNoBtn();
    }

    @And("user launches speedway app")
    public void userLaunchesSpeedwayApp() {
        config = Configuration.getInstance().loadConfiguration();
        ConfigReader.setAppNameProperty("SPW");
        if (config.getPlatform().equalsIgnoreCase("android")) {
            if (config.getBrowserStack().equalsIgnoreCase("true")) {
                DriverManager.getAndroidDriver().executeScript("mobile: backgroundApp", Map.of("seconds", -1));
                DriverManager.getAndroidDriver().executeScript("mobile: installApp", ImmutableMap.of("appPath", "bs://f5d90e3bb2f0a039277ae2fe62f24f65502d118f"));
                HashMap<String, String> startActivityArgs = new HashMap<>();
                startActivityArgs.put("intent", "com.speedway.mobile/com.sei.android.MainActivity");
                startActivityArgs.put("package", "com.speedway.mobile");
                DriverManager.getAndroidDriver().executeScript("mobile:startActivity", startActivityArgs);
                Drivers.acceptAndroidAllowPopup(DriverManager.getAndroidDriver());
            } else {
                String deviceName = config.getDeviceName();
                String appName = config.getAppName();
                Drivers.createAndroidDriver(appName, System.getProperty("user.dir") + "/apps/android/speedway.apk", deviceName, "com.speedway.mobile", "com.speedway.mobile/com.sei.android.MainActivity", "http://127.0.0.1:4723", "com.speedway.mobile");
            }

        } else {
            if (config.getBrowserStack().equalsIgnoreCase("true")) {
                DriverManager.getIOSdDriver().executeScript("mobile: backgroundApp", Map.of("seconds", -1));
                DriverManager.getIOSdDriver().executeScript("mobile: installApp", ImmutableMap.of("appPath", "bs://363301418442ca7e511fccb1afaef45c23100961"));
                HashMap<String, String> startActivityArgs = new HashMap<>();
                startActivityArgs.put("bundleId", "com.sei.enterprise.speedway");
                DriverManager.getIOSdDriver().executeScript("mobile:launchApp", startActivityArgs);
                Drivers.acceptIOSAllowPopup(DriverManager.getIOSdDriver());
            } else {
                String deviceName = config.getDeviceName();
                String appName = config.getAppName();
                Drivers.createIOSDriver(appName, System.getProperty("users.dir") + "/apps/ios/speedway.ipa", deviceName, "com.sei.enterprise.speedway", "com.seven.eleven.phoenix.MainActivity", "http://127.0.0.1:4723", "com.sei.enterprise.speedway", "Don't Allow");
            }
        }
        waitForSeconds(10);
        ConfigReader.setAppNameProperty("7Eleven");
    }

    @And("the user validates location popup is not visible")
    public void theUserValidatesLocationPopupIsNotVisible() {
        if (config.getPlatform().equalsIgnoreCase("ios") && config.getAppName().equalsIgnoreCase("7Now")) {
            loginPage.verifyIOSLocationPopupNotPresent();
        } else {
            loginPage.isAndroidLocationPermissionPopupPresent();
        }
    }

    @And("user enters {string} OTP in update existing mobile number OTP field")
    public void userEntersUpdateMobileNumberOTP(String mobileNumber) throws IOException, InterruptedException {
        loginPage.UserEntersUpdateMobileOTP(mobileNumber);
    }

    @And("user enters email OTP in update existing email OTP field using {string}")
    public void userEntersUpdateEmailOTP(String mobileNumber) throws IOException, InterruptedException {
        loginPage.userEntersUpdateEmailOTP(mobileNumber);
    }

    @Then("the user registers multiple users from json {string}")
    public void theUserRegistersMultipleUsersFromJson(String jsonFilePath) throws IOException, InterruptedException {
        List<UserRegistration> users = JsonReader.readUsersFromJson(jsonFilePath);

        for (UserRegistration user : users) {
            try {
                loginPage.TapOnSigninOrRegister();

                theUserRegisterTheNewUser(
                        user.getMobileNumber(),
                        user.getEmailId(),
                        user.getFirstName(),
                        user.getLastName(),
                        user.getCountry(),
                        user.getZipCode()
                );

                loginPage.tapsOnDontLocateMeAndNoThanksStartShopping();
                homePage.navigateToUserProfile();
                homePage.goToUserProfile();
                userProfile.profileSignOut();
                userProfile.confirmSignOut();
                loginPage.signInOrRegisterButtonIsVisible();

            } catch (Exception e) {
                Reporter.writeLog("Failed to register user: " + user.getMobileNumber() + " - " + e.getMessage());
            }
        }
    }

    @Then("the user register the new user {string}, {string}, {string}, {string}")
    public void theUserRegisterTheNewUser(String firstName, String lastName, String country, String zipCode) throws IOException, InterruptedException {
        String mobileNumber = TestDataCache.getMobileNumber();
        String domain = "@tcstestmail.com";
        String email = mobileNumber + domain;

        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));
        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobileNumber);
        }
        loginPage.UserRegisterTheNewUser(mobileNumber, email, firstName, lastName, country, zipCode, null);
    }

    @Then("user register the new user for speed way {string}, {string}, {string}")
    public void userRegisterTheNewUserForSpeedWayLogin(String firstName, String lastName, String country) throws IOException, InterruptedException {
        String mobileNumber = TestDataCache.getMobileNumber();
        String domain = "@tcstestmail.com";
        String email = mobileNumber + domain;


        loginPage.EnterMobileNumberAndContinueSpeedWayWithRegisteredUser(mobileNumber);
        loginPage.userEntersMobileOTPForSpeedWay(mobileNumber);
        loginPage.enterEmailId(email);
        loginPage.clickContinue();
        loginPage.userEntersEmailOTPForSpeedWay(mobileNumber);
        loginPage.enterFirstName(firstName);
        loginPage.enterLastName(lastName);
        loginPage.clickContinue();
        loginPage.enterPasscode();
        loginPage.clickOnDoNotLocateMe();

        Reporter.writeLog(" User is registered with details:" + mobileNumber + email + firstName + lastName + country + "Passcode");
    }

    @And("user clears the email id field")
    public void userClearsTheEmailIdField() {
        loginPage.clearTheEmailIdField();
    }

    @Then("user navigate to order type on homepage and cancel it")
    public void userNavigateToOrderTypeOnHomepageAndCancelIt() throws InterruptedException {
        loginPage.closeOrderTypeOrHomePage();
    }

    @Then("user check the time running on request again")
    public void userCheckTheTimeRunningOnRequestAgain() throws InterruptedException {
        loginPage.checkTheTimeRunningOnRequestAgain();
    }


    @Then("user launches sevenEleven application")
    public void userLaunchesSevenElevenApplication() {
        config = Configuration.getInstance().loadConfiguration();
        String currentApp = config.getAppName();
        Reporter.writeLog("-------------" + currentApp);
        String desiredApp = "7Eleven";

        if (!"7Eleven".equalsIgnoreCase(currentApp) && "7Eleven".equalsIgnoreCase(desiredApp)) {
            System.out.println("7Eleven is already launched. Skipping launch.");
            return; // exit method, no need to launch again
        }

        if ("7Now".equalsIgnoreCase(currentApp) && "7Eleven".equalsIgnoreCase(desiredApp)) {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                System.out.println("Terminating 7Now app on Android before launching 7Eleven");
                DriverManager.getAndroidDriver().terminateApp("com.seven.eleven.phoenix.uat");
            } else {
                System.out.println("Terminating 7Now app on iOS before launching 7Eleven");
                DriverManager.getIOSdDriver().terminateApp("com.sei.enterprise.sherman");
            }
            waitForSeconds(3);
        }

        config = Configuration.getInstance().loadConfiguration();
//        ConfigReader.setAppNameProperty("7Eleven");
        config.setAppName("7Eleven");
        if (config.getPlatform().equalsIgnoreCase("android")) {
            if (config.getBrowserStack().equalsIgnoreCase("true")) {
                DriverManager.getAndroidDriver().executeScript("mobile: backgroundApp", Map.of("seconds", -1));
                DriverManager.getAndroidDriver().executeScript("mobile: installApp", ImmutableMap.of("appPath", "bs://deec881a94b9f5c02f742726b9b919b38717c543"));
                HashMap<String, String> startActivityArgs = new HashMap<>();
                startActivityArgs.put("intent", "com.sei.android/com.sei.android.MainActivity");
                startActivityArgs.put("package", "com.sei.android");
                DriverManager.getAndroidDriver().executeScript("mobile:startActivity", startActivityArgs);
                Drivers.acceptAndroidAllowPopup(DriverManager.getAndroidDriver());
            } else {
                String deviceName = config.getDeviceName();
                String appName = config.getAppName();
                Reporter.writeLog("----new app name is------" + appName);
                Drivers.createAndroidDriver(appName, System.getProperty("user.dir") + "/apps/android/7E.apk", deviceName, "com.sei.android", "com.sei.android.MainActivity", "http://127.0.0.1:4723", "com.sei.android");

            }

        } else {
            if (config.getBrowserStack().equalsIgnoreCase("true")) {
                DriverManager.getIOSdDriver().executeScript("mobile: backgroundApp", Map.of("seconds", -1));
                DriverManager.getIOSdDriver().executeScript("mobile: installApp", ImmutableMap.of("appPath", "bs://08689b03694912633240c603fec1d23be6fc3e2e"));
                HashMap<String, String> startActivityArgs = new HashMap<>();
                startActivityArgs.put("bundleId", "com.sei.enterprise.sherman");
                DriverManager.getIOSdDriver().executeScript("mobile:launchApp", startActivityArgs);
                Drivers.acceptIOSAllowPopup(DriverManager.getIOSdDriver());
            } else {
                String deviceName = config.getDeviceName();
                String appName = config.getAppName();
                Drivers.createIOSDriver(appName, System.getProperty("users.dir") + "/apps/ios/7E.ipa", deviceName, "com.sei.sherman", "com.seven.eleven.phoenix.MainActivity", "http://127.0.0.1:4723", "com.sei.sherman", "Don't Allow");
            }
        }
        ConfigReader.setAppNameProperty("7Eleven");
    }

    @Then("the user enters {string} and clicks on Continue button in update mobile number screen")
    public void theUserEntersAndClicksOnContinueButtonInUpdateMobileNumberScreen(String mobileNumber) throws IOException, InterruptedException {
        loginPage.EnterMobileNumberAndContinueOnUpdateMobileNumberField(mobileNumber);
    }

    @And("user verify continue button is not displayed")
    public void continueButtonIsNotDisplayed() {
        loginPage.continueButtonIsNotDisplayed();
    }

    @And("user enters {string} more than 10 digit")
    public void userEntersMobileNumberMoreThan10Digit(String mobileNumber) {
        loginPage.enterMobieNumberMoreThan10Digits(mobileNumber);
    }

    @And("user deletes the first name of speedway account using {string}")
    public void userDeleteTheFirstNameOfSpeedwayAccount(String mobileNumber) throws IOException {
        loginPage.speedWay_deleteFirstName(mobileNumber);
    }

    @And("user deletes email id of speedway account using {string}")
    public void userDeletesEmailIdOfSpeedwayAccount(String mobileNumber) throws IOException {
        loginPage.speedWay_deleteEmailID(mobileNumber);
    }

    @And("user deletes the first name of account using {string}")
    public void userDeleteTheFirstNameOfAccount(String mobileNumber) throws IOException {
        loginPage.deleteFirstName(mobileNumber);
    }

    @And("user deletes the last name of account using {string}")
    public void userDeleteTheLastNameOfAccount(String mobileNumber) throws IOException {
        //  loginPage.deleteLastName(mobileNumber);
    }

    @And("user deletes zipcode from anaccount using {string}")
    public void userDeleteZipcodeFromAnAccount(String mobileNumber) throws IOException {
        //  loginPage.deleteZipCode(mobileNumber);
    }


    @And("user deletes email id of account using {string}")
    public void userDeletesEmailIdOfAccount(String mobileNumber) throws IOException {
        loginPage.deleteEmailID(mobileNumber);
    }

    @And("user delinks the account for speedway app {string}")
    public void userDelinksTheAccountForSpeedwayApp(String mobileNumber) throws IOException {
        Reporter.writeLog(HookManager.getScenario().getStatus() + "--App launched");
        waitForSeconds(5);
        consumerAppAPIHandler.delinkEmpIdSPW(mobileNumber);

    }

    @Then("the user enters email otp for speedway using {string} while allowing location")
    public void theUserEntersEmailOtpForSpeedwayUsingWhileAllowingLocation(String mobileNumber) {
        loginPage.theUserEntersEmailOtpForSpeedwayUsingWhileAllowingLocation(mobileNumber);
    }

    @Then("the user register the new user for 7E homescreen {string}, {string}, {string}, {string}")
    public void theUserRegisterTheNewUserForEHomescreen(String firstName, String lastName, String country, String zipCode) throws IOException, InterruptedException {
        String mobileNumber = TestDataCache.getMobileNumber();
        String domain = "@tcstestmail.com";
        String email = mobileNumber + domain;

        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));
        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobileNumber);
        }
        loginPage.RegistrationFlowiOSFor7EHomescreen(mobileNumber, email, firstName, lastName, country, zipCode, null);
    }

    @Then("user register the new user for speed way login With Unique EmailID{string}, {string}, {string}, {string}, {string}")
    public void userRegisterTheNewUserForSpeedWayLoginWithUniqueEmailID(String mobileNumber, String email, String firstName, String lastName, String country) throws IOException, InterruptedException {
        email = loginPage.returnRandomMailId();
        loginPage.EnterMobileNumberAndContinueSpeedWayWithRegisteredUser(mobileNumber);
        loginPage.userEntersMobileOTPForSpeedWay(mobileNumber);
        loginPage.enterEmailId(email);
        loginPage.clickContinue();
        loginPage.userEntersEmailOTPForSpeedWay(mobileNumber);
        loginPage.enterFirstName(firstName);
        loginPage.enterLastName(lastName);
        loginPage.clickContinue();
        loginPage.enterPasscode();
        loginPage.clickOnDoNotLocateMe();

        Reporter.writeLog(" User is registered with details:" + mobileNumber + email + firstName + lastName + country + "Passcode");
    }

    @Then("the user enters mobile otp for passcode update in speedway using update {string}")
    public void userEntersMobileOTPForSpeedWayUpdateMobileNumberPasscode(String mobileNumber) throws Exception {
        loginPage.userEntersMobileOTPForSpeedWayUpdateMobileNumberPasscode(mobileNumber);
    }

    @Then("the user taps on dont locate me and No thanks start shopping for homescreen")
    public void rotheUserTapsOnDontLocateMeAndNoThanksStartShoppingForHomescreen() {
        loginPage.tapsOnDontLocateMeAndNoThanksStartShoppingForHomescreen();
    }

    @Then("user enters mobile otp for speedway merge accounts using {string}")
    public void userEntersMobileOtpForSpeedwayMergeAccountsUsingMobileNumber(String mobileNumber) throws IOException, InterruptedException {
        loginPage.entersMobileOtpForSpeedwayMergeAccountsUsingMobileNumber(mobileNumber);
    }

    @Then("user enters mobile otp for merge accounts using {string}")
    public void userEntersMobileOtpForMergeAccountsUsingMobileNumber(String mobileNumber) throws IOException, InterruptedException {
        loginPage.entersMobileOtpForMergeAccountsUsingMobileNumber(mobileNumber);
    }

    @And("user clicks on didn't get a code")
    public void userClicksOnDidntGetACode() {
        loginPage.clickOnDidntGetACode();
    }

    @And("user verifies the Didn't get a code? Popup")
    public void userVerifiesTheDidnTGetACodePopup() {
        loginPage.DidnTGetACodePopUp();
    }

    @Then("user click on Send new code or try email again")
    public void SendNewCodeOrTryEmailAgain() {
        loginPage.SendNewCodeOrTryAgainBtn();
    }


    @And("the user enters an incorrect email OTP and tap on Continue for Speedway")
    public void theUserEntersAnIncorrectOTPAndTapOnContinueForSpeedway() {
        loginPage.userenterOtpandContinueForSpeedway("111111");
    }

    @And("verify user is on Email OTP screen for {string}")
    public void verifyUserIsOnMobileOTPScreen(String Email) {
        loginPage.verifyUserIsOnEmailOTPScreen(Email);
    }

    @Then("user click on Send new code on email screen")
    public void SendNewCodeEmailScreen() {
        loginPage.SendNewCodeEmailScreen();
    }

    @And("user clicks on account details for 7Now IOS")
    public void userClicksOnAccountDetailsIOS() {
        loginPage.clickOnAccountDetails7NowIOS();
    }

    @Given("the user logs in and add products when order type is {string}, country is {string},store is {string} from Excel sheet category {string}")
    public void theUserLogsInAndAddProductsWhenOrderTypeIsCountryIsStoreIsFromExcelSheetCategory(String orderType, String country, String storeid, String category, DataTable dataTable) throws Exception {
        ProductDAO.getProductByCategoryFromExcel(category);
        String mobileNumber = TestDataCache.getMobileNumber();

        Reporter.writeLog(HookManager.getScenario().getStatus() + "--App launched");
        consumerAppAPIHandler.deleteCart(mobileNumber);
        loginPage.TapOnSigninOrRegister();

        //List<String> productNames=dataTable.column(0);
        List<String> productNames = dataTable.cells().stream()
                .skip(1) // skip header
                .map(row -> row.get(0))
                .collect(Collectors.toList());

        List<Map<String, Object>> items = new ArrayList<>();

        for (String productName : productNames) {
            Map<String, Object> item = MongoDBManager.getProductDetailsByName(productName, storeid);
            if (item == null) {
                throw new RuntimeException("Test Data : product not found in DB: " + productName);
            }
            items.add(item);
        }
        Map<String, Object> payload = new HashMap<>();
        payload.put("country", country);
        payload.put("items", items);
        payload.put("merchant_type", "retail");
        payload.put("order_type", orderType.toLowerCase());
        payload.put("store_id", storeid);

        consumerAppAPIHandler.addProductsToCart(payload, mobileNumber);

        List<String> prices = items.stream()
                .map(item -> {
                    Object priceObj = item.get("price");
                    if (priceObj instanceof Number) {
                        String price = String.format("%.2f", ((Number) priceObj).doubleValue() / 100.0);
                        return price; // Convert cents to dollars here
                    } else {
                        return "0.0"; // fallback if "price" is missing or invalid
                    }
                })
                .collect(Collectors.toList());

        RunTimeData.setData("PRODUCT_PRICES", prices);
        RunTimeData.setData("PRODUCT_NAMES", productNames);

        Reporter.writeLog("Product/s added");

        loginPage.userLogin(mobileNumber);
        homePage.verifyHomeScreen();
        Reporter.writeLog("User is on Home page");
    }

    @Then("user verifies rating details in DB for {string} and {string}")
    public void userVerifiesRatingDetailsInDBFor(String orderIdVar, String BundleOrderID) {
        int dbRating = 0;

        waitForSeconds(5);
        orderIdVariable.set(RunTimeData.getData(orderIdVar, String.class));
        BundleOrderIdVariable.set(RunTimeData.getData(BundleOrderID, String.class));
        if (BundleOrderIdVariable.get() != null) {
            orderIdVar = BundleOrderIdVariable.get();
        } else {
            orderIdVar = orderIdVariable.get();
        }
        System.out.println("order id is " + orderIdVar);
        int submittedRating = Objects.requireNonNull(RunTimeData.getData("RatingNumber", Integer.class));
        Reporter.writeLog("Submitted rating is: " + submittedRating);

        MongoDBManager.connectToDatabase("digital_delivery_uat");
        boolean flag = false;
        for (int i = 0; i < 10; i++) {//retry
            Document feedbackDetails = MongoDBManager.findDocument("consumer_orders", "order_id", orderIdVar);
            System.out.println("Feedback Details is " + feedbackDetails);
            waitForSeconds(2);

            if (feedbackDetails != null) {
                Document customerFeedback = (Document) feedbackDetails.get("customer_feedback");
                if (customerFeedback != null) {
                    dbRating = customerFeedback.getInteger("rating", 0);
                    Reporter.writeLog("Rating saved in DB: " + dbRating);
                    flag = true;
                    if (dbRating == submittedRating) {
                        Reporter.writeLog("Rating successfully saved in DB");
                        break;
                    } else {
                        throw new RuntimeException("Mismatch In submitted rating");
                    }
                }
            }
            waitForSeconds(2);
        }

        if (!flag) {
            if (submittedRating > 0) {
                throw new RuntimeException("User submitted the rating but its didn't saved in DB");
            } else {
                Reporter.writeLog("As user didn't submitted the rating its not saved in DB");
            }
        }
    }

    @And("User clicked on navigate back button")
    public void userClickedOnNavigateBackButton() {
        loginPage.navigateUpButton();
    }

    @And("the user keep app in background and again keep in foreground")
    public void theUserKeepAppInBackground() {
        loginPage.keepAppInBackground();
    }

    @And("user uninstall app")
    public void userUninstallApp() {
        loginPage.uninstallApp();
    }

    @And("user install the app")
    public void userInstallTheApp() throws IOException {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            userLaunchesSevenElevenApplication();
        } else {
            userLaunchesNowApp();
        }
    }

    @And("user relaunches the same app for PLP on IOS")
    public void userRelaunchesTheSameAppForPLPOnIOS() {
        if (config.getPlatform().equalsIgnoreCase("ios")) {
            userRelaunchesTheSameApp();
        } else {
            Reporter.writeLog(config.getPlatform() + " is not supported");
        }
    }

    @And("user verify feedback popup is visible")
    public void userVerifyFeedbackPopupIsVisible() {
        String mobileNumber = TestDataCache.getMobileNumber();
        Reporter.writeLog(HookManager.getScenario().getStatus() + "--App launched");
        loginPage.validateVisibilityIfFeedbackPopup(mobileNumber);
    }

    @And("user capture reward points")
    public void userCaptureRewardPoints() {
        loginPage.userCaptureRewardPoints();
    }

    @And("user capture reward points after merged the accounts for {string}")
    public void userCaptureRewardPointsAfterMergedTheAccounts(String country) {
        loginPage.captureRewardPointsAfterMergedTheAccounts(country);
    }

    @Then("the user taps on dont locate me and No thanks start shopping without orders tab")
    public void theUserTapsOnDontLocateMeAndNoThanksStartShoppingWithoutOrdersTab() {
        loginPage.tapsOnLocationWithoutOrders();
    }

    @Then("the user logs in the app using {string} for speed way allowing location")
    public void theUserLogsInTheAppUsingForSpeedWayAllowingLocation(String mobileNumber) throws Exception {
        loginPage.userLoginSpeedWayWithAllow(mobileNumber);
    }

    @Then("the user register the new user for GP {string}, {string}, {string}, {string}, {string}, {string}")
    public void theUserRegisterTheNewUserForGP(String mobileNumber, String email, String firstName, String lastName, String country, String zipCode) throws IOException, InterruptedException {
        response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));
        if (response.get().getStatusCode() == 423) {
            consumerAppAPIHandler.unlockAccount(mobileNumber);
        }
        loginPage.UserRegisterTheNewUserforGP(mobileNumber, email, firstName, lastName, country, zipCode, null);
    }

    @And("user open mobile browser and verify deeplink {string}")
    public void open_mobile_browser(String deeplink) throws InterruptedException {
        loginPage.launchMobileBrowser(deeplink);
    }

    @Then("validate Continue button should not be displayed")
    public void validateContinueButtonShouldNotBeDisplayed() {
        loginPage.tapsOnLocationWithoutOrders();
        loginPage.continueButtonIsNotDisplayed();
    }

    @When("user enters only lastname {string}")
    public void userEntersOnlyLastName (String lastName) {
        loginPage.enterLastName(lastName);
    }

    @When("user enters only firstname {string}")
    public void userEntersOnlyFirstName (String firstName) {
        loginPage.enterFirstName(firstName);
    }

    @And("user provides name inputs {string} and {string}")
    public void userProvidesNameInputsAnd(String firstName, String lastName) {
        loginPage.enterFirstName(firstName);
        loginPage.enterLastName(lastName);
    }
    @Then("verify user is on Referral code Page")
    public void verifyUserIsOnReferralCodePage() {
        loginPage.verifyUserIsOnReferralCodePage();
    }

}