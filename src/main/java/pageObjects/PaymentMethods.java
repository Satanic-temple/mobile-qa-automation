package pageObjects;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.CommonActions;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Properties;


import static org.testng.Assert.assertEquals;
import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class PaymentMethods extends CommonActions {

    public CheckOutsPage checkOutsPage;
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;


    PaymentMethods() throws FileNotFoundException {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @AndroidFindBy(xpath = "//android.widget.Switch[contains(@resource-id,'sw_default_toggle')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='PaymentMethodsView.EditCardDetailsView.DefaultButton' or @name ='PaymentMethodsView.BrainTreeDetailsView.DefaultButton']")
    private WebElement clickToggleBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@label='Visa']//following-sibling::XCUIElementTypeStaticText[@label='Default']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Visa']//following-sibling::android.widget.TextView[contains(@text,'Default')]")
//    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Visa']//following-sibling::android.widget.TextView[contains(@text,'Default')]")
    private WebElement verifydefaultpayment;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton']")
    @AndroidFindBy(accessibility = "Navigate up")
    private WebElement backButtonnav;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PaymentMethodWidget.Add.PaymentMethod' and @label='Additional Payment Method']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Add Payment Method\"]")
    private WebElement addPaymentmethod;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='add_icon'])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Credit or Debit Card')]")
    private WebElement addCreditCard;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='card number']")
//    @AndroidFindBy(id = "//android.widget.EditText[contains(@text ,'Card number')]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@text=', Card number']")
    private WebElement cardNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='expiration date']")
    @AndroidFindBy(xpath = "//android.widget.EditText[@text=', Expiration date']")
    private WebElement expiryDate;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='CVC']")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@content-desc='CVC']//android.widget.EditText")
    private WebElement cvc;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='ZIP' or @name='Postal code']")
    //@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.seven.eleven.phoenix.uat:id/postal_code_edit_text']")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@content-desc='Postal code']//android.widget.EditText")
    private WebElement zipCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='AddPaymentCardView.UserNameTextField']")
//    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.seven.eleven.phoenix.uat:id/card_holder_name_et']")
    @AndroidFindBy(xpath = "//android.widget.EditText[@text='Cardholder Name']")
    private WebElement cardHolderName;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='AddPaymentCardView.SaveButton' or @label='Add Card']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Add Card']")
    private WebElement addCardBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.seven.eleven.phoenix.uat:id/card_expiry_tv']")
    private WebElement cardAvailableOnCheckout;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='PaymentMethodsSheet.Row.•••• 4444']")
    @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc='Visa']//preceding-sibling::android.widget.RadioButton)[2]")
    private List<WebElement> checkboxes;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='7-Eleven Wallet' and @visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'7-Eleven Wallet')]")
    private List<WebElement> wallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PaymentMethodsSheet.Row.Apple Pay']")
    private WebElement applePay;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Pay']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Pay']")
    private WebElement pay_cta;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Additional Payment Method']/following-sibling::android.widget.ImageView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Additional Payment Method']/following-sibling::XCUIElementTypeButton")
    private WebElement clickOnAddPaymentMethod;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Payment Methods']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value='Payment Methods']")
    private WebElement paymentMethod;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Wallet']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"ManageWalletView.ShowHelperSheetView\" and @label=\"7-Eleven Wallet\"]")
    private List<WebElement> wallet7Eleven;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Credit or Debit Card']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Credit or Debit Card')]")
    private WebElement creditOrDebitCard;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PayPal']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='PayPal']")
    private WebElement payPal;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add Credit or Debit Card']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Add Credit or Debit Card']")
    private WebElement addCreditorDebitScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'We accept')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'We accept')]")
    private WebElement cardTipInfo;

    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@content-desc='Card number']//android.widget.EditText")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='card number']")
    private WebElement cardNumberField;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add Credit or Debit Card']/preceding-sibling::android.widget.ImageView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton']")
    private WebElement backBtn;

    @AndroidFindBy(xpath = "//android.widget.EditText[@text='Cardholder Name']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='AddPaymentCardView.UserNameTextField']")
    private WebElement CardHolderNameField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='PaymentMethodWidget.Default.PaymentMethod']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PAYMENT METHOD']/following-sibling::android.view.ViewGroup/android.widget.ImageView")
    private List<WebElement> cardImage;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PAYMENT METHOD']/following-sibling::android.view.ViewGroup/android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PAYMENT METHODS']/following-sibling::XCUIElementTypeButton[3]")
    private List<WebElement> cardDetails;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Close']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='PaymentMethodsSheet.Close']")
    private WebElement closeBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@label, 'Visa')]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'payment_method')]")
    private WebElement paymentmtheodbutton;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='add_icon'])[1]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,'add_wallet_widget_iv')]")
    private WebElement sevenelevenwallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Exit tutorial']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='close']")
    private WebElement crossbuttonwallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Load with Payment Method']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,'load_with_payment_method_img')]")
    private WebElement loadpaymentmethod;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Load Wallet']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Load wallet']//parent::android.view.View")
    private WebElement loadwallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton']")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement closs7walletscreen;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Pay']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Pay']//parent::android.view.View")
    private WebElement paybtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PaymentMethodWidget.Default.PaymentMethod' and @label='Apple Pay']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,'card_caret_right_iv')]")
    private List<WebElement> addcreditcard;

    By addcreditcardAndroid = By.xpath("//android.widget.ImageView[contains(@resource-id,'card_caret_right_iv')]");
    By addcreditcardIos = By.xpath("//XCUIElementTypeStaticText[@name='PaymentMethodWidget.Default.PaymentMethod' and @label='Apple Pay']");

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Exit tutorial']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='close']")
    private WebElement closeBtn7ElevenWalletPopUp;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Manage 7-Eleven Wallet']")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Manage Wallet']")
    @AndroidFindBy(xpath="//android.widget.TextView[@content-desc=\"Manage 7-Eleven Wallet\"]")
    private WebElement manageWallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Manage Wallet']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Manage Wallet']")
    private List<WebElement> manageWalletTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Load with Payment Method']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Load with Payment Method']")
    private WebElement loadWithPaymentMethod;

//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Load with Payment Method']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@label='Load with Payment Method'])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Load with Payment Method']")
    private WebElement loadWithPaymentMethodScreen;
    
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Load amount $10 double tap to activate']")
  //  @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[containt(@label, '$10')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Load Amount 10 Dollars Tap to Toggle']/parent::android.view.View")
    private WebElement load10$;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@label,'Load Wallet, $')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Load wallet']/parent::android.view.View")
    private WebElement loadWallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='7-Eleven Wallet']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Wallet']")
    private WebElement walletPay;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PaymentMethodsSheet.Row.•••• 4242' and @visible='true']")
    private WebElement loadWalletWithDebitCard;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='LoadPaymentView.LoadPaymentButtonAndWidget' and @label='Apple Pay']")
    private WebElement paymentMethodInWallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Credit or Debit Card']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Credit or Debit Card']")
    private WebElement creditCard;

    By creditCardAndroid = By.xpath("//android.widget.TextView[@text='Credit or Debit Card']");
    By creditCardIos = By.xpath("//android.widget.TextView[@text='Credit or Debit Card']");

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name,'PaymentMethodWidget.Add.PaymentMethod') or @name='Additional Payment Method']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,'card_image_iv')]")
    private WebElement PlusBtn;

    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Navigate up\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"BasicBackNavigation.BackButton\"]")
    private WebElement navigateBackButton;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[contains(@resource-id, \"design_bottom_sheet\")]/android.view.ViewGroup//child::android.widget.ImageView[@content-desc=\"close\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"ManageWalletView.BottomSheetView\" and @label=\"close\"]")
    private WebElement autoReloadCloseButton;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Wallet\"]//preceding-sibling::android.widget.RadioButton")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"PaymentMethodsSheet.Row.7-Eleven Wallet\"]")
    private WebElement walletRadioButtonPaymentType;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"ManageWalletView.DesignWalletView\" and @label=\"7-Eleven Wallet\"]//following::XCUIElementTypeStaticText[contains(@label, \"$\")]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id, \"wallet_card_icon\")]//following-sibling::android.widget.TextView[@resource-id=\"com.seven.eleven.phoenix.uat:id/wallet_balance\"]")
    private WebElement updatedWalletAmountOnManageWallet;

    @AndroidFindBy(xpath = "//android.widget.Switch[contains(@resource-id,'sw_default_toggle')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Default payment method')]")
    private WebElement clickToggle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Payment Method Deleted']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Payment Method Deleted']")
    private WebElement paymentMethodDeletedAlert;

    @AndroidFindBy(xpath = "//*[@text='Got It']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Got It']")
    private WebElement gotItBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delete Payment Method?' or contains(@text,'Delete payment method?')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delete Payment Method?']")
    private List<WebElement> validateDeleteAlert;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Cancel']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Cancel']")
    private WebElement cancelBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delete']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Delete']")
    private WebElement deleteBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='OK']/following-sibling::android.widget.Button[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Ok' or @name='Got It'])[1]")
    private WebElement clickOk;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Auto Reload']/following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Auto Reload')]/following-sibling::android.widget.ImageView[1]")
    private WebElement autoReloadArrow;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value='Used for Wallet Auto Reload ']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Used for Wallet Auto Reload']")
    private List<WebElement> verifyAutoReloadLabel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Save']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Save']")
    private WebElement tapSaveBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Auto Reload']/following-sibling::XCUIElementTypeSwitch[1]/child::XCUIElementTypeSwitch[1]")
    @AndroidFindBy(xpath = "//android.widget.Switch[contains(@resource-id,'auto_reload_toggle')]")
    private WebElement autoReloadOn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Not Now']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Not Now']/following-sibling::android.widget.Button[1]")
    private WebElement clickNotNowbtn;

//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[contains(@name,'CardExpiry')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='PaymentMethodsView.EditCardDetailsView.CardExpiry']")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'card_expiry_tv')]")
    private WebElement modifiedExpiry;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add EBT Card']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value='Add EBT Card']")
    private List<WebElement> addEBTCardScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='ABOUT SNAP']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='ABOUT SNAP']")
    private List<WebElement> aboutSnap;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='EBT']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='EBT']")
    private List<WebElement> ebtLabel;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,'ebt_new_iv')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='New']")
    private List<WebElement> newLabel;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='EBT Card Number']/following-sibling::android.widget.LinearLayout[1]/child::android.widget.LinearLayout[1]/android.widget.FrameLayout/android.widget.EditText[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='tf_forage_ebt_text_field']")
    private WebElement addEBT;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='EBT']/following-sibling::android.widget.ImageView[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='EBT']/following-sibling::XCUIElementTypeImage[1]")
    private WebElement clickEBT;

//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeSwitch[@value=\"0\"])[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Auto Reload']//following-sibling::XCUIElementTypeStaticText[@label='Off']")
    @AndroidFindBy(xpath = "//android.widget.Switch[contains(@checked,'false')]")
    private List<WebElement> validateAutoReloadOff;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Change']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Change']")
    private WebElement changeButton;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton[contains(@resource-id,'gpay_radio_bt')])[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='ManageWalletView.PaymentMethodTitleText']/following-sibling::XCUIElementTypeScrollView[1]/child::XCUIElementTypeOther[1]/XCUIElementTypeImage[2]")
    private WebElement selectAnyPayment;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Apply' and @enabled='true']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Apply' and @enabled='true']")
    private WebElement selectApplyButton;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton[contains(@resource-id,'gpay_radio_bt')])[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='ManageWalletView.PaymentMethodTitleText']/following-sibling::XCUIElementTypeScrollView[1]/child::XCUIElementTypeOther[1]/XCUIElementTypeImage[1]")
    private WebElement selectAnyPaymentWallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='7-Eleven Wallet']//following-sibling::XCUIElementTypeStaticText[@label='Default']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Wallet']//following-sibling::android.widget.TextView[@text='Default']")
    private WebElement defaultPaymentForWallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton']")
//    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'toolbar')]//following-sibling::android.widget.ImageButton[@content-desc='Navigate up']")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement backFromManageWallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Minimum Balance']//following-sibling::XCUIElementTypeImage[@label='ic_info']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Minimum Balance']//following-sibling::android.widget.ImageView[contains(@resource-id,'iv_min_bal')]")
    private WebElement minimumBalanceInfoIcon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='When Wallet reaches the Minimum Balance, Auto reload will apply the Reload Amount to Wallet balance.']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='When Wallet reaches the Minimum Balance, Auto reload will apply the Reload Amount to Wallet balance.']")
    private WebElement minimumBalanceToolTipMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Reload Amount']//following-sibling::XCUIElementTypeImage[@label='ic_info']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Reload Amount']//following-sibling::android.widget.ImageView[contains(@resource-id,'iv_reload_amount')]")
    private WebElement reloadAmountInfoIcon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Reload Amount will automatically be loaded to your Wallet, when Minimum Balance is reached.']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Reload Amount will automatically be loaded to your Wallet, when Minimum Balance is reached.']")
    private WebElement reloadAmountToolTipMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"ManageWalletView.DesignWalletView\" and @label=\"7-Eleven Wallet\"]//following::XCUIElementTypeStaticText[contains(@label, \"$\")]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id, \"wallet_card_icon\")]//following-sibling::android.widget.TextView[contains(@resource-id,\"wallet_balance\")]")
    private WebElement walletAmountOnManageWallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-Eleven Wallet not supported at this location.']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Wallet not supported at this location.']")
    private WebElement walletNotSupportedBanner;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='ManageWalletView.DesignWalletView' and @label='Learn more']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Learn More']")
    private WebElement learnMoreHyperlink;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PaymentMethodsView.ManageWalletView' and @label='Learn more']")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'header')]//following-sibling::android.widget.TextView[@text='Learn More']")
    private WebElement learnMoreTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-ELEVEN WALLET']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-ELEVEN WALLET']")
    private WebElement sevenElevenWalletSubTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Your 7-Eleven Wallet is a contactless payment method that you can securely load with funds to use at checkout.']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'tv_wallet_desc') and contains(@text,'Your 7-Eleven Wallet is a contactless payment method that you can securely load with funds to use at checkout')]")
    private WebElement learnMoreBSText1;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Earn 3x points on all in-store, mobile checkout, and car wash purchases when you pay with Wallet on eligible items.']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'tv_wallet_desc') and contains(@text,'Earn 3x points on all in-store, mobile checkout, and car wash purchases when you pay with Wallet on eligible items')]")
    private WebElement learnMoreBSText2;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Save an extra 3¢/gallon on fuel transactions when you pay with Wallet.']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'tv_wallet_desc') and contains(@text,'Save an extra 3¢/gallon on fuel transactions when you pay with Wallet')]")
    private WebElement learnMoreBSText3;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Fuel savings can be combined with other offers.']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'tv_wallet_desc') and contains(@text,'Fuel savings can be combined with other offers')]")
    private WebElement learnMoreBSText4;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='*Other terms and limitations may apply.']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Other terms and limitations may apply')]")
    private WebElement termsAndLimitation;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Got It']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='OK']")
    private WebElement gotItOrOkButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='7-Eleven Wallet Terms & Conditions']")
