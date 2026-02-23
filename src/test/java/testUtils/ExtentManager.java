package testUtils;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.model.Test;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	 static ExtentReports extent;
	 //private static ExtentSparkReporter sparkReporter;

	public static ExtentReports getReporterObject() {
		
		String reportPath = System.getProperty("user.dir")+"//reports";
        File reportDir = new File(reportPath);
        
        // Create the directory if it doesn't exist
        if (!reportDir.exists()) {
            reportDir.mkdirs();
        }
		
			ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath+ "/7NowtestResult.html");
			reporter.config().setReportName("7Now mobile automation results");
			reporter.config().setDocumentTitle("Test Results");
			reporter.config().setTheme(Theme.STANDARD);
			
			extent = new ExtentReports();
			extent.attachReporter(reporter);
			return extent;
		
		
	}
	 public static ExtentReports getExtentReports() {
	        return extent;
	    }


//	    public static void init() {
//	        // Define the report directory path
//	        String reportPath = "path/to/output/directory";
//	        File reportDir = new File(reportPath);
//	        
//	        // Create the directory if it doesn't exist
//	        if (!reportDir.exists()) {
//	            reportDir.mkdirs();
//	        }
//
//	        // Initialize ExtentReports and ExtentSparkReporter
//	        sparkReporter = new ExtentSparkReporter(reportPath + "/index.html");
//	        extent = new ExtentReports();
//	        extent.attachReporter(sparkReporter);
//	    }
//
//	    public static ExtentReports getExtentReports() {
//	        return extent;
//	    }
	
//
//	public static void flush() {
//		if (extent != null) {
//			extent.flush();
//		}
//	}
}