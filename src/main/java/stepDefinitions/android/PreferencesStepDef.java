package stepDefinitions.android;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.HomePage;
import pageObjects.PageManager;
import pageObjects.Preferences;

public class PreferencesStepDef {
    PageManager pages = PageManager.getInstance();
    Preferences preferences = pages.getPreferences();
    HomePage homePage = pages.getHomePage();

    @When("the user clicks on Preferences")
    public void theUserClicksOnPreferences() {
        preferences.clickOnPreferences();
    }

    @And("user taps on notifications sub menu")
    public void userTapsOnNotificationsSubMenu() {
        preferences.tapsOnNotificationsSubMenu();
    }

    @Then("verify user navigates to notifications screen")
    public void verifyUserNavigatesToNotificationsScreen() {
        preferences.verifyNotificationsHeader();
    }

    @And("verify when user taps on SMS toggle button to {string}")
    public void verifyWhenUserTapsOnSMSToggleButtonTo(String toggleStatus) {
        preferences.verifyWhenUserTapsOnSMSToggleButton(toggleStatus);
    }

    @And("user taps on security sub menu")
    public void userTapsOnSecuritySubMenu() {
        preferences.tapsOnSecuritySubMenu();
    }

    @Then("verify user navigates to security screen")
    public void verifyUserNavigatesToSecurityScreen() {
        preferences.verifySecurityHeader();
    }

    @And("verify enable passcode toggle is turned off by default")
    public void verifyEnablePasscodeToggleIsTurnedOffByDefault() {
        preferences.verifyEnablePasscodeToggleIsTurnedOff();
    }

    @When("user click on back button in security screen")
    public void userClickOnBackButtonInSecurityScreen() {
        preferences.clickOnBackButton();
    }

    @And("user click on back button in preferences page")
    public void userClickOnBackButtonInPreferencesPage() {
        preferences.clickOnBackButton();
    }

    @And("verify when user taps on Email toggle button to {string}")
    public void verifyWhenUserTapsOnEmailToggleButtonTo(String toggleStatus) {
        preferences.verifyWhenUserTapsOnEmailToggleButton(toggleStatus);
    }

    @And("validate notifications screen for {string}")
    public void validateNotificationsScreenFor(String appName) {
        preferences.validateNotificationsScreen(appName);
    }

    @And("verify when user taps on enable passcode toggle button to {string} using {string}")
    public void verifyWhenUserTapsOnEnablePasscodeToggleButtonToUsing(String toggleStatus, String passcode) {
        preferences.userTapsOnEnablePasscodeToggleButton(toggleStatus,passcode);
    }

    @And("verify when user taps on change passcode using {string} {string}")
    public void verifyWhenUserTapsOnChangePasscodeUsing(String passcode, String newPasscode) {
        preferences.verifyWhenUserTapsOnChangePasscode(passcode,newPasscode);
    }

    @And("verify store locator page for {string} after passcode reset")
    public void verifyStoreLocatorPageForAfterPasscodeReset(String storeAddress) throws InterruptedException {
        preferences.verifyStoreLocatorPage(storeAddress);
    }

    @And("user close user profile for speedway")
    public void userCloseUserProfileForSpeedway() {
        preferences.userCloseUserProfileForSpeedway();
    }

    @And("verify app asks to enter {string} when app kept in the background and bringing back again")
    public void verifyAppAsksToEnterWhenAppKeptInTheBackgroundAndBringingBackAgain(String passcode) {
        preferences.enterPasscodeWhenAppKeptInTheBackgroundAndBringingBackAgain(passcode);
    }
    
    @And("verify user is on homepage before keeping the app in background")
    public void verifyUserIsOnHomepageBeforeKeepingTheAppInBackground() {
        homePage.verifyHomePage();
    }

    @And("verify user is on homepage after bringing back the app to foreground")
    public void verifyUserIsOnHomepageAfterBringingBackTheAppToForeground() {
        homePage.verifyUserIsOnHomePage();
    }
}