//    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Visit 7-Eleven Wallet Terms & Conditions to learn more')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'auto_reload_desc')]")
    private WebElement TermsAndConditionsHyperlink;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-Eleven Wallet Terms & Conditions']")
    @AndroidFindBy(xpath = "//android.webkit.WebView[@text='Terms & Conditions | 7-Eleven']")
    private WebElement TermsAndConditionsPage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Manage 7-Eleven Wallet']//following-sibling::XCUIElementTypeStaticText[@name='Disabled']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Wallet')]//following-sibling::android.widget.TextView[@text='Disabled']")
    private WebElement walletIsDisabledInProfile;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Wallet is disabled for your security') or contains(@value,'Wallet is disabled for your security') and visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Wallet is disabled for your security. To restore access contact Support at (800) 255–0711.']")
    private List<WebElement> walletIsDisabledBanner;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='warning-triangle']")
    private WebElement walletIsDisabledBannerIOS;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Check Balance']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Check Balance']")
    private WebElement checkBalance;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='EBT PIN']/following-sibling::android.widget.LinearLayout/child::android.widget.LinearLayout/android.widget.EditText")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='CheckbalanceView.EbtPinTextField']/child::XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeSecureTextField")
    private WebElement ePIN;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Submit']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Submit']")
    private WebElement clickSubmitButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Balance')][1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Balance')]")
    private WebElement seeTheAvailableBalance;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'As of')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'As of')]")
    private WebElement seeTheDateAndTime;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PayPal']/following-sibling::android.widget.TextView[@text='Default']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value ='PayPal']/following-sibling::XCUIElementTypeStaticText[@value='Default']")
    private List<WebElement> defaultPaypal;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,'card_caret_right')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@label,'Payment Method')]/child::XCUIElementTypeImage[@name='Forward']")
    private WebElement changePayment;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton[contains(@resource-id,'gpay_radio_bt')])[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='ManageWalletView.PaymentMethodTitleText']/following-sibling::XCUIElementTypeScrollView[1]/child::XCUIElementTypeOther[1]/XCUIElementTypeImage[1]")
    private WebElement changeRadioBtn;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='PayPal'])[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@label='PayPal'])[1]")
    private WebElement UserSeePayPalDetailsScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='ADD PAYMENT METHOD']/following-sibling::android.widget.TextView[@text='PayPal']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='ADD PAYMENT METHODS']/following-sibling::XCUIElementTypeButton[@label='PayPal']")
    private WebElement clickPaypal;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Gift Card Number']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Gift Card Number']")
    private WebElement addGiftCard;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='7-Eleven Wallet']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Wallet']")
    private WebElement sevenElevenWalletInPayment;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Gift Card Number']//following-sibling::android.view.View")
    private WebElement clickGiftCard;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='4 Digit Access Code']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='4 Digit Access Code']")
    private WebElement addAccessCode;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Save Card']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Save Card']")
    private WebElement clickSaveBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Gift card has been saved')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Gift card has been saved']")
    private List<WebElement> validateAddGiftCardAlert;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'You can now use both the app and your physical gift card for purchases.')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='You can now use both the app and your physical gift card for purchases. Keep the physical card in case you need to recover it.']")
    private List<WebElement> AddGiftCardMsg;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PAYMENT METHODS']")
    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@label='PAYMENT METHODS']")
    private WebElement savePaymentMethod;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Custom Amount']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Custom Amount']")
    private WebElement customAmount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Enter custom amount']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Enter custom amount']")
    private WebElement customAmountScreen;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='0']")
    private WebElement enterCustomAmount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[contains(@value,'$')]")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@text,'$')]")
    private WebElement customAmountField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='$1.00  Minimum']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='$1.00 Minimum']")
    private WebElement minimumCustomAmount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Add']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add']")
    private WebElement addCustomAmountBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Maximum')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='$100.00 Maximum']")
    private WebElement maximumAmountExceed;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@label,'Custom Amount')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Custom Amount')]")
    private WebElement verifyCustomAmountAdded;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'loaded to Wallet')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'loaded to Wallet')]")
    private WebElement toastForLoadWallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Payment Method']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Payment Method']")
    private WebElement paymentMethodOnAutoReload;

    //    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name='chevron.right']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@label,'Payment Method,')]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'payment_method_auto_reload')]")
    private WebElement navigateBtnPaymentMethod;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[contains(@resource-id,'gpay_radio_bt')]")
    private List<WebElement> radioBtnOfPaymentMethods;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'AutoReloadSelectedPayment')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'card_number_tv')]")
    private WebElement selectedPayment;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'••••')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'card_number_tv')]")
    private List<WebElement> cardNumberToSelect;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'AutoReloadSelectedPayment')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'card_number_tv')]")
    private WebElement selectedCardNum;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Auto Reload settings updated']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Auto Reload settings updated']")
    private WebElement toastForAutoReloadSettings;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='$10' and @value='1']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='$10']")
    private WebElement defaultWalletAmount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='$10.00']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='$10.00']")
    private WebElement amountInLoadWalletBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Want to keep your Wallet loaded?']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Want to keep your Wallet loaded?']")
    private WebElement setAutoReloadPopUpTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Earn 3x pts on nearly every dollar')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Earn 3x pts on nearly every dollar')]")
    private WebElement setAutoReloadPopUpMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Get Started']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Get Started']")
    private WebElement setAutoReloadPopUpBtn1;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Maybe Later']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Maybe Later']")
    private WebElement setAutoReloadPopUpBtn2;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='We allow 2 PayPal accounts']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='We allow 2 PayPal accounts']")
    private WebElement alertTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delete an existing PayPal account before adding a new one']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delete an existing PayPal account before adding a new one']")
    private WebElement alertDescription;

    @AndroidFindBy(xpath = "//android.widget.Button[@text = 'Got It']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Got It'])[1]")
    private List<WebElement> gotIt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='close']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,'close')]")
    private WebElement setAutoReloadPopCloseBtn;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='PayPal']/following-sibling::android.widget.ImageView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PaymentMethodsView.BrainTreeDetailsView.Title']/following-sibling::XCUIElementTypeImage[1]")
    private WebElement clickSavedPaypal;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,'back')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Back' or @label='Back']")
    private WebElement backEBTbtn;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='com.speedway.mobile:id/card_caret_right_iv']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Gift Card']//following-sibling::XCUIElementTypeImage[@label='arrow']")
    private WebElement clickSavePaymentMethod;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='com.speedway.mobile:id/wallet_card_icon']//following-sibling::android.widget.TextView[2]")
    @iOSXCUITFindBy(xpath ="//XCUIElementTypeImage[@name='speedway_gift_card_list']//following-sibling:: XCUIElementTypeStaticText[2]")
    private WebElement giftCardNo;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='com.speedway.mobile:id/wallet_card_icon']//following-sibling::android.widget.TextView[3]")
    @iOSXCUITFindBy(xpath ="//XCUIElementTypeImage[@name='speedway_gift_card_list']//following-sibling:: XCUIElementTypeStaticText[3]")
    private WebElement giftCardBalance;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Load Cash']")
    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@name='Load Cash']")
    private WebElement loadCash;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='ADD PAYMENT METHOD']")
    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@label='ADD PAYMENT METHODS']")
    private WebElement addPaymentMethod;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Gift card already added\"]")
    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@name='Gift card already added']")
    private List<WebElement> giftCardAlreadySaved;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Gift card limit reached']")
    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@name='Gift card limit reached']")
    private List<WebElement> giftCardLimitReached;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Gift card not found']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Gift card not found']")
    private List<WebElement> giftCardNotFound;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='com.speedway.mobile:id/card_caret_right_iv']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Gift Card']//following-sibling::XCUIElementTypeImage[@label='arrow']")
    private WebElement getClickGiftCard;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='$0.00']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='$0.00']")
    private WebElement giftCardZeroBalance;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Your selected card will expire on')] ")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Your selected card will expire on')]")
    private WebElement cardAboutToExpiryMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Auto Reload']//following-sibling::XCUIElementTypeStaticText[@label='On']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Auto Reload']//following-sibling::android.widget.TextView[@text='On']")
    private List<WebElement> validateAutoReloadOn;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@label,'Your selected card has expired')])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your selected card has expired. Please select another payment method.']")
    private List<WebElement> cardExpiredMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Auto Reload']//following-sibling::XCUIElementTypeStaticText[@label='On Hold']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Auto Reload']//following-sibling::android.widget.TextView[@text='On Hold']")
    private List<WebElement> autoReloadOnHold;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Load amount $20 double tap to activate']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Load Amount 20 Dollars Tap to Toggle']/parent::android.view.View")
    private WebElement load20$;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Payment Method']/following-sibling::android.view.ViewGroup[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value='Payment Method']/following-sibling::XCUIElementTypeImage[2]")
    private WebElement clickPaymentMethod;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Payment Methods']/ancestor::android.view.ViewGroup[2]/following-sibling::android.view.ViewGroup[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value='Payment Methods']/following-sibling::XCUIElementTypeScrollView[1]/child::XCUIElementTypeOther[1]/XCUIElementTypeImage[@label='Visa'][1]")
    private WebElement selectDefaultCard;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'card_number_tv')]/following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value ='PayPal']/following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement truncatedEmail;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton[contains(@resource-id,'gpay_radio_bt')])[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='ManageWalletView.PaymentMethodTitleText']/following-sibling::XCUIElementTypeScrollView[1]/child::XCUIElementTypeOther[1]/XCUIElementTypeImage[1]")
    private WebElement selectAnyPaymentfromabove;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Delete']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Delete']")
    private WebElement deleteGiftCardBtn;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Cancel']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Cancel']")
    private WebElement cancleGiftCardBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Gift Card*']/following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='SAVED PAYMENT METHODS']//following-sibling::XCUIElementTypeStaticText[2]")
    private WebElement giftCardAppeardTop;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Want to keep your Wallet loaded?']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label=\"Want to keep your Wallet loaded?\"]")
    private WebElement reloadBottomSheet;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Get Started']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"ManageWalletView.ShowHelperSheetView\" and @label=\"7-Eleven Wallet\"]")
    private WebElement getStartedCTA;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='••••0005']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name,'•••• 0005') or @label='UnionPay']")
    private WebElement selectPaymentCard;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add Credit or Debit Card']//preceding-sibling::android.widget.ImageView[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"BasicBackNavigation.BackButton\"])[2]")
    private WebElement  backBtnFrmAddCreditAndDebitCard;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'toolbar_title') and @text='Payment Methods']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='BasicBackNavigation.BarTitle' and @label='Payment Methods']")
    private WebElement  paymentMethodsPageTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Default']/ancestor::android.view.ViewGroup[1]/following-sibling::android.view.ViewGroup[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Default']/ancestor::XCUIElementTypeButton[1]/following-sibling::XCUIElementTypeButton[1]")
    private WebElement clickNonDefaultCardArrow;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Delete Payment' or contains(@content-desc,'Delete')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'DeleteButton') or @label='trash']")
    private WebElement clickOnDeleteIcon;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Delete'])[1]")
    @AndroidFindBy(xpath = "//*[@text='Delete']")
    private WebElement clickDelete;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'card_default_tv')]/following-sibling::android.widget.ImageView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Default')]/following-sibling::XCUIElementTypeImage[1]")
    private WebElement clickDefaultCardArrow;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"••••0004\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••0004\" and @label=\"••••0004\"]")
    private WebElement dinersCard;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[contains(@value,'Email')]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='email']")
    private WebElement paypalEmailAfterClick;

    //    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Next\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Next']")
    private WebElement paypalNextBtn;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Try another way']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Try another way']")
    private WebElement tryAnotherWay;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Use password instead\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Use password instead\"]")
    private WebElement paypalUsePasswordBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Password\"]")
    @AndroidFindBy(xpath = "//android.view.View[@text=\"Password\"]")
    private WebElement paypalPassword;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"Password\"]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"password\"]")
    private WebElement paypalPassportAfterClick;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Log In\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Log In\"]")
    private WebElement paypalLoginBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Agree and Continue\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"consentButton\"]")
    private WebElement paypalAgreeAndContinue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Email')]")
    @AndroidFindBy(xpath = "//android.view.View[contains(@text,'Email')]")
    private WebElement paypalEmail;

    @AndroidFindBy(xpath = "(//android.widget.RadioButton[contains(@resource-id,'gpay_radio_bt') and @checked='false'])[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='ManageWalletView.PaymentMethodTitleText']/following-sibling::XCUIElementTypeScrollView[1]/child::XCUIElementTypeOther[1]/XCUIElementTypeImage[@enabled='true']")
    private List<WebElement> selectOtherPayment;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Apply' and @enabled='true']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Apply' and @enabled='true']")
    private List<WebElement> selectApplyButtonAgain;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='••••4242']//preceding-sibling::android.widget.RadioButton")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value='Payment Methods']/following-sibling::XCUIElementTypeScrollView[1]/child::XCUIElementTypeOther[1]/XCUIElementTypeImage[1]")
    private WebElement selectDefaultCardRadioButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Apply' and @enabled='true']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Apply' and @enabled='true']")
    private List<WebElement> applyButton;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='EBT']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='EBT']")
    private List<WebElement> EBTCard;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Back' or @label='Back' or @name='Buttons' and @visible='true'])[1]")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement backButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='••••4242']//preceding-sibling::android.widget.RadioButton")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value='Payment Methods']/following-sibling::XCUIElementTypeScrollView[1]/child::XCUIElementTypeOther[1]/XCUIElementTypeImage[@label='Visa'][1]")
    private WebElement selectCardForAutoReloadOn;
    @iOSXCUITFindBy(accessibility = "Payment Methods")
    @AndroidFindBy(accessibility = "Payment Methods")
    private WebElement paymentMethodInUserProfile;

    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Enter your email address')]")
    private WebElement enterEmailAddressText;
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement navigateFromEBT;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"••••1111\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••1111\" and @label=\"••••1111\"]")
    private List<WebElement> dinersCreditCard;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='close']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='close']")
    private WebElement closeWalletOnboardingSheetBtn;

    @AndroidFindBy(xpath = "//android.widget.Switch[contains(@resource-id, 'cashback') or contains(@content-desc, 'cashback')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'toggle')]")
    private WebElement cashbackToggle;

    /**
     * Adds a payment method by clicking the add payment icon identified via image.
     * If image-based element is not found or click fails, logs the error.
     *
     * @throws InterruptedException if thread sleep is interrupted
     * @throws IOException          if image loading or element finding fails
     */

    public void addPaymentMethod() throws InterruptedException, IOException {
        waitForSeconds(5);
        // Assert.assertTrue(addPaymentmethod.isDisplayed(), "Add Payment Method displayed");
//         clickElement(addPaymentmethod);
//         clickElement(PlusBtn);
//        scrollDown();

        scrollDown();
//        clickElement(PlusBtn);

        try {
            if (!addcreditcard.isEmpty()) {
                clickElement(addcreditcard.get(0));
                Reporter.writeLog("Clicked on Apple Pay button");
            } else if (isElementPresent(3, PlusBtn)) {
                clickElement(PlusBtn);
                Reporter.writeLog("Successfully clicked the plus element of Add Payment Method");
            } else {
                String imagePath = "src/main/resources/imgElements/Add_Payment_Plus.png";
                WebElement element = findElementByImage(imagePath);

                // interact with the element
                element.click();
                Reporter.writeLog("Successfully found and clicked the element by image: " + imagePath);
            }

        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to find/click image-based element: " + e.getMessage());
            e.printStackTrace(); // Optional: helpful in debugging
        }
    }

    public void addCardDetails() {
        try {
            Properties prop = new Properties();
            FileInputStream fis = new FileInputStream("/Users/alak3009/IdeaProjects/mobile-qa-automation/data.properties");
            prop.load(fis);
            clickElement(addCreditCard);
            typeText(cardNumber, prop.getProperty("cardNum"));
            typeText(expiryDate, prop.getProperty("expiry"));
            typeText(cvc, prop.getProperty("cvc"));
            typeText(zipCode, prop.getProperty("zip"));
            typeText(cardHolderName, prop.getProperty("name"));
            cardHolderName.sendKeys(Keys.ENTER);
            clickElement(addCardBtn);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * Verifies if a card is already added by checking visibility of card element on checkout.
     *
     * @throws InterruptedException if the thread sleep is interrupted
     */
    public void cardAlreadyAdded() throws InterruptedException {
        try {
            Assert.assertTrue(cardAvailableOnCheckout.isDisplayed(), "Card already Added");
        } catch (AssertionError e) {
            Reporter.writeLog("Card not added or not visible: " + e.getMessage());
            throw e; // rethrow so test fails properly
        }
    }

    /**
     * Checks if a card is available on checkout and adds new card details if present.
     */
    public void newCardAdding() {
        try {
            Reporter.writeLog("Checking if card is available on checkout.");
            if (cardAvailableOnCheckout.isDisplayed()) {
                Reporter.writeLog("Card is available, clicking on existing card.");
                cardAvailableOnCheckout.click();
                Reporter.writeLog("Adding card details.");
                addCardDetails();
                Reporter.writeLog("Card details added successfully.");
            } else {
                Reporter.writeLog("No card available on checkout.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Error occurred while adding new card: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Changes the payment method by selecting the first unselected checkbox.
     */
    public void changePaymentMethod() {
        try {
            Reporter.writeLog("Attempting to change payment method.");
            for (WebElement checkbox : checkboxes) {
                if (!checkbox.isSelected()) {
                    clickElement(checkbox);
                    Reporter.writeLog("Selected a new payment method checkbox.");
                    break;
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Error occurred while changing payment method: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Performs payment by selecting the first card and using wallet payment option.
     */
    public void payFromWallet() {
        try {
            Reporter.writeLog("Attempting to pay from wallet using the first card.");
            clickElement(cardDetails.get(0));
            clickElement(walletPay);
            Reporter.writeLog("Payment from wallet initiated successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to pay from wallet: " + e.getMessage());
            // Optional: e.printStackTrace();
        }
    }

    /**
     * Initiates payment using Apple Pay on iOS devices.
     * Handles the payment process including scrolling and passcode confirmation.
     *
     * @throws InterruptedException if thread sleep is interrupted
     */
    public void payFromApplePay() throws InterruptedException {
        try {
            Reporter.writeLog("Starting payment using Apple Pay.");
            clickElement(applePay);

            checkOutsPage = new CheckOutsPage();

            scrollToText("Pay");
            waitForElementToAppear(pay_cta, iosDriver);
            clickElement(pay_cta);


            WebElement payWithPasscodeBtn = iosDriver.findElement(AppiumBy.iOSNsPredicateString("label == 'Pay with Passcode'"));
            waitForElementToAppear(5, payWithPasscodeBtn);
            payWithPasscodeBtn.click();

            Reporter.writeLog("Apple Pay payment process triggered successfully.");

            //PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            //Sequence tap = new Sequence(finger, 1)
            //        .addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), 135, 949))
            //        .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
            //        .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            //iosDriver.perform(Collections.singletonList(tap));

        } catch (Exception e) {
            Reporter.writeLog("Failed during Apple Pay process: " + e.getMessage());
            // Optional: e.printStackTrace();
        }
    }


    /**
     * Clicks on the "Add Payment Method" option after waiting and scrolling to it.
     * Verifies that the element is displayed before clicking.
     *
     * @throws InterruptedException if thread sleep is interrupted
     */
    public void clickOnAddPaymentMethod() throws InterruptedException {
        try {
            Reporter.writeLog("Waiting before clicking on 'Add Payment Method'.");
            waitForSeconds(5);
            scrollToText("Pay");

            Assert.assertTrue(clickOnAddPaymentMethod.isDisplayed(), "'Add Payment Method' is not displayed");
            Reporter.writeLog("'Add Payment Method' is displayed. Clicking the element now.");

            clickElement(clickOnAddPaymentMethod);
            Reporter.writeLog("Clicked on 'Add Payment Method' successfully.");
            if (isElementPresent(2, walletRadioButtonPaymentType)) {
                Assert.assertTrue(walletRadioButtonPaymentType.isDisplayed(), "Wallet radio button is not displayed");
                clickElement(walletRadioButtonPaymentType);
                Reporter.writeLog("Payment type as Wallet/Card radio button is found under Additional payment method");
            }

        } catch (Exception e) {
            Reporter.writeLog("Error clicking on 'Add Payment Method': " + e.getMessage());
            // Optional: e.printStackTrace();
        }
    }

    /**
     * Validates that the payment methods dialog and all expected payment options are displayed.
     */
    public void validatePaymentMethods() {
        try {
            Assert.assertTrue(paymentMethod.isDisplayed(), "Payment Methods dialogue box is not displayed");
            Reporter.writeLog("Payment Methods dialogue box is displayed");

            Assert.assertTrue(wallet7Eleven.get(0).isDisplayed(), "7-Eleven Wallet option is not displayed in Payment method");
            Reporter.writeLog("7-Eleven Wallet option is displayed");

            Assert.assertTrue(creditOrDebitCard.isDisplayed(), "Credit or debit card option is not displayed in Payment method");
            Reporter.writeLog("Credit or debit card option is displayed");

            Assert.assertTrue(payPal.isDisplayed(), "PayPal option is not displayed in Payment method");
            Reporter.writeLog("PayPal option is displayed");
        } catch (AssertionError e) {
            Reporter.writeLog("Validation failed: " + e.getMessage());
            throw e; // rethrow to fail the test properly
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during validation: " + e.getMessage());
            e.printStackTrace();
        }
    }


    /**
     * Validates that the 'Add Credit or Debit Card' screen and its essential fields are displayed.
     */
    public void validateAddCreditOrDebitCardScreen() {
        try {
            Assert.assertTrue(addCreditorDebitScreen.isDisplayed(), "'Add Credit or Debit Card' screen is not displayed");
            Reporter.writeLog("User is on Add Credit or Debit Card Screen");

            Assert.assertTrue(cardTipInfo.isDisplayed(), "'Card Tip Info' is not displayed");
            Reporter.writeLog("Card Tip Info is displayed");

            Assert.assertTrue(cardNumberField.isDisplayed(), "Card number field is not present");
            Reporter.writeLog("Card number field is present");

            Assert.assertTrue(CardHolderNameField.isDisplayed(), "Card holder field is not present");
            Reporter.writeLog("Card holder field is present");
        } catch (AssertionError e) {
            Reporter.writeLog("Validation failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during validation: " + e.getMessage());
            e.printStackTrace();
        }
    }


    /**
     * Clicks the back button on the current screen.
     */
    public void backButton() {
        try {
            clickElement(backBtn);
            Reporter.writeLog("Clicked on the back button");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click back button: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Clicks on the 'Credit or Debit Card' option within the Payment Methods dialog.
     * Validates that the Payment Methods dialog is displayed before clicking.
     */
    public void clickOnCreditOrDebitCard() {
        try {
//            waitForSeconds(5);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                scrollToText("Credit or Debit Card");
            }
            else {
                scrollToWebElementiOS("Credit or Debit Card");
                waitForElementToAppear(60,creditOrDebitCard);
                WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(20));
                wait.until(ExpectedConditions.visibilityOf(creditOrDebitCard));
            }
                Assert.assertTrue(paymentMethod.isDisplayed(), "Payment Methods dialogue box is not displayed");
                Reporter.writeLog("Payment Methods dialogue box is displayed");

                clickElement(creditOrDebitCard);

            Reporter.writeLog("Clicked on Credit or Debit Card option");
        } catch (AssertionError e) {
            Reporter.writeLog("Validation failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Credit or Debit Card: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Adds debit card details by filling the form fields and submitting.
     *
     * @param cardNum The card number to input.
     * @param expiry  The expiry date of the card.
     * @param cvcNum  The CVC number of the card.
     * @param zip     The ZIP code associated with the card.
     * @param name    The cardholder's name.
     */
    public void addDebitCardDetails(String cardNum, String expiry, String cvcNum, String zip, String name) {
        try {
            waitForSeconds(2);
            typeText(cardNumberField, cardNum);
            typeText(expiryDate, expiry);
            typeText(cvc, cvcNum);
            typeText(zipCode, zip);
            typeText(CardHolderNameField, name);
            waitForSeconds(5);
            clickElement(addCardBtn);
            waitForSeconds(8);
            Reporter.writeLog("Added debit card details successfully");
        } catch (Exception e) {
            Reporter.writeLog("Failed to add debit card details: " + e.getMessage());
            e.printStackTrace();
        }
    }


    /**
     * Verifies that the added payment details are displayed correctly based on payment type and platform.
     *
     * @param paymentType The type of payment to verify ("Card" or "Wallet").
     */
    public void verifyAddedPaymentDetails(String paymentType) {
        try {
            waitForSeconds(8);
            scrollDown();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                if (paymentType.equals("Card")) {
                    Assert.assertTrue(!cardImage.isEmpty(), "Card logo is displayed");
                    Reporter.writeLog("Card name is displayed successfully:");
                    Assert.assertTrue(cardDetails.get(0).isDisplayed(), "Card number is not displayed");
                    Assert.assertTrue(cardDetails.get(1).isDisplayed(), "Card expiry date is not displayed");
                } else if (paymentType.equals("Wallet")) {
                    Reporter.writeLog("Wallet logo is displayed : ");
                    //  Reporter.writeLog("Wallet logo is displayed : " + cardImage.getAttribute(""));
                    Assert.assertTrue(!cardImage.isEmpty(), "'7Eleven Wallet Balance' logo is displayed");
                    Reporter.writeLog("Wallet logo is displayed  successfully: ");
                    waitForElementToAppear(15, cardDetails.get(0), androidDriver);
                    Assert.assertTrue(cardDetails.get(0).isDisplayed(), "'Payment Method' is not displayed");
                    Assert.assertTrue(cardDetails.get(1).isDisplayed(), "'7-Eleven Wallet Balance' is not displayed");
                }
                Reporter.writeLog("Card details: " + cardDetails.get(0).getText() + " " + cardDetails.get(1).getText());
            } else {
                scrollToWebElementiOS("Pay");
                if (paymentType.equalsIgnoreCase("card")) {
                    System.out.println(cardDetails.get(0).getText());
                    Assert.assertTrue(!cardImage.isEmpty(), "Card logo is displayed");
                    Reporter.writeLog("Card name is displayed successfully:");
                    Assert.assertTrue(cardDetails.get(0).isDisplayed(), "Card details not added");
                } else if (paymentType.equalsIgnoreCase("Wallet")) {
                    System.out.println(cardDetails.get(0).getText());
                    Assert.assertTrue(!cardImage.isEmpty(), "'7Eleven Wallet Balance' logo is displayed");
                    Reporter.writeLog("Wallet is displayed successfully:");
                    Assert.assertTrue(cardDetails.get(0).isDisplayed(), "'7-Eleven Wallet Balance' is not displayed");
                }
                Reporter.writeLog("Card details: " + cardDetails.get(0).getText());
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify added payment details: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Verification of payment details failed due to exception: " + e.getMessage());
        }
    }

    /**
     * Clicks on the first added payment method from the list.
     */
    public void tapOnAddPaymentMethod() {
        try {
            scrollToText("Add Payment Method");
            if (!cardDetails.isEmpty()) {
                clickElement(cardDetails.get(0));
                Reporter.writeLog("Clicked on Add Payment method chevron ");
            } else {
                String imagePath = "src/main/resources/imgElements/Add_Payment_Plus.png";
                WebElement element = findElementByImage(imagePath);

                // interact with the element
                element.click();
                Reporter.writeLog("Successfully found and clicked the element by image: " + imagePath);
            }

        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the added payment method: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Could not click on added payment method due to exception: " + e.getMessage());
        }
    }

    /**
     * Closes the payment method screen by clicking the close button.
     */
    public void closePaymentMethod() {
        try {
            Reporter.writeLog("Attempting to close the payment method screen.");
            clickElement(closeBtn);
            Reporter.writeLog("Payment method screen closed successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to close payment method screen: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Could not close payment method screen due to exception: " + e.getMessage());
        }
    }

    /**
     * Verifies that the saved payment method is visible on the screen.
     * Waits for 5 seconds and scrolls to the "Pay" text before validation.
     *
     * @throws InterruptedException if the thread sleep is interrupted
     */
    public void thesavedpaymentmethod() throws InterruptedException {
        try {
            WaitUtils.waitForSeconds(5);
            scrollToText("Pay");
            Assert.assertTrue(paymentmtheodbutton.isDisplayed(), "Saved Payment method is visible");
            Reporter.writeLog("Saved payment method is visible on the screen.");
        } catch (Exception e) {
            Reporter.writeLog("Error verifying saved payment method: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to verify saved payment method due to exception: " + e.getMessage());
        }
    }

    /**
     * Clicks on the payment method button.
     */
    public void clickonpaymentbtn() {
        try {
            paymentmtheodbutton.click();
            Reporter.writeLog("Clicked on payment method button.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on payment method button: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception occurred while clicking payment method button: " + e.getMessage());
        }
    }

    /**
     * Clicks on the 7-Eleven wallet option and waits for 3 seconds.
     */
    public void click7elevenwallet() {
        try {
            //        sevenelevenwallet.click();
            waitForElementToAppear(5, wallet7Eleven.get(0));
            clickElement(wallet7Eleven.get(0));
            Reporter.writeLog("Clicked on 7-Eleven wallet.");
            waitForSeconds(3);
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on 7-Eleven wallet: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception occurred while clicking 7-Eleven wallet: " + e.getMessage());
        }
    }

    /**
     * Closes the wallet popup if it is displayed.
     * Useful during first-time selection flows.
     */
    public void clickcrossbtn() {
        try {
            boolean status = isElementPresent(30,crossbuttonwallet);
            if (status) {
                Assert.assertTrue(crossbuttonwallet.isDisplayed());
                Reporter.writeLog("Popup displayed on first-time selection.");
                crossbuttonwallet.click();
                Reporter.writeLog("Closed the popup using cross button.");
            }
        } catch (Exception e) {
            System.out.println("Popup not displayed.");
            Reporter.writeLog("Popup not displayed. No action needed.");
        }
    }


    /**
     * Clicks on the "Load Payment Method" option to initiate wallet loading.
     */
    public void clickloadpaymentmethod() {
        Reporter.writeLog("Clicking on Load Payment Method.");
        Assert.assertTrue(loadpaymentmethod.isDisplayed(), "Load with Payment Method is not displayed");
        loadpaymentmethod.click();
        waitForSeconds(3);
        Reporter.writeLog("Clicked on Load Payment Method.");
    }

    /**
     * Clicks on the "Load Amount" option to add funds to wallet.
     */
    public void clickloadamount() {
        Reporter.writeLog("Clicking on Load Wallet Amount.");
        loadwallet.click();
        waitForSeconds(3);
        Reporter.writeLog("Clicked on Load Wallet Amount.");
    }

    /**
     * Closes the 7-Eleven Wallet screen after loading funds or canceling.
     */
    public void closssevenwalletscreen() {
        Reporter.writeLog("Closing the 7-Eleven Wallet screen.");
        closs7walletscreen.click();
        waitForSeconds(3);
        Reporter.writeLog("Closed the 7-Eleven Wallet screen.");
    }

    /**
     * Scrolls to and clicks the 'Pay' button on the checkout screen.
     * Handles both iOS and Android platform-specific scrolling behavior.
     * Waits after the click to allow the payment screen to process.
     *
     * @throws InterruptedException if thread sleep is interrupted
     */
    public void clickpaybutton() throws InterruptedException {
        Reporter.writeLog("Attempting to click on the Pay button.");
        try {
            scrollToText("Pay");
            // paybtn.click();
//            scrollDown();
//            scrollDown();
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                scrollToWebElementiOS("Pay");
                clickElement(paybtn);
            } else {
                scrollToText("Pay");
                waitForElementToAppear(10, paybtn);
                clickElement(paybtn);
                waitForSeconds(4);
            }
            waitForSeconds(15);
            Reporter.writeLog("Successfully clicked the Pay button.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click the Pay button: " + e.getMessage());
            throw e; // Rethrow to preserve method contract
        }
    }


    /**
     * Clicks the "Pay" button on the checkout screen.
     * Scrolls as needed based on the platform (iOS or Android).
     *
     * @throws InterruptedException if thread sleep is interrupted
     */
    public void clickOnPaybutton() throws InterruptedException {
        Reporter.writeLog("Attempting to click on the Pay button.");
        try {
            // scrollToText("Pay");
            // paybtn.click();
            scrollDown();
            scrollDown();

            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                scrollToWebElementiOS("Pay");
                clickElement(paybtn);
            } else {
                scrollToText("Pay");
                clickElement(paybtn);
//            waitForSeconds(4);
            }
//        waitForSeconds(15);

            Reporter.writeLog("Successfully clicked the Pay button.");
        } catch (Exception e) {
            Reporter.writeLog("Error clicking on the Pay button: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Selects the available card on the checkout screen and proceeds to add card details.
     * This method assumes that the card element is already visible.
     */
    public void newCardAdd() {
        Reporter.writeLog("Checking if a card is available on checkout to add new details.");
        try {
            if (cardAvailableOnCheckout.isDisplayed()) {
                cardAvailableOnCheckout.click();
                Reporter.writeLog("Card selected from checkout screen.");
                addCardDetail();
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to add a new card from checkout: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Clicks on the first available credit card from the "Add Credit Card" options.
     * Verifies that the list is not empty before clicking.
     *
     * @throws InterruptedException if wait is interrupted
     */
    public void addedcreditcard() throws InterruptedException {
        Reporter.writeLog("Attempting to click on an available credit card.");
        WaitUtils.waitForSeconds(5);
        try {
            Assert.assertFalse(addcreditcard.isEmpty(), "Add Payment Method displayed");
            clickElement(addcreditcard.get(0));
            Reporter.writeLog("Successfully clicked on the first available credit card.");
        } catch (Exception e) {
            Reporter.writeLog("Error while clicking on added credit card: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Fills in the credit card form with test data and submits it.
     * This method is used to simulate the card addition process on the payment screen.
     */


    public void addCardDetail() {
        Reporter.writeLog("Attempting to add card details.");

        try {
            clickElement(creditCard);
//            clickElement(addCreditCard);
            Reporter.writeLog("Clicked on 'Add Credit Card'.");

            waitForElementToAppear(10, cardNumber);
            typeText(cardNumber, "4242424242424242");
            Reporter.writeLog("Entered card number.");

            typeText(expiryDate, "03/30");
            Reporter.writeLog("Entered expiry date.");

            typeText(cvc, "145");
            Reporter.writeLog("Entered CVC.");

            typeText(zipCode, "75035");
            Reporter.writeLog("Entered ZIP code.");

            typeText(cardHolderName, "Test User");
            Reporter.writeLog("Entered cardholder name.");

            clickElement(addCardBtn);
            Reporter.writeLog("Clicked on 'Add Card' button.");

            waitForSeconds(10);
            Reporter.writeLog("Card added successfully. Waiting for 10 seconds.");
        } catch (Exception e) {
            System.err.println(e.getMessage()); // Preserved as per your preference
            Reporter.writeLog("Error occurred while adding card: " + e.getMessage());
        }
    }

    /**
     * Handles the "Pay" action flow depending on the platform.
     * - Scrolls to the "Pay" button.
     * - Adds a credit card if none exists before initiating payment.
     *
     * @throws InterruptedException if a wait or UI delay operation is interrupted
     */
    public void clickOnpay() throws InterruptedException {
        Reporter.writeLog("Initiating payment flow.");

        try {
            config = Configuration.getInstance().loadConfiguration();
            scrollToText("Pay");

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("Platform detected: Android");

                if (!isElementVisible(10, addcreditcardAndroid, addcreditcardIos)) {

                    Reporter.writeLog("No card detected. Adding credit card on Android.");
                    addedcreditcard();
                    addCardDetail();
                    Reporter.writeLog("Credit Card Added");
                }

            } else {
                Reporter.writeLog("Platform detected: iOS");

                config = Configuration.getInstance().loadConfiguration();
                scrollToText("Pay");

                if (!isElementVisible(10, addcreditcardAndroid, addcreditcardIos)) {
                    Reporter.writeLog("Apple Pay detected, proceeding to add another credit card.");
                    addcreditcard.get(0).click();
                    addCardDetail();
                    scrollToText("Pay");
                    Reporter.writeLog("Credit Card Added");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred in clickOnpay: " + e.getMessage());
        }

        Reporter.writeLog("Payment flow completed.");
    }


    /**
     * Selects the second credit card as the default payment method on iOS.
     * Clicks the default payment method button and then selects the specific card ending with 4242.
     */
    public void selectcreditcardasdefault() {
        try {
            Reporter.writeLog("Attempting to select credit card as default payment method.");

            WebElement selectcredit = iosDriver.findElement(By.xpath("(//XCUIElementTypeButton[@name='PaymentMethodWidget.Default.PaymentMethod'])[2]"));
            selectcredit.click();
            Reporter.writeLog("Clicked on default payment method button.");

            WebElement selectedcreditcart = iosDriver.findElement(By.xpath("//XCUIElementTypeImage[@name='PaymentMethodsSheet.Row.•••• 4242']"));
            selectedcreditcart.click();
            Reporter.writeLog("Selected the credit card ending with 4242 as default.");

        } catch (Exception e) {
            Reporter.writeLog("Exception in selectcreditcardasdefault: " + e.getMessage());
        }
    }

    /**
     * Clicks on the 7-Eleven Wallet option and closes the wallet popup.
     */
    public void clickOn7ElevenWallet() {
        try {
            waitForSeconds(10);
            if (!wallet7Eleven.isEmpty()) {
//            if(config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("Clicking on 7-Eleven Wallet.");
                clickElement(wallet7Eleven.get(0));
                waitForElementToAppear(5, closeBtn7ElevenWalletPopUp);
                clickElement(closeBtn7ElevenWalletPopUp);
                Reporter.writeLog("Closed 7-Eleven Wallet popup.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception in clickOn7ElevenWallet: " + e.getMessage());
        }
    }

    /**
     * Clicks on 'Load With Payment Method' button after validating the Manage Wallet screen.
     */
    public void clickOnLoadWithPaymentMethod() {
        try {
            waitForElementToAppear(10,loadWithPaymentMethod);
//            Assert.assertTrue(manageWallet.isDisplayed(), "'Manage Wallet' screen is not displayed");
//            Reporter.writeLog("'Manage Wallet' screen is displayed.");
            clickElement(loadWithPaymentMethod);
            Reporter.writeLog("Clicked on 'Load With Payment Method'.");
        } catch (Exception e) {
            Reporter.writeLog("Exception in clickOnLoadWithPaymentMethod: " + e.getMessage());
        }
    }


    /**
     * Loads wallet with a specific amount on the 'Load with Payment Method' screen.
     * Selects payment method and completes the load flow based on the platform.
     */
    public void userLoadWalletWithSomeAmount() {
        try {
            Reporter.writeLog("Validating 'Load with Payment Method' screen visibility.");
            Assert.assertTrue(loadWithPaymentMethodScreen.isDisplayed(), "User is not on 'Load with Payment Method' screen");
            Reporter.writeLog("Clicking on $10 load amount.");
            clickElement(load10$);


//            if (config.getPlatform().equalsIgnoreCase("iOS")) {
//                Reporter.writeLog("Platform detected: iOS - Selecting payment method and loading wallet with debit card.");
//                clickElement(paymentMethodInWallet);
//                waitForElementToAppear(2,loadWalletWithDebitCard);
//                clickElement(loadWalletWithDebitCard);
//                waitForSeconds(2);
//            }

            Reporter.writeLog("Clicking on 'Load Wallet' button.");
            clickElement(loadWallet);
            waitForSeconds(5);
            Reporter.writeLog("Wallet loaded with amount successfully.");
            if (isElementPresent(10, autoReloadCloseButton)) {
                Reporter.writeLog("close button is displayed  for PopUp - Want to keep your wallet loaded");
                clickElement(autoReloadCloseButton);
                waitForSeconds(5);
            }

            double initialWallet = RunTimeData.getData("InitialWalletAmount", Double.class);
            double updatedWallet = Math.round((initialWallet + 10) * 100.0) / 100.0;
            Reporter.writeLog("Total wallet amount need to be loaded in wallet  :: " + updatedWallet);
            waitForElementToAppear(5, updatedWalletAmountOnManageWallet);

            double walletLoaded = Double.parseDouble(updatedWalletAmountOnManageWallet.getText().substring(1).trim());
            Reporter.writeLog("Current wallet balance after loading wallet  ::" + walletLoaded);
            Assert.assertTrue(updatedWallet == walletLoaded, "Wallet is not loaded with cash");
            Reporter.writeLog("Amount is successfully loaded in the wallet");
            clickElement(navigateBackButton);
        } catch (Exception e) {
            Reporter.writeLog("Exception in userLoadWalletWithSomeAmount: " + e.getMessage());
        }
    }

    public void userLoadAmountToTheWalletAndClickOnLoadWallet(String amount) {
        WebElement amountToBeLoaded;
        try {
            waitForElementToAppear(5, loadWithPaymentMethodScreen);
            Assert.assertTrue(loadWithPaymentMethodScreen.isDisplayed(), "User is not on 'Load with Payment Method' screen");
            Reporter.writeLog("'Load with Payment Method' screen is displayed");

            if (config.getPlatform().equalsIgnoreCase("IOS")) {
                amountToBeLoaded = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@label='Load amount " + amount + " double tap to activate' or @label='" + amount + "']"));

            } else {
                amountToBeLoaded = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + amount + "' and contains(@content-desc,'Load Amount')]/parent::android.view.View"));

            }
            Reporter.writeLog("Loading amount '" + amount + "' to the wallet");
            clickElement(amountToBeLoaded);

            Reporter.writeLog("Clicking on 'Load Wallet' button");
            clickElement(loadWallet);
            waitForSeconds(5);
            Reporter.writeLog("Wallet loaded with amount successfully");

//           verifyGreenToastMessage(""+amount+" loaded to Wallet and you earned 3000 points!");

            if (isElementPresent(10, autoReloadCloseButton)) {
                Reporter.writeLog("close button is displayed  for PopUp - Want to keep your wallet loaded");
                clickElement(autoReloadCloseButton);
                waitForSeconds(5);
            }

            Assert.assertTrue(manageWallet.isDisplayed(), "'Manage Wallet' screen is not displayed");
            Reporter.writeLog("'Manage Wallet' screen is displayed.");
            waitForElementToAppear(3, walletAmountOnManageWallet);
            double amountInWallet = Double.parseDouble(walletAmountOnManageWallet.getText().substring(1).trim());
            Reporter.writeLog("Amount in Wallet: " + amountInWallet);

        } catch (Exception e) {
            Reporter.writeLog("Exception in userLoadAmountToTheWalletAndClickOnLoadWallet: " + e.getMessage());
        }

    }

    public void userLoadAmountToTheWalletAndVerifyGreenToastMessage(String amount, String greenToastMessage) {
        WebElement amountToBeLoaded;
        try {
            waitForElementToAppear(10, loadWithPaymentMethodScreen);
            Assert.assertTrue(loadWithPaymentMethodScreen.isDisplayed(), "User is not on 'Load with Payment Method' screen");
            Reporter.writeLog("'Load with Payment Method' screen is displayed");

            if (config.getPlatform().equalsIgnoreCase("IOS")) {
//                amountToBeLoaded = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@label='Load amount " + amount + " double tap to activate' or @label='" + amount + "']"));
                amountToBeLoaded = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@label='Load amount " + amount + " double tap to activate' or contains(@label,'" + amount + "') and @name ='LoadPaymentView.LoadPaymentButtonsView']"));
            } else {
                amountToBeLoaded = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + amount + "' and contains(@content-desc,'Load Amount')]/parent::android.view.View"));

            }
            Reporter.writeLog("Loading amount '" + amount + "' to the wallet");
            clickElement(amountToBeLoaded);

            Reporter.writeLog("Clicking on 'Load Wallet' button");
            waitForElementToAppear(10,loadWallet);
            elementToBeClickable(loadWallet);
            clickElement(loadWallet);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForSeconds(2);
            } else {
                waitForSeconds(5);
            }
            Reporter.writeLog("Wallet loaded with amount successfully");

//            verifyGreenToastMessage(greenToastMessage);
            if (!gotIt.isEmpty()) {
                waitForElementToAppear(10,gotIt.get(0));
                waitForSeconds(10);
                clickElement(gotIt.get(0));
                Reporter.writeLog("Clicked on GOT IT.");
            }
            waitForSeconds(10);
            Reporter.writeLog("Wallet bottom sheet displayed.");
            if (isElementPresent(10, autoReloadCloseButton)) {
                Reporter.writeLog("close button is displayed  for PopUp - Want to keep your wallet loaded");
                elementToBeClickable(autoReloadCloseButton);
                clickElement(autoReloadCloseButton);
                waitForSeconds(5);
            }
            Reporter.writeLog("Wallet bottom sheet closed.");
            if (!gotIt.isEmpty() && isElementPresent(5, gotIt.get(0))) {
                waitForElementToAppear(10,gotIt.get(0));
                clickElement(gotIt.get(0));
                Reporter.writeLog("Clicked on GOT IT.");
            }
            if (isElementPresent(10, autoReloadCloseButton)) {
                Reporter.writeLog("close button is displayed  for PopUp - Want to keep your wallet loaded");
                elementToBeClickable(autoReloadCloseButton);
                clickElement(autoReloadCloseButton);
                waitForSeconds(5);
            }
            Assert.assertTrue(manageWallet.isDisplayed(), "'Manage Wallet' screen is not displayed");
            Reporter.writeLog("'Manage Wallet' screen is displayed.");
            waitForElementToAppear(3, walletAmountOnManageWallet);
            double amountInWallet = Double.parseDouble(walletAmountOnManageWallet.getText().substring(1).trim());
            Reporter.writeLog("Amount in Wallet: " + amountInWallet);

        } catch (Exception e) {
            Reporter.writeLog("Exception in userLoadAmountToTheWalletAndClickOnLoadWallet: " + e.getMessage());
        }

    }

    /**
     * Taps on the "Pay" button depending on the platform (Android or iOS).
     * Scrolls to the "Pay" button before clicking and waits after the click.
     *
     * @throws InterruptedException if the thread sleep is interrupted
     */
    public void tapOnPayButton() throws InterruptedException {
        try {
            Reporter.writeLog("Attempting to tap on Pay button.");

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("Platform detected: Android - Scrolling to and clicking Pay button.");
                scrollToText("Pay");
                paybtn.click();
            } else {
                Reporter.writeLog("Platform detected: iOS - Scrolling to and clicking Pay button.");
                scrollToWebElementiOS("Pay");
                paybtn.click();
            }

            waitForSeconds(15);
            Reporter.writeLog("Tapped on Pay button successfully and waited for 15 seconds.");
        } catch (Exception e) {
            Reporter.writeLog("Exception in tapOnPayButton: " + e.getMessage());
        }
    }


    /**
     * Adds a credit or debit card depending on the platform.
     * For Android, it adds the card if no card is present.
     * For iOS, it handles Apple Pay scenario and adds another card.
     *
     * @throws InterruptedException if interrupted during wait
     */
    public void AddCreditorDebitDetails() throws InterruptedException {
        try {
            config = Configuration.getInstance().loadConfiguration();

            if (config.getPlatform().equalsIgnoreCase("Android")) {
//                if (!isElementVisible(10, addcreditcardAndroid, addcreditcardIos)){
//                    if(!isElementVisible(10,creditCardAndroid,creditCardIos)){
                Reporter.writeLog("Android platform: Adding credit card.");
//                    addedcreditcard();
                addCardDetail();
                Reporter.writeLog("Credit Card Added on Android.");
//                }
            } else {
                if (!isElementVisible(10, addcreditcardAndroid, addcreditcardIos)) {
                    Reporter.writeLog("iOS platform: Apple Pay detected, proceeding to add another credit card.");
//                    addcreditcard.get(0).click();
                    addCardDetail();
//                    scrollToText("Pay");
                    Reporter.writeLog("Credit Card Added on iOS.");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception in AddCreditorDebitDetails: " + e.getMessage());
        }
    }

    public void clickOnNewlyAddedPaymentMethodChevron() throws InterruptedException, IOException {
        try {
            if (!addcreditcard.isEmpty()) {
                clickElement(addcreditcard.get(2));
                Reporter.writeLog("Clicked on 7-Eleven Additional Payment chevron ");
            } else {
                String imagePath = "src/main/resources/imgElements/Add_Payment_Plus.png";
                WebElement element = findElementByImage(imagePath);

                // interact with the element
                element.click();
                Reporter.writeLog("Successfully found and clicked the element by image: " + imagePath);
            }

        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to find/click image-based element: " + e.getMessage());
            e.printStackTrace(); // Optional: helpful in debugging
        }
    }

    public void verifyUserGotTheAlertDeletePayment() {
        try {
            if (!validateDeleteAlert.isEmpty()) {
                Reporter.writeLog("'Delete payment method?' alert displayed, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("'Delete payment method?' alert is unexpectedly not visible.");
                Assert.fail("'Delete payment method?' alert should be visible.");
            }

            Assert.assertEquals(cancelBtn.getText(), "Cancel");
            Reporter.writeLog("Cancel button is visible");

            Assert.assertEquals(deleteBtn.getText(), "Delete");
            Reporter.writeLog("Delete button is visible");


        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }

    public void verifyPaymentMethodDeletedAlert() {

        try {
            waitForElementToAppear(20, paymentMethodDeletedAlert);
            assertEquals(paymentMethodDeletedAlert.getText(), "Payment Method Deleted", "Alert title mismatch");
            Reporter.writeLog("Payment Method Deleted alert is displayed correctly.");
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception occurred: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }

    public void clickOnOkButton() {
        try {
            clickElement(clickOk);
            Reporter.writeLog("Successfully clicked on the OK button.");
            waitForSeconds(3);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking OK button: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected exception occurred while clicking the OK button.");
        }
    }

    public void clickOnChangeButton() {
        try {
            waitForElementToAppear(7, changeButton);
            Reporter.writeLog("Attempting to click on Change button");
            clickElement(changeButton);
            Reporter.writeLog("Clicked on Change button successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on Change button: " + e.getMessage());
            throw new RuntimeException("Failed to click on Change button", e);
        }

    }

    public void selectOtherPayment() {
        try {
            if(config.getPlatform().equalsIgnoreCase("android")) {
                if (!selectOtherPayment.isEmpty()) {
                    clickElement(selectOtherPayment.get(0));
                } else {
                    Reporter.writeLog("Attempting to click on Select any other payment.");
                    clickElement(selectAnyPayment);
                }
            }else{
                clickElement(selectOtherPayment.get(0));
                if(applyButton.isEmpty()){
                    clickElement(selectOtherPayment.get(1));
                }
            }
            Reporter.writeLog("Clicked on Default payment successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on Select any other payment " + e.getMessage());
            throw new RuntimeException("Failed to click on Select any other payment", e);
        }

    }

    public void clickApplyButton() {
        int count = 1;
        try {
            Reporter.writeLog("Attempting to click on Apply button");
//            while (!selectApplyButton.isEnabled() && count <= 5) {
//                WaitUtils.waitForSeconds(3);
//                count++;
//            }
            waitForElementToAppear(15,selectApplyButton);
            selectApplyButton.click();
            if(config.getPlatform().equalsIgnoreCase("android")) {
                for (int i = 0; i < 2; i++) {
                    if (!selectApplyButtonAgain.isEmpty()) {
                        WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(15));
                        WebElement apply = wait.until(ExpectedConditions.presenceOfElementLocated(
                                By.xpath("//android.widget.Button[@text='Apply' and @enabled='true']")
                        ));
                        wait.until(ExpectedConditions.elementToBeClickable(apply)).click();
                    } else {
                        break;
                    }
                }
            }
            Reporter.writeLog("Clicked on Apply button successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on Apply button " + e.getMessage());
            throw new RuntimeException("Failed to click on Apply button", e);
        }

    }

    public void verifyDefaultPaymentMethod(String paymentMethod) {
        String label = null;
        try {
            switch (paymentMethod.toLowerCase()) {
                case "wallet":
                    label = defaultPaymentForWallet.getText();
                    break;
                case "credit or debit card":
                    label = verifydefaultpayment.getText();
                    break;
                default:
                    Assert.fail("Given payment method is not available in the defined list");
            }
            Assert.assertEquals(label, "Default", "Validation failed: Label not set as 'Default' for " + paymentMethod + "");
            Reporter.writeLog("Validation passed: Label set as 'Default' for " + paymentMethod + "");

        } catch (Exception e) {
            Reporter.writeLog("Error while verifying default label: " + e.getMessage());
        }
    }

    public void clickOnDefaultToggle() {
        try {
            waitForElementToAppear(5,clickToggleBtn);
            if(clickToggleBtn.isDisplayed()) {
                clickElement(clickToggleBtn);
                Reporter.writeLog("Successfully clicked on the Default toggle.");
            } else {
                Reporter.writeLog("Toggle is not displayed, So skipped it");
            }
            waitForSeconds(5);
        }catch (TimeoutException e) {
            Reporter.writeLog("Default toggle not present. Skipping safely.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error when clicking Default toggle: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected exception occurred while clicking the Default toggle.");
        }
    }

    public void tapBackButtoninnav() {
        try {
            waitForElementToAppear(5, backButtonnav);
            clickElement(backButtonnav);
        } catch (Exception e) {
            throw new RuntimeException("Failed to tap the back button", e);
        }
    }

    public void addDebitCardDetailsAndDefaultToggleShouldBeOn(String cardNum, String expiry, String cvcNum, String zip, String name) {
        try {
            waitForSeconds(2);
            typeText(cardNumberField, cardNum);
            typeText(expiryDate, expiry);
            typeText(cvc, cvcNum);
            typeText(zipCode, zip);
            typeText(CardHolderNameField, name);
            clickElement(clickToggle);
            waitForSeconds(5);
//            clickElement(addCardBtn);
            addCardBtn.click();
            waitForSeconds(9);
            Reporter.writeLog("Added debit card details successfully");
        } catch (Exception e) {
            Reporter.writeLog("Failed to add debit card details: " + e.getMessage());
            e.printStackTrace();
        }
    }


    public void userClickOnAutoReload() {
        clickElement(autoReloadArrow);
    }

    public void turnOnAutoReload() {
        if (!validateAutoReloadOff.isEmpty()) {
            waitForElementToAppear(10,autoReloadOn);
            clickElement(autoReloadOn);
        } else {
            Reporter.writeLog("Auto-Reload is either On or Auto-Reload off element is unexpectedly not visible.");
        }
    }

    public void userClickOnDeleteIcon() {
        try {
            waitForElementToAppear(15,clickOnDeleteIcon);
            Assert.assertTrue(clickOnDeleteIcon.isDisplayed());
            clickElement(clickOnDeleteIcon);
            Reporter.writeLog("Clicked the delete icon successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on delete icon: " + e.getMessage());
            Assert.fail("Test failed due to exception", e);
        }
    }

    public void clickOnDeleteButton() {
        try {
            waitForElementToAppear(7,clickDelete);
            clickElement(clickDelete);
            waitForSeconds(10);
            Reporter.writeLog("Clicked the delete button successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on delete button: " + e.getMessage());
        }
    }

    public void clickOnNonDefaultCard() {
        try {
            Actions actions;
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                actions = new Actions(iosDriver);

            } else {
                actions = new Actions(androidDriver);
            }
            actions.moveToElement(clickNonDefaultCardArrow).click().perform();
            Reporter.writeLog("Clicked the non-default card arrow successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click the non-default card arrow: " + e.getMessage());
        }
    }


    public void tapOnSaveBtn() {
        waitForSeconds(3);
        By saveBtnBy;
        if (config.getPlatform().equalsIgnoreCase("IOS")) {
            waitForElementToAppear(5, clickPaymentMethod);
            clickElement(clickPaymentMethod);
            waitForElementToAppear(5, selectDefaultCard);
            clickElement(selectDefaultCard);

            saveBtnBy = By.xpath("//XCUIElementTypeButton[@label='Save']");

            if (!iosDriver.findElements(saveBtnBy).isEmpty()) {
                iosDriver.findElements(saveBtnBy).get(0).click();
                Reporter.writeLog("Save button clicked");
            } else {
                Reporter.writeLog("Save button not present, skipping click");
                tapBackButton();
            }
//            clickElement(tapSaveBtn);
            waitForSeconds(5);
        } else {
            waitForElementToAppear(5, clickPaymentMethod);
            clickElement(clickPaymentMethod);
            waitForElementToAppear(5, selectDefaultCard);
            clickElement(selectDefaultCard);

            saveBtnBy = By.xpath("//android.widget.Button[@text='Save']");

            if (!androidDriver.findElements(saveBtnBy).isEmpty()) {
                androidDriver.findElements(saveBtnBy).get(0).click();
                Reporter.writeLog("Save button clicked");
            } else {
                Reporter.writeLog("Save button not present, skipping click");
                tapBackButton();
            }
//            clickElement(tapSaveBtn);
            waitForSeconds(5);
        }

        if(!manageWalletTitle.isEmpty()){
            waitForElementToAppear(20,manageWalletTitle.get(0));
        }
    }


    public void userShouldBeAbleToSeeUsedForWalletAutoReloadIsEnabled() {
        try {
            waitForElementToAppear(5, verifyAutoReloadLabel.get(0));
            if (!verifyAutoReloadLabel.isEmpty()) {
                Reporter.writeLog("'Used for wallet Auto Reload' element is visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("'Used for wallet Auto Reload' element is unexpectedly not visible.");
                Assert.fail("'Used for wallet Auto Reload' should be not visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking 'Used for wallet Auto Reload' visibility: " + e.getMessage());
            Assert.fail("Unexpected error occurred while checking 'Used for wallet Auto Reload' visibility.");
        }
    }


    public void clickNotNow() {
        try {
            clickElement(clickNotNowbtn);
            Reporter.writeLog("Successfully clicked on the Not Now button.");
            waitForSeconds(5);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking Not Now button: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected exception occurred while clicking the Not Now button.");
        }
    }


    public void verifyAutoReloadOff() {
        try {
            waitForSeconds(5);
            if (!validateAutoReloadOff.isEmpty()) {
                Reporter.writeLog("Auto-Reload OFF element is visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Auto-Reload is either On or Auto-Reload off element is unexpectedly not visible.");
                Assert.fail("Auto-Reload is either ON or Auto-Reload OFF element is not visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Auto-Reload OFF visibility: " + e.getMessage());
            Assert.fail("Unexpected error occurred while checking Auto-Reload OFF visibility.");
        }
    }

    public void verifyAutoReloadOn() {
        try {
            waitForSeconds(5);
            if (!validateAutoReloadOn.isEmpty()) {
                Reporter.writeLog("Auto-Reload 'On' element is visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Auto-Reload is either 'OFF' or Auto-Reload 'ON' element is unexpectedly not visible.");
                Assert.fail("Auto-Reload is either 'OFF' or Auto-Reload 'ON' element is not visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Auto-Reload 'ON' visibility: " + e.getMessage());
            Assert.fail("Unexpected error occurred while checking Auto-Reload 'ON' visibility.");
        }
    }

    public void verifyAutoReloadOnHold() {
        try {
            waitForSeconds(5);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                swipeVerticallyAndroid(500, 200, 200);
            } else {
                swipeVerticallyIOS(500,200,200);
            }
            if (!autoReloadOnHold.isEmpty()) {
                Reporter.writeLog("Auto-Reload 'On-Hold' element is visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Auto-Reload is either 'OFF/ON' or Auto-Reload 'On-Hold' element is unexpectedly not visible.");
                Assert.fail("Auto-Reload is either 'OFF/ON' or Auto-Reload 'On-Hold' element is not visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Auto-Reload 'On-Hold' visibility: " + e.getMessage());
            Assert.fail("Unexpected error occurred while checking Auto-Reload 'On-Hold' visibility.");
        }
    }

    public void clickOnEBT() {
        waitForSeconds(6);
        clickElement(clickEBT);
    }


    public void addEBTcard(String cardNumber) {
        waitForSeconds(2);
        clickElement(addEBT);
        typeText(addEBT, cardNumber);
        clickElement(addCardBtn);
        waitForSeconds(10);
    }


    public void validateEBTPaymentAlongWithNewLabel() {
        try {
            if (!ebtLabel.isEmpty()) {
                Reporter.writeLog("EBT Payment Option is visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("EBT Payment Option is unexpectedly not visible.");
                Assert.fail("EBT Payment Option should be visible.");
            }

            if (!newLabel.isEmpty()) {
                Reporter.writeLog("New Label is visible.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("New Label is not visible.");
                Assert.fail("New Label is not visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking EBT Payment option and New Label: " + e.getMessage());
            Assert.fail("Unexpected error occurred while checking EBT Payment option and New Label");
        }
    }


    public void validateUserIsOnAddEBTCardPageAndAboutSNAPIsDisplayed() {
        try {
            if (!addEBTCardScreen.isEmpty()) {
                Reporter.writeLog("Add EBT Card screen is visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Add EBT Card screen is unexpectedly not visible.");
                Assert.fail("Add EBT Card screen should be visible.");
            }

            if (!aboutSnap.isEmpty()) {
                Reporter.writeLog("About SNAP is visible.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("About SNAP is not visible.");
                Assert.fail("About SNAP is not visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Add EBT Card Screen and About SNAP Visibility: " + e.getMessage());
            Assert.fail("Unexpected error occurred while checking Add EBT Card Screen and About SNAP Visibility");
        }
    }


    public void modifyExpiryOfCard(String expiry) {
        try {
            Reporter.writeLog("Attempting to modify card expiry to: " + expiry);

            modifiedExpiry.click();
            Reporter.writeLog("Focused expiry field.");

            if(config.getPlatform().equalsIgnoreCase("android")) {
                modifiedExpiry.clear(); // Better than multiple BACK_SPACE
            }else{
                modifiedExpiry.click();
                for (int i = 0; i < 4; i++) {
                    modifiedExpiry.sendKeys(Keys.DELETE);
                }
            }
            Reporter.writeLog("Cleared existing expiry field.");

            String expiryToType = expiry;
            if (config.getPlatform().equalsIgnoreCase("IOS")) {
                // Send in format iOS expects
                expiryToType = expiry.replaceAll("/", "");
            }

            modifiedExpiry.sendKeys(expiryToType);
            Reporter.writeLog("Entered new expiry date: " + expiry);

            // Hide keyboard
            try {
                if (config.getPlatform().equalsIgnoreCase("IOS")) {
                    iosDriver.hideKeyboard();
                } else {
                    androidDriver.hideKeyboard();
                }
            } catch (Exception ignored) {}

            clickElement(tapSaveBtn);
            Reporter.writeLog("Clicked on Save button.");
            waitForSeconds(2); // Small wait for UI to update
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while modifying card expiry: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to modify card expiry due to exception: " + e.getMessage());
        }
    }



    public void verifyModifiedExpiry(String expDate) {
        if(config.getAppName().equalsIgnoreCase("7Eleven")) {
            tapBackButton();
            clickOnPaymentMethod();
        }
        List<WebElement> expiry;

        try {
            if (config.getPlatform().equalsIgnoreCase("IOS")) {
//                expiry = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@label,'Exp " + expDate + "')]"));
                WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(30));
                expiry = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//XCUIElementTypeStaticText[contains(@label,'Exp " + expDate + "')]")));

            } else {
//                expiry = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='Exp " + expDate + "']"));
               WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(10));
               expiry = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//android.widget.TextView[@text='Exp " + expDate + "']")));

            }
            waitForSeconds(3);
            if (!expiry.isEmpty()) {
                Reporter.writeLog("Expiry Date " + expDate + " is visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Expiry date element with 'Exp " + expDate + "' not visible.");
                Assert.fail("Expected expiry element with 'Exp " + expDate + "' not found.");
            }

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while verifying modified expiry date: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected error occurred while verifying modified expiry date: " + e.getMessage());
        }
    }

    public void selectOtherPaymentWallet() {
        try {
            Reporter.writeLog("Attempting to click on Select any other payment.");
            clickElement(selectAnyPaymentWallet);
            Reporter.writeLog("Clicked on Default payment successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on Select any other payment " + e.getMessage());
            throw new RuntimeException("Failed to click on Select any other payment", e);
        }
    }

    public void verifiesDefaultIsShowingOnWallet(String walletName) {
        List<WebElement> defaultWallet;
        waitForSeconds(5);
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                defaultWallet = androidDriver.findElements(
                        By.xpath("//android.widget.TextView[contains(@text,'" + walletName + "')]/following-sibling::android.widget.TextView[1]")

                );
            } else {
                defaultWallet = iosDriver.findElements(
                        By.xpath("//XCUIElementTypeStaticText[contains(@value, '" + walletName + "')]//following-sibling::XCUIElementTypeStaticText[1]")
                );
            }

            if (!defaultWallet.isEmpty()) {
                Reporter.writeLog("7-Eleven Wallet is default.");
                Assert.assertTrue(true);
                waitForSeconds(2);
            } else {
                Reporter.writeLog("7-Eleven Wallet is not default.");
                Assert.fail("7-Eleven Wallet is not default.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking 7-Eleven Wallet is default.: " + e.getMessage());
            Assert.fail("Unexpected error while checking 7-Eleven Wallet is default.");
        }

    }

    public void verifyGreenToastMessage(String message) {
        boolean status;
        if (message != null && !message.isEmpty()) {
            String elm;
            WebElement element;
            WebDriverWait wait;
            if(config.getPlatform().equalsIgnoreCase("android")) {
                elm=String.format("//android.widget.TextView[contains(@text,'%s')]",message);
//                element = androidDriver.findElement(By.xpath(elm));
                wait = new WebDriverWait(androidDriver, Duration.ofSeconds(60));
                element =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elm)));
            } else {
                elm = String.format("//*[contains(@label,'%s')]", message);
//                element = iosDriver.findElement(By.xpath(elm));
                 wait = new WebDriverWait(iosDriver, Duration.ofSeconds(60));
                element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elm)));
            }
            if (element.isDisplayed()) {
                Assert.assertTrue(true);
                Reporter.writeLog("Green toast message: '" + message + "' is displayed");
            } else {
                Reporter.writeLog("Green toast message: '" + message + "' is not displayed");
            }
        } else {
            Reporter.writeLog("Green toast message passed as either NULL/EMPTY,hence skipped the validation");
        }
    }

    public void clickBackButtonInManageWalletScreen(){
        waitForSeconds(5);
        Reporter.writeLog("Clicking on back button in Manage Wallet screen");
        backFromManageWallet.click();
        Reporter.writeLog("Successfully clicked on the back button");
        boolean status = isElementPresent(15,backFromManageWallet);
        if(status){
            backFromManageWallet.click();
        }
    }


    public void verifyToolTipMessagesForMinimumBalanceAndReloadAmount() {
        try {
            waitForElementToAppear(5, minimumBalanceInfoIcon);
            if (minimumBalanceInfoIcon.isDisplayed()) {
                clickElement(minimumBalanceInfoIcon); //To expand
                Assert.assertTrue(minimumBalanceToolTipMsg.isDisplayed(), "Minimum Balance: Tool tip message is not displayed on clicking on info icon");
                Reporter.writeLog("Minimum Balance-Tool tip message: '" + minimumBalanceToolTipMsg.getText() + "' is displayed");
                clickElement(minimumBalanceToolTipMsg); // To close
            } else {
                Assert.fail("Minimum Balance Info icon is not displayed");
            }
            if (reloadAmountInfoIcon.isDisplayed()) {
                clickElement(reloadAmountInfoIcon); //To expand
                Assert.assertTrue(reloadAmountToolTipMsg.isDisplayed(), "Reload Amount: Tool tip message is not displayed on clicking on info icon");
                Reporter.writeLog("Reload Amount-Tool tip message: '" + reloadAmountToolTipMsg.getText() + "' is displayed");
                clickElement(reloadAmountToolTipMsg); // To close
            } else {
                Assert.fail("Reload Amount Info icon is not displayed");
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception in verifyToolTipMessagesForMinimumBalanceAndReloadAmount : " + e.getMessage());
        }
    }

    public void verify7ElevenWalletIsDisplayed() {
        WaitUtils.waitForSeconds(5);
        scrollDown();
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForElementToAppear(15, wallet.get(0));
            Assert.assertTrue(wallet.get(0).isDisplayed(), "7-Eleven Wallet is not displayed");
            Reporter.writeLog("7-Eleven Wallet is displayed as expected");
        } else {
            isTextDisplayed("7-Eleven Wallet");
            Reporter.writeLog(String.format("'%s' text is present on screen as expected", "7-Eleven Wallet"));
        }
    }

    public void verifyWalletNotSupportedBanner() {
        try {
            waitForElementToAppear(3, getWebElement("Payment Methods"));
            Assert.assertTrue(getWebElement("Payment Methods").isDisplayed(), "'Payment Methods' page is not displayed");
            Reporter.writeLog("'Payment Methods' page is displayed");

            waitForElementToAppear(10, walletNotSupportedBanner);
            Assert.assertTrue(walletNotSupportedBanner.isDisplayed(), "Wallet not supported banner is not displayed");
            Reporter.writeLog("Banner with text: '7-Eleven Wallet not supported at this location' is displayed as expected");
        } catch (Exception e) {
            Reporter.writeLog("Exception while verifying wallet not supported banner in Payment methods screen : " + e.getMessage());
            Assert.fail("Unexpected error while verifying wallet not supported banner in Payment methods screen");
        }
    }

    public void validateLearnMoreHyperlinkInManageWallet() {
        try {
            Assert.assertTrue(manageWallet.isDisplayed(), "'Manage Wallet' screen is not displayed");
            Reporter.writeLog("'Manage Wallet' screen is displayed.");
            if (learnMoreHyperlink.isDisplayed()) {
                Assert.assertTrue(learnMoreHyperlink.isDisplayed(), "'Learn More' hyperlink is not displayed");
                Reporter.writeLog("'Learn More' hyperlink is displayed as expected");
                clickElement(learnMoreHyperlink);

                waitForElementToAppear(5, learnMoreTitle);
                Assert.assertTrue(learnMoreTitle.isDisplayed(), "Title: 'Learn More' is not displayed in the bottom sheet");
                Reporter.writeLog("Title: 'Learn More' is displayed in the bottom sheet");

                Assert.assertTrue(sevenElevenWalletSubTitle.isDisplayed(), "Sub Title Text: '7-ELEVEN WALLET' is not displayed in the bottom sheet");
                Reporter.writeLog("Sub Title Text: '7-ELEVEN WALLET' is displayed in the bottom sheet");

                Assert.assertTrue(learnMoreBSText1.isDisplayed(), "Text1: '" + learnMoreBSText1.getText() + "' is not displayed in the bottom sheet");
                Reporter.writeLog("Text1: '" + learnMoreBSText1.getText() + "' is displayed in the bottom sheet");

                Assert.assertTrue(learnMoreBSText2.isDisplayed(), "Text2: '" + learnMoreBSText2.getText() + "' is not displayed in the bottom sheet");
                Reporter.writeLog("Text2: '" + learnMoreBSText2.getText() + "' is displayed in the bottom sheet");

                Assert.assertTrue(learnMoreBSText3.isDisplayed(), "Text3: '" + learnMoreBSText3.getText() + "' is not displayed in the bottom sheet");
                Reporter.writeLog("Text3: '" + learnMoreBSText3.getText() + "' is displayed in the bottom sheet");

                Assert.assertTrue(learnMoreBSText4.isDisplayed(), "Text4: '" + learnMoreBSText4.getText() + "' is not displayed in the bottom sheet");
                Reporter.writeLog("Text4: '" + learnMoreBSText4.getText() + "' is displayed in the bottom sheet");

                Assert.assertTrue(termsAndLimitation.isDisplayed(), "Text5: '" + termsAndLimitation.getText() + "' is not displayed in the bottom sheet");
                Reporter.writeLog("Text5: '" + termsAndLimitation.getText() + "' is displayed in the bottom sheet");

                Assert.assertTrue(gotItOrOkButton.isDisplayed(), "'Got It/OK' button is not displayed in the bottom sheet");
                Reporter.writeLog("'Got It/OK' button is displayed in the bottom sheet");
            } else {
                Assert.fail("'Learn More' hyperlink does not exist");
            }
        } catch (Exception e) {
            Reporter.writeLog("Error while validating Learn More hyperlink " + e.getMessage());
        }
    }

    public void validate7ElevenWalletTermsAndConditionsHyperlinkInAutoReloadPage() {
        try {
            waitForElementToAppear(5, TermsAndConditionsHyperlink);
            if (TermsAndConditionsHyperlink.isDisplayed()) {
                Assert.assertTrue(TermsAndConditionsHyperlink.isDisplayed(), "'7-Eleven Wallet Terms & Conditions' hyperlink is not displayed");
                Reporter.writeLog("'7-Eleven Wallet Terms & Conditions' hyperlink is displayed");
//                clickElement(TermsAndConditionsHyperlink);
//                TermsAndConditionsHyperlink.click();
//                waitForElementToAppear(10, TermsAndConditionsPage);
//                Assert.assertTrue(TermsAndConditionsPage.isDisplayed(), "'7-Eleven Wallet Terms & Conditions' page is not displayed");
//                Reporter.writeLog("User directed to '7-Eleven Wallet Terms & Conditions' page as expected");
            } else {
                Assert.fail("'7-Eleven Wallet Terms & Conditions' hyperlink does not exist");
            }
        } catch (Exception e) {
            Reporter.writeLog("Error while validating '7-Eleven Wallet Terms & Conditions' hyperlink " + e.getMessage());
            Assert.fail("Unexpected error while verifying '7-Eleven Wallet Terms & Conditions' hyperlink");
        }
    }

    public void verifyWalletIsDisabledBanner() {
        try {
            WaitUtils.waitForSeconds(3);
            waitForElementToAppear(20, paymentMethodsPageTitle);
            Assert.assertTrue(paymentMethodsPageTitle.isDisplayed(), "'Payment Methods' page is not displayed");
            Reporter.writeLog("'Payment Methods' page is displayed");

            if(!walletIsDisabledBanner.isEmpty()) {
                waitForElementToAppear(7, walletIsDisabledBanner.get(0));
                Assert.assertTrue(walletIsDisabledBanner.get(0).isDisplayed(), "Wallet is disabled banner is not displayed");
            }

//            boolean status = isElementPresent(5,walletIsDisabledBanner);
//            if(status) {
//                Assert.assertTrue(walletIsDisabledBanner.isDisplayed(), "Wallet is disabled banner is not displayed");
//                Reporter.writeLog("Banner with text: '" + walletIsDisabledBanner.getText() + "' is displayed as expected");
//            } else {
//                if (config.getPlatform().equalsIgnoreCase("iOS")) {
//                    Assert.assertTrue(walletIsDisabledBannerIOS.isDisplayed(), "Warning Triangle and Wallet is disabled banner is not displayed");
//                    Reporter.writeLog("Warning Triangle & Banner with text: 'Wallet is disabled for your security. To restore access contact Support at (800) 255-0711' is displayed as expected");
//                } else {
//                    Assert.fail("Platform detected-Android, hence there is no separate logic defined in case of 'Wallet is disabled banner' not found");
//                }
//            }
        } catch (Exception e) {
            Reporter.writeLog("Exception while verifying wallet is disabled banner in Payment methods screen : " + e.getMessage());
        }
    }

    public void verifyWalletIsDisabledInProfile() {
        Assert.assertTrue(walletIsDisabledInProfile.isDisplayed(), "Wallet is not disabled in profile");
        Reporter.writeLog("Wallet is disabled in profile as expected");
    }

    public void verify7ElevenWalletPaymentStateIsGrayedOut() {
        sevenElevenWalletInPayment.click();
        Reporter.writeLog("Clicked on 7-Eleven wallet payment method");
        Assert.assertTrue(paymentMethodsPageTitle.isDisplayed(), "'Payment Methods' page is not displayed, hence 7-Eleven Wallet not in 'Disabled/Grayed out' state");
        Reporter.writeLog("'Payment Methods' page is still displayed, hence 7-Eleven Wallet is in 'Disabled/Grayed out' state as expected");
    }

    public void clickOnPayPal() {
        try {
            clickElement(clickPaypal);
            Reporter.writeLog("Successfully clicked on PayPal button.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking PayPal button: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected exception occurred while clicking the PayPal button.");
        }
    }


    public void changeRadioButtonOfAutoReload() {
        try {
            Reporter.writeLog("Attempting to click on default card auto-reload.");
            clickElement(changeRadioBtn);
            Reporter.writeLog("Clicked on Default payment for auto-reload successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on default card auto-reload. " + e.getMessage());
            throw new RuntimeException("Failed to click on default card auto-reload.", e);
        }
    }


    public void changePaymentMethodForAutoReload() {
        waitForElementToAppear(10, changePayment);
        clickElement(changePayment);
    }

    public void clickOnTheCheckBalance() {
        try {
            clickElement(checkBalance);
            Reporter.writeLog("Successfully clicked on the Check Balance.");
            waitForSeconds(5);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking on Check Balance button: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected exception occurred while clicking on Check Balance button.");
        }
    }


    public void ebtPinNumber(String ebtPin) {

        try {
            waitForSeconds(3);
            clickElement(ePIN);
            typeText(ePIN, ebtPin);
            waitForSeconds(8);
            System.out.println("EBT PIN entered successfully.");
        } catch (Exception e) {
            System.err.println("Error while entering EBT PIN: " + e.getMessage());
            e.printStackTrace();
        }
    }


    public void clickOnTheSubmitButton() {
        try {
            clickElement(clickSubmitButton);
            Reporter.writeLog("Successfully clicked on the Submit button.");
            waitForSeconds(5);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking on Submit button: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected exception occurred while clicking on Submit button.");
        }

    }

    public void userSeeTheAvailableBalanceDateAndTimeCorrectly() {

        try {
            waitForElementToAppear(10, seeTheAvailableBalance);
            String balanceText = seeTheAvailableBalance.getText();
            double balanceamount = Double.parseDouble(balanceText.replaceAll("[^0-9.]", ""));
            RunTimeData.setData("EBT_Balance", balanceamount);
            Reporter.writeLog("Balance text found: " + balanceText);

            Assert.assertTrue(
                    balanceText.contains("Balance"), "Text does not contain 'Balance'. Actual: " + balanceText
            );

            waitForElementToAppear(10, seeTheDateAndTime);
            String dateTimeText = seeTheDateAndTime.getText();
            Reporter.writeLog("Date/Time text found: " + dateTimeText);

            Assert.assertTrue(
                    dateTimeText.contains("As of"), "Text does not contain 'As of'. Actual: " + dateTimeText
            );

            Reporter.writeLog("Balance and Date/Time labels are displayed correctly.");
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception occurred: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }

    }

    public void clickOnGotItButton() {
        try {
            waitForElementToAppear(30,gotItBtn);
            clickElement(gotItBtn);
            Reporter.writeLog("Successfully clicked on the Got It button.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking Got It button: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected exception occurred while clicking the Got It button.");
        }
    }


    public void UserShouldBeAbleToSeePayPalDetailsScreen() {
        try {
            waitForElementToAppear(20, UserSeePayPalDetailsScreen);
            Assert.assertEquals(UserSeePayPalDetailsScreen.getText(), "PayPal", "Alert title mismatch");
            Reporter.writeLog(" PayPal Details screen should is displayed correctly.");
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception occurred: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }


    public void verifyPayPalPaymentIsDefault() {
        try {
            waitForElementToAppear(25, defaultPaypal.get(0));
            if (!defaultPaypal.isEmpty()) {
                Reporter.writeLog("PayPal Payment Method is default and visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("PayPal Payment Method is unexpectedly not visible or is not default.");
                Assert.fail("PayPal Payment Method should be visible and default payment method.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while verifying Paypal Payment Method is default: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected error occurred while verifying Paypal Payment Method is default: " + e.getMessage());
        }
    }


    public void addGiftCardDetails(String cardNumber, String accessCode) {
        try {
            if(config.getPlatform().equalsIgnoreCase("ios")) {
                waitForSeconds(5);
                addGiftCard.click();
                typeText(addGiftCard, cardNumber);
                waitForSeconds(5);
                addAccessCode.click();
                typeText(addAccessCode, accessCode);
                waitForElementToAppear(10,clickSaveBtn);
                clickElement(clickSaveBtn);
            } else{
                waitForSeconds(5);
                addGiftCard.click();
                typeText2(addGiftCard, cardNumber);
                waitForSeconds(5);
                addAccessCode.click();
                typeText2(addAccessCode, accessCode);
                clickElement(clickSaveBtn);
            }
            Reporter.writeLog("Added gift card details successfully");
        } catch (Exception e) {
            Reporter.writeLog("Failed to add gift card details: " + e.getMessage());
            e.printStackTrace();
        }
    }


    public void validateAddGiftCardAlertPopUp() {
        try {
            waitForElementToAppear(5,validateAddGiftCardAlert.get(0));
            if (!validateAddGiftCardAlert.isEmpty()) {
                Reporter.writeLog("'Gift card has been saved' alert displayed, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("'Gift card has been saved' alert is unexpectedly not visible.");
                Assert.fail("'Gift card has been saved' alert should be visible.");
            }
            if (!AddGiftCardMsg.isEmpty()) {
                Reporter.writeLog(" Gift card added message is visible.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Gift card added message is not visible.");
                Assert.fail("Gift card added message is not visible.");
            }
            Assert.assertEquals(gotItBtn.getText(), "Got It");
            Reporter.writeLog("Got It button is visible");

        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }

    public void verifySavedPaymentMethod() throws InterruptedException {
        try {
            WaitUtils.waitForSeconds(5);
            Assert.assertTrue(savePaymentMethod.isDisplayed(), "Saved Payment method is visible");
            Reporter.writeLog("Saved payment method is visible on the screen.");
        } catch (Exception e) {
            Reporter.writeLog("Error verifying saved payment method: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to verify saved payment method due to exception: " + e.getMessage());
        }
    }

    public void clickOnCustomAmount() {
        try {
            Reporter.writeLog("Validating 'Load with Payment Method' screen visibility.");
            Assert.assertTrue(loadWithPaymentMethodScreen.isDisplayed(), "User is not on 'Load with Payment Method' screen");
            Reporter.writeLog("User is on 'Load with Payment Method'");
            clickElement(customAmount);
            Reporter.writeLog("Clicked on 'Custom Amount'");
        } catch (Exception e) {
            Reporter.writeLog("Exception in clickOnCustomAmount: " + e.getMessage());
            Assert.fail("User is not clicked on 'Custom Amount'");
        }
    }

    public void verifyCustomAmountScreen() {
        try {
            Reporter.writeLog("Validating 'Custom Amount' screen visibility.");
            Assert.assertTrue(customAmountScreen.isDisplayed(), "User is not on 'Load with Payment Method' screen");
            Reporter.writeLog("User is on 'Custom Amount' screen");
        } catch (Exception e) {
            Reporter.writeLog("Exception in clickOnCustomAmount: " + e.getMessage());
            Assert.fail("User is not on 'Custom Amount' screen");
        }
    }

    public void validateCustomAmountScreen() {
        try {
            Reporter.writeLog("Validating 'Custom Amount' screen visibility.");
            Assert.assertTrue(customAmountScreen.isDisplayed(), "User is not on 'Load with Payment Method' screen");
            Reporter.writeLog("User is on 'Custom Amount' screen");

            if (config.getPlatform().equalsIgnoreCase("android")) {
                assertEquals(customAmountField.getText(), "$0.00", "Custom field is not displayed with zero dollar as $0.00");
                Reporter.writeLog("User could see the empty field as " + customAmountField.getText() + " to enter the custom amount");
            } else {
                assertEquals(enterCustomAmount.getText(), "0", "Custom field is not displayed with zero dollar as $0.00");
                Reporter.writeLog("User could see the empty field as " + enterCustomAmount.getText() + " to enter the custom amount");
            }

            Assert.assertTrue(minimumCustomAmount.isDisplayed(), "User couldn't see the '$1.00 Minimum' in Custom Amount screen");
            Reporter.writeLog("User could see " + minimumCustomAmount.getText() + " below custom amount field");

//      Since "Add" button shade couldn't be validated - Clicking on add button to check the redirection of the page
//      Expected - It should be on same page as "Add" button is not Accessible
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                clickElement(addCustomAmountBtn);
                Assert.assertTrue(customAmountScreen.isDisplayed(), "Add button is not grayed out and accessible");
            } else {
                Assert.assertFalse(addCustomAmountBtn.isEnabled(), "Add button is not grayed out and accessible");
            }
            Reporter.writeLog("Add button is grayed out and not accessible");
        } catch (Exception e) {
            Reporter.writeLog("Exception in validating Custom Amount screen" + e.getMessage());
            Assert.fail("Exception in validating Custom Amount screen");
        }
    }

    public void validatesCustomAmountScreenForLessThan$1() {
        try {
            Reporter.writeLog("User trying to enter custom amount less than $1.00");
            if (config.getPlatform().equalsIgnoreCase("android")) {
                clickElement(customAmountField);
                androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_4));
                androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_4));
            } else {
                clickElement(enterCustomAmount);
                enterCustomAmount.sendKeys("4");
                customAmountField.sendKeys("4");
            }

//      Entered value is less than $1.00 "Add" button shade will be grayed out
//      Since "Add" button shade couldn't be validated - Clicking on add button to check the redirection of the page
//      Expected - It should be on same page as "Add" button is not Accessible
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                clickElement(addCustomAmountBtn);
                Assert.assertTrue(customAmountScreen.isDisplayed(), "Add button is not grayed out and accessible");
            } else {
                Assert.assertFalse(addCustomAmountBtn.isEnabled(), "Add button is not grayed out and accessible");
            }
            Reporter.writeLog("Add button is grayed out and not accessible");
        } catch (Exception e) {
            Reporter.writeLog("Exception in validating Custom Amount screen for less than $1.00" + e.getMessage());
            Assert.fail("Exception in validating Custom Amount screen for less than $1.00");
        }
    }

    public void validatesCustomAmountScreenForMoreThan$100() {
        try {
            Reporter.writeLog("User trying to enter custom amount more than $100.00");
            clickElement(customAmountField);
            customAmountField.clear();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_3));
                androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_5));
                androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_5));
                androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_5));
                androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_5));
            } else {
                customAmountField.sendKeys("3");
                customAmountField.sendKeys("5");
                customAmountField.sendKeys("5");
                customAmountField.sendKeys("5");
                customAmountField.sendKeys("5");
            }
            clickElement(customAmountField);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForElementToAppear(10, maximumAmountExceed);
                clickElement(maximumAmountExceed);
                Assert.assertTrue(maximumAmountExceed.isDisplayed(), "User couldn't see the '$100.00 Maximum' in Custom Amount screen");
                Reporter.writeLog("User could see " + maximumAmountExceed.getText() + " below custom amount field");
            } else {
                waitForSeconds(3);
                isTextDisplayed("Maximum");
                Reporter.writeLog(String.format("'%s' text is present on screen", "$100.00 Maximum"));
            }
//      Entered value is more than $100.00 "Add" button shade will be grayed out
//      Since "Add" button shade couldn't be validated - Clicking on add button to check the redirection of the page
//      Expected - It should be on same page as "Add" button is not Accessible
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                clickElement(addCustomAmountBtn);
                Assert.assertTrue(customAmountScreen.isDisplayed(), "Add button is not grayed out and accessible");
            } else {
                Assert.assertFalse(addCustomAmountBtn.isEnabled(), "Add button is not grayed out and accessible");
            }
            Reporter.writeLog("Add button is grayed out and not accessible");
        } catch (Exception e) {
            Reporter.writeLog("Exception in validating Custom Amount screen for more than $100.00" + e.getMessage());
            Assert.fail("Exception in validating Custom Amount screen for more than $100.00");
        }
    }

    public void enterCustomAmountBetween$1And$100(String customAmount) {
        try {
            Reporter.writeLog("User trying to enter custom amount between $1.00 and $100.00");
            clickElement(customAmountField);
            customAmountField.clear();
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_3));
                androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_5));
                androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_0));
                androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_5));
            } else {
                customAmountField.sendKeys("3");
                customAmountField.sendKeys("5");
                customAmountField.sendKeys("0");
                customAmountField.sendKeys("5");

            }
            Assert.assertTrue(minimumCustomAmount.isDisplayed(), "User couldn't see the '$1.00 Minimum' in Custom Amount screen");
            Reporter.writeLog("User could see " + minimumCustomAmount.getText() + " below custom amount field");
            clickElement(addCustomAmountBtn);
            Assert.assertTrue(loadWithPaymentMethodScreen.isDisplayed(), "User is not on 'Load with Payment Method' screen after loading custom amount");
            Reporter.writeLog("User is on 'Load with Payment Method' screen after loading custom amount");

            // Step 1: Extract only $35.00 using regex
            String extractedAmount = verifyCustomAmountAdded.getText().replaceAll(".*\\(([^)]+)\\).*", "$1");
            // Step 2: Validate it with an assertion
            assertEquals(customAmount, extractedAmount, "Mismatch on custom amount enter by user on Load Wallet Screen");

            Reporter.writeLog("Custom Amount entered by the user is reflecting on 'Load with Payment Method' as " + extractedAmount);
        } catch (Exception e) {
            Reporter.writeLog("Exception in validating Custom Amount screen for amount between $1.00 and $100.00" + e.getMessage());
            Assert.fail("Exception in validating Custom Amount screen for amount between $1.00 and $100.00");
        }
    }

    public void loadWalletAndVerifiesToastMessage(String customAmount) {
        try {
            waitForElementToAppear(10,loadWallet);
            clickElement(loadWallet);
            Reporter.writeLog("User clicked on Load Wallet");
            clickcrossbtn();
        } catch (Exception e) {
            Reporter.writeLog("Failed to load wallet via custom amount" + e.getMessage());
            Assert.fail("Failed to load wallet via custom amount");
        }
    }

    public void clickOnPaymentMethodsToSelectCard() {
        try {
            Assert.assertTrue(paymentMethodOnAutoReload.isDisplayed(), "Payment method is not visible under Auto Reload Screen");
            Reporter.writeLog("Trying to navigate into 'Payment method' to select card");
            clickElement(navigateBtnPaymentMethod);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking on 'Payment Method'." + e.getMessage());
            Assert.fail("Unexpected error while clicking on 'Payment Method'.");
        }
    }

    public void changeCardAndValidateInAutoReloadScreen() {
        try {
            Assert.assertTrue(paymentMethodOnAutoReload.isDisplayed(), "Payment method is not visible under Auto Reload Screen");
            Reporter.writeLog("Trying to navigate into 'Payment method' to select card");

            waitForSeconds(4);
            String selectedCardNumberIOS = null;
            selectedCardNumberIOS = selectedPayment.getText();
            System.out.println(selectedCardNumberIOS);
            clickElement(navigateBtnPaymentMethod);
            Assert.assertTrue(paymentMethod.isDisplayed(), "Payment Methods dialogue box is not displayed");
            Reporter.writeLog("Payment Methods dialogue box is displayed");

            String selectedCard = null;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                for (int i = 0; i < cardNumberToSelect.size(); i++) {
                    String cardNumberIOS = cardNumberToSelect.get(i).getText();
                    if (!cardNumberIOS.equalsIgnoreCase(selectedCardNumberIOS)) {
                        System.out.println("Card not selected at index " + i + " is disabled.");
                        selectedCard = cardNumberToSelect.get(i).getText();
                        clickElement(cardNumberToSelect.get(i));
                        break;
                    }
                }
            } else {
                for (int i = 1; i < cardNumberToSelect.size(); i++) {
                    String cardNumberIOS = cardNumberToSelect.get(i).getText();
                    if (!cardNumberIOS.equalsIgnoreCase(selectedCardNumberIOS)) {
                        System.out.println("Card not selected at index " + i + " is disabled.");
                        selectedCard = cardNumberToSelect.get(i).getText();
                        clickElement(cardNumberToSelect.get(i));
                        break;
                    }
                }
            }
            String expectedCardNumber = cardNumberToSelect.get(0).getText();
            assertEquals(selectedCard, expectedCardNumber, "Card selected from payment methods is not showing in 'Auto Reload' Screen");
            Reporter.writeLog("Validated selected card details");

            WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(15));

            WebElement backButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("(//XCUIElementTypeButton[@name='Back' or @label='Back' or @name='Buttons'])[4]")
                    )
            );
            backButton.click();
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while selecting 'Payment Method' for change card." + e.getMessage());
            Assert.fail("Unexpected error while selecting 'Payment Method' for change card.");
        }
    }

    public void validatesToastMessageAsAutoReloadSettingsUpdated() {
        try {
//            waitForElementToAppear(30, toastForAutoReloadSettings);
//            Assert.assertTrue(toastForAutoReloadSettings.isDisplayed(), "A green toast is not displayed as 'Auto Reload settings updated'");
//            Reporter.writeLog("A green toast is displayed as 'Auto Reload settings updated'");

            verifyGreenToastMessage("Auto Reload settings updated");

            Assert.assertTrue(manageWalletTitle.get(0).isDisplayed(), "'Manage Wallet' screen is not displayed");
            Reporter.writeLog("'Manage Wallet' screen is displayed.");
        } catch (Exception e) {
            Reporter.writeLog("A green toast is not displayed as 'Auto Reload settings updated' in 'Manage Wallet' Screen" + e.getMessage());
            Assert.fail("A green toast is not displayed as 'Auto Reload settings updated' in 'Manage Wallet' Screen");
        }
    }

    public void validateAutoReloadScreen() {
        try {
            Assert.assertTrue(toastForAutoReloadSettings.isDisplayed(), "A green toast is not displayed as 'Auto Reload settings updated'");
            Reporter.writeLog("A green toast is displayed as 'Auto Reload settings updated'");
            Assert.assertTrue(manageWallet.isDisplayed(), "'Manage Wallet' screen is not displayed");
            Reporter.writeLog("'Manage Wallet' screen is displayed.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to validate 'Auto Reload' Screen - " + e.getMessage());
            Assert.fail("Failed to validate 'Auto Reload' Screen");
        }
    }

    public void verifyLoadWalletDefaultSetAmount(String defaultAmount) {
        try {
            Assert.assertTrue(defaultWalletAmount.isDisplayed(), "Default tile amount is not highlighted as $10");
            Reporter.writeLog("Default tile amount $10 is highlighted in 'Load with Payment Method' screen");
            assertEquals(amountInLoadWalletBtn.getText(), defaultAmount, "Default load wallet amount is not showing as'$10.00' in 'Load Wallet' button");
            Reporter.writeLog("Default load wallet amount is showing as " + amountInLoadWalletBtn.getText() + " in 'Load Wallet' button");
        } catch (Exception e) {
            Reporter.writeLog("Failed to validate Default tile amount in 'Load with Payment Method' Screen - " + e.getMessage());
            Assert.fail("Failed to validate Default tile amount in 'Load with Payment Method' Screen");
        }
    }

    public void validatesTheDisplayToSetUpAutoReload() {
        try {
            waitForElementToAppear(5, setAutoReloadPopUpTitle);
            Assert.assertTrue(setAutoReloadPopUpTitle.isDisplayed(), "Set up Auto Reload pop up 'Title' is not displayed");
            Reporter.writeLog("Set up Auto Reload pop up 'Title' is displayed as - " + setAutoReloadPopUpTitle);
            Assert.assertTrue(setAutoReloadPopUpMsg.isDisplayed(), "Set up Auto Reload pop up 'Title' is not displayed");
            Reporter.writeLog("Set up Auto Reload pop up 'Message' is displayed as - " + setAutoReloadPopUpMsg);
            Assert.assertTrue(setAutoReloadPopUpBtn1.isDisplayed(), "Set up Auto Reload pop up 'Get Started' is not displayed");
            Reporter.writeLog("Set up Auto Reload pop up 'Get Started' is displayed");
            Assert.assertTrue(setAutoReloadPopUpBtn2.isDisplayed(), "Set up Auto Reload pop up 'Maybe Later' is not displayed");
            Reporter.writeLog("Set up Auto Reload pop up 'Maybe Later' is displayed");
        } catch (Exception e) {
            Reporter.writeLog("Set 'Auto Reload' Popup is not displayed - " + e.getMessage());
            Assert.fail("Set 'Auto Reload' Popup is not displayed");
        }
    }

    public void closeSetAutoReloadPopup() {
        try {
            waitForSeconds(8);
            boolean status = isElementPresent(10,setAutoReloadPopCloseBtn);
            if (status) {
                clickElement(setAutoReloadPopCloseBtn);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to close the set 'Auto reload' popup - " + e.getMessage());
            Assert.fail("User closed the set 'Auto reload' popup");
        }
    }

    //   Need to verify the popup is not showing up after three times of loading wallet without turning on Auto reload Button
//   Verifies by validating whether use is landing on Manage wallet screen.
    public void verifySetAutoReloadPopupIsNotDisplayed() {
        try {
            Assert.assertTrue(manageWallet.isDisplayed(), "'Set Auto reload popup is displayed");
            Reporter.writeLog("Set Auto reload popup is not displayed");
        } catch (Exception e) {
            Reporter.writeLog("Set Auto reload popup is Showing - " + e.getMessage());
            Assert.fail("Set Auto reload popup is Showing");
        }
    }

    public void verifyManageWallet() {
        try {
            waitForElementToAppear(15, manageWalletTitle.get(0));
            Assert.assertTrue(manageWalletTitle.get(0).isDisplayed(), "'Manage Wallet' screen is not displayed");
            Reporter.writeLog("User is on 'Manage Wallet' screen");
        } catch (Exception e) {
            Reporter.writeLog("User is not on 'Manage Wallet' screen: " + e.getMessage());
            Assert.fail("Error while validating 'Manage Wallet' Screen");
        }
    }

    public void addPaymentMethodInLoadWallet() {
        try {
            Assert.assertTrue(addPaymentmethod.isDisplayed(), "Add Payment Method displayed");
            clickElement(addPaymentmethod);
            Reporter.writeLog("User clicked on 'Add payment Method'");
        } catch (Exception e) {
            Reporter.writeLog("User couldn't click on 'Add Payment Method' " + e.getMessage());
        }
    }

    public void selectCreditOrDebitCardOptionFromPaymentMethodsBottomSheetInAutoReloadScreen() {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("Platform detected: Android, Payment Methods bottom sheet is not expected to display");
            } else {
                Reporter.writeLog("Platform detected: IOS, Payment Methods bottom sheet is expected to display");
                scrollToWebElementiOS("Credit or Debit Card");
                waitForElementToAppear(20, creditOrDebitCard);
                WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(20));
                wait.until(ExpectedConditions.visibilityOf(creditOrDebitCard));

                Assert.assertTrue(paymentMethod.isDisplayed(), "Payment Methods dialogue box is not displayed");
                Reporter.writeLog("Payment Methods dialogue box is displayed");
                clickElement(creditOrDebitCard);
                Reporter.writeLog("Clicked on Credit or Debit Card option");
            }
        } catch (Exception e) {
            Reporter.writeLog("User couldn't click on Credit Or Debit Card Option From Payment Methods BottomSheet " + e.getMessage());
        }
    }

    public void addCardDetailFromAutoReloadScreen() {
        Reporter.writeLog("Attempting to add card details.");

        try {
            waitForElementToAppear(10, cardNumber);
            typeText(cardNumber, "4242424242424242");
            Reporter.writeLog("Entered card number.");

            typeText(expiryDate, "03/30");
            Reporter.writeLog("Entered expiry date.");

            typeText(cvc, "145");
            Reporter.writeLog("Entered CVC.");

            typeText(zipCode, "75035");
            Reporter.writeLog("Entered ZIP code.");

            typeText(cardHolderName, "Test User");
            Reporter.writeLog("Entered cardholder name.");

            clickElement(addCardBtn);
            Reporter.writeLog("Clicked on 'Add Card' button.");

            waitForSeconds(10);
            Reporter.writeLog("Card added successfully. Waiting for 10 seconds.");
        } catch (Exception e) {
            System.err.println(e.getMessage()); // Preserved as per your preference
            Reporter.writeLog("Error occurred while adding card: " + e.getMessage());
        }
    }

    public void clickSavedPaymentMethod() throws InterruptedException {
        try {
            WaitUtils.waitForSeconds(10);
            Assert.assertTrue(clickSavePaymentMethod.isDisplayed(), "Saved Payment method is visible");
            clickElement(clickSavePaymentMethod);
            Reporter.writeLog("Saved payment method is visible on the screen.");
        } catch (Exception e) {
            Reporter.writeLog("Error verifying saved payment method: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to verify saved payment method due to exception: " + e.getMessage());
        }
    }

    public void verifySavedPaymentDetails() {
        try {
            WaitUtils.waitForSeconds(5);
            Assert.assertTrue(giftCardNo.isDisplayed(), "Gift card number is visible");
            Reporter.writeLog("gift card number is visible on the screen.");
            Assert.assertTrue(giftCardBalance.isDisplayed(), "Gift card balance is visible");
            Reporter.writeLog("Gift card balance is visible on the screen.");
            Assert.assertEquals(loadWithPaymentMethod.getText(), "Load with Payment Method");
            Reporter.writeLog("Load with Payment Method is visible");
            Assert.assertEquals(loadCash.getText(), "Load Cash");
            Reporter.writeLog("Load cash is visible");
        } catch (Exception e) {
            Reporter.writeLog("Error verifying saved payment method: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to verify saved payment method due to exception: " + e.getMessage());
        }
    }

    public void verifyAddPaymentMethod() throws InterruptedException {
        try {
            WaitUtils.waitForSeconds(5);
            Assert.assertTrue(addPaymentMethod.isDisplayed(), "Add Payment method is visible");
            Reporter.writeLog("Add payment method is visible on the screen.");
        } catch (Exception e) {
            Reporter.writeLog("Error verifying saved payment method: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to verify Add payment method due to exception: " + e.getMessage());
        }
    }

    public void verifyGiftCardAlreadySaved() {
        try {
            if (!giftCardAlreadySaved.isEmpty()) {
                Reporter.writeLog("'Gift card already saved' alert displayed, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("'Gift card already saved' alert is unexpectedly not visible.");
                Assert.fail("'Gift card already saved' alert should be visible.");
            }
            Assert.assertEquals(gotItBtn.getText(), "Got It");
            clickOnGotItButton();
            Reporter.writeLog("Got It button is visible");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }


    public void tapSaveButtonNonDefault() {
        try {
            clickElement(tapSaveBtn);
            Reporter.writeLog("Clicked on save button.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking on save button: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected error occurred while clicking on save button: " + e.getMessage());
        }
    }

    public void selectOtherPaymentfromabove() {
        try {
            Reporter.writeLog("Attempting to click on Select any other payment.");
            clickElement(selectAnyPaymentfromabove);
            Reporter.writeLog("Clicked on Default payment successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on Select any other payment " + e.getMessage());
            throw new RuntimeException("Failed to click on Select any other payment", e);
        }

    }

    public void clickOnPaypalInSavedPayment() {
        try {
            waitForElementToAppear(20,clickSavedPaypal);
            elementToBeClickable(clickSavedPaypal);
            clickElement(clickSavedPaypal);
            Reporter.writeLog("Clicked on saved PayPal payment method.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking on saved PayPal payment method: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected error occurred while clicking on saved PayPal payment method: " + e.getMessage());
        }
    }


    public void clickOnBackFromEBT() {
        try {
            clickElement(backEBTbtn);
            Reporter.writeLog("Clicked back button from EBT payment method.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking back button from EBT payment method: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected error occurred while clicking back button from EBT payment method: " + e.getMessage());
        }
    }

    public void verifiesPaypalAccountsLimitAlert() {
        Assert.assertTrue(alertTitle.isDisplayed(), "Alert title not displayed correctly");
        String title = alertTitle.getText();
        Reporter.writeLog(title);

        Assert.assertTrue(alertDescription.isDisplayed(), "Alert description not displayed correctly");
        String description = alertTitle.getText();
        Reporter.writeLog(description);

        Assert.assertTrue(gotIt.get(0).isDisplayed(), "'Got It' button not displayed");
    }

    public void verifyGiftCardLimitReached() {
        try {
            if (!giftCardLimitReached.isEmpty()) {
                Reporter.writeLog("'Gift card limit reached' alert displayed, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("'Gift card limit reached' alert is unexpectedly not visible.");
                Assert.fail("'Gift card limit reached' alert should be visible.");
            }
            Assert.assertEquals(gotItBtn.getText(), "Got It");
            Reporter.writeLog("Got It button is visible");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }

    public void verifyGiftCardNotFound() {
        try {
            waitForElementToAppear(5,giftCardNotFound.get(0));
            if (!giftCardNotFound.isEmpty()) {
                Reporter.writeLog("'Gift card not found' alert displayed, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("'Gift card not found' alert is unexpectedly not visible.");
                Assert.fail("'Gift card not found' alert should be visible.");
            }
            Assert.assertEquals(gotItBtn.getText(), "Got It");
            Reporter.writeLog("Got It button is visible");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }

    public void clickOnAddGiftCardOption() {
        try {
            clickElement(getClickGiftCard);
            Reporter.writeLog("Clicked on gift card payment method.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking on gift card payment method: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected error occurred while clicking on gift card payment method: " + e.getMessage());
        }
    }

    public void verifiesGiftCardZeroBalance() {
        Assert.assertTrue(giftCardZeroBalance.isDisplayed(), "Alert title not displayed correctly");
        String title = giftCardZeroBalance.getText();
        Reporter.writeLog(title);
    }

    public void verifyInlineErrorMessageForCardAboutToExpire() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            swipeVerticallyAndroid(500, 200, 200);
        } else {
            swipeVerticallyIOS(500,200,200);
        }
            waitForElementToAppear(10, cardAboutToExpiryMsg);
            Assert.assertTrue(cardAboutToExpiryMsg.isDisplayed(), "Card about to expire message is not displayed");
            Reporter.writeLog("In-line error message: '" + cardAboutToExpiryMsg.getText() + "' is displayed as expected");
    }


    public void verifyPaypalEmailFormat() {
        waitForElementToAppear(10, truncatedEmail);
        String actualEmail = truncatedEmail.getText();
        String actualEmailPart = actualEmail.substring(0, actualEmail.length() - 3);
        Assert.assertEquals(actualEmailPart.length(), 20, "Email part before truncation is not 20 characters");
        Reporter.writeLog("Email is truncated after 20 characters.");

        Assert.assertTrue(actualEmail.endsWith("..."), "Email does not end with '...'");
        Reporter.writeLog("Email is ending with ...");

        Assert.assertTrue(actualEmailPart.contains("*"), "Email is not masked (no '*' found)");
        Reporter.writeLog("Email is Masked properly.");

    }

    public void modifyExpiryOfCardToCurrentMonthAndYear() {
        try {
//          Get current month number and year and pass it as expiry date
            LocalDate currentDate = LocalDate.now();
            int year = currentDate.getYear();
            int lastTwoDigitsOfYear = year % 100;
            int monthNumber = currentDate.getMonthValue();
            String expiryDate= monthNumber + "/" + lastTwoDigitsOfYear;
            Reporter.writeLog("Current Month (number): " + monthNumber);
            Reporter.writeLog("Current Year (last two digits): " + lastTwoDigitsOfYear);
            Reporter.writeLog("Formated Date: " + expiryDate);
            RunTimeData.setData("ExpiryDate", expiryDate);

            if (!modifiedExpiry.getText().equals(expiryDate)) {
                Reporter.writeLog("Existing card expiry month/year '"+modifiedExpiry.getText()+"' is not matching with current month/year");
                Reporter.writeLog("Attempting to modify card expiry to: " + expiryDate);
                if (config.getPlatform().equalsIgnoreCase("IOS")) {
                    expiryDate = expiryDate.replaceAll("/", "");
                }

                typeText(modifiedExpiry, expiryDate);
                Reporter.writeLog("Entered new expiry date: " + expiryDate);

                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    swipeVerticallyAndroid(500, 200, 200);
                } else {
                    swipeVerticallyIOS(500,200,200);
                }
                clickElement(tapSaveBtn);
                Reporter.writeLog("Clicked on Save button.");
                waitForSeconds(5);
            } else {
                Reporter.writeLog("Existing card expiry month/year '"+modifiedExpiry.getText()+"' is matching with current month/year, hence not modified the expiry date");
                LoginPage loginPage = new LoginPage();
                loginPage.tapBackButton();
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while modifying card expiry: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to modify card expiry due to exception: " + e.getMessage());
        }
    }

    public void verifyModifiedExpiryIsDisplayedBelowThePaymentMethod() {
        String expiryDate = RunTimeData.getData("ExpiryDate", String.class);
        verifyModifiedExpiry(expiryDate);
    }

    public void verifyInlineErrorMessageForExpiredCard() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            swipeVerticallyAndroid(500, 200, 200);
        } else {
            swipeVerticallyIOS(500,200,200);
        }
        if(!cardExpiredMsg.isEmpty()) {
            waitForElementToAppear(10, cardExpiredMsg.get(0));
            Assert.assertTrue(cardExpiredMsg.get(0).isDisplayed(), "Card has expired message is not displayed");
            Reporter.writeLog("In-line error message: '" + cardExpiredMsg.get(0).getText() + "' is displayed as expected");
        }else{
                    WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(15));
            WebElement textMsg = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("(//XCUIElementTypeStaticText[contains(@label,'Your selected card has expired')])[1]")));
            Assert.assertTrue(textMsg.isDisplayed());
        }
    }

    public void select$20ToLoadWallet() {
        waitForElementToAppear(20,load20$);
        Reporter.writeLog("Validating 'Load with Payment Method' screen visibility.");

        Reporter.writeLog("Clicking on $20 load amount.");
        clickElement(load20$);
    }

    public void clickOnDeleteGiftCardButton() {
        try {
            waitForElementToAppear(7, deleteGiftCardBtn);
            clickElement(deleteGiftCardBtn);
            waitForSeconds(5);
            Reporter.writeLog("Clicked the delete button successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on delete button: " + e.getMessage());
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@label=\"Visa\"]/following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Visa\"]/following-sibling::android.widget.ImageView[1]")
    private WebElement clickVisa;
    public void clickVisaasDefault() {
        try {
            By visaDefaultBy;

            boolean isVisaDefault;

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                visaDefaultBy = By.xpath(
                        "//android.widget.TextView[@text=\"••••4242\"]/following-sibling::android.widget.TextView[@text='Default']"
                );

                isVisaDefault = !androidDriver.findElements(visaDefaultBy).isEmpty();
            } else {
                visaDefaultBy = By.xpath(
                        "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]/following-sibling::XCUIElementTypeStaticText[@value='Default']"
                );

                isVisaDefault = !iosDriver.findElements(visaDefaultBy).isEmpty();
            }


            if (isVisaDefault) {
                Reporter.writeLog("Visa card is Default. Precondition matched.");
            } else {
                clickElement(clickVisa);
                clickOnDefaultToggle();
                tapBackButton();
            }

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking visa: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected error occurred while clicking visa card " + e.getMessage());
        }

    }


    public void selectAnyCardPayment() {
        try {
            Reporter.writeLog("Attempting to click on Select any other payment.");
            clickElement(selectPaymentCard);
            Reporter.writeLog("Clicked on Default payment successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on Select any other payment " + e.getMessage());
            throw new RuntimeException("Failed to click on Select any other payment", e);
        }
    }

    public void verifyGiftCardAppearedTop(String expectedGiftcard) throws InterruptedException {
        String actualGiftCard = "";
        try {
            waitForSeconds(4);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                actualGiftCard =giftCardAppeardTop.getText();
            } else {
                actualGiftCard = giftCardAppeardTop.getDomAttribute("label");
            }

            assert actualGiftCard != null;
            String actualLast4 = actualGiftCard.replaceAll("\\D", "")
                    .substring(actualGiftCard.replaceAll("\\D", "").length() - 4);

            Reporter.writeLog("Verifying gift card... Expected last 4: "
                    + expectedGiftcard + ", Actual last 4: " + actualLast4);

            assertEquals(actualLast4, expectedGiftcard, "Gift card last 4 digits do not match");

        } catch (Exception e) {
            throw new RuntimeException("Failed to verify gift card", e);
        }
    }

    public void verifyUserGotTheAlertDeletePaymentForGiftCard() {
        try {
            if (!validateDeleteAlert.isEmpty()) {
                Reporter.writeLog("'Delete payment method?' alert displayed, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("'Delete payment method?' alert is unexpectedly not visible.");
                Assert.fail("'Delete payment method?' alert should be visible.");
            }

            Assert.assertEquals(cancleGiftCardBtn.getText(), "Cancel");
            Reporter.writeLog("Cancel button is visible");

            Assert.assertEquals(deleteGiftCardBtn.getText(), "Delete");
            Reporter.writeLog("Delete button is visible");


        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }



    public void verify7ElevenWalletBottomSheetWithDismissButtonAndGetStartedCTA() {
        try {
            waitForElementToAppear(10, wallet7Eleven.get(0));
            clickElement(wallet7Eleven.get(0));
            Assert.assertTrue(wallet7Eleven.get(0).isDisplayed(), "7-Eleven Wallet bottom sheet is not displayed.");
            Reporter.writeLog("7-Eleven Wallet bottom sheet is displayed.");

            Assert.assertTrue(getStartedCTA.isDisplayed(), "Get Started CTA is not displayed.");
            Reporter.writeLog("Get Started CTA is displayed.");

            Assert.assertTrue(closeBtn7ElevenWalletPopUp.isDisplayed(), "Dismiss button is not displayed.");
            Reporter.writeLog("Dismiss button is displayed.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify 7-Eleven bottom sheet or GetStarted CTA or Dismiss button: " + e.getMessage());
        }
    }



    public void verifyAutoReloadBottomActionSheet() {
        try {
            Assert.assertTrue(reloadBottomSheet.isDisplayed(), "Auto Reload bottom action sheet is not displayed.");
            Reporter.writeLog("Auto Reload bottom action sheet is displayed.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify Auto Reload bottom action sheet: " + e.getMessage());
        }
    }
    public void userAddNewCreditOrDebitCardWithCardNmForAccount(String crdNm) {
        try {
            config = Configuration.getInstance().loadConfiguration();

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("Android platform: Adding credit card.");
                addWrongCardDetail(crdNm);
                Reporter.writeLog("Credit Card Added on Android.");
            } else {
                if (!isElementVisible(10, addcreditcardAndroid, addcreditcardIos)) {
                    Reporter.writeLog("iOS platform: Apple Pay detected, proceeding to add another credit card.");
                    addWrongCardDetail(crdNm);
                    Reporter.writeLog("Credit Card Added on iOS.");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception in AddCreditorDebitDetails: " + e.getMessage());
        }
    }

    private void addWrongCardDetail(String crdNm) {
        Reporter.writeLog("Attempting to add card details.");

        try {
            clickElement(creditCard);
//            clickElement(addCreditCard);
            Reporter.writeLog("Clicked on 'Add Credit Card'.");

            waitForElementToAppear(10, cardNumber);
            typeText(cardNumber, crdNm);
            Reporter.writeLog("Entered card number.");

            typeText(expiryDate, "05/58");
            Reporter.writeLog("Entered expiry date.");

            typeText(cvc, "145");
            Reporter.writeLog("Entered CVC.");

            typeText(zipCode, "75035");
            Reporter.writeLog("Entered ZIP code.");

            typeText(cardHolderName, "Test User");
            Reporter.writeLog("Entered cardholder name.");

            clickElement(addCardBtn);
            Reporter.writeLog("Clicked on 'Add Card' button.");

            waitForSeconds(10);
            Reporter.writeLog("Card added successfully. Waiting for 10 seconds.");
        } catch (Exception e) {
            System.err.println(e.getMessage()); // Preserved as per your preference
            Reporter.writeLog("Error occurred while adding card: " + e.getMessage());
        }
    }

    public void userClickOnBackButtonFromAddCreditOrDebitCardPage() {
        waitForElementToAppear(5,backBtnFrmAddCreditAndDebitCard);
        backBtnFrmAddCreditAndDebitCard.click();
    }

    public void userVerifyPrepaidCardsAreNotVerifiedPopUp() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement gotItBtn =androidDriver.findElement(By.xpath("//android.widget.Button[@text='Got It']//parent::android.view.ViewGroup[1]"));
            waitForElementToAppear(10,gotItBtn);
            Assert.assertTrue(getWebElement("Prepaid cards are not supported").isDisplayed());
            Assert.assertTrue(getWebElement("Please add a valid credit or debit card").isDisplayed());
            gotItBtn.click();
        }else{
            WebElement gotItBtn =iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Got It']"));
            waitForElementToAppear(10,gotItBtn);
            Assert.assertTrue(getWebElement("Prepaid cards are not supported").isDisplayed());
            Assert.assertTrue(getWebElement("Please add a valid credit or debit card").isDisplayed());
            gotItBtn.click();
        }

    }

    public void userVerifyPaymentCanTBeProceedPopUp() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForElementToAppear(10,gotItBtn);
            Assert.assertTrue(getWebElement("Payment can't be processed").isDisplayed());
            Assert.assertTrue(getWebElement("Your selected card was declined. Please select another payment method.").isDisplayed());
            gotItBtn.click();
        }else{
            waitForElementToAppear(10,gotItBtn);
            WebElement heading = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"Payment can't be processed\"]"));
            heading.isDisplayed();
