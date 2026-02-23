package stepDefinitions.android;

import config.Configuration;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pageObjects.HomePage;
import pageObjects.PageManager;
import pageObjects.ProductDetailsPage;
import pageObjects.ProductListPage;

import java.util.List;

import static utils.WaitUtils.waitForSeconds;

public class ProductDetailPageStepDef {
    PageManager pages = PageManager.getInstance();
    HomePage homePage = pages.getHomePage();
    ProductDetailsPage pdp = pages.getProductDetailsPage();
    ProductListPage plp = pages.getProductListPage();
    private static Configuration config;
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    String nextFlavor;
    String nextSize;


    @And("the user the adds products {int} from PDP page")
    public void theUserTheAddProductFromPDP(int productNum) {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            for (int i = 1; i < productNum + 2; i += 2) {
                plp.goToPDPByIndex(i);
                waitForSeconds(5);
                pdp.addProductsPDP();
            }
        }
        else
        {
            for (int i = 1; i <= productNum; i++) {
                plp.goToPDPByIndex(i);
                waitForSeconds(5);
                pdp.addProductsPDP();
            }
        }
    }

    @And("the user add product to cart")
    public void theUserAddProductToCart() {
        pdp.addProductsPDP();
    }

    @And("the user selects creamer type {string}")
    public void theUserSelectsCreamerType(String creamerType) throws InterruptedException {
        pdp.tapOnCreamer(creamerType);
    }

    @And("the quantity of creamers {int}")
    public void theQuantityOfCreamers(int quantity) {
        pdp.selectQuantityForModifiers(quantity);
    }

    @And("the user selects sweetner type {string}")
    public void theUserSelectsSweetnerType(String sweetner) throws InterruptedException {
        pdp.tapOnSweetner(sweetner);
    }

    @And("the user selects modifier type {string}")
    public void theUserSelectsModifierType(String modifier)
    {
        pdp.tapOnModifier(modifier);
    }
    @And("the quantity of modifier {int}")
    public void theQuantityOfModifier(int quantity) {
        pdp.selectQuantityForModifiers(quantity);

    }

    @And("the user taps on add to cart on PDP")
    public void theUserTapsOnAddToCartOnPDP() {
        pdp.tapOnAddtoCart();
    }

    @And("user selected a size {string} {string} flavor")
    public void userSelectedASizeFlavor(String size , String flavor) throws InterruptedException {
    	   pdp.tapOnFlavor(flavor);
    	   pdp.tapOnSize(size);
    
    }

