package com.tutorialsninja.automation.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import com.tutorialsninja.automation.utils.ConfigReader;
import com.tutorialsninja.automation.listeners.TestListener;

import java.time.Duration;

@Listeners(TestListener.class)
public class BaseTest {

    protected WebDriver driver;
    protected String baseUrl;

    public WebDriver getDriver() {
        return driver;
    }

    @BeforeMethod
    public void setUp() {
        baseUrl = ConfigReader.getProperty("url", "https://tutorialsninja.com/demo/");
        String browser = ConfigReader.getProperty("browser", "chrome").toLowerCase();
        boolean headless = ConfigReader.getBooleanProperty("headless", true);
        int implicitWait = ConfigReader.getIntProperty("implicitWait", 10);

        System.out.println("\n-------------------------------------------------------");
        System.out.println("Opening Browser: " + browser.toUpperCase() + " (Headless: " + headless + ")");
        System.out.println("-------------------------------------------------------");

        if (browser.equals("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            if (headless) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
            driver = new ChromeDriver(options);
        } else if (browser.equals("edge")) {
            WebDriverManager.edgedriver().setup();
            EdgeOptions options = new EdgeOptions();
            if (headless) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--start-maximized");
            options.addArguments("--window-size=1920,1080");
            driver = new EdgeDriver(options);
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            int holdWaitSec = ConfigReader.getIntProperty("holdWaitSec", 60);
            try {
                System.out.println("--> Holding browser open for " + holdWaitSec + " seconds to observe execution on screen...");
                Thread.sleep(holdWaitSec * 1000L);
            } catch (InterruptedException e) {
                // Ignore
            }
            System.out.println("Closing Browser for current test instance...\n");
            driver.quit();
        }
    }
}
