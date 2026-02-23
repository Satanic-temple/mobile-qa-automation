package pageObjects;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import utils.PromotionHandler;

import java.io.IOException;

public class PageManager {

    // Thread-safe singleton instance
    private static ThreadLocal<PageManager> instance = new ThreadLocal<>();

    // Drivers for both platforms
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;

    // Page objects
    private LoginPage loginPage;
    private HomePage homePage;
    private UserProfile userProfile;
    private CartPage cartPage;
    private CheckOutsPage checkOutsPage;
    private ConviniencePage conviniencePage;
    private DealsAndRewards dealsAndRewards;
    private FuelPage fuelPage;
    private GoldPassSubscriptionPage goldPassSubscriptionPage;
    private HelpCenter helpCenter;
    private LocationFlow locationFlow;
    private OffersPage offersPage;
    private OrderDetailsPage orderDetailsPage;
    private PaymentMethods paymentMethods;
    private ProductDetailsPage productDetailsPage;
    private ProductListPage productListPage;
    private RestaurantsPage restaurantsPage;
    private SearchResultPage searchResultPage;
    private SpeedwayTransactions speedwayTransactions;
    private iPadRegistrationPage iPadRegistrationPage;
    private Preferences preferences;
    private CommonActions commonActions;
    private PromotionHandler promotionHandler;
    private CarWashPage carWashPage;
    private FinservCheckoutPage finservCheckoutPage;
    private FinservAlertPage finservAlertPage;
    private PayPalPage payPalPage;
    private PromoCodePage promoCodePage;
    private TransactionHistoryPage transactionHistoryPage;
    private FuelCheckoutPage fuelCheckoutPage;
    private Configuration config;
    private FinservFuelCheckoutPage finservFuelCheckoutPage;

    // Private constructor
    private PageManager() {
        config = Configuration.getInstance().loadConfiguration();

        if (config.getPlatform().equalsIgnoreCase("android")) {
            androidDriver = DriverManager.getAndroidDriver();
        } else {
            iosDriver = DriverManager.getIOSdDriver();
        }
    }

    // Singleton accessor (thread-safe)
    public static PageManager getInstance() {
        if (instance.get() == null) {
            synchronized (PageManager.class) {
                if (instance.get() == null) {
                    instance.set(new PageManager());
                }
            }
        }
        return instance.get();
    }

