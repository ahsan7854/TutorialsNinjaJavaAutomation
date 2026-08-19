package com.tutorialsninja.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;

public class ExtentReportManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            String reportDir = System.getProperty("user.dir") + File.separator + "reports";
            File dir = new File(reportDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            String reportPath = reportDir + File.separator + "ExtentReport.html";

            ExtentSparkReporter htmlReporter = new ExtentSparkReporter(reportPath);
            htmlReporter.config().setDocumentTitle("TutorialsNinja Automation Test Report");
            htmlReporter.config().setReportName("Selenium TestNG Automation Execution");
            htmlReporter.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);
            extent.setSystemInfo("Application", "TutorialsNinja E-Commerce");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("Environment", "QA Demo");
        }
        return extent;
    }
}