//            Assert.assertTrue(getWebElement("Payment can't be processed").isDisplayed());
            Assert.assertTrue(getWebElement("Your selected card was declined. Please select another payment method.").isDisplayed());
            gotItBtn.click();
        }

    }

    public void userClickedManageWallet() {
        try {
            waitForElementToAppear(10,manageWallet);
            Reporter.writeLog("Attempting to click on Manage Wallet.");
            clickElement(manageWallet);
            Reporter.writeLog("Clicked on Manage Wallet successfully.");
//            if(config.getAppName().equalsIgnoreCase("7Eleven")){
//                if (config.getPlatform().equalsIgnoreCase("iOS")) {
//                    WebElement walletElement = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='Manage Wallet' or contains(@name, 'Wallet')])[2]"));
//                    walletElement.click();
//                }
//            }else{
//                clickElement(manageWallet);
//                Reporter.writeLog("Clicked on Manage Wallet successfully.");
//            }
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on Manage Wallet: " + e.getMessage());
            throw new RuntimeException("Failed to click on Manage Wallet", e);
        }
    }


    public void addTheVisaCardIfThePreconditionRequired() {
        waitForSeconds(5);
        By verifyVisaBy;
        By visaDefaultBy;

        boolean isVisaPresent;
        boolean isVisaDefault;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyVisaBy = By.xpath("//android.widget.TextView[@text=\"••••4242\"]");
            visaDefaultBy = By.xpath(
                    "//android.widget.TextView[@text=\"••••4242\"]/following-sibling::android.widget.TextView[@text='Default']"
            );

            isVisaPresent = !androidDriver.findElements(verifyVisaBy).isEmpty();
            isVisaDefault = !androidDriver.findElements(visaDefaultBy).isEmpty();
        } else {
            verifyVisaBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]"
            );
            visaDefaultBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]/following-sibling::XCUIElementTypeStaticText[@value='Default']"
            );

            isVisaPresent = !iosDriver.findElements(verifyVisaBy).isEmpty();
            isVisaDefault = !iosDriver.findElements(visaDefaultBy).isEmpty();
        }

        if (isVisaPresent && isVisaDefault) {
            Reporter.writeLog("Visa card is already there. Precondition matched.");
        } else {
            clickOnCreditOrDebitCard();
            addDebitCardDetailsAndDefaultToggleShouldBeOn(
                    "4242424242424242", "12/26", "123", "39216", "Charity"
            );
        }
    }

    public void addTheVisaCardIfThePreconditionRequiredDefaultToggleOff(String country) {
        waitForSeconds(5);
        By verifyNondefault;

        boolean isNonDefaultPresent;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyNondefault = By.xpath("//android.widget.TextView[@text=\"••••0004\"]");

            isNonDefaultPresent = !androidDriver.findElements(verifyNondefault).isEmpty();
        } else {
            verifyNondefault = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••0004\" and @label=\"••••0004\"]"
            );

            isNonDefaultPresent = !iosDriver.findElements(verifyNondefault).isEmpty();
        }


        if (isNonDefaultPresent) {
            Reporter.writeLog("Non-default card is already there. Precondition matched.");
        } else {
            clickOnCreditOrDebitCard();
            if(country.equalsIgnoreCase("Canada")) {
                addDebitCardDetails(
                        "4000001240000000", "12/26", "123", "V1B2V9", "Charity"
                );
            } else {
                if(config.getAppName().equalsIgnoreCase("7Eleven") || config.getAppName().equalsIgnoreCase("7Now")) {
                    addDebitCardDetails(
                            "3056930009020004", "12/26", "123", "39216", "Charity"
                    );
                }else{
                    addDebitCardDetails(
                            "4111111111111111", "12/29", "123", "75035", "Charity"
                    );
                }
            }
        }
    }

    public void addTheVisaCardIfThePreconditionRequiredAndAutoReloadShouldBeOn() {
        By verifyVisaBy;
        By visaDefaultBy;

        boolean isVisaPresent;
        boolean isVisaDefault;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyVisaBy = By.xpath("//android.widget.TextView[@text=\"••••4242\"]");
            visaDefaultBy = By.xpath(
                    "//android.widget.TextView[@text=\"••••4242\"]/following-sibling::android.widget.TextView[@text='Default']"
            );

            isVisaPresent = !androidDriver.findElements(verifyVisaBy).isEmpty();
            isVisaDefault = !androidDriver.findElements(visaDefaultBy).isEmpty();
        } else {
            verifyVisaBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]"
            );
            visaDefaultBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]/following-sibling::XCUIElementTypeStaticText[@value='Default']"
            );

            isVisaPresent = !iosDriver.findElements(verifyVisaBy).isEmpty();
            isVisaDefault = !iosDriver.findElements(visaDefaultBy).isEmpty();
        }


        if (isVisaPresent && isVisaDefault) {
            Reporter.writeLog("Visa card is already there. Precondition matched.");
        } else {
            clickOnCreditOrDebitCard();
            addDebitCardDetailsAndDefaultToggleShouldBeOn(
                    "4242424242424242", "12/26", "123", "39216", "Charity"
            );

        }
    }

    public void addTheNonDefaultVisaCardIfThePreconditionRequiredAndAutoReloadShouldBeOn() {
        By verifyNondefault;

        boolean isNonDefaultPresent;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyNondefault = By.xpath("//android.widget.TextView[@text=\"••••4242\"]");

            isNonDefaultPresent = !androidDriver.findElements(verifyNondefault).isEmpty();
        } else {
            verifyNondefault = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]"
            );

            isNonDefaultPresent = !iosDriver.findElements(verifyNondefault).isEmpty();
        }


        if (isNonDefaultPresent) {
            Reporter.writeLog("Non-default card is already there. Precondition matched.");
        } else {
            clickOnCreditOrDebitCard();
            addDebitCardDetails(
                    "4242424242424242", "12/26", "123", "39216", "Charity"
            );
        }
    }

    public void addTheNonDefaultVisaCardNotVisaIfThePreconditionRequiredAndAutoReloadShouldBeOn() {
        By verifyNondefault;

        boolean isNonDefaultPresent;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyNondefault = By.xpath("//android.widget.TextView[@text=\"••••0004\"]");

            isNonDefaultPresent = !androidDriver.findElements(verifyNondefault).isEmpty();
        } else {
            verifyNondefault = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••0004\" and @label=\"••••0004\"]"
            );

            isNonDefaultPresent = !iosDriver.findElements(verifyNondefault).isEmpty();
        }


        if (isNonDefaultPresent) {
            Reporter.writeLog("Non-default card is already there. Precondition matched.");
        } else {
            clickOnCreditOrDebitCard();
            addDebitCardDetails(
                    "3056930009020004", "12/26", "123", "39216", "Charity"
            );
        }
    }

    public void selectDinersCardPayment() {
        waitForSeconds(3);
        By saveBtnBy;
        By dinersCardBy;
        if (config.getPlatform().equalsIgnoreCase("IOS")) {
            waitForElementToAppear(10, clickPaymentMethod);
            clickPaymentMethod.click();
            dinersCardBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsSheet.Row.•••• 0004\"]"
            );

            List<WebElement> dinersCards = iosDriver.findElements(dinersCardBy);

            if (!dinersCards.isEmpty()) {
                dinersCards.get(0).click();
                Reporter.writeLog("Diners card selected");
            } else {
                Reporter.writeLog("Diners card not found");
            }

            saveBtnBy = By.xpath("//XCUIElementTypeButton[@label='Save']");

            if (!iosDriver.findElements(saveBtnBy).isEmpty()) {
                iosDriver.findElements(saveBtnBy).get(0).click();
                Reporter.writeLog("Save button clicked");
            } else {
                Reporter.writeLog("Save button not present, skipping click");
                tapBackButton();
            }
//            clickElement(tapSaveBtn);
            waitForSeconds(5);
        } else {
            waitForElementToAppear(5, clickPaymentMethod);
            clickElement(clickPaymentMethod);

            dinersCardBy = By.xpath(
                    "//android.widget.TextView[@text=\"••••0004\"]"
            );

            List<WebElement> dinersCards = androidDriver.findElements(dinersCardBy);

            if (!dinersCards.isEmpty()) {
                dinersCards.get(0).click();
                Reporter.writeLog("Diners card selected");
            } else {
                Reporter.writeLog("Diners card not found");
            }

            saveBtnBy = By.xpath("//android.widget.Button[@text='Save']");

            if (!androidDriver.findElements(saveBtnBy).isEmpty()) {
                androidDriver.findElements(saveBtnBy).get(0).click();
                Reporter.writeLog("Save button clicked");
            } else {
                Reporter.writeLog("Save button not present, skipping click");
                tapBackButton();
            }
//            clickElement(tapSaveBtn);
            waitForSeconds(5);
        }
        if(!manageWalletTitle.isEmpty()){
            waitForElementToAppear(20,manageWalletTitle.get(0));
        }
    }


    public void addPaypalAndShouldBeDefault() {
        By verifyPaypalBy;
        By PaypalDefaultBy;

        boolean isPaypalPresent;
        boolean isPaypalDefault;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyPaypalBy = By.xpath("//android.widget.ImageView[@content-desc=\"PayPal\"]");
            PaypalDefaultBy = By.xpath(
                    "//android.widget.ImageView[@content-desc=\"PayPal\"]/following-sibling::android.widget.TextView[@text='Default']"
            );

            isPaypalPresent = !androidDriver.findElements(verifyPaypalBy).isEmpty();
            isPaypalDefault = !androidDriver.findElements(PaypalDefaultBy).isEmpty();
        } else {
            verifyPaypalBy = By.xpath(
                    "//XCUIElementTypeImage[@label =\"paypal\"]"
            );
            PaypalDefaultBy = By.xpath(
                    "//XCUIElementTypeImage[@label =\"paypal\"]/following-sibling::XCUIElementTypeStaticText[@value='Default']"
            );

            isPaypalPresent = !iosDriver.findElements(verifyPaypalBy).isEmpty();
            isPaypalDefault = !iosDriver.findElements(PaypalDefaultBy).isEmpty();
        }


        if (isPaypalPresent) {
            Reporter.writeLog("Visa card is already there. Precondition matched.");
        } else {
            userClickOnPaypalFromPaymentMethod();
            userLoginWithPaypalCredential("sb-wnqix7338711@personal.example.com", "Test@1234");
        }

        if(isPaypalDefault) {
            Reporter.writeLog("Paypal is Default Payment method. Precondition matched.");
        } else {
            tapBackButton();
            clickOnPaymentMethod();
            clickOnPaypalInSavedPayment();
            clickOnDefaultToggle();
            tapBackButton();
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='PayPal']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,\"paypal_tv\")]/following-sibling::android.widget.ImageView[1]")
    private WebElement paypalPaymentMethod;

    public void userClickOnPaypalFromPaymentMethod() {
        waitForSeconds(8);
        clickElement(paypalPaymentMethod);
//        if(config.getPlatform().equalsIgnoreCase("IOS")) {
//            clickElement(clickContinue);
//        }
    }


    public void userLoginWithPaypalCredential(String email, String password) {
        try {
//            By nextBtnBy;
//            By paypalBtnBy;
            waitForSeconds(10);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                androidDriver.getContextHandles();
                System.out.println("test777777" + androidDriver.getContextHandles());
                androidDriver.context("NATIVE_APP");
//                waitForElementToAppear(10,paypalEmail);
//                paypalEmail.click();
                waitForSeconds(3);
                typeText(paypalEmailAfterClick, email);
                waitForElementToAppear(5,paypalNextBtn);

                paypalNextBtn.click();
                waitForElementToAppear(10,tryAnotherWay);
                clickElement(tryAnotherWay);
                waitForElementToAppear(5,paypalUsePasswordBtn);
                clickElement(paypalUsePasswordBtn);
                paypalPassword.click();
                typeText(paypalPassportAfterClick, password);
                clickElement(paypalLoginBtn);
                clickElement(paypalAgreeAndContinue);
                waitForSeconds(10);
            } else {
                waitForSeconds(10);
                paypalEmail.click();
                typeText2(paypalEmailAfterClick, email);
//                waitForElementToAppear(10,paypalNextBtn);
//                clickElement(paypalNextBtn);

//                nextBtnBy = By.xpath(
//                        "//XCUIElementTypeButton[@name=\"Next\"]"
//                );
//
//                List<WebElement> nextBtn = iosDriver.findElements(nextBtnBy);
//
//                if (!nextBtn.isEmpty()) {
//                    nextBtn.get(0).click();
//                    Reporter.writeLog("Clicked on Next button");
//                } else {
//                    Reporter.writeLog("Did not Click on Next button");
//                }
//
//
//                waitForElementToAppear(10,tryAnotherWay);

                By nextBtnBy = By.xpath("//XCUIElementTypeButton[@name='Next']");
                List<WebElement> nextBtns = iosDriver.findElements(nextBtnBy);
                if (!nextBtns.isEmpty()) {
                    nextBtns.get(0).click();
                    Reporter.writeLog("Clicked Next");
                } else {
                    Reporter.writeLog("Next button not shown (skipping)");
                }

//                waitForSeconds(3);

                By tryAnotherWayBy = By.xpath("//XCUIElementTypeButton[@name='Try another way']");
                List<WebElement> tryAnother = iosDriver.findElements(tryAnotherWayBy);
                if (!tryAnother.isEmpty()) {
                    tryAnother.get(0).click();
                    Reporter.writeLog("Clicked Try another way");
                }

                By usePwdBy = By.xpath("//XCUIElementTypeButton[contains(@name,'password')]");
                List<WebElement> usePwd = iosDriver.findElements(usePwdBy);
                if (!usePwd.isEmpty()) {
                    usePwd.get(0).click();
                    Reporter.writeLog("Clicked Use password instead");
                }

//                waitForSeconds(2);

                // Password field
                paypalPassportAfterClick.click();

                By passwordFieldBy = By.xpath("//XCUIElementTypeStaticText[@name=\"Password\"]");
                List<WebElement> pwdFields = iosDriver.findElements(passwordFieldBy);
                if (!pwdFields.isEmpty()) {
                    pwdFields.get(0).sendKeys(password);
                    Reporter.writeLog("Entered PayPal password");
                } else {
                    Reporter.writeLog("Password field not found");
                }

                By loginBtnBy = By.xpath("//XCUIElementTypeButton[@name='Log In']");
                List<WebElement> loginBtns = iosDriver.findElements(loginBtnBy);
                if (!loginBtns.isEmpty()) {
                    loginBtns.get(0).click();
                    Reporter.writeLog("Clicked Login");
                }

                waitForSeconds(5);

                By agreeBy = By.xpath("//XCUIElementTypeButton[contains(@name,'Agree')]");
                List<WebElement> agreeBtns = iosDriver.findElements(agreeBy);
                if (!agreeBtns.isEmpty()) {
                    agreeBtns.get(0).click();
                    Reporter.writeLog("Clicked Agree and Continue");
                } else {
                    Reporter.writeLog("Agree and Continue not shown (skipping)");
                }
                waitForSeconds(10);
            }
        }catch (Exception e) {
            Reporter.writeLog("Error during PayPal login flow: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("PayPal login failed due to exception: " + e.getMessage());
        }

    }

    public void addPaypalAndShouldBeNonDefault() {
        By verifyPaypalBy;

        boolean isPaypalPresent;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyPaypalBy = By.xpath("//android.widget.ImageView[@content-desc=\"PayPal\"]");


            isPaypalPresent = !androidDriver.findElements(verifyPaypalBy).isEmpty();
        } else {
            verifyPaypalBy = By.xpath(
                    "//XCUIElementTypeImage[@label =\"paypal\"]"
            );


            isPaypalPresent = !iosDriver.findElements(verifyPaypalBy).isEmpty();
        }


        if (isPaypalPresent) {
            Reporter.writeLog("Visa card is already there. Precondition matched.");
        } else {
            userClickOnPaypalFromPaymentMethod();
            userLoginWithPaypalCredential("sb-wnqix7338711@personal.example.com", "Test@1234");
        }
    }

    public void verifyPaypalUserEmailFormatAfterClickingPaypal() {
        waitForElementToAppear(10, truncatedEmail);

        String displayedEmail = truncatedEmail.getText().trim();

        Assert.assertFalse(
                displayedEmail.contains("\n"),
                "PayPal email is flowing to next line"
        );

        String[] emailParts = displayedEmail.split("@");
        Assert.assertEquals(emailParts.length, 2, "Invalid email format");

        String localPart = emailParts[0];
        String domain = emailParts[1];

        char firstChar = localPart.charAt(0);
        char lastChar = localPart.charAt(localPart.length() - 1);

        String expectedMaskedEmail =
                firstChar + "****" + lastChar + "@" + domain;

        Assert.assertEquals(
                displayedEmail,
                expectedMaskedEmail,
                "Masked PayPal email format is incorrect"
        );
    }

    public void addCreditAndShouldBeDefault() {
        By verifyVisaBy;
        By visaDefaultBy;

        boolean isVisaPresent;
        boolean isVisaDefault;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyVisaBy = By.xpath("//android.widget.TextView[@text=\"••••4242\"]");
            visaDefaultBy = By.xpath(
                    "//android.widget.TextView[@text=\"••••4242\"]/following-sibling::android.widget.TextView[@text='Default']"
            );

            isVisaPresent = !androidDriver.findElements(verifyVisaBy).isEmpty();
            isVisaDefault = !androidDriver.findElements(visaDefaultBy).isEmpty();
        } else {
            verifyVisaBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]"
            );
            visaDefaultBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]/following-sibling::XCUIElementTypeStaticText[@value='Default']"
            );

            isVisaPresent = !iosDriver.findElements(verifyVisaBy).isEmpty();
            isVisaDefault = !iosDriver.findElements(visaDefaultBy).isEmpty();
        }


        if (isVisaPresent) {
            Reporter.writeLog("Credit card is already there. Precondition matched.");
        } else {
            clickOnCreditOrDebitCard();
            addDebitCardDetails(
                    "4242424242424242", "12/26", "123", "39216", "Charity"
            );
        }

        if(isVisaDefault) {
            Reporter.writeLog("Credit card is Default Payment method. Precondition matched.");
        } else {
//            clickOnPaymentMethod();
            clickOnNonDefaultCard();
            clickOnDefaultToggle();
            tapBackButton();
        }
    }

    public void userAddEBTIfRequired() {
        By verifyEBTBy;

        boolean isEBTPresent;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyEBTBy = By.xpath("//android.widget.TextView[@text=\"••••7879\"]");


            isEBTPresent = !androidDriver.findElements(verifyEBTBy).isEmpty();
        } else {
            verifyEBTBy = By.xpath(
                    "//XCUIElementTypeImage[@label='ebt']"
            );


            isEBTPresent = !iosDriver.findElements(verifyEBTBy).isEmpty();
        }


        if (isEBTPresent) {
            Reporter.writeLog("EBT card is already there. Precondition matched.");
        } else {
            clickOnEBT();
            addEBTcard("9999878675676767879");
        }
    }



    public void clickOnNonDefaultDiners() {
        if(!dinersCreditCard.isEmpty()){
            dinersCreditCard.get(0).click();
        }else {
            clickElement(dinersCard);
        }
    }

    public void addCreditAndShouldNotBeDefault() {
        By verifyVisaBy;
        By visaDefaultBy;

        boolean isVisaPresent;
        boolean isVisaDefault;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyVisaBy = By.xpath("//android.widget.TextView[@text=\"••••4242\"]");

            visaDefaultBy = By.xpath(
                    "//android.widget.TextView[@text=\"••••4242\"]/following-sibling::android.widget.TextView[@text='Default']"
            );

            isVisaPresent = !androidDriver.findElements(verifyVisaBy).isEmpty();
            isVisaDefault = !androidDriver.findElements(visaDefaultBy).isEmpty();
        } else {
            verifyVisaBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]"
            );
            visaDefaultBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]/following-sibling::XCUIElementTypeStaticText[@value='Default']"
            );

            isVisaPresent = !iosDriver.findElements(verifyVisaBy).isEmpty();
            isVisaDefault = !iosDriver.findElements(visaDefaultBy).isEmpty();
        }


        if (isVisaPresent) {
            Reporter.writeLog("Credit card is already there. Precondition matched.");
        } else {
            clickOnCreditOrDebitCard();
            addDebitCardDetails(
                    "4242424242424242", "12/26", "123", "39216", "Charity"
            );
        }

        if(isVisaDefault) {
            clickDeafultCardArrow();
            clickOnDefaultToggle();
            selectOtherPaymentfromabove();
            clickApplyButton();
            tapBackButton();

        } else {
            Reporter.writeLog("Credit card is Non-Default Payment method.");
        }
    }


    public void clickDeafultCardArrow() {
        try {
            waitForSeconds(5);
            waitForElementToAppear(5,clickDefaultCardArrow);
            clickElement(clickDefaultCardArrow);
            Reporter.writeLog("Clicked the default card arrow successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click the default card arrow: " + e.getMessage());
        }
    }

    public void checkIfEBTCardPresent() {
        By verifyEBTBy;
        WebDriverWait wait;
        boolean isEBTPresent;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyEBTBy = By.xpath("//android.widget.TextView[@text=\"••••7879\" or @text=\"••••9999\"]");


            isEBTPresent = !androidDriver.findElements(verifyEBTBy).isEmpty();
            wait= new WebDriverWait(androidDriver, Duration.ofSeconds(15));
        } else {
            verifyEBTBy = By.xpath(
                    "//XCUIElementTypeImage[@label='ebt']"
            );
            isEBTPresent = !iosDriver.findElements(verifyEBTBy).isEmpty();
            wait= new WebDriverWait(iosDriver, Duration.ofSeconds(15));
        }


        if (!isEBTPresent) {
            Reporter.writeLog("EBT card is already not there. Precondition matched.");
        } else {
//            clickOnNonDefaultCard();
            wait.until(ExpectedConditions.visibilityOfElementLocated(verifyEBTBy));
            WebElement ebtClickable = wait.until(ExpectedConditions.elementToBeClickable(verifyEBTBy));
            ebtClickable.click();

            userClickOnDeleteIcon();
            clickOnDeleteButton();
        }
    }

    public void checkIfPaypalPresent() {
        By verifyPaypalBy;

        boolean isPaypalPresent;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyPaypalBy = By.xpath("//android.widget.ImageView[@content-desc=\"PayPal\"]");


            isPaypalPresent = !androidDriver.findElements(verifyPaypalBy).isEmpty();
        } else {
            verifyPaypalBy = By.xpath(
                    "//XCUIElementTypeImage[@label =\"paypal\"]"
            );


            isPaypalPresent = !iosDriver.findElements(verifyPaypalBy).isEmpty();
        }

        if (!isPaypalPresent) {
            Reporter.writeLog("Paypal is already not there. Precondition matched.");
        } else {
            clickDeafultCardArrow();
            userClickOnDeleteIcon();
            clickOnDeleteButton();
        }
    }

    public void checkIfCreditCardPresent() {
        waitForSeconds(5);
        By verifyVisaBy;

        boolean isVisaPresent;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyVisaBy = By.xpath("//android.widget.TextView[@text=\"••••4242\"]");


            isVisaPresent = !androidDriver.findElements(verifyVisaBy).isEmpty();
        } else {
            verifyVisaBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]"
            );

            isVisaPresent = !iosDriver.findElements(verifyVisaBy).isEmpty();
        }

        if (!isVisaPresent) {
            Reporter.writeLog("Credit card is already not there. Precondition matched.");
        } else {
            clickDeafultCardArrow();
            userClickOnDeleteIcon();
            clickOnDeleteButton();
//            if(config.getAppName().equalsIgnoreCase("7Eleven") || config.getAppName().equalsIgnoreCase("7Now")) {
//                tapBackButton();
//                clickOnPaymentMethod();
//            }
        }
    }

    public void ensureCardExpiry(String expectedExpiry, String fallbackExpiry) {
        try {
            String currentExpiry = modifiedExpiry.getText();
            Reporter.writeLog("Current expiry on Edit Card screen: " + currentExpiry);

            if (!currentExpiry.contains(expectedExpiry)) {
                Reporter.writeLog("Expiry is not " + expectedExpiry + ". Updating to " + fallbackExpiry);
                modifyExpiryOfCard(fallbackExpiry);
            } else {
                Reporter.writeLog("Expiry is already " + expectedExpiry + ". No update needed.");
                tapBackButton();
            }

        } catch (Exception e) {
            Reporter.writeLog("Failed while ensuring card expiry value: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Error while validating/updating card expiry: " + e.getMessage());
        }
    }