//1842
@And("the quantity of modifier {int} for selected modifier {string}")
public void theQuantityOfModifierForSelectedModifier(int quantity, String modifier) {
    pdp.updateQuantityOfModifier(quantity,modifier);
}


    @And("the quantity of sweetner {int}")
    public void theQuantityOfSweetner(int quantity) {
        pdp.selectQuantityForModifiers(quantity);

    }

    @And("the user adds {int} product to cart")
    public void theUserAddsProductToCart(int count) {
        pdp.increaseProductQuantity(count);
    }


    @And("user selected a {string} of user choice")
    public void userSelectOneOfAvailableFlavours(String flavor) throws InterruptedException {
        pdp.tapOnFlavor(flavor);
    }

    @And("user validates PDP navigation from cart")
    public void user_validates_PDP_navigation_from_cart() {
        pdp.CartPagePDPValidation();


    }


    @And("user validates details in selected product pdp page")
    public void userValidatesDetailsInSelectedProductPdpPage() {
        pdp.pdpvalidation();
    }

    @Then("verify snap tag is not there")
    public void verifySnapTagIsNotThere() {
        pdp.verifySnapTagIsNotPresent();
    }


    @And("user validates qty details in selected product pdp page")
    public void userValidatesQtyDetailsInSelectedProductPdpPage() {
        pdp.pdpQtyValidation();
    }

    @And("user adds {int} item from below mentioned {string}")
    public void userAddsItemFromBelowMentioned(int count, io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
        List<String> categories = dataTable.asList();

        for (String category : categories) {
            homePage.tapOnCategoryByAnyName(category);
            waitForSeconds(2); // wait for UI to load
            plp.goToPDPByIndex(count);
            waitForSeconds(2);
            pdp.addProductsPDP();
            homePage.backtohome();
            waitForSeconds(2);  // Optional: wait for home page to load before next iteration
        }
    }

    @Then("user verify the alcohol restricted tag on product title")
    public void userVerifyTheAlcoholRestrictedTagOnProductTitle() {
        pdp.verifyAlcoholRestrictedTag();
    }

    @And("verify the alcohol restricted info from PDP page")
    public void verifyTheAlcoholRestrictedInfoFromPDPPage() {
        pdp.verifyAlcoholRestrictedPDPPage();
    }

    @And("user verify PDP page for canada")
    public void userVerifyPDPPageForCanada() {
        pdp.verifyPdpPageCanada();
    }

    @And("user verify the PDP page for PDI stores")
    public void userVerifyThePDPPageForPDIStores() {
        pdp.verifyPdpPageForPDIStores();
    }

    @Then("user select product from PDP page")
    public void userSelectProductFromPDPPage() {
        pdp.selectFirstProductPDP();
    }

    @Then("the user gets the product promo details from DB and verifies in app for store {string}")
    public void userUserGetsTheProductPromoDetailsFromDBAndVerifiesInApp(String store) {
        pdp.getsTheProductPromoDetailsFromDBAndVerifiesInApp(store);
    }

    @Then("the user validates product list page for a label {string}")
    public void userValidatesPLPForALabel(String label) {
        pdp.validatesPLPForALabel(label);
    }

    @Then("the user validates product detail page for a label {string} {string}")
    public void userOpenAProductFromPLPAndValidatesLabelInPDP(String label1, String label2) {
        pdp.openAProductFromPLPAndValidatesLabelInPDP(label1, label2);
    }

    @Then("the user verifies promo details on PLP and PDP")
    public void userVerifiesPromoDetailsOnPLPAndPDP() {
        pdp.verifyPromoDetailsOnPLPAndPDP();
    }

    @Then("user update the item quantity to {int}")
    public void userUpdateTheItemQuantityTo(int itemQty) {
        pdp.increaseItemQtyPDPpage(itemQty);
    }

    @Then("user taps on update cart in PDP page")
    public void userTapsOnUpdateCartInPDPPage() {
        pdp.tapOnUpdateCart();
    }

    @And("user verify PDP of the out of stock items Page")
    public void userVerifyPDPOfTheOutOfStockItemsPage() {
        pdp.verifyPDPOutOfStockItemsPage();
    }


//  This function navigates to PDP page when plus button is not available for products
    @And("the user navigates to PDP page for {int} product")
    public void theUserNavigateToPDPPage(int productNum) {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            for (int i = 1; i < productNum + 2; i += 2) {
                plp.goToPDPByIndexWhenPlusButtonNotAvailable(i);
                waitForSeconds(5);
            }
        }
        else
        {
            for (int i = 1; i <= productNum; i++) {
                plp.goToPDPByIndexWhenPlusButtonNotAvailable(i);
                waitForSeconds(5);
            }
        }
    }

    @And("verify Add to Cart button is not available to proceed with checkout")
    public void verifyAddToCartButtonIsNotAvailableToProceedWithCheckout() {
        pdp.verifyAddToCartButtonIsNotAvailable();
    }

    @And("the user verifies promo details on PDP")
    public void theUserVerifiesPromoDetailsOnPDP() {
        pdp.verifyPromoDetailsOnPDP();
    }

    @And("user verify nutrition information and Ingredients on pdp page")
    public void userVerifyNutritionInformationAndIngredientsOnPdpPage() throws InterruptedException {
        pdp.verifyNutritionInformationAndIngredientsOnPdpPage();
    }

    @And("user clicks on the nutrition information chevron and details displayed")
    public void userClicksOnTheNutritionInformationChevron() {
        pdp.clickOnNutritionInformationAndVerifyDetailsIsDisplayed();
    }

    @And("user clicks on the ingredients chevron and details displayed")
    public void userClicksOnTheIngredientsChevronAndDetailsDisplayed() throws InterruptedException {
        pdp.clickOnIngredientsAndVerifyDetailsIsDisplayed();
    }

    @And("user validates update item buttons and quantity is displayed on the pdp page")
    public void userValidatesUpdateItemButtonsAndQuantityIsDisplayedOnThePdpPage() {
        pdp.verifyUpdateItemButtonsAndQuantityIsDisplayedOnThePdpPage();
    }

    @And("user verifies promo details of {string}")
    public void userVerifiesPromoDetailsOf(String item) {
        pdp.verifyPromoDetails(item);
    }

    @And("user verify PDP of the out of stock item")
    public void userVerifyPDPOfTheOutOfStockItem() {
        pdp.verifyOutOfStockItemPDP();
    }
}

