package api.utilities;

import java.io.File;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentListenerClass implements ITestListener {

    ExtentSparkReporter spark;
    ExtentReports extent;
    ExtentTest test;

    public void onStart(ITestContext context) {

        String path = System.getProperty("user.dir") + "\\reports\\ExtentReport.html";

        spark = new ExtentSparkReporter(path);
        spark.config().setDocumentTitle("PetStore Automation Report");
        spark.config().setReportName("API Automation Results");

        extent = new ExtentReports();
        extent.attachReporter(spark);

        extent.setSystemInfo("Project Name", "PetStore API");
        extent.setSystemInfo("Tester", "Deepa");
        extent.setSystemInfo("Environment", "QA");
    }

    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
        test.assignCategory(result.getMethod().getGroups());
    }

    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, "Test Passed");
    }

    public void onTestFailure(ITestResult result) {
        test.log(Status.FAIL, "Test Failed");
        test.log(Status.FAIL, result.getThrowable());
    }

    public void onTestSkipped(ITestResult result) {
        test.log(Status.SKIP, "Test Skipped");
    }

    public void onFinish(ITestContext context) {
        extent.flush();
    }
}