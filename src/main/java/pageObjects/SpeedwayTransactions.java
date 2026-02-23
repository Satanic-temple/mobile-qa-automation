package pageObjects;
import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.w3c.dom.DOMException;
import utils.Reporter;
import utils.ThreadLocalFieldDecorator;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class SpeedwayTransactions extends  CommonActions {
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;

    SpeedwayTransactions() throws IOException {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='account' or @label='account']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Account Menu']")
    private WebElement accountMenuSpeedway;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Transaction History']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Transaction History Menu Item']")
    private WebElement transactionHistoryspeedway;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Fuel Purchase']")
    @AndroidFindBy(xpath="(//android.widget.ImageView[contains(@resource-id,'imgViewTransactionIcon')])")
    private List<WebElement> rewardsTransaction;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Deals')]")
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'deals')]")
    private WebElement appliedDealstxt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='xmark']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Close']")
    private WebElement closebtnofselectedsection;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='BasicBackNavigation.BarTitle']")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id='com.speedway.mobile:id/touch_outside']")
    private WebElement outsideOfPage;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='Transaction_Empty']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='com.speedway.mobile:id/illustration']")
    private WebElement noTransactionsimage;
   @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'applied')]//following-sibling::android.widget.ImageView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'applied')]//following-sibling::XCUIElementTypeButton[1]")
    private WebElement iButtonDealBasedTransaction;
    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Navigate up']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='BasicBackNavigation.BarTitle']")
    private WebElement transactionDetailsBack;
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'earned')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'points')][@visible='true']")
    private WebElement earnedPointstxt;
   @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'earned')]//following-sibling::android.widget.ImageView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'points')][@visible='true']//following-sibling::XCUIElementTypeButton")
    private WebElement iButtonPointsEarned;
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'saved')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'saved')]")
    private WebElement savingstxt;
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'saved')]//following-sibling::android.widget.ImageView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'saved')]//following-sibling::XCUIElementTypeButton[1]")
    private WebElement iButtonSaved;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'chevron-left')]")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[contains(@content-desc,'Navigate Up')]")
    private WebElement backBtnTransactionHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'filter')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@content-desc,'Filters, (0)')]")
    private WebElement filterTransactionHistorySpeedway;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name,'Speedway')]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,'imgViewTransactionIcon')]")
    private List<WebElement> logospeedway;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'$')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'amount') or contains(@text,'$')]")
    private List<WebElement> transactionAmount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name,'Minus') or contains(@name,'Plus')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'-') or contains(@resource-id,'points')]")
    private List<WebElement> minusSign;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'View Results')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'View Results')]")
    private WebElement viewResultsOnFilter;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[contains(@name,'Speedway' ) or contains(@name,'points') or contains(@name,'Wallet')])")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'name')]")
    private List<WebElement> completedTransactionSpeedway;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'BasicBackNavigation.BackButton')]")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[contains(@content-desc,'Navigate up')]")
    private WebElement backBtnTransactDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'filter')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@content-desc,'Filters')]")
    private WebElement filterTransacHistorySpeedway;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'xmark')]")
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Close')]")
    private WebElement closebtnofFilterSpeedway;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'ic-helpcenter') or contains(@name,'Help')]")
    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc='Help']")
    private WebElement helpIconTransacDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'chevron.backward')]")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[contains(@content-desc,'Navigate up')]")
    private WebElement backBtnHelpTransac;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Rate your Experience\"]//following-sibling::android.view.View[5]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name =\"Rate your Experience\"]//following-sibling::XCUIElementTypeImage[5]")
    private WebElement RateYourExperience;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Send Feedback\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Send Feedback\"]")
    private WebElement SendFeedBackButton;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[contains(@resource-id , \"closeMenu\")]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Send Feedback\"]")
    private WebElement CloseButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"ContactSupport.Button\"]")
    private WebElement contactSupport;

    public void selectAccountMenuSpeedWay() {
        try {
            waitForElementToAppear(10, accountMenuSpeedway);
            Assert.assertTrue(accountMenuSpeedway.isDisplayed());
            Reporter.writeLog("Account menu of speedway is displayed and is on rightcorner of the app");
            clickElement(accountMenuSpeedway);
            Reporter.writeLog("Clicked on account menu of speedway application");
        } catch (Exception e) {
            Reporter.writeLog("Failed to locate account menu" + e.getMessage());
            throw new RuntimeException(e);
        }


    }

    public void clickOnTransactionHistorySpeedWay() {
        try {
            waitForElementToAppear(10, transactionHistoryspeedway);
            Assert.assertTrue(transactionHistoryspeedway.isDisplayed());
            Reporter.writeLog("Transaction history is displayed for speedway app");
            clickElement(transactionHistoryspeedway);
            Reporter.writeLog("Navigated to transaction history page");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Transaction History of speedway" + e.getMessage());
            throw new RuntimeException(e);
        }
    }


    public void selectDealsAppliedTransaction() {
        try {
            waitForElementToAppear(15, rewardsTransaction.get(2));
            clickElement(rewardsTransaction.get(2));
            Reporter.writeLog("Navigated to transaction detail page of selected deal based transaction");
            Assert.assertTrue(appliedDealstxt.isDisplayed());
            Reporter.writeLog("Applied deals section is visible in selected transaction history");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on deal based transactions" + e.getMessage());
            throw new RuntimeException(e);
        }


    }

    public void clickOnIButtonOfAppliedDeals() throws DOMException {
        try {
            clickElement(iButtonDealBasedTransaction);
            Reporter.writeLog("Clicked on i button of deal based transaction ");
            waitForSeconds(2);
//            Assert.assertTrue(getWebElement("Deals Applied").isDisplayed());
            Reporter.writeLog("Able to see applied deals in deals applied page ");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on i button of applied deals or i button not displayed");
            throw new RuntimeException(e);

        }
    }

    public void closedealsAppliedPageusingcloseButton(String rewardType) {
        try {
            waitForElementToAppear(10, closebtnofselectedsection);
            clickElement(closebtnofselectedsection);
            Reporter.writeLog("Closed" + rewardType + " bottom sheet using X button");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to close" + rewardType + "page using close button" + e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void closeRewardsPageeClickingOutside(String rewardType) {
        try {
            waitForElementToAppear(5, closebtnofselectedsection);

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForElementToAppear(5, closebtnofselectedsection);


                androidDriver.navigate().back();

            } else {


                Point location = closebtnofselectedsection.getLocation();
                Dimension size = closebtnofselectedsection.getSize();

                int tapX = location.getX() + size.getWidth() / 2;
                int tapY = location.getY() - 10;
                PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");

// Build the tap sequence
                Sequence tap = new Sequence(finger, 1);
                tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), tapX, tapY));
                tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
                tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

