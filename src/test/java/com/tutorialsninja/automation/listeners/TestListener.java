package com.tutorialsninja.automation.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.tutorialsninja.automation.tests.BaseTest;
import com.tutorialsninja.automation.utils.ExtentReportManager;
import com.tutorialsninja.automation.utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentReportManager.getInstance();
    private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        System.out.println("\n=======================================================");
        System.out.println("   TUTORIALS NINJA JAVA AUTOMATION SUITE STARTED        ");
        System.out.println("=======================================================\n");
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        System.out.println("[EXECUTING TEST] -> " + testName + "()");
        ExtentTest test = extent.createTest(testName);
        testThread.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        System.out.println("--> [TEST PASSED] ✔️ : " + testName);
        
        testThread.get().log(Status.PASS, "Test Passed: " + testName);
        
        Object currentClass = result.getInstance();
        WebDriver driver = ((BaseTest) currentClass).getDriver();
        if (driver != null) {
            String path = ScreenshotUtil.captureScreenshot(driver, "PASS_" + testName);
            if (path != null) {
                testThread.get().addScreenCaptureFromPath(path, "Execution Screenshot (PASS)");
            }
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        System.err.println("--> [TEST FAILED] ❌ : " + testName + " - Cause: " + result.getThrowable().getMessage());
        
        testThread.get().log(Status.FAIL, "Test Failed: " + result.getThrowable());

        Object currentClass = result.getInstance();
        WebDriver driver = ((BaseTest) currentClass).getDriver();
        if (driver != null) {
            String path = ScreenshotUtil.captureScreenshot(driver, "FAIL_" + testName);
            if (path != null) {
                testThread.get().addScreenCaptureFromPath(path, "Failure Screenshot");
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        System.out.println("--> [TEST SKIPPED] ⚠️ : " + testName);
        testThread.get().log(Status.SKIP, "Test Skipped: " + testName);
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        System.out.println("\n=======================================================");
        System.out.println("   TUTORIALS NINJA AUTOMATION SUITE COMPLETED           ");
        System.out.println("   Extent Report Generated at: reports/ExtentReport.html");
        System.out.println("=======================================================\n");
    }
}
