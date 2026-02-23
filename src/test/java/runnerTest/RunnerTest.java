package runnerTest;

import com.mongodb.client.MongoDatabase;
import config.Configuration;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import stepDefinitions.android.HookManager;
import utils.AppiumUtils;
import utils.MongoDBManager;
import utils.StoreProductFetcher;
import utils.ZephyrUpdater;

import java.io.File;
import java.io.FileNotFoundException;

@CucumberOptions(
        features 	= "src/main/resources/features", // Path to feature files
        glue 		= { "stepDefinitions.android","stepDefinitions.api"}, // Path to step definitions
        plugin 		= { "pretty", "json:target/cucumber/cucumber.json","utils.CucReporter:target/reports/test", "html:target/cucumber-reports/Cucumber.html","rerun:target/rerun.txt"},
        monochrome	= true,
        tags 		= "@Login7Now"
)
public class RunnerTest extends AbstractTestNGCucumberTests {

    private Configuration config;

    //	@Override
//	@DataProvider(parallel = true)
//	public Object[][] scenarios(){
//		return super.scenarios();
//	}
    @BeforeSuite
    public void beforeSuite() throws Exception {
        config = Configuration.getInstance().loadConfiguration();

        if(config.getFetchExcelData().equalsIgnoreCase("true")){
            //Fetch Data from Excel
            beforeAll();
        }else{
            System.out.println("Execution started with default data in TestData excel sheet");
        }

        if (config.getBrowserStack().equalsIgnoreCase("true")) {
            System.out.println("Started Browserstack Appium Server");
        } else {
            AppiumUtils.startAppiumService();
        }
    }

    @AfterSuite
    public void afterSuite() throws FileNotFoundException {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getBrowserStack().equalsIgnoreCase("true")) {
            System.out.println("Stopped Browserstack appium Server");
        } else {
            AppiumUtils.stopAppiumService();
        }
        ZephyrUpdater.updateAll();
    }

    public void beforeAll() throws Exception {
        File inputFile= new File("src/main/resources/testData/testData.xlsx");

        MongoDatabase db = MongoDBManager.connectToDatabase("digital_delivery_uat");
        StoreProductFetcher fetcher = new StoreProductFetcher(db);
        File outputFile= new File("src/main/resources/testData/testData.xlsx");
        fetcher.processAllStoresAndQueries(inputFile,outputFile);
        MongoDBManager.closeConnection();
        System.out.println("Execution started with recently fetched data in TestData excel sheet");

    }

}
