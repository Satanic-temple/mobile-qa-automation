package stepDefinitions.android;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import pageObjects.CarWashPage;
import pageObjects.FuelPage;
import pageObjects.PageManager;

import java.io.IOException;

public class CarWashStepDef {

    PageManager pages = PageManager.getInstance();
    CarWashPage carWashPage = pages.getCarWashPage();

    public CarWashStepDef() throws IOException {

    }

    @Then("user verify car wash on boarding action sheet")
    public void verifyCarWashOnboardingActionSheet(){
        CarWashPage carWashPage = new CarWashPage();
        carWashPage.verifyCarWashOnboardingActionSheet();
    }

    @Then("the user verify car wash package data")
    public void verifyCarWashPackageData(){
        CarWashPage carWashPage = new CarWashPage();
        carWashPage.verifyCarWashPackageData();
    }
}