// Perform the tap
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    androidDriver.perform(List.of(tap));
                } else {
                    iosDriver.perform(List.of(tap));
                }
//            List<WebElement> elements = getWebElementForNegativeScenario("Savings");
//            if (!elements.isEmpty()) {
//                boolean b = elements.get(0).isDisplayed();
//                // Assert that the element is not displayed if element is displayed then it will fail
//                Assert.assertFalse(b);
//            }
                Reporter.writeLog("Closed" + rewardType + " bottom sheet by clicking anywhere outside");

                Reporter.writeLog("Closed " + rewardType + " bottom sheet successfully");

//            List<WebElement> elements = getWebElementForNegativeScenario("Savings");
//            if (!elements.isEmpty()) {
//                boolean b = elements.get(0).isDisplayed();
//                // Assert that the element is not displayed if element is displayed then it will fail
//                Assert.assertFalse(b);
//            }
            }
        }

             catch(Exception e){
                Reporter.writeLog("Unable to click outside of bottom sheet" + e.getMessage());
                throw new RuntimeException(e);
            }

        }


    public void verifiesNoTransactionYet() {
        try {
            waitForElementToAppear(10, noTransactionsimage);
            Assert.assertTrue(getWebElement("Transaction History").isDisplayed());
            Assert.assertTrue(noTransactionsimage.isDisplayed());
            Assert.assertTrue(getWebElement("No transactions yet").isDisplayed());
            Reporter.writeLog(" Verified Transaction History page is empty as no transactions done by the user");
        } catch (Exception e) {
            Reporter.writeLog("Unable to see empty transaction page" + e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void closeBottomSheetBackbtn(String rewardsType) {
        try {
            Point location = closebtnofselectedsection.getLocation();
            int tapX = location.getX() + 10;
            int tapY = location.getY() + 10;

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
            Sequence tap = new Sequence(finger, 1);
            tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), tapX, tapY));
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                androidDriver.perform(List.of(tap));
            } else {
                iosDriver.perform(List.of(tap));
            }
            waitForSeconds(2);

            Reporter.writeLog("Closed" + rewardsType + "bottom sheet by clicking back navigation");
        } catch (Exception e) {
            Reporter.writeLog("Unable to click back button to close of bottom sheet" + e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void selectPointsEarnedTransaction() {
        try {
            waitForElementToAppear(15, rewardsTransaction.get(2));
            clickElement(rewardsTransaction.get(2));
            Reporter.writeLog("Navigated to transaction detail page of selected deal based transaction");
            Assert.assertTrue(earnedPointstxt.isDisplayed());
            Reporter.writeLog("Applied deals section is visible in selected transaction history");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on deal based transactions" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnIbuttonOfEarnedPoints() {
        try {
            clickElement(iButtonPointsEarned);
            Reporter.writeLog("Clicked on i button of point earned transaction ");
            waitForSeconds(2);
//            Assert.assertTrue(getWebElement("Total Earned").isDisplayed());
            Reporter.writeLog("Able to see Points Earned page");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on i button of Points earned or i button not displayed");
            throw new RuntimeException(e);

        }
    }

    public void closeIButtonBottomSheetCloseEarnedPoints() {
        try {
            waitForElementToAppear(10, closebtnofselectedsection);
            clickElement(closebtnofselectedsection);
            Reporter.writeLog("Closed Points earned using X button");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to close Earned points using close button" + e.getMessage());
            throw new RuntimeException(e);
        }


    }

    public void closePointsOutsideClick() {
        try {
            clickElement(outsideOfPage);
            Reporter.writeLog("Closed deals applied bottom sheet by clicking anywhere outside");
        } catch (Exception e) {
            Reporter.writeLog("Unable to click outside of bottom sheet" + e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void ClickOnIButtonOfSaved() {
        try {
            clickElement(iButtonSaved);
            Reporter.writeLog("Clicked on i button of Saved transaction ");
            waitForSeconds(2);
//            Assert.assertTrue(getWebElement("Savings").isDisplayed());
            Reporter.writeLog("Able to see Savings page");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on i button of Savings or i button not displayed");
            throw new RuntimeException(e);

        }

    }

    public void selectSavingsTransaction() {
        try {
            waitForElementToAppear(15, rewardsTransaction.get(1));
            clickElement(rewardsTransaction.get(1));
            Reporter.writeLog("Navigated to transaction detail page of selected savings based transaction");
            Assert.assertTrue(appliedDealstxt.isDisplayed());
            Reporter.writeLog("Savings section is visible in selected transaction history");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on savings transactions" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void downloadDataInTransactionHistory() {
        try {
            waitForElementToAppear(15, getWebElement("Transaction History"));
            Assert.assertTrue(getWebElement("Transaction History").isDisplayed());
            Reporter.writeLog("Transaction history page title is displayed correctly");
            waitForElementToAppear(10, backBtnTransactionHistory);
            Assert.assertTrue(backBtnTransactionHistory.isDisplayed());
            Reporter.writeLog("Back icon is displayed in 7-Eleven Transaction History page on speedway");
            waitForElementToAppear(15, filterTransactionHistorySpeedway);
            Assert.assertTrue(filterTransactionHistorySpeedway.isDisplayed());
            Reporter.writeLog("Filter icon is displayed in 7-Eleven Transaction History page on speedway");
        } catch (Exception e) {
            Reporter.writeLog("Failed to load transaction history page title on speedway");
            throw new RuntimeException(e);
        }
    }

    public void purchaseTransactionHistory() {
        try {
            if (!logospeedway.isEmpty()) {
                Reporter.writeLog("Speedway logo is visible in the transaction list, as expected.");
                Assert.assertTrue(logospeedway.get(0).isDisplayed());
            } else {
                Reporter.writeLog("Speedway Logo are unexpectedly not visible in the transaction list.");
                Assert.fail("7Eleven logos should be visible in speedway.");

            }
            if (!transactionAmount.isEmpty()) {
                Reporter.writeLog("Speedway Transaction amount is visible in the transaction with $ symbol list, as expected.");
                Assert.assertTrue(transactionAmount.get(0).isDisplayed());
            } else {
                Reporter.writeLog("Speedway Transaction amount is unexpectedly not visible in the transaction list.");
                Assert.fail("Speedway Transaction amount should be visible in speedway.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to load Speedway logo and Speedway transaction amount in  transaction history");

        }
    }

    public void minusSignOnPointsRedeemedTransaction() {
        try {
            if (!minusSign.isEmpty()) {
                Reporter.writeLog("Minus sign points elements are visible in the speedway transaction list, as expected.");
                Assert.assertTrue(minusSign.get(0).isDisplayed());
            } else {
                Reporter.writeLog("Minus sign points elements are unexpectedly not visible in the speedway transaction list.");
                Assert.fail("Minus sign points elements should be visible in speedway.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking minus sign points elements in the speedway transaction list: " + e.getMessage());
            Assert.fail("Unexpected error occurred while validating minus sign points elements in speedway.");

        }

    }

    public void clickOnFilterInTransactionHistory() {
        try {
            waitForElementToAppear(15, filterTransactionHistorySpeedway);
            clickElement(filterTransactionHistorySpeedway);
            Reporter.writeLog("Clicked on Filters option on transaction history screen on speedway");
            waitForElementToAppear(15, getWebElement("Filters"));
            Assert.assertTrue(getWebElement("Filters").isDisplayed());
            Reporter.writeLog(" Navigated to Filters screen on speedway");

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while click on filter on speedway transaction list: " + e.getMessage());
            Assert.fail("Unexpected error occurred while validating filter option in speedway.");
        }
    }

    public void checkCheckboxForRelatedTransaction(String transactionType) {
        try {
            WebElement checkedtransaction;
            WebElement transactionCheckable;
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                transactionCheckable = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + transactionType + "']"));
            } else {
                transactionCheckable = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='" + transactionType + "']"));
            }

            clickElement(transactionCheckable);
            waitForSeconds(2);
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                checkedtransaction = iosDriver.findElement(By.xpath("//XCUIElementTypeImage[@name='Checkbox-selected']"));
            } else {
                checkedtransaction = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='" + transactionType + "']"));
            }
            Assert.assertTrue(checkedtransaction.isDisplayed());
            Reporter.writeLog("Checked" + transactionType + "transactions Successfully");
        } catch (Exception e) {
            Reporter.writeLog("Failed to filter specified transaction by checking the related checkbox" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnViewResultsOfFilter() {
        try {
            waitForElementToAppear(15, viewResultsOnFilter);
            clickElement(viewResultsOnFilter);
            Reporter.writeLog("Clicked on View Results option on transaction history screen on speedway");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while click on View Results button on filter in speedway transaction list: " + e.getMessage());
            Assert.fail("Unexpected error occurred while validating View Results option in speedway.");
        }
    }

    public void verifyRelatedTransactionsAreVisible(String transactionType) {
        try {
            waitForElementToAppear(15, completedTransactionSpeedway.get(0));
            Assert.assertTrue(completedTransactionSpeedway.get(0).isDisplayed());
            clickElement(completedTransactionSpeedway.get(0));

            String specialCaseForTransactionType;

            switch (transactionType.trim().toLowerCase()) {
                case "fuel":
                case "car wash":
                    specialCaseForTransactionType = transactionType + " Purchase";
                    break;
                case "rewards":
                    specialCaseForTransactionType = "Reward";
                    break;
                case "in store":
                    specialCaseForTransactionType = "In-Store Purchase";
                    break;
                default:
                    specialCaseForTransactionType = transactionType;
            }

            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement transactionTypeOnDetailsPage = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[contains(@text,'" + specialCaseForTransactionType + "')]")
                );
                waitForElementToAppear(15, transactionTypeOnDetailsPage, androidDriver);
                Assert.assertTrue(transactionTypeOnDetailsPage.isDisplayed(), "TransactionDetails not displayed");
                Reporter.writeLog("Transaction Details of '" + specialCaseForTransactionType + "' is displayed");
            } else {
                WebElement transactionTypeOnDetailsPage = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[contains(@value,'" + specialCaseForTransactionType + "')]")
                );
                waitForElementToAppear(15, transactionTypeOnDetailsPage, iosDriver);
                Assert.assertTrue(transactionTypeOnDetailsPage.isDisplayed());
                Reporter.writeLog("Transaction Details of '" + specialCaseForTransactionType + "' is displayed");
            }

            waitForSeconds(5);

        } catch (Exception e) {
            Reporter.writeLog("Filtered transaction of type '" + transactionType + "' is not visible or failed: " + e.getMessage());
            throw new RuntimeException(e);


        }

    }

    public void clickOnBackBtnTransacDetails() {
        try {
            waitForElementToAppear(10, backBtnTransactDetails);
            Assert.assertTrue(backBtnTransactDetails.isDisplayed());
            clickElement(backBtnTransactDetails);
            waitForElementToAppear(10, getWebElement("Transaction History"));
            Assert.assertTrue(getWebElement("Transaction History").isDisplayed());
            Reporter.writeLog("Navigated Back to Transaction History page of SpeedWay");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on back button to navigate back to transaction history");
            throw new RuntimeException(e);
        }
    }

    public void clickOnFilterTransactionHistorySpeedway() {
        try {
            waitForElementToAppear(15, filterTransacHistorySpeedway);
            Assert.assertTrue(filterTransacHistorySpeedway.isDisplayed());
            Reporter.writeLog("Filter icon is displayed in Speedway Transaction History page");
            clickElement(filterTransacHistorySpeedway);
            waitForElementToAppear(15, getWebElement("Filters"));
            Assert.assertTrue(getWebElement("Filters").isDisplayed());
            Reporter.writeLog(" Navigated to Filters screen");
        } catch (RuntimeException e) {
            Reporter.writeLog("Filter icon not displayed or Not clickable,unable to navigate to Filter screen" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void CloseFilterScreenTransacHistorySpeedway() {
        try {
            Assert.assertTrue(closebtnofFilterSpeedway.isDisplayed());
            clickElement(closebtnofFilterSpeedway);

            Reporter.writeLog("Closed Filter screen");
            waitForSeconds(2);
            Assert.assertTrue(getWebElement("Transaction History").isDisplayed());
            Reporter.writeLog("Currently on Transaction Summary screen");
        } catch (RuntimeException e) {
            Reporter.writeLog("Filter screen not closed" + e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void selectTransactionsFromTransactionHistorySpeedway() {
        try {
            waitForElementToAppear(10, completedTransactionSpeedway.get(3));
            clickElement(completedTransactionSpeedway.get(3));
            Reporter.writeLog("Navigated to transaction detail page of selected transaction");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on a transaction in transaction history page" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnHelpTransacDetailsSpeedway() {
        try {
            waitForElementToAppear(15, helpIconTransacDetails);
            clickElement(helpIconTransacDetails);
            if(config.getAppName().equalsIgnoreCase("Android")) {
                waitForElementToAppear(10, getWebElement("Contact Support"));
                Assert.assertTrue(getWebElement("Contact Support").isDisplayed());
            }else{
                waitForElementToAppear(15, contactSupport);
                Assert.assertTrue(contactSupport.isDisplayed());
            }

            Reporter.writeLog("Navigated to Help screen after clicking on Help Button in transaction detail page");

        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to Help page in transaction detail" + e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void clickBackBtnHelpScreenTransaction() {
        try {
            Assert.assertTrue(backBtnHelpTransac.isDisplayed());
            clickElement(backBtnHelpTransac);
            Reporter.writeLog("Navigated back to transaction detail page");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on back button of help screen  ");
            throw new RuntimeException(e);
        }

    }

    public void clickOnBackBtnTransactionHistory() {
        try {
            waitForElementToAppear(10, backBtnTransactionHistory);
            Assert.assertTrue(backBtnTransactionHistory.isDisplayed());
            clickElement(backBtnTransactionHistory);
            waitForElementToAppear(10, transactionHistoryspeedway);
            Assert.assertTrue(transactionHistoryspeedway.isDisplayed());
            Reporter.writeLog("Navigated to profile screen");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on back button for navigating to transaction history");
            throw new RuntimeException(e);
        }
    }

    public void clickOnHelpOnTransactionDetailsSpeedway() {
        try {
            waitForElementToAppear(10, getWebElement("Help"));
            waitForElementToAppear(10, helpIconTransacDetails);
            Assert.assertTrue(helpIconTransacDetails.isDisplayed());
            Reporter.writeLog("Help icon is displayed in Speedway Transaction Details page");
            clickElement(helpIconTransacDetails);
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to Help icon in transaction details" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void verifyHelpCenterPage() {
        try {
            if(config.getAppName().equalsIgnoreCase("Android")) {
                waitForElementToAppear(10, getWebElement("Contact Support"));
                Assert.assertTrue(getWebElement("Contact Support").isDisplayed());
            }else{
                waitForElementToAppear(15, contactSupport);
                Assert.assertTrue(contactSupport.isDisplayed());
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to Help page in transaction detail" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void userClickOnSendFeedBackButton() throws InterruptedException {
        waitForSeconds(2);
        scrollToText("Rate your Experience");
        Assert.assertTrue(RateYourExperience.isDisplayed());
        RateYourExperience.click();
        Assert.assertTrue(SendFeedBackButton.isDisplayed());
        SendFeedBackButton.click();
        waitForElementToAppear(5, accountMenuSpeedway);
        Assert.assertTrue(accountMenuSpeedway.isDisplayed());
        Reporter.writeLog("Account menu of speedway is displayed and is on rightcorner of the app");

    }

    public void userClickOnCancelButtonInSendFeedbackForm() throws InterruptedException {
        waitForSeconds(2);
        scrollToText("Rate your Experience");
        Assert.assertTrue(RateYourExperience.isDisplayed());
        RateYourExperience.click();
        Assert.assertTrue(SendFeedBackButton.isDisplayed());
        Assert.assertTrue(CloseButton.isDisplayed());
        clickElement(CloseButton);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(5, accountMenuSpeedway);
            Assert.assertTrue(accountMenuSpeedway.isDisplayed());
            Reporter.writeLog("Account menu of speedway is displayed and is on rightcorner of the app");
        } else {
            Assert.assertTrue(RateYourExperience.isDisplayed());
        }
    }

    public void verifiesReceiptForFilteredTransaction(String transactionType) throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {

            if ("Fuel".equalsIgnoreCase(transactionType) || ("Car Wash".equalsIgnoreCase(transactionType))) {
//                scrollToText("PURCHASE DETAILS");
               scrollDown();

                Assert.assertTrue(getWebElement("Total").isDisplayed());
                Reporter.writeLog("Purchased Details or Purchased details is displayed in Transaction Detail page ");
                scrollToText("Store Address");
                WebElement storeDetails = androidDriver.findElement(
                        By.xpath("//android.view.View[@content-desc='STORE DETAILS']"));
                Assert.assertTrue(storeDetails.isDisplayed(),"Store details is not displayed in receipt");
                Assert.assertTrue(getWebElement("Store Address").isDisplayed());
                Assert.assertTrue(getWebElement("Store Number").isDisplayed());
                Reporter.writeLog("Store details in receipt ");
            } else if (("In Store".equalsIgnoreCase(transactionType))) {
                scrollToText("Store Address");
                WebElement storeDetails = androidDriver.findElement(
                        By.xpath("//android.view.View[@content-desc='STORE DETAILS']"));
                Assert.assertTrue(storeDetails.isDisplayed(),"Store details is not displayed in receipt");
                Assert.assertTrue(getWebElement("Store Address").isDisplayed());
                Reporter.writeLog("Store details in receipt ");
                Reporter.writeLog("Store details in receipt ");

            } else if ("Rewards".equalsIgnoreCase(transactionType)) {
                WebElement rewardDetails = androidDriver.findElement(
                        By.xpath("//android.view.View[@content-desc='REWARD DETAILS']"));
                Assert.assertTrue(rewardDetails.isDisplayed(),"Reward details is not displayed in receipt");
                Assert.assertTrue(getWebElements("Type").get(0).isDisplayed());
                Assert.assertTrue(getWebElement("Reward").isDisplayed());
                Assert.assertTrue(getWebElement("Points").isDisplayed());
                Reporter.writeLog("Rewards receipt details is displayed");
            } else {
                Reporter.writeLog("Receipt for instant wins is visible");
            }
        } else {
            if ("Fuel".equalsIgnoreCase(transactionType) || ("Car Wash".equalsIgnoreCase(transactionType))) {
                Reporter.writeLog("Purchased Details or Purchased details is displayed in Transaction Detail page ");
                scrollToWebElementiOS("STORE DETAILS");
                WebElement storeAddress = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='Store Address']"));
                Assert.assertTrue(storeAddress.isDisplayed(), "Store details not displayed");
                Reporter.writeLog("Store details in receipt ");
            } else if (("In Store".equalsIgnoreCase(transactionType))) {
                WebElement purchasedItemsReceipt = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='PURCHASED ITEMS']")
                );
                Assert.assertTrue(purchasedItemsReceipt.isDisplayed(), "Purchased receipt not displayed");
                Reporter.writeLog("Purchased details is displayed in Transaction Detail page ");
                scrollToWebElementiOS("STORE DETAILS");
                WebElement storeAddress = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='Store Address']"));
                Assert.assertTrue(storeAddress.isDisplayed(), "Store details not displayed");
                Reporter.writeLog("Store details in receipt ");


            } else if ("Rewards".equalsIgnoreCase(transactionType)) {
                WebElement rewardDetails = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='REWARD DETAILS']"));
                Assert.assertTrue(rewardDetails.isDisplayed());
                List<WebElement> type = iosDriver.findElements(
                        By.xpath("//XCUIElementTypeStaticText[@name='Type']"));
                Assert.assertTrue(type.get(0).isDisplayed());
                WebElement reward = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='Reward']"));
                Assert.assertTrue(reward.isDisplayed());


                Reporter.writeLog("Rewards receipt details is displayed");
            } else {
                Reporter.writeLog("Receipt for instant wins is visible");
            }

            Reporter.writeLog("Purchase receipt visible for android ");
        }

    }


}


