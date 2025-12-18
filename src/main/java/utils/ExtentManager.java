package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
	 private static ExtentReports extent;

	    public static ExtentReports getInstance() {
	        if (extent == null) {
	            String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport.html";
	            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);

	            reporter.config().setReportName("Automation Test Report");
	            reporter.config().setDocumentTitle("Execution Report");

	            extent = new ExtentReports();
	            extent.attachReporter(reporter);
	            extent.setSystemInfo("Tester", "Vahid");
	            extent.setSystemInfo("Environment", "QA");
	        }
	        return extent;
	    }

}
