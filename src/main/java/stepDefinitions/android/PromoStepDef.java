package stepDefinitions.android;

import base.CommonActions;
import config.Configuration;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageObjects.CartPage;
import pageObjects.ConviniencePage;
import pageObjects.PageManager;
import utils.PromotionHandler;
import utils.ScenarioContext;

import java.util.List;
import java.util.Map;

public class PromoStepDef {
    private Configuration config;

    PageManager pages = PageManager.getInstance();
    //PromotionHandler ph = new PromotionHandler();
    PromotionHandler ph = pages.getPromotionHandler();
    //CommonActions ca = new CommonActions();
    CommonActions ca = pages.getCommonActions();
    CartPage cartPage = pages.getCartPage();
    ConviniencePage conviniencePage= pages.getConviniencePage();
    @And("the following promotions should be validated")
    public void promotionValidator(DataTable dataTable) throws InterruptedException {

        List<Map<String, String>> promos = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> promo : promos) {
            boolean isOfferedProduct=false;
            String promoType = promo.get("PromotionType").trim();
            String page = promo.get("Page").trim();
            String promoCode = promo.get("PromoCode");
            String expectedDiscount = promo.get("ExpectedDiscount");
            String productName = promo.get("ProductName");
            String label = promo.get("Label");
            String cartThresholdAmount = promo.get("CartThresholdAmount");
            String checkoutThresholdAmount = promo.get("CheckoutThresholdAmount");
            String orderDetailsThresholdAmount = promo.get("OrderDetailsThresholdAmount");
            String limitPerTransaction = promo.get("LimitPerTransaction");
            double limit = (limitPerTransaction != null && !limitPerTransaction.isEmpty()) ? Double.parseDouble(limitPerTransaction) : 0;
            String qtyString = promo.get("Quantity");
            int qty = (qtyString != null && !qtyString.isEmpty()) ? Integer.parseInt(qtyString) : 0;
            String productName2 = promo.get("ProductName2");
            String promotion = promo.get("Promotion");
            String expectedTotalAmount = promo.get("ExpectedTotalAmount");
            String discountField = promo.get("DiscountField");
            String orderType = promo.get("OrderType");
            //String priceLimit=promo.get("PriceLimit");
            //int qty = Integer.parseInt(promo.get("Quantity"));
            String offeredProductName=promo.get("ProductName");
            String originalAmountProduct=null;
            switch (page.toLowerCase()) {
                case "cart":
                    ph.validatePromotionCart(promoType, promoCode, expectedDiscount, productName, label, qty, cartThresholdAmount,limit, promotion, expectedTotalAmount, discountField,offeredProductName, isOfferedProduct,originalAmountProduct);
                    break;
                case "checkout":
                    ph.validatePromotionCheckout(promoType, promoCode, expectedDiscount, productName, label, qty,cartThresholdAmount,limit,checkoutThresholdAmount, promotion, expectedTotalAmount, discountField,orderType,offeredProductName,isOfferedProduct,originalAmountProduct);
                    break;
                case "order details":
                    String orderStatus = promo.get("OrderStatus");
                    ph.validatePromotionOrderDetails(promoType, promoCode, expectedDiscount, productName, label, qty,cartThresholdAmount,orderStatus,limit, orderDetailsThresholdAmount,productName2, promotion, expectedTotalAmount, discountField,orderType,offeredProductName,isOfferedProduct,originalAmountProduct);                    break;
                default:
                    Assert.assertFalse(false);
                    break;
            }

        }

    }

    @And("user click on {string}")
    public void useClickOn(String text) {
        ca.clickOn(text);
    }

    @And("user click on close cart screen button")
    public void userClickOnCloseCartScreenButton() {
        cartPage.closeCartScreen();
    }

    @Then("user validate {string} should not be applied for {string} on {string} screen")
    public void useValidateShouldNotBeApplied(String promo, String productName, String page) throws InterruptedException {
        ph.ValidatePromoShouldNotBeApplied(promo,productName,page);
    }

    @And("user click on back button on convenience category screen")
    public void userClickOnBackButtonOnConvenienceCategoryScreen() {
        conviniencePage.clickOnBackButton();
    }
    
    @And("user enter Promo Code {string}")
    public void enterPromoCode(String promoCode) {
    	ph.applyPromoCode(promoCode);
    }

    @Then("user validate {string} level discount {double} off")
    public void userValidateLevelDiscountOff(String promoLevel, double orderDiscount) {
        ph.promoLevelDiscount(orderDiscount);
    }

    @Then("user validate national level discount {int}% off")
    public void userValidateNationalLevelDiscountOff(double orderDiscount) throws InterruptedException {
        ph.nationalLevelDiscount(orderDiscount);
    }

    @Then("user click on remove button")
    public void removepromo(){
        ph.removepromo();
    }

    @And("user click on Promo Code Applied!")
    public void promocodeapplied(){
        ph.promocodeapplied();
    }


    @Then("user selecting products >=${int}")
    public void userSelectingProducts$(int arg0) {
        
    }

    @Then("the user validate products price should more than >${int}")
    public void theUserValidateProductsPriceShouldMoreThan$(int arg0) {
    }


    @Then("the following promotions should be validated using data from excel")
    public void theFollowingPromotionsShouldBeValidatedUsingDataFromExcel(DataTable dataTable) throws InterruptedException {
        List<String> products= ScenarioContext.getProducts();
        List<String> labels= ScenarioContext.getLabel();
        List<String> limits= ScenarioContext.getLimits();
        List<String> offeredProducts =ScenarioContext.getOfferedProducts();
        List<String> ExpectedDiscounts =ScenarioContext.getDiscounts();
        List<String> cartThresholdAmounts =ScenarioContext.getCarthThresolds();
        List<String> originalAmounts =ScenarioContext.getOriginalPrices();

        List<Map<String, String>> promos = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> promo : promos) {
            boolean isOfferedProduct=true;
            String promoType = promo.get("PromotionType").trim();
            String page = promo.get("Page").trim();
            String promoCode = promo.get("PromoCode");
            String excelDiscount=ExpectedDiscounts.get(0).trim();

            String expectedDiscount = excelDiscount == null ? null :excelDiscount.length() == 2 ? excelDiscount : (excelDiscount.length() > 2 ? new java.text.DecimalFormat("0.00").format(Double.parseDouble(excelDiscount) / 100): excelDiscount);
           System.out.println("ExpectedDiscount is " +expectedDiscount);

            String productName = products.get(0);
            String offeredProductName = offeredProducts.get(0);
            String label = labels.get(0);
            String excelCartThresholdAmount=cartThresholdAmounts.get(0);
            String cartThresholdAmount = (excelCartThresholdAmount != null && excelCartThresholdAmount.length() >= 2)
                            ? new java.text.DecimalFormat("0.00").format(Double.parseDouble(excelCartThresholdAmount) / 100)
                            : null;

            String checkoutThresholdAmount = promo.get("CheckoutThresholdAmount");
            String orderDetailsThresholdAmount = promo.get("OrderDetailsThresholdAmount");
            String limitPerTransaction = limits.get(0);
            double limit = (limitPerTransaction != null && !limitPerTransaction.isEmpty()) ? Double.parseDouble(limitPerTransaction) : 1;
            String qtyString = promo.get("Quantity");
            int qty = (qtyString != null && !qtyString.isEmpty()) ? Integer.parseInt(qtyString) : 0;
            String productName2 = products.get(1);
            String promotion = labels.get(0);
            String exceldiscountField=ExpectedDiscounts.get(0).trim();

            String discountField = exceldiscountField == null ? null :exceldiscountField.length() == 2 ? exceldiscountField : (exceldiscountField.length() > 2 ? new java.text.DecimalFormat("0.00").format(Double.parseDouble(exceldiscountField) / 100): exceldiscountField);
            double discount = (expectedDiscount != null && !expectedDiscount.isEmpty()) ? Double.parseDouble(expectedDiscount) : 0.0;
            int quantity = (qtyString != null && !qtyString.isEmpty()) ? Integer.parseInt(qtyString) : 0;
            double totalAmount = discount * quantity;
            String expectedTotalAmount = new java.text.DecimalFormat("0.00").format(totalAmount);
            String orderType = promo.get("OrderType");
            String excelOriginalAmount= originalAmounts.get(0).trim();
            String originalAmount = excelOriginalAmount.equalsIgnoreCase("N/A") ? null :excelOriginalAmount.length() == 2 ? excelOriginalAmount : (excelOriginalAmount.length() > 2 ? new java.text.DecimalFormat("0.00").format(Double.parseDouble(excelOriginalAmount) / 100): excelOriginalAmount);

            //String priceLimit=promo.get("PriceLimit");
            //int qty = Integer.parseInt(promo.get("Quantity"));
            switch (page.toLowerCase()) {
                case "cart":
                    ph.validatePromotionCart(promoType, promoCode, expectedDiscount, productName, label, qty, cartThresholdAmount,limit, promotion, expectedTotalAmount, discountField,offeredProductName,isOfferedProduct,originalAmount);
                    break;
                case "checkout":
                    ph.validatePromotionCheckout(promoType, promoCode, expectedDiscount, productName, label, qty,cartThresholdAmount,limit,checkoutThresholdAmount, promotion, expectedTotalAmount, discountField,orderType,offeredProductName,isOfferedProduct,originalAmount);
                    break;
                case "order details":
                    String orderStatus = promo.get("OrderStatus");
                    ph.validatePromotionOrderDetails(promoType, promoCode, expectedDiscount, productName, label, qty,cartThresholdAmount,orderStatus,limit, orderDetailsThresholdAmount,productName2, promotion, expectedTotalAmount, discountField,orderType,offeredProductName,isOfferedProduct,originalAmount);                    break;
                default:
                    Assert.assertFalse(false);
                    break;
            }

        }

    }

    @And("user validate {string} in product list page for {string} is visible")
    public void userValidateForIsVisible(String promobel, String productname) {
       ph.validateLabelForPromotionalProduct(promobel,productname);

    }

    @And("user verifies {string} {string} is not applied in cart")
    public void userVerifiesIsNotAppliedCart(String product, String label) {
        ph.validatePromotionNotAppliedCart(product, label);
    }

    @And("user verify promo label {string} and price {string} for {string} product after promo applied")
    public void validatePromoLabelAndPromoPriceOnCartScreen(String promoCodeLabel, String productPrice , String productName) {
        ph.validatePromoLabelAndPromoPriceOnCartScreen(promoCodeLabel, productPrice,productName );
    }

    @And("verify the length of the promo of {string}")
    public void verifyTheLengthOfThePromo(String item) {
        ph.verifyLengthOfThePromo(item);
    }
}