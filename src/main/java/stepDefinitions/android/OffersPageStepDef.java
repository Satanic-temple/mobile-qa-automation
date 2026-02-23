package stepDefinitions.android;

import io.cucumber.java.en.And;
import pageObjects.OffersPage;
import pageObjects.PageManager;

public class OffersPageStepDef {
    PageManager pages = PageManager.getInstance();
    OffersPage offersPage = pages.getOffersPage();
	 
	    @And("User adds products from offers page")
	    public void theUserAddProductAfterViewing(){
	    	offersPage.addProductsFromOffers();
	    }

}
