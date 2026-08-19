package com.tutorialsninja.automation.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver, String screenshotName) {
        if (driver == null) {
            return null;
        }
        try {
            String dateName = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            String destinationDir = System.getProperty("user.dir") + File.separator + "screenshots";
            File dir = new File(destinationDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String destinationPath = destinationDir + File.separator + screenshotName + "_" + dateName + ".png";
            File finalDestination = new File(destinationPath);
            FileUtils.copyFile(source, finalDestination);
            return destinationPath;
        } catch (Exception e) {
            System.err.println("Exception while taking screenshot: " + e.getMessage());
            return null;
        }
    }
}
