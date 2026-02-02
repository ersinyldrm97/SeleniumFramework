package com.selenium.framework.base;

import java.util.Locale;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.selenium.framework.utils.ExtentReportManager;
import com.selenium.framework.utils.Log;

public class BaseTest {
  protected WebDriver driver;
  protected static ExtentReports extent;
  protected ExtentTest test;

  @BeforeSuite
  public void setupReport() {
    Locale.setDefault(Locale.ENGLISH);
    extent = ExtentReportManager.getReportInstance();
  }

  @AfterSuite
  public void tearDownReport() {
    if (extent != null) {
      extent.flush();
    }
  }

  @BeforeMethod
  public void setUp() {
    Log.info("Starting WebDriver...");
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    Log.info("Navigating to URL...");
    driver.get("https://admin-demo.nopcommerce.com/login");
    
  }

  @AfterMethod
  public void tearDown(ITestResult result) {
    if (result.getStatus() == ITestResult.FAILURE) {
      String screenshotPath = ExtentReportManager.caputreScreenShot(driver, result.getName());
      test.fail("Test failed.. Check screenshot",
          MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
    }

    if (driver != null) {
      Log.info("Closing ");
      driver.quit();
    }
  }
}