    //  Return correct LoginPage based on platform
    public LoginPage getLoginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage();
        }
        return loginPage;
    }

    //  Return correct HomePage based on platform
    public HomePage getHomePage() {
        if (homePage == null) {
            homePage = new HomePage();
        }
        return homePage;
    }




    //  Return correct UserProfile based on platform
    public UserProfile getUserProfile() {
        if (userProfile == null) {
            userProfile = new UserProfile();
        }
        return userProfile;
    }

    //  Return correct CartPage based on platform
    public CartPage getCartPage() {
        if (cartPage == null) {
            cartPage = new CartPage();
        }
        return cartPage;
    }

    //  Return correct CheckOutsPage based on platform
    public CheckOutsPage getCheckOutsPage() {
        if (checkOutsPage == null) {
            checkOutsPage = new CheckOutsPage();
        }
        return checkOutsPage;
    }

    //  Return correct ConviniencePage based on platform
    public ConviniencePage getConviniencePage() {
        if (conviniencePage == null) {
            conviniencePage = new ConviniencePage();
        }
        return conviniencePage;
    }

    //  Return correct DealsAndRewards based on platform
    public DealsAndRewards getDealsAndRewards() {
        if (dealsAndRewards == null) {
            dealsAndRewards = new DealsAndRewards();
        }
        return dealsAndRewards;
    }

    //  Return correct FuelPage based on platform
    public FuelPage getFuelPage() throws IOException {
        if (fuelPage == null) {
            fuelPage = new FuelPage();
        }
        return fuelPage;
    }


    public FuelCheckoutPage getFuelCheckoutPage() throws IOException {
        if (fuelCheckoutPage == null) {
            fuelCheckoutPage = new FuelCheckoutPage();
        }
        return fuelCheckoutPage;
    }

    //  Return correct GoldPassSubscriptionPage based on platform
    public GoldPassSubscriptionPage getGoldPassSubscriptionPage() {
        if (goldPassSubscriptionPage == null) {
            goldPassSubscriptionPage = new GoldPassSubscriptionPage();
        }
        return goldPassSubscriptionPage;
    }

    //  Return correct HelpCenter based on platform
    public HelpCenter getHelpCenter() {
        if (helpCenter == null) {
            helpCenter = new HelpCenter();
        }
        return helpCenter;
    }

    //  Return correct LocationFlow based on platform
    public LocationFlow getLocationFlow() {
        if (locationFlow == null) {
            try {
                locationFlow = new LocationFlow();
            } catch (Exception e) {
                throw new RuntimeException("Failed to initialize LocationFlow", e);
            }
        }
        return locationFlow;
    }

    //  Return correct OffersPage based on platform
    public OffersPage getOffersPage() {
        if (offersPage == null) {
            offersPage = new OffersPage();
        }
        return offersPage;
    }

    //  Return correct OrderDetailsPage based on platform
    public OrderDetailsPage getOrderDetailsPage() {
        if (orderDetailsPage == null) {
            orderDetailsPage = new OrderDetailsPage();
        }
        return orderDetailsPage;
    }

    //  Return correct PaymentMethods based on platform
    public PaymentMethods getPaymentMethods() {
        if (paymentMethods == null) {
            try {
                paymentMethods = new PaymentMethods();
            } catch (Exception e) {
                throw new RuntimeException("Failed to initialize PaymentMethods", e);
            }
        }
        return paymentMethods;
    }

    //  Return correct ProductDetailsPage based on platform
    public ProductDetailsPage getProductDetailsPage() {
        if (productDetailsPage == null) {
            productDetailsPage = new ProductDetailsPage();
        }
        return productDetailsPage;
    }

    //  Return correct ProductListPage based on platform
    public ProductListPage getProductListPage() {
        if (productListPage == null) {
            productListPage = new ProductListPage();
        }
        return productListPage;
    }

    //  Return correct RestaurantsPage based on platform
    public RestaurantsPage getRestaurantsPage() {
        if (restaurantsPage == null) {
            try {
                restaurantsPage = new RestaurantsPage();
            } catch (Exception e) {
                throw new RuntimeException("Failed to initialize RestaurantsPage", e);
            }
        }
        return restaurantsPage;
    }

    //  Return correct SearchResultPage based on platform
    public SearchResultPage getSearchResultPage() {
        if (searchResultPage == null) {
            searchResultPage = new SearchResultPage();
        }
        return searchResultPage;
    }

    //  Return correct SpeedwayTransactions based on platform
    public SpeedwayTransactions getSpeedwayTransactions() {
        if (speedwayTransactions == null) {
            try {
                speedwayTransactions = new SpeedwayTransactions();
            } catch (Exception e) {
                throw new RuntimeException("Failed to initialize SpeedwayTransactions", e);
            }
        }
        return speedwayTransactions;
    }

    //  Return correct iPadRegistrationPage based on platform
    public iPadRegistrationPage getiPadRegistrationPage() {
        if (iPadRegistrationPage == null) {
            try {
                iPadRegistrationPage = new iPadRegistrationPage();
            } catch (Exception e) {
                throw new RuntimeException("Failed to initialize iPadRegistrationPage", e);
            }
        }
        return iPadRegistrationPage;
    }

    //  Return correct Preferences based on platform
    public Preferences getPreferences() {
        if (preferences == null) {
            try {
                preferences = new Preferences();
            } catch (Exception e) {
                throw new RuntimeException("Failed to initialize Preferences", e);
            }
        }
        return preferences;
    }

    public CommonActions getCommonActions() {
        if (commonActions == null) {
            try {
                commonActions = new CommonActions();
            } catch (Exception e) {
                throw new RuntimeException("Failed to initialize Preferences", e);
            }
        }
        return commonActions;
    }
    public PromotionHandler getPromotionHandler() {
        if (promotionHandler == null) {
            try {
                promotionHandler = new PromotionHandler();
            } catch (Exception e) {
                throw new RuntimeException("Failed to initialize Preferences", e);
            }
        }
        return promotionHandler;
    }

    public CarWashPage getCarWashPage() {
        if(carWashPage == null){
            try{
                carWashPage = new CarWashPage();
            }catch (Exception e){
                throw new RuntimeException("Failed to initialize CarWashPage", e);
            }
        }
        return carWashPage;
    }
    public FinservCheckoutPage getFinservCheckoutPage(){
        if (finservCheckoutPage == null) {
            finservCheckoutPage = new FinservCheckoutPage();
        }
        return finservCheckoutPage;
    }


    public FinservAlertPage getFinservAlertPage(){
        if (finservAlertPage == null) {
            finservAlertPage = new FinservAlertPage();
        }
        return finservAlertPage;
    }


    public PayPalPage getPayPalPage(){
        if (payPalPage == null) {
            payPalPage = new PayPalPage();
        }
        return payPalPage;
    }

    public PromoCodePage getPromoCodePage(){
        if (promoCodePage == null) {
            promoCodePage = new PromoCodePage();
        }
        return promoCodePage;
    }

    public TransactionHistoryPage getTransactionHistoryPage(){
        if (transactionHistoryPage == null) {
            transactionHistoryPage = new TransactionHistoryPage();
        }
        return transactionHistoryPage;
    }

    public FinservFuelCheckoutPage getFinservFuelCheckoutPage(){
        if (finservFuelCheckoutPage == null) {
            finservFuelCheckoutPage = new FinservFuelCheckoutPage();
        }
        return finservFuelCheckoutPage;
    }

    // Clean up (for test teardown)
    public void resetPages() {
        loginPage = null;
        homePage = null;
        userProfile = null;
        cartPage = null;
        checkOutsPage = null;
        conviniencePage = null;
        dealsAndRewards = null;
        fuelPage = null;
        goldPassSubscriptionPage = null;
        helpCenter = null;
        locationFlow = null;
        offersPage = null;
        orderDetailsPage = null;
        paymentMethods = null;
        productDetailsPage = null;
        productListPage = null;
        restaurantsPage = null;
        searchResultPage = null;
        speedwayTransactions = null;
        iPadRegistrationPage = null;
        preferences = null;
        commonActions=null;
        promotionHandler=null;
        finservCheckoutPage=null;
        finservAlertPage=null;
        carWashPage = null;
        payPalPage=null;
        transactionHistoryPage = null;
        fuelCheckoutPage = null;
        finservFuelCheckoutPage = null;
    }

    public static void clearInstance() {
        instance.remove();
    }
}