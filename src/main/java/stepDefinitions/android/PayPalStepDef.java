package stepDefinitions.android;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import pageObjects.PageManager;
import pageObjects.PayPalPage;

public class PayPalStepDef {
    PageManager pages = PageManager.getInstance();
    PayPalPage payPalPage = pages.getPayPalPage();

    @And("user logs in to PayPal")
    public void userLogsInToPayPal(DataTable dataTable) {
        String email = dataTable.asMaps().get(0).get("email");
        String password = dataTable.asMaps().get(0).get("password");
        payPalPage.loginToPayPal(email, password);
    }

    @And("verify PayPal login screen displayed")
    public void verifyPayPalLoginScreenDisplayed() {
        payPalPage.verifyPaypalLoginBottomsheet();
    }
}
