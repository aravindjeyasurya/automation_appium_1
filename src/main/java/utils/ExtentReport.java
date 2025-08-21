package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.annotations.BeforeTest;

public class ExtentReport {

    static ExtentReports extentReports;
    @BeforeTest
    public static ExtentReports getReportObject(){
        String path  =System.getProperty("user.dir")+"\\reports\\index.html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setReportName("Appium Test Results");
        reporter.config().setDocumentTitle("Test Results !!");

        extentReports = new ExtentReports();
        extentReports.attachReporter(reporter);
        extentReports.setSystemInfo("Tester","AJ");

        return extentReports;
    }
}
