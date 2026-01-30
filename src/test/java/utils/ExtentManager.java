package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {

            // Delete previous report to start fresh
            File reportFile = new File("target/extent-report.html");
            if (reportFile.exists()) {
                reportFile.delete();
            }

            ExtentSparkReporter spark = new ExtentSparkReporter(reportFile);

            spark.config().setReportName("SauceDemo Automation Report");
            spark.config().setDocumentTitle("Test Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Project", "SauceDemo");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Tester", "Pavan");
        }
        return extent;
    }
}
