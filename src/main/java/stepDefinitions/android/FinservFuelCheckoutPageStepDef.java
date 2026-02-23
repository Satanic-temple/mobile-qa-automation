package stepDefinitions.android;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import org.testng.Assert;
import pageObjects.*;
import utils.Reporter;

import java.util.List;
import java.util.Map;

public class FinservFuelCheckoutPageStepDef {

    PageManager pages = PageManager.getInstance();
    FinservFuelCheckoutPage finservFuelCheckoutPage = pages.getFinservFuelCheckoutPage();

    @And("the user verifies low wallet yellow banner")
    public void theUserVerifiesLowWalletYellowBanner(DataTable dt) {
        List<Map<String, String>> data = dt.asMaps(String.class, String.class);
        String expectedMessage = data.get(0).get("message");

        Assert.assertTrue(finservFuelCheckoutPage.isLowWalletYellowBalanceBannerDisplayed(), "Low wallet yellow banner is not displayed on the Fuel checkout screen");
        String actualMessage = finservFuelCheckoutPage.getLowWalletYellowBalanceBannerText();
        Assert.assertEquals(actualMessage, expectedMessage, "Low wallet yellow banner message does not match expected");
        Reporter.writeLog("Low wallet yellow banner is verified on the Fuel checkout screen with message: " + actualMessage);
    }

}
