package stepDefinitions.android;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.*;
import utils.Reporter;
import utils.ScenarioContext;

import java.util.List;

public class SRPStepDef {
    PageManager pages = PageManager.getInstance();
    HomePage homePage = pages.getHomePage();
    SearchResultPage searchResultPage  = pages.getSearchResultPage();
    ProductListPage plp = pages.getProductListPage();
    ProductDetailsPage pdp = pages.getProductDetailsPage();


    @And("the user add product after viewing")
    public void theUserAddProductAfterViewing(){
        searchResultPage.SRP_viewProduct_addProduct();
    }
    
    @And("User search for {string} by using search type {string}")
    public void searchProductByKyewordPopularRecent(String item , String searchType){
        searchResultPage.searchProductByKeywordRecentPopular(item , searchType);
    }
    
    @And("User add product from product list page")
    public void theUserAddProductformPLP(){
        searchResultPage.addproductFromProductListPage();
    }

    @And("user close search view")
    public void userCloseSearchView() {
        searchResultPage.closeSearch();
    }

    @And("user close search view if present")
    public void userCloseSearchViewIfPresent() {
        searchResultPage.closeSearchIfPresent();
    }

    @And("the user search for {string} by using search type {string}")
    public void theUserSearchForByUsingSearchType(String item , String searchType) {
        searchResultPage.theUsersearchProductByKeyword(item , searchType);
    }

    @And("User search for product and add it to cart")
    public void userSearchForProduct() throws InterruptedException {
        List<String> products= ScenarioContext.getProducts();
        Reporter.writeLog("Product added "+products.get(0));
        searchResultPage.searchProduct(products.get(0));
        plp.goToPDPByName(products.get(0));
        pdp.tapOnAddtoCart();
        Reporter.writeLog(" product Added :"+products.get(0));
    }

    @And("click on back button from SRP")
    public void clickOnBackButtonFromSRP() {
        searchResultPage.clickBack();
    }

    @And("click on back button from SRP \\(ios only)")
    public void clickOnBackButtonFromSRPIosOnly() {
    searchResultPage.clickBackIos();

    }

    @Then("user verifies {string} is present in the popular search list")
    public void verifyKeywordIsPresentInPopularSearchList(String item) {
        searchResultPage.verifyKeywordIsPresentInPopularSearchList(item);
    }

    @And("user validates popular search is not visible")
    public void userValidatesPopularSearchIsNotVisible() {
        searchResultPage.popularSearchNotVisible();
    }

    @And("user validates recent search is visible")
    public void userValidatesRecentSearchIsVisible() {
        searchResultPage.recentSearchIsVisible();
    }

    @Then("user validates recent search is not visible")
    public void validateRecentSearchIsNotVisible() {
        searchResultPage.recentSearchIsNotVisible();
    }

    @Then("user verifies {string} is present in the recent search list")
    public void verifyKeywordIsPresentInRecentSearchList(String item) {
        searchResultPage.verifyKeywordIsPresentInRecentSearchList(item);
    }

    @Then("user verifies {string} is not present in the recent search list")
    public void verifyKeywordIsNotPresentInRecentSearchList(String item) {
        searchResultPage.verifyKeywordIsNotPresentInRecentSearchList(item);
    }

    @When("user verifies Popular Search with API {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
    public void userVerifiesPopularSearch(String mobileNum, String userToken, String lat, String lon, String storeCategory, String verticalId, String storeId, String state, String city, String country) throws Exception {
        searchResultPage.searchPopularProductsAPI(mobileNum, userToken, lat, lon, storeCategory, verticalId, storeId, state, city, country);
    }

    @Then("user verifies {string} is present in the {int} index of the PLP search list")
    public void verifyItemIsPresentInPLPSearchList(String item, int index) {
        searchResultPage.verifyItemIsPresentInPLPSearchList(item, index);
    }

    @Then("user verifies {string} is present above the {string} of the PLP search product results")
    public void verifyItemRankingOverTheOther(String item1, String item2) {
        searchResultPage.verifyItemRankingOverTheOther(item1, item2);
    }

    @And("user verifies dynamic search terms from API {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
    public void userVerifiesDynamicSearchTermsFromAPI(String mobileNum, String userToken, String lat, String lon, String storeCategory, String verticalId, String storeId, String state, String city, String country) throws Exception {
        searchResultPage.userVerifiesDynamicTermsFromAPI(mobileNum, userToken,lat, lon, storeCategory, verticalId, storeId, state, city, country);
    }
}