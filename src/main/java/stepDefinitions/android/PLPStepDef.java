package stepDefinitions.android;

import base.CommonActions;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebElement;
import pageObjects.PageManager;
import pageObjects.ProductDetailsPage;
import pageObjects.ProductListPage;
import utils.Reporter;
import utils.RunTimeData;
import utils.ScenarioContext;
import utils.WaitUtils;

import java.util.List;


public class PLPStepDef {

    PageManager pages = PageManager.getInstance();
    ProductDetailsPage pdp = pages.getProductDetailsPage();
    ProductListPage plp = pages.getProductListPage();


    @And("the user the add {int} product from PLP")
    public void theUserTheAddProductFromPLP(int productNum) {
//        List<String> productNames= plp.getProductNames(productNum);
//        RunTimeData.setData("PRODUCT_NAMES",productNames);
//
//        List<String> productPrices= plp.getProductPrices(productNum);
//        RunTimeData.setData("PRODUCT_PRICES",productPrices);
//        for(int i=0;i<productNames.size();i++){
//            Reporter.writeLog("Selected product: "+ productNames.get(i) +"\n product price: "+ productPrices.get(i));
//        }
        plp.addMultipleProducts(productNum);
    }

    @And("the user add {int} {string} products from product list page")
    public void theUserAddMultipleProductFromPLP(int count, String product) throws InterruptedException {
        plp.theUserAddMultipleProductFromPLP(count, product);
    }

    @And("the user add {int} {string} products from product detail page")
    public void theUserAddMultipleProductFromPDP(int count, String product) throws InterruptedException {
        pdp.theUserAddMultipleProductFromPDP(count, product);
    }

    @And("the user go back to previous page")
    public void theUserGoBackToPreviousPage() {
        plp.goBack();
    }

    @And("the user go to product {int}")
    public void theUserGoToProduct(int index) {
        plp.goToPDPByIndex(index);
    }

    @And("the user go to product {string}")
    public void theUserGoToProduct(String prodName) throws InterruptedException {
        plp.goToPDPByName(prodName);
    }

    @And("the user taps on specific product by name {string}")
    public void theUserTapsOnSpecificProductByName(String productName) throws InterruptedException {
        plp.goToPDPByName(productName);
    }

    @Then("user check if promo label {string} present for {string} product")
    public void userCheckIfPromoLabelPresentForProduct(String label, String prodName) {
        plp.checkPromoLabel(label,prodName);
    }

    @And("the user add {int} {string} products from product list page by search")
    public void theUserAddProductsFromProductListPageBySearch(int count, String product) {
        plp.theUserAddMultipleProductFromPLPExtra(count, product);
    }

    @And("user add any product that user wants")
    public void userAddAnyProductThatUserWants() {
        plp.addAnyProductUserWants();
    }

    @And("user navigates back to selected restaurant page to proceed further")
    public void userNavigatesBackToSelectedRestaurantPageToProceedFurther() {
        plp.navigateToRestaurantPageFromPLP();
    }

    @And("the user add {int} {string} products restaurants product list page after searching item type")
    public void theUserAddProductsRestaurantsProductListPageAfterSearchingItemType(int noofItems, String restProdName) throws InterruptedException {
        plp.addRestaurantProductsRestAfterSearch(noofItems,restProdName);
    }

    @And("the user taps on specific product by name and add products {int}")
    public void theUserTapsOnSpecificProductByName(int noOfproducts) throws InterruptedException {
        for(int i=0;i<noOfproducts;i++) {
            List<String> products = ScenarioContext.getProducts();
            plp.goToPDPByName(products.get(i));
            pdp.addProductsPDP();
            for (int j = 0; j < 5; j++) {
                pdp.scrollUp();
            }
        }
    }
    @And("the user taps on specific product by name")
    public void theUserTapsOnSpecificProductByName() throws InterruptedException {
        List<String> products= ScenarioContext.getProducts();
        plp.goToPDPByName(products.get(0));
    }

    @Then("click on back button from category {string}")
    public void clickOnBackButtonFromCategory(String categoryName) {
        plp.clickOnBackButtonFromCategory(categoryName);
    }

    @Then("user click on cancel button from search bar")
    public void userClickOnCancelButtonFromSearchBar() {
        plp.cancelSearchBar();
    }

    @And("the user the add {int} product from PLP of seven eleven after restaurant for bundle")
    public void theUserTheAddProductFromPLPOfSevenElevenAfterRestaurantForBundle(int productNum) {
        List<String> productNames= plp.getProductNames(productNum);
        RunTimeData.setData("PRODUCT_NAMES",productNames);

        List<String> productPrices= plp.getProductPrices(productNum);
        RunTimeData.setData("PRODUCT_PRICES",productPrices);
        for(int i=0;i<productNames.size();i++){
            Reporter.writeLog("Selected product: "+ productNames.get(i) +"\n product price: "+ productPrices.get(i));
        }
        plp.addMultipleProductsForBundle(productNum);
    }

    @Then("user click on cancel button from restaurant search bar")
    public void userClickOnCancelButtonFromRestaurantSearchBar() {
        plp.cancelRestaurantSearchBar();
    }

    @Then("click on back button from PLP category {string}")
    public void clickOnBackButtonFromPLPCategory(String categoryName) {
        plp.clickOnBackButtonFromPLPCat(categoryName);
    }

    @And("user gets unavailable item name")
    public void getUnavailableItemName() {
        plp.unavailableItemName();
    }

    @Then("user scroll to the bottom of page")
    public void userScrollToBottomOfPage() {
        plp.scrollToBottomOfPage();
    }

    @And("the user the add {int} discounted product from PLP")
    public void theUserTheAddDiscountedProductFromPLP(int productNum) {
        List<String> productNames= plp.getProductNames(productNum);
        RunTimeData.setData("PRODUCT_NAMES",productNames);

        List<String> productPrices= plp.getProductPrices(productNum);
        RunTimeData.setData("PRODUCT_PRICES",productPrices);
        for(int i=0;i<productNames.size();i++){
            Reporter.writeLog("Selected product: "+ productNames.get(i) +"\n product price: "+ productPrices.get(i));
        }
        plp.theUserTheAddDiscountedProductFromPLP(productNum);
    }

    @And("the user the add {int} product from PLP for GP")
    public void theUserTheAddProductFromPLPForGP(int num) {
        plp.addMultipleProductsForGP(num);
    }

    @And("the user add product by name {string}")
    public void theUserAddProductByName(String productName) throws InterruptedException {
        plp.addProductFromPDP(productName);
    }
}
