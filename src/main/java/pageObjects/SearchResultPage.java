package pageObjects;

import base.CommonActions;
import browserstack.shaded.org.json.JSONArray;
import browserstack.shaded.org.json.JSONObject;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.*;
import io.restassured.response.Response;
import org.testng.Assert;
import utils.Reporter;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import utils.RunTimeData;
import utils.ThreadLocalFieldDecorator;

import static APIUtils.consumerAppAPIHandler.getConsumerApiRequestSpecification;
import static APIUtils.consumerAppAPIHandler.mAPI_AccesToken;
import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;

public class SearchResultPage extends CommonActions {
	private AndroidDriver androidDriver;
	private IOSDriver iosDriver;
	private Configuration config;


    SearchResultPage() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

	@iOSXCUITFindBy(xpath ="//XCUIElementTypeButton[@name=\"Add to Cart\"]")
	@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Add to Cart\"]")
	WebElement addToCart;

	@iOSXCUITFindBy(xpath ="//XCUIElementTypeButton[@name=\"stepperExpandingPlusButton\"]//preceding-sibling::XCUIElementTypeImage[last()]")
	@AndroidFindBy(xpath= "(//android.widget.Button//parent::android.view.View)[1]")
    WebElement search_productDetailsElm;

	@iOSXCUITFindBy(xpath ="//XCUIElementTypeScrollView//XCUIElementTypeButton[@traits='Button']")
	@AndroidFindBy(xpath= "(//*[contains(@text,'$')]//preceding-sibling::android.widget.Button)[1] ")
    WebElement addProductFromPLP;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Search 7-Eleven') or contains(@name, 'you craving?') or contains(@name,'Search')]")
	@AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'you craving?') or contains(@text,'Search 7-Eleven') or contains(@text,'Search')]")
	private WebElement searchBar;
	By searchBarIos =  By.xpath("//XCUIElementTypeStaticText[contains(@name,'Search 7-Eleven') or contains(@name, 'you craving?') or contains(@name,'Search')]");
	By searchBarAndroid = By.xpath("//android.widget.TextView[contains(@text,'you craving?') or contains(@text,'Search 7-Eleven') or contains(@text,'Search')]");

	@iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@label='Recent Searches']//following-sibling::XCUIElementTypeButton)[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Recent Searches']//following-sibling::android.widget.TextView)[1]")
    private WebElement recentSearchFirst;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Recent Searches']//following-sibling::XCUIElementTypeButton[following-sibling::XCUIElementTypeStaticText[@label='Popular Searches']]")
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Recent Searches']//following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[@text='Popular Searches']]")
	private List<WebElement> recentSearchList;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@label='Popular Searches']//following-sibling::XCUIElementTypeButton)[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Popular Searches']//following-sibling::android.widget.TextView[@text='Chips'])[1]")
    private WebElement popularSearchFirst;

	@iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@label='Popular Searches']//following-sibling::XCUIElementTypeButton)")
	@AndroidFindBy(xpath = "(//android.widget.TextView[@text='Popular Searches']//following-sibling::android.widget.TextView)")
	private List<WebElement> popularSearch;
    
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Recent Searches']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Recent Searches']")
    private List<WebElement> recentSearches;

	By recentSearchesAndroid = By.xpath("//android.widget.TextView[@text='Recent Searches']");
	By recentSearchesIos =  By.xpath("//XCUIElementTypeStaticText[@label='Recent Searches']");

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@visible='true']/following-sibling::XCUIElementTypeStaticText[not(contains(@name,'Buy ') or contains(@name,' off')or contains(@name,' for $'))][1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.EditText/following-sibling::android.view.View/android.view.View/android.widget.Button/following-sibling::android.widget.TextView[not(contains(@text,'Buy ') or contains(@text,' Off'))][1]")
    private List<WebElement> searchResultsPLP;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='ic_arrow_left']")
	@AndroidFindBy(xpath = "//android.widget.EditText//parent::android.view.View/child::android.widget.Button")
	private List<WebElement> cancelOnSearch;

	By cancelOnSearchAndroid = By.xpath("//android.widget.TextView[@text='Cancel']");
	By cancelOnSearchIos =  By.xpath("//*[@label='Cancel']");

	@iOSXCUITFindBy(xpath = "//*[@label='Cancel']")
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Cancel']")
	private WebElement cancelOnSearchElm;

	//Amruta
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Search 7-Eleven') or contains(@name, 'What are you craving?') or contains(@name, \"What're you craving?\" ) or contains(@name, 'Search')]")
	@AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'you craving?') or contains(@text,'Search 7-Eleven')]")
	private WebElement searchBar_;

	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='action-close'][@visible='true']")
	private List<WebElement>  closeIconInSearchField;

	By closeIconInSearchFieldIOS = By.xpath("//XCUIElementTypeButton[@name='action-close'][@visible='true']");


	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Search 7-Eleven']")
	@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Search 7-Eleven\"]")
	private WebElement searchBarFor7Eleven;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Search 7-Eleven']")
	@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Search 7-Eleven\"]")
	private List<WebElement> searchBarListFor7Eleven;

	@iOSXCUITFindBy(accessibility = "ic_arrow_left")
	@AndroidFindBy(xpath = "(//android.widget.Button)[1]")
	private WebElement back;

	@AndroidFindBy(xpath = "//android.view.View[@content-desc='Back']//following-sibling::android.widget.Button")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'LeftChevron') or contains(@name,'backArrow2') or contains(@name,'ic_arrow_left') or contains(@label,'ic_arrow_left')]")
	private WebElement backBtn;

	static final ThreadLocal<String> finalAccessToken = new ThreadLocal<String>();

	public void clickBack() {
		clickElement(back);
	}


	/**
	 * Clicks on the product from the search results page and adds it to the cart.
	 */
	public void SRP_viewProduct_addProduct() {
		try {
			//WebElement product = androidDriver.findElement(By.xpath("(//android.widget.Button)[2]//parent::android.view.View"));
			Reporter.writeLog("Starting to view product and add to cart.");
			waitForElementToAppear(5,search_productDetailsElm);
			clickElement(search_productDetailsElm);
			waitForElementToAppear(10,addToCart);
			clickElement(addToCart);
			Reporter.writeLog("Product added to cart successfully.");
		} catch (Exception e) {
			Reporter.writeLog("Failed to add product to cart: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}


	/**
	 * Adds a product to the cart from the Search Results Page (SRP) by product number.
	 *
	 * @param productNum The index of the product to add (1-based).
	 */
	public void addSrpProduct(int productNum) {
		try {
			Reporter.writeLog("Attempting to add product number " + productNum + " from SRP to cart.");
			WebElement addProduct = androidDriver.findElement(By.xpath(
					"(//android.widget.TextView[contains(@text,\"$\")]//parent::android.view.View//child::android.widget.Button)["
							+ productNum + "]"));
			addProduct.click();
			Reporter.writeLog("Product number " + productNum + " added to cart successfully.");
		} catch (Exception e) {
			Reporter.writeLog("Failed to add product number " + productNum + " to cart: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}
	/**
	 * Searches for a product by keyword, recent search, or popular search type.
	 *
	 * @param item       The search item or keyword.
	 * @param searchType The type of search: "keyword", "popular", or "recent".
	 */
	public void searchProductByKeywordRecentPopular(String item, String searchType) {
		if (searchType == null) return; // Null check to avoid NPE
		try {
			switch (searchType.toLowerCase()) {
				case "keyword":
					Reporter.writeLog("Performing keyword search for: " + item);
					searchProduct(item);
					break;

				case "popular":
					Reporter.writeLog("Performing popular search.");
					waitForSeconds(3);
					waitForElementToAppear(20,searchBar);
					clickElement(searchBar);
					waitForSeconds(4);
					Assert.assertTrue(
							popularSearch.stream().anyMatch(e -> e.getText().equalsIgnoreCase(item)),
							String.format("'%s' is not present in the Popular Searches list.",item)
					);
					Reporter.writeLog(String.format("'%s' is present in the Popular Searches list.",item));

					// Uncomment if needed
					// Assert.assertTrue(popularSearch.stream().anyMatch(e -> e.getText().equalsIgnoreCase("Beer")), "'Beer' is not present in the Popular Searches.");
					// Reporter.writeLog("'Beer' is present in the Popular Searches.");
					// Assert.assertTrue(popularSearch.stream().anyMatch(e -> e.getText().equalsIgnoreCase("Ice Cream")), "'Ice Cream' is not present in the Popular Searches.");
					// Reporter.writeLog("'Ice Cream' is present in the Popular Searches.");
					// Assert.assertTrue(popularSearch.stream().anyMatch(e -> e.getText().equalsIgnoreCase("Cigarettes")), "'Cigarettes' is not present in the Popular Searches.");
					// Reporter.writeLog("'Cigarettes' is present in the Popular Searches.");
					// Assert.assertTrue(popularSearch.stream().anyMatch(e -> e.getText().equalsIgnoreCase("Milk")), "'Milk' is not present in the Popular Searches.");
					// Reporter.writeLog("'Milk' is present in the Popular Searches.");

					doPopularSearch(item);
					waitForSeconds(4);
					break;

				case "recent":
					Reporter.writeLog("Performing recent search.");
					waitForSeconds(2);
					waitForElementToAppear(15,searchBar);
					clickElement(searchBar);
					waitForSeconds(4);

					if (!isElementVisible(10, recentSearchesAndroid, recentSearchesIos)) {
						Reporter.writeLog("Recent searches empty, performing keyword search instead.");
						doKeywordSearch(item);
						waitForSeconds(6);
						waitForElementToAppear(20, cancelOnSearch.get(0));
						clickElement(cancelOnSearch.get(0));
						waitForSeconds(8);
//						waitForElementToAppear(30,searchBar);
						clickElement(searchBar);
						//waitForSeconds(30);
					}
					if (isElementVisible(10, recentSearchesAndroid, recentSearchesIos)) {
						clickElement(recentSearchFirst);
						waitForSeconds(10);
						Reporter.writeLog("Recent searches available and first one is clicked.");
					}
					else{
						Reporter.writeLog("Recent searches not available.");
					}
					break;

				default:
					Reporter.writeLog("Unknown search type: " + searchType);
					break;
			}
		} catch (Exception e) {
			Reporter.writeLog("Exception in searchProductByKeywordRecentPopular: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}

	/**
	 * Searches for a product by typing the given item in the search bar.
	 *
	 * @param item The product keyword to search for.
	 */
	public void searchProduct(String item) {
		config = Configuration.getInstance().loadConfiguration();
		try {
			waitForSeconds(4);
			if (config.getPlatform().equalsIgnoreCase("Android")) {

				if (isElementVisible(10, cancelOnSearchAndroid, cancelOnSearchIos)){
					cancelOnSearch.get(0).click();
					waitForSeconds(2);
				}
				if (isElementVisible(10, searchBarAndroid, searchBarAndroid)){
					Reporter.writeLog("Typing '" + item + "' in search bar on Android.");
					typeText2(searchBar, item);
				} else {
					System.out.println("Search bar is not visible.");
					Reporter.writeLog("Search bar is not visible on Android.");
				}
			} else {
				//waitForElementToAppear(3,searchBar_);
				// if(config.getAppName().equalsIgnoreCase("7Eleven")) {
				searchBar_.click();
				searchBar_.click();
//				if (isElementVisible(10, null, closeIconInSearchFieldIOS)){
//					clickElement(closeIconInSearchField.get(0));
//				}
				searchBar_.sendKeys(item);
				Actions actions = new Actions(iosDriver);
				waitForSeconds(1);
				actions.sendKeys(Keys.ENTER);
				// } else {
				//     typeText2(searchBar_, item);
				// }
				Reporter.writeLog("Entered value - " + item + " on iOS.");
				WebElement searchIcon = iosDriver.findElement(By.xpath("(//XCUIElementTypeImage[@name='search-icon'])[1]"));
				searchIcon.sendKeys(Keys.RETURN);
			}
            waitForSeconds(5);
		} catch (Exception e) {
			Reporter.writeLog("Exception during searchProduct: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}


	/**
	 * Searches for a product by keyword.
	 *
	 * @param item The product keyword to search for.
	 */
	public void doKeywordSearch(String item) {
		config = Configuration.getInstance().loadConfiguration();
		try {
			if (config.getPlatform().equalsIgnoreCase("Android")) {
				if (isElementVisible(10, searchBarAndroid, searchBarAndroid)){
					Reporter.writeLog("Typing '" + item + "' in search bar on Android.");
					typeText2(searchBar, item);
				} else {
					System.out.println("Search bar is not visible.");
					Reporter.writeLog("Search bar is not visible on Android.");
				}
			}
			else{
				searchBar_.sendKeys(item);
				Actions actions = new Actions(iosDriver);
				waitForSeconds(1);
				actions.sendKeys(Keys.ENTER);
				Reporter.writeLog("Entered value - " + item + " on iOS.");
				WebElement searchIcon = iosDriver.findElement(By.xpath("(//XCUIElementTypeImage[@name='search-icon'])[1]"));
				searchIcon.sendKeys(Keys.RETURN);
			}
		} catch (Exception e) {
			Reporter.writeLog("Exception during searchProduct: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}

	/**
	 * Searches for a product by selecting the given item in the popular search list.
	 *
	 * @param item The product keyword to search for.
	 */
	public void doPopularSearch(String item) {
		config = Configuration.getInstance().loadConfiguration();
		try {
			WebElement element;
			if (config.getPlatform().equalsIgnoreCase("Android")) {
				element = androidDriver.findElement(
						By.xpath("//android.widget.TextView[@text='Popular Searches']//following-sibling::android.widget.TextView[@text='" + item + "']")
				);
			}
			else{
				element = iosDriver.findElement(
						By.xpath("//XCUIElementTypeStaticText[@label='Popular Searches']//following-sibling::XCUIElementTypeButton[@label='" + item + "']")
				);
			}
			element.click();
			waitForSeconds(4);
			// Handle "No results found" error message
			if (!getWebElements("NO RESULTS FOUND").isEmpty()) {
				Assert.fail(String.format("NO RESULTS FOUND for %s", item));
			}
		} catch (Exception e) {
			Reporter.writeLog("Exception during Popular search: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}

	/**
	 * verify the search keyword is present in the Popular Search List.
	 *
	 * @param item The product keyword to search for.
	 */
	public void verifyKeywordIsPresentInPopularSearchList(String item) {
		config = Configuration.getInstance().loadConfiguration();
		try {
			waitForSeconds(3);
			Assert.assertTrue(
					popularSearch.stream().anyMatch(e -> e.getText().equalsIgnoreCase(item)),
					String.format("'%s' is not present in the Popular Searches list.",item)
			);
			Reporter.writeLog(String.format("'%s' is present in the Popular Searches list.",item));
		} catch (Exception e) {
			Reporter.writeLog("Exception during verification of search keyword is present in the Popular search list: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}

	/**
	 * verify the Popular Search is not visible.
	 */
	public void popularSearchNotVisible() {
		try {
			waitForSeconds(3);
			if (popularSearch.isEmpty()) {
				Reporter.writeLog("'Popular Searches' element is not visible, as expected.");
				Assert.assertTrue(true);
			} else {
				Reporter.writeLog("'Popular Searches' element is unexpectedly visible.");
				Assert.fail("'Popular Searches' should not be visible on the search bar.");
			}
		} catch (Exception e) {
			Reporter.writeLog("Unexpected error while checking 'Popular Searches' visibility: " + e.getMessage());
			Assert.fail("Unexpected error occurred while checking 'Popular Searches' visibility.");
		}
	}

	/**
	 * verify the Recent Search is visible.
	 */
	public void recentSearchIsVisible() {
		try {
			if (!recentSearches.isEmpty()) {
				Reporter.writeLog("'Recent Searches' element is visible, as expected.");
				Assert.assertTrue(true);
			} else {
				Reporter.writeLog("'Recent Searches' element is unexpectedly not visible.");
				Assert.fail("'Recent Searches' should be visible.");
			}
		} catch (Exception e) {
			Reporter.writeLog("Unexpected error while checking 'Recent Searches' visibility: " + e.getMessage());
			Assert.fail("Unexpected error occurred while checking 'Recent Searches' visibility.");
		}
	}

	/**
	 * verify the Recent Search is not visible.
	 */
	public void recentSearchIsNotVisible() {
		try {
			if (recentSearches.isEmpty()) {
				Reporter.writeLog("'Recent Searches' element is not visible, as expected.");
				Assert.assertTrue(true);
			} else {
				Reporter.writeLog("'Recent Searches' element is unexpectedly visible.");
				Assert.fail("'Recent Searches' should not be visible.");
			}
		} catch (Exception e) {
			Reporter.writeLog("Unexpected error while checking 'Recent Searches' visibility: " + e.getMessage());
			Assert.fail("Unexpected error occurred while checking 'Recent Searches' visibility.");
		}
	}

	/**
	 * verify the search keyword is present in the Recent Search List.
	 *
	 * @param item The product keyword to search for.
	 */
	public void verifyKeywordIsPresentInRecentSearchList(String item) {
		config = Configuration.getInstance().loadConfiguration();
		try {
			waitForSeconds(3);
			waitForElementToAppear(10, recentSearchList.get(0));
			Assert.assertTrue(
					recentSearchList.stream().anyMatch(e -> e.getText().equalsIgnoreCase(item)),
					String.format("'%s' is not present in the Recent Searches list.",item)
			);
			Reporter.writeLog(String.format("'%s' is present in the Recent Searches list.",item));
		} catch (Exception e) {
			Reporter.writeLog("Exception during verification of search keyword is present in the Recent search list: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}

	/**
	 * verify the search keyword is not present in the Recent Search List.
	 *
	 * @param item The product keyword to search for.
	 */
	public void verifyKeywordIsNotPresentInRecentSearchList(String item) {
		config = Configuration.getInstance().loadConfiguration();
		try {
			Assert.assertFalse(
					recentSearchList.stream().anyMatch(e -> e.getText().equalsIgnoreCase(item)),
					String.format("'%s' is present in the Recent Searches list.",item)
			);
			Reporter.writeLog(String.format("'%s' is not present in the Recent Searches list as expected.",item));
		} catch (Exception e) {
			Reporter.writeLog("Exception during verification of search keyword is present in the Recent search list: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}

	/**
	 * verify the product is present in the particular index of Search List.
	 *
	 * @param item The product keyword to search for.
	 */
    public void verifyItemIsPresentInPLPSearchList(String item, int index) {
        try {
            waitForSeconds(6);
            String text = searchResultsPLP.get(index-1).getText();
            Reporter.writeLog(String.format("PLP list item '%s' and index '%s' of Search result product lists.",text,index));
            Assert.assertTrue(text.equalsIgnoreCase(item), String.format("'%s' is not present in the '%s' index.",item,index));
            Reporter.writeLog(String.format("'%s' is present in the '%s' index of Search result product lists.",item,index));
        } catch (Exception e) {
            throw new RuntimeException(String.format("Exception during verification of '%s' item is present in the '%s' index of search result product list: %s", item, index, e.getMessage()));
        }
    }

    /**
     * verify the product is present in the particular order of Search result list.
     *
     * @param searchItem1, searchItem2 The product keyword to search for.
     */
    public void verifyItemRankingOverTheOther(String searchItem1, String searchItem2) {
        try {
            waitForSeconds(6);
            Assert.assertTrue(
                    searchResultsPLP.stream().anyMatch(e -> e.getText().equalsIgnoreCase(searchItem1)),
                    String.format("'%s' is not present in the Search results list.",searchItem1)
            );
            Assert.assertTrue(
                    searchResultsPLP.stream().anyMatch(e -> e.getText().equalsIgnoreCase(searchItem2)),
                    String.format("'%s' is not present in the Search results list.",searchItem2)
            );
            int index1 = IntStream.range(1, searchResultsPLP.size()+1)
                    .filter(i -> searchResultsPLP.get(i).getText().equalsIgnoreCase(searchItem1))
                    .findFirst()
                    .orElse(-1);
            int index2 = IntStream.range(1, searchResultsPLP.size()+1)
                    .filter(i -> searchResultsPLP.get(i).getText().equalsIgnoreCase(searchItem2))
                    .findFirst()
                    .orElse(-1);
            Reporter.writeLog(String.format("Product '%s' is listed at the index '%s' of Search product results.",searchItem1,index1));
            Reporter.writeLog(String.format("Product '%s' is listed at the index '%s' of Search product results.",searchItem2,index2));
            Assert.assertTrue(index1<index2, String.format("'%s' is listed below '%s' of Searched product results",searchItem1,searchItem2));
            Reporter.writeLog(String.format("'%s' is listed above '%s' of Searched product results",searchItem1,searchItem2));
        } catch (Exception e) {
            Reporter.writeLog(String.format("Exception during verification of '%s' item is present above the '%s' of search product results: %s", searchItem1, searchItem2, e.getMessage()));
            e.printStackTrace();
        }
    }

	public void searchPopularProducts(String mobileNum, String userToken) throws Exception, IOException {
		try {
			// Step 1: Retrieve and set final access token for user session
			finalAccessToken.set(mAPI_AccesToken(mobileNum));
			if(userToken == null)
			{
				userToken = "null";
			}
			Response response= getConsumerApiRequestSpecification().
					header("Authorization", "Bearer " + finalAccessToken.get()).
					header("Content-Type","application/json").
					header("x-api-key","cJN2OXREim9cYxu9erVwfaJ8NsjHv9evvtNP3UQ9").when().log().all().get(String.format("/now/search/v1/popularSearch?userToken='%s'&v=0",userToken));

			JSONObject jsonObject = new JSONObject(response.asString());
			JSONArray suggestions = jsonObject.getJSONArray("popularSuggestions");
			System.out.println("Popular Suggestions:");
			List<String> popularAPIList = new ArrayList<String>();
			for (int i = 0; i < suggestions.length(); i++) {
				String query = suggestions.getJSONObject(i).getString("query");
				popularAPIList.add(query);
			}
			System.out.println(popularAPIList);
			// Step 3: Validate response
			if (response.getStatusCode() != 200) {
				throw new RuntimeException("Failed to fetch popular searches through API. Status Code: " + response.getStatusCode()
						+ ", Response: " + response.asString());
			}
			// Step 4: Log response for debug
			Reporter.writeLog("Fetched popular searches through API successfully:\n" + response.prettyPrint());

			for (String item : popularAPIList) {
				Assert.assertTrue(
						popularSearch.stream().anyMatch(e -> e.getText().equalsIgnoreCase(item)),
						String.format("'%s' is not present in the Popular Searches list.", item)
				);
				Reporter.writeLog(String.format("'%s' is present in the Popular Searches list.", item));
			}

		} catch (Exception e) {
			Reporter.writeLog("Unexpected error doing popular searches through API: " + mobileNum + "\n" + e.getMessage());
			e.printStackTrace();
			throw e;
		}
	}

	public void searchPopularProductsAPI(String mobileNum, String userToken, String lat, String lon, String storeCategory, String verticalId, String storeId, String state, String city, String country) throws Exception, IOException {
		try {
			// Step 1: Retrieve and set final access token for user session
			finalAccessToken.set(mAPI_AccesToken(mobileNum));
			// Step 2: Construct and send GET request to Search API
			String payload = String.format("{\n" +
					"\"lat\": %s,\n" +
					"\"lon\": %s,\n" +
					"\"verticalId\": \"%s\",\n" +
					"\"storeId\": \"%s\",\n" +
					"\"storeCategory\": \"%s\",\n" +
					"\"state\":\"%s\",\n" +
					"\"city\":\"%s\",\n" +
					"\"country\":\"%s\"\n" +
					"}",lat,lon,verticalId,storeId,storeCategory,state,city,country);

			Response responseContextID = getConsumerApiRequestSpecification().
					header("Authorization", "Bearer " + finalAccessToken.get()).
					header("Content-Type","application/json").
					header("x-api-key","lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB").when().log().all().body(payload).when().post("/now/unified-catalog/v1/contextId");

			Reporter.writeLog("Fetched contextID :\n" + responseContextID.prettyPrint());
			String contextID = responseContextID.jsonPath().getString("contextId");
			Reporter.writeLog("ContextID: " + contextID);
			if (config.getAppName().equalsIgnoreCase("7Eleven")) {
				contextID = contextID.replace("7NOW", "711_4X");
			}
			if (config.getPlatform().equalsIgnoreCase("Android")) {
				contextID = contextID.replace("null", "ANDROID");
			}
			else{
				contextID = contextID.replace("null", "IOS");
			}
			String encodedContextID = URLEncoder.encode(contextID, StandardCharsets.UTF_8);
			Reporter.writeLog("ContextId: " + contextID);
			Reporter.writeLog("Encoded ContextId: " + encodedContextID);
			if(userToken == null)
			{
				userToken = "null";
			}
			userToken = RunTimeData.getData(userToken,String.class);
			Response response = getConsumerApiRequestSpecification().
					header("Authorization", "Bearer " + finalAccessToken.get()).
					header("Content-Type","application/json").
					header("x-api-key","lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB").when().log().all().get(String.format("/now/search/v1/popularSearch?v=0&userToken=%s&contextId=%s",userToken,contextID));

			Reporter.writeLog("Response of popular searches API: \n" + response.prettyPrint());

			JSONObject jsonObject = new JSONObject(response.asString());
			JSONArray suggestions = jsonObject.getJSONArray("popularSuggestions");
			System.out.println("Popular Suggestions:");
			List<String> popularAPIList = new ArrayList<String>();
			for (int i = 0; i < suggestions.length(); i++) {
				String query = suggestions.getJSONObject(i).getString("query");
				popularAPIList.add(query);
			}
			System.out.println(popularAPIList);
			// Step 3: Validate response
			if (response.getStatusCode() != 200) {
				throw new RuntimeException("Failed to fetch popular searches through API. Status Code: " + response.getStatusCode()
						+ ", Response: " + response.asString());
			}
			// Step 4: Log response for debug
			Reporter.writeLog("Fetched popular searches through API successfully:\n" + response.prettyPrint());

			for (String item : popularAPIList) {
				Assert.assertTrue(
						popularSearch.stream().anyMatch(e -> e.getText().equalsIgnoreCase(item)),
						String.format("'%s' is not present in the Popular Searches list.", item)
				);
				Reporter.writeLog(String.format("'%s' is present in the Popular Searches list.", item));
			}

		} catch (Exception e) {
			Reporter.writeLog("Unexpected error doing popular searches through API: " + mobileNum + "\n" + e.getMessage());
			e.printStackTrace();
			throw e;
		}
	}

	/**
	 * Adds a product from the Product List Page (PLP) by clicking the add button.
	 */
	public void addproductFromProductListPage() {
		try {
			waitForElementToAppear(4,addProductFromPLP);
			Reporter.writeLog("Attempting to click on add product button from Product List Page.");
			clickElement(addProductFromPLP);
			waitForSeconds(4);
			Reporter.writeLog("Clicked add product button successfully.");
		} catch (Exception e) {
			Reporter.writeLog("Exception occurred in addproductFromProductListPage: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}



	/**
	 * Clicks the cancel button to close the search.
	 */
	public void closeSearch() {
		try {
			clickElement(waitForElementToAppear(5,cancelOnSearch.get(0)));
			waitForSeconds(4);
			Reporter.writeLog("Closed the search by clicking cancel.");
		} catch (Exception e) {
			Reporter.writeLog("Exception occurred while closing search: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}

	/**
	 * Closes the search screen if the cancel button is present.
	 */
	public void closeSearchIfPresent() {
		try {
				if (!isElementVisible(10, cancelOnSearchAndroid, cancelOnSearchIos)){
				clickElement(cancelOnSearch.get(0));
				Reporter.writeLog("Search cancel button clicked to close search.");
			}
		} catch (Exception e) {
			Reporter.writeLog("Exception occurred while trying to close search: " + e.getMessage());
			throw new RuntimeException(e);
		}
	}


	/**
	 * Searches for a product by keyword based on platform and search type.
	 *
	 * @param item       The product keyword to search for.
	 * @param searchType The type of search, expected to be "Keyword".
	 */
	public void theUsersearchProductByKeyword(String item, String searchType) {
		try {
			if (searchType.equalsIgnoreCase("Keyword")) {
				if (config.getPlatform().equalsIgnoreCase("Android")) {
					if (!isElementVisible(10, cancelOnSearchAndroid, cancelOnSearchIos)){
						clickElement(cancelOnSearch.get(0));
					}
					if (searchBar.isDisplayed()) {
						typeText2(searchBar, item);
					} else {
						System.out.println("Search bar is not visible.");
					}
				} else {
					waitForElementToAppear(3,searchBar_);
					// if(config.getAppName().equalsIgnoreCase("7Eleven")) {
					searchBar_.click();
					searchBar_.click();
						if (!isElementVisible(10, null, closeIconInSearchFieldIOS)){

							clickElement(closeIconInSearchField.get(0));
					}
					searchBar_.sendKeys(item);
					Actions actions = new Actions(iosDriver);
					waitForSeconds(1);
					actions.sendKeys(Keys.ENTER);
					// } else {
					//     typeText2(searchBar_, item);
					// }
					Reporter.writeLog("Entered value - " + item);
					WebElement searchIcon = iosDriver.findElement(By.xpath("(//XCUIElementTypeImage[@name='search-icon'])[1]"));
					searchIcon.sendKeys(Keys.RETURN);
				}
			}
		} catch (Exception e) {
			Reporter.writeLog("Exception during product search by keyword: " + e.getMessage());
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}

	public void clickBackIos() {
		if(config.getPlatform().equalsIgnoreCase("iOS")){
			if(backBtn.isDisplayed()){
				clickElement(backBtn);
			}
		}
	}

    public void userVerifiesDynamicTermsFromAPI(String mobileNum, String userToken, String lat, String lon, String storeCategory, String verticalId, String storeId, String state, String city, String country) throws Exception {
        try {
            Set<String> uiSuggestions = RunTimeData.getData("uiSuggestions", Set.class);
            // Step 1: Retrieve and set final access token for user session
            finalAccessToken.set(mAPI_AccesToken(mobileNum));
            // Step 2: Construct and send GET request to Search API
            String payload = String.format("{\n" +
                    "\"lat\": %s,\n" +
                    "\"lon\": %s,\n" +
                    "\"verticalId\": \"%s\",\n" +
                    "\"storeId\": \"%s\",\n" +
                    "\"storeCategory\": \"%s\",\n" +
                    "\"state\":\"%s\",\n" +
                    "\"city\":\"%s\",\n" +
                    "\"country\":\"%s\"\n" +
                    "}",lat,lon,verticalId,storeId,storeCategory,state,city,country);

            Response responseContextID = getConsumerApiRequestSpecification().
                    header("Authorization", "Bearer " + finalAccessToken.get()).
                    header("Content-Type","application/json").
                    header("x-api-key","lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB").when().log().all().body(payload).when().post("/now/unified-catalog/v1/contextId");

            Reporter.writeLog("Fetched contextID :\n" + responseContextID.prettyPrint());
            String contextID = responseContextID.jsonPath().getString("contextId");
            Reporter.writeLog("ContextID: " + contextID);
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                contextID = contextID.replace("7NOW", "711_4X");
            }
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                contextID = contextID.replace("null", "ANDROID");
            }
            else{
                contextID = contextID.replace("null", "IOS");
            }
            String encodedContextID = URLEncoder.encode(contextID, StandardCharsets.UTF_8);
            Reporter.writeLog("ContextId: " + contextID);
            Reporter.writeLog("Encoded ContextId: " + encodedContextID);
            if(userToken == null)
            {
                userToken = "null";
            }
            userToken = RunTimeData.getData(userToken,String.class);
            Response response = getConsumerApiRequestSpecification().
                    header("Authorization", "Bearer " + finalAccessToken.get()).
                    header("Content-Type","application/json").
                    header("x-api-key","lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB").when().log().all().get(String.format("/now/search/v1/popularSearch?v=1&userToken=%s&contextId=%s",userToken,contextID));

            Reporter.writeLog("Response of popular searches API: \n" + response.prettyPrint());

            JSONObject jsonObject = new JSONObject(response.asString());
            JSONArray suggestions = jsonObject.getJSONArray("popularSuggestions");
            System.out.println("Popular Suggestions:");
            List<String> popularAPIList = new ArrayList<String>();
            for (int i = 0; i < suggestions.length(); i++) {
                String query = suggestions.getJSONObject(i).getString("query");
                popularAPIList.add(query);
            }
            System.out.println(popularAPIList);
            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to fetch popular searches through API. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            Reporter.writeLog("Fetched popular searches through API successfully:\n" + response.prettyPrint());
            // Step 4: Compare terms from UI
            for (String apiItem : popularAPIList) {
                boolean found = uiSuggestions.stream()
                        .anyMatch(ui -> ui.equalsIgnoreCase(apiItem));

                Assert.assertTrue(
                        found,
                        String.format("UI did NOT show API suggestion: '%s'", apiItem)
                );

                Reporter.writeLog(String.format("UI correctly displayed: '%s'", apiItem));
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error doing popular searches through API: " + mobileNum + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}