//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='account']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='account_menu_button']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Account Menu']")
    private WebElement accountMenuSpeedway;

    public void selectAccountMenuSpeedWay() {
        try {
            waitForElementToAppear(30, accountMenuSpeedway);
            Assert.assertTrue(accountMenuSpeedway.isDisplayed());
            Reporter.writeLog("Account menu of speedway is displayed and is on rightcorner of the app");
            clickElement(accountMenuSpeedway);
            Reporter.writeLog("Clicked on account menu of speedway application");
        } catch (Exception e) {
            Reporter.writeLog("Failed to locate account menu" + e.getMessage());
            throw new RuntimeException(e);
        }


    }

    public void checkIfGiftCardPresent() {
//        waitForSeconds(5);
        By verifyGiftBy;

        boolean isGiftPresent;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyGiftBy = By.xpath("//android.widget.TextView[@text='Gift Card*']");


            isGiftPresent = !androidDriver.findElements(verifyGiftBy).isEmpty();
        } else {
            verifyGiftBy = By.xpath(
                    "//XCUIElementTypeStaticText[@label=\"Gift Card\"]"
            );

            isGiftPresent = !iosDriver.findElements(verifyGiftBy).isEmpty();
        }

        if (!isGiftPresent) {
            Reporter.writeLog("Gift card is already not there. Precondition matched.");
        } else {
            if(config.getPlatform().equalsIgnoreCase("Android")){
                androidDriver.findElement(verifyGiftBy).click();
            } else {
                iosDriver.findElement(verifyGiftBy).click();
            }
            userClickOnDeleteIcon();
            clickOnDeleteButton();
        }
    }

    public void selectAnyOtherPaymentMethod() {
        try {
            Reporter.writeLog("Attempting to select other payment.");

            try {
                clickElement(selectAnyPayment);
                waitForElementToAppear(10,selectApplyButton);
                clickElement(selectApplyButton);
            } catch (Exception e) {
                clickElement(selectAnyPaymentfromabove);
                waitForElementToAppear(10,selectApplyButton);
                clickElement(selectApplyButton);
            }

            Reporter.writeLog("Payment selection completed successfully.");
        } catch (Exception e) {
            throw new RuntimeException("Failed to select payment", e);
        }
    }

    public void add3CardsIfPreconditionRequired() {
        waitForSeconds(5);
        By verifyVisaBy;
        By visaDefaultBy;

        boolean isVisaPresent;
        boolean isVisaDefault;

        By verifyUnionBy;

        boolean isUnionPresent;

        By verifyDinersBy;

        boolean isDinersPresent;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyVisaBy = By.xpath("//android.widget.TextView[@text=\"••••4242\"]");
            visaDefaultBy = By.xpath(
                    "//android.widget.TextView[@text=\"••••4242\"]/following-sibling::android.widget.TextView[@text='Default']"
            );

            verifyUnionBy = By.xpath("//android.widget.TextView[@text=\"••••0005\"]");

            verifyDinersBy = By.xpath("//android.widget.TextView[@text=\"••••0004\"]");

            isVisaPresent = !androidDriver.findElements(verifyVisaBy).isEmpty();
            isVisaDefault = !androidDriver.findElements(visaDefaultBy).isEmpty();

            isUnionPresent = !androidDriver.findElements(verifyUnionBy).isEmpty();

            isDinersPresent = !androidDriver.findElements(verifyDinersBy).isEmpty();
        } else {
            verifyVisaBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]"
            );
            visaDefaultBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]/following-sibling::XCUIElementTypeStaticText[@value='Default']"
            );

            verifyUnionBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••0005\" and @label=\"••••0005\"]"
            );

            verifyDinersBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••0004\" and @label=\"••••0004\"]"
            );

            isVisaPresent = !iosDriver.findElements(verifyVisaBy).isEmpty();
            isVisaDefault = !iosDriver.findElements(visaDefaultBy).isEmpty();

            isUnionPresent = !iosDriver.findElements(verifyUnionBy).isEmpty();

            isDinersPresent = !iosDriver.findElements(verifyDinersBy).isEmpty();
        }

        if(isUnionPresent) {
            Reporter.writeLog("Union card is already there. Precondition matched.");
        } else {
            clickOnCreditOrDebitCard();
            addDebitCardDetails(
                    "6200000000000005", "12/26", "123", "39216", "Charity"
            );
        }

        if(isDinersPresent) {
            Reporter.writeLog("Diners card is already there. Precondition matched.");
        } else {
            clickOnCreditOrDebitCard();
            addDebitCardDetails(
                    "3056930009020004", "12/26", "123", "39216", "Charity"
            );
        }

        if (isVisaPresent && isVisaDefault) {
            Reporter.writeLog("Visa card is already there. Precondition matched.");
        } else {
            clickOnCreditOrDebitCard();
            addDebitCardDetailsAndDefaultToggleShouldBeOn(
                    "4242424242424242", "12/26", "123", "39216", "Charity"
            );
        }
    }

    public void addTheVisaCardIfThePreconditionRequiredSpeedway() {
        waitForSeconds(5);
        By verifyVisaBy;
        By visaDefaultBy;

        boolean isVisaPresent;
        boolean isVisaDefault;

        By verifyUnionBy;

        boolean isUnionPresent;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            verifyVisaBy = By.xpath("//android.widget.TextView[@text=\"••••4242\"]");
            visaDefaultBy = By.xpath(
                    "//android.widget.TextView[@text=\"••••4242\"]/following-sibling::android.widget.TextView[@text='Default']"
            );

            verifyUnionBy = By.xpath("//android.widget.TextView[@text=\"••••0005\"]");

            isVisaPresent = !androidDriver.findElements(verifyVisaBy).isEmpty();
            isVisaDefault = !androidDriver.findElements(visaDefaultBy).isEmpty();

            isUnionPresent = !androidDriver.findElements(verifyUnionBy).isEmpty();
        } else {
            verifyVisaBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]"
            );
            visaDefaultBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label=\"••••4242\"]/following-sibling::XCUIElementTypeStaticText[@value='Default']"
            );

            verifyUnionBy = By.xpath(
                    "//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.DPCreditCardView••••0005\" and @label=\"••••0005\"]"
            );

            isVisaPresent = !iosDriver.findElements(verifyVisaBy).isEmpty();
            isVisaDefault = !iosDriver.findElements(visaDefaultBy).isEmpty();

            isUnionPresent = !iosDriver.findElements(verifyUnionBy).isEmpty();
        }

        if(isUnionPresent) {
            Reporter.writeLog("Visa card is already there. Precondition matched.");
        } else {
            clickOnCreditOrDebitCard();
            addDebitCardDetails(
                    "6200000000000005", "12/26", "123", "39216", "Charity"
            );
        }

        if (isVisaPresent && isVisaDefault) {
            Reporter.writeLog("Visa card is already there. Precondition matched.");
        } else {
            clickOnCreditOrDebitCard();
            addDebitCardDetailsAndDefaultToggleShouldBeOn(
                    "4242424242424242", "12/26", "123", "39216", "Charity"
            );
        }
    }

    /**
     * Checks if the Add Card details screen is displayed.
     * @return true if the screen is displayed, false otherwise
     */
    public boolean isAddCardDetailsScreenDisplayed() {
        waitForElementToAppear(10, addCreditorDebitScreen);
        return isElementPresent(5, addCreditorDebitScreen);
    }

    public void addDefaultCardAndTapOnSaveBtn() {
        waitForSeconds(3);
        By saveBtnBy;
        if (config.getPlatform().equalsIgnoreCase("IOS")) {
            waitForElementToAppear(5, clickPaymentMethod);
            clickElement(clickPaymentMethod);
            waitForElementToAppear(5, selectDefaultCardRadioButton);
            clickElement(selectDefaultCardRadioButton);

            saveBtnBy = By.xpath("//XCUIElementTypeButton[@label='Save']");

            if (!iosDriver.findElements(saveBtnBy).isEmpty()) {
                iosDriver.findElements(saveBtnBy).get(0).click();
                Reporter.writeLog("Save button clicked");
            } else {
                Reporter.writeLog("Save button not present, skipping click");
                tapBackButton();
            }

        } else {
            waitForElementToAppear(5, clickPaymentMethod);
            clickElement(clickPaymentMethod);
            waitForElementToAppear(5, selectDefaultCardRadioButton);
            clickElement(selectDefaultCardRadioButton);

            saveBtnBy = By.xpath("//android.widget.Button[@text='Save']");

            if (!androidDriver.findElements(saveBtnBy).isEmpty()) {
                androidDriver.findElements(saveBtnBy).get(0).click();
                Reporter.writeLog("Save button clicked");
            } else {
                Reporter.writeLog("Save button not present, skipping click");
                tapBackButton();
            }

        }
        if(!manageWalletTitle.isEmpty()){
            waitForElementToAppear(20,manageWalletTitle.get(0));
        }
    }

    public void clickNavigateFromEBT(){
        waitForElementToAppear(2, navigateFromEBT);
        navigateFromEBT.click();
    }

    public void tapBackButton() {
        try {
            waitForElementToAppear(20, backButton);
//            clickElement(backButton);
            backButton.click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to tap the back button", e);
        }
    }

    public void addDefaultCardForAutoReloadAndTapOnSaveBtn() {
        waitForSeconds(3);
        By saveBtnBy;
        if (config.getPlatform().equalsIgnoreCase("IOS")) {
            waitForElementToAppear(5, clickPaymentMethod);
            clickElement(clickPaymentMethod);
            waitForElementToAppear(5, selectCardForAutoReloadOn);
            clickElement(selectCardForAutoReloadOn);

            saveBtnBy = By.xpath("//XCUIElementTypeButton[@label='Save']");

            if (!iosDriver.findElements(saveBtnBy).isEmpty()) {
                iosDriver.findElements(saveBtnBy).get(0).click();
                Reporter.writeLog("Save button clicked");
            } else {
                Reporter.writeLog("Save button not present, skipping click");
                tapBackButton();
            }

        } else {
            waitForElementToAppear(5, clickPaymentMethod);
            clickElement(clickPaymentMethod);
            waitForElementToAppear(5, selectCardForAutoReloadOn);
            clickElement(selectCardForAutoReloadOn);

            saveBtnBy = By.xpath("//android.widget.Button[@text='Save']");

            if (!androidDriver.findElements(saveBtnBy).isEmpty()) {
                androidDriver.findElements(saveBtnBy).get(0).click();
                Reporter.writeLog("Save button clicked");
            } else {
                Reporter.writeLog("Save button not present, skipping click");
                tapBackButton();
            }
        }
        if(!manageWalletTitle.isEmpty()){
            waitForElementToAppear(20,manageWalletTitle.get(0));
        }
    }


    public void userClickOnEBTCard() {
        try {
            Assert.assertTrue(paymentMethod.isDisplayed(), "Payment Methods dialogue box is not displayed");
            Reporter.writeLog("Payment Methods dialogue box is displayed");
            clickElement(EBTCard.get(0));
            Reporter.writeLog("Clicked on EBT Card option");
        } catch (AssertionError e) {
            Reporter.writeLog("Validation failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on EBT Card: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void userClickOnAddedEBTCardInPaymentMethodsUserProfile() {
        try {
            Assert.assertTrue(paymentMethod.isDisplayed(), "Payment Methods dialogue box is not displayed");
            Reporter.writeLog("Payment Methods dialogue box is displayed");
            waitForSeconds(10);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement addedEBT= androidDriver.findElement(By.xpath("//android.widget.TextView[@text='••••7879']"));
                addedEBT.click();
            } else {
                WebElement addedEBT = iosDriver.findElement(AppiumBy.accessibilityId("PaymentMethodsView.PaymentMethodBrandView"));
                //WebElement addedEBT= iosDriver.findElement(By.xpath("//XCUIElementTypeImage[@label='ebt']"));
                addedEBT.click();
            }
            Reporter.writeLog("Clicked on EBT Card option");
            Assert.assertTrue(clickOnDeleteIcon.isDisplayed());
        } catch (AssertionError e) {
            Reporter.writeLog("Validation failed: " + e.getMessage());
            Assert.fail("Test failed due to exception", e);
            throw e;
        }
    }

    public void userClickOnPaymentMethodUserProfile() {
        try {
            paymentMethodInUserProfile.click();
            Reporter.writeLog("Clicked on Payment Method option");
        } catch (AssertionError e) {
            Reporter.writeLog("Validation failed: " + e.getMessage());
            throw e;
        }
    }

    public void userCheckPayBtnDisabled(boolean expectedEnabled) throws InterruptedException {

        waitForElementToAppear(10, pay_cta);
        waitForSeconds(8);
        scrollToText("Pay");
        if (config.getPlatform().equalsIgnoreCase("android")) {
            WebElement payBtn=androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Pay']/parent::android.view.View"));
            boolean actualEnabled = payBtn.isEnabled();
            Assert.assertEquals(actualEnabled, expectedEnabled, "Element '" + payBtn + "' enabled state mismatch");
        } else {
            WebElement payBtn=iosDriver.findElement(By.xpath("//XCUIElementTypeButton[contains(@name,'Pay,')]"));
            boolean actualEnabled = payBtn.isEnabled();
            Assert.assertEquals(actualEnabled, expectedEnabled, "Element '" + payBtn + "' enabled state mismatch");
        }
    }

    public void userChecksEBTIfRequired() {
        scrollDown();
        By verifyEBTBy;

        boolean isEBTPresent;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            String imagePath = "src/main/resources/imgElements/EBTCard_image.png";
            WebElement element = findElementByImage(imagePath);
            //verifyEBTBy = By.xpath("//android.widget.TextView[@text='••••7879']")
            //isEBTPresent = !androidDriver.findElements(verifyEBTBy).isEmpty();
            isEBTPresent=element.isDisplayed();

        } else {
            verifyEBTBy = By.xpath("//XCUIElementTypeImage[@label='ebt']");


            isEBTPresent = !iosDriver.findElements(verifyEBTBy).isEmpty();
        }


        if (isEBTPresent) {
            Reporter.writeLog("EBT card is already there. Precondition matched.");
        } else {
            clickOnEBT();
            addEBTcard("9999878675676767879");
        }
    }

    public void closeWalletOnboardingSheet() {
        waitForElementToAppear(5, closeWalletOnboardingSheetBtn);
        clickElement(closeWalletOnboardingSheetBtn);
        Reporter.writeLog("Closed the wallet onboarding sheet");
    }

    private boolean isEBTDisplayed() {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                String imagePath = "src/main/resources/imgElements/EBTCard_image.png";
                WebElement element = findElementByImage(imagePath);
                return element != null && element.isDisplayed();
            } else {
                By verifyEBTBy = By.xpath("//XCUIElementTypeImage[@label='ebt']");
                return !iosDriver.findElements(verifyEBTBy).isEmpty();
            }
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isCreditCardDisplayed() {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                String imagePath = "src/main/resources/imgElements/visaCard.png";
                WebElement element = findElementByImage(imagePath);
                return element != null && element.isDisplayed();
            } else {
                By verifyEBTBy = By.xpath("//XCUIElementTypeImage[@name='PaymentMethodWidget.Default.PaymentMethod' and @label='Visa']");
                return !iosDriver.findElements(verifyEBTBy).isEmpty();
            }
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isWalletDisplayed() {
        return wallet != null && !wallet.isEmpty() && wallet.get(0).isDisplayed();
    }

    private boolean isCashAppliedDisplayed() {
        try {
            if (cashbackToggle == null || !cashbackToggle.isDisplayed()) {
                return false;
            }
            String toggleName = cashbackToggle.getDomAttribute("name");
            return toggleName != null && toggleName.contains("on");
        } catch (Exception e) {
            return false;
        }
    }

    public void captureUsedPayments() {
        scrollDown();

        Reporter.writeLog("Capturing Payment Methods On Checkout Page");
        if (isEBTDisplayed()) {
            ScenarioContext.addPayment(ScenarioContext.PaymentType.EBT);
            Reporter.writeLog("Detected Payment Type: EBT");
        }

        if (isCreditCardDisplayed()) {
            ScenarioContext.addPayment(ScenarioContext.PaymentType.CREDIT_CARD);
            Reporter.writeLog("Detected Payment Type: Credit card");
        }

        if (isWalletDisplayed()) {
            ScenarioContext.addPayment(ScenarioContext.PaymentType.WALLET_7ELEVEN);
            Reporter.writeLog("Detected Payment Type: 7-Eleven Wallet");
        }

        if (isCashAppliedDisplayed()) {
            ScenarioContext.addPayment(ScenarioContext.PaymentType.CASH_7ELEVEN);
            Reporter.writeLog("Detected Payment Type: 7-Eleven Cash");
        }
        Reporter.writeLog("Final Payment Combination: " + ScenarioContext.getSelectedPayments());
    }

    public void checksEBTCardNotPresent() {
        Reporter.writeLog("Verifying EBT Card option is NOT present");
        Assert.assertTrue(EBTCard == null || EBTCard.isEmpty(),
                "EBT Card option is displayed but should NOT be.");
        Reporter.writeLog("EBT Card option is correctly not present.");
    }
}