package tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.selenium.framework.base.BaseTest;
import com.selenium.framework.pages.LoginPage;
import com.selenium.framework.utils.ExcelUtils;
import com.selenium.framework.utils.ExtentReportManager;
import com.selenium.framework.utils.Log;

public class LoginTest extends BaseTest {
  
  @DataProvider(name="LoginData")
  public Object[][] getLoginData() throws IOException {
    String filePath = System.getProperty("user.dir" + "/testdata/TestData.xls");
    ExcelUtils.loadExcel(filePath, "TestData");

    int rowCount = ExcelUtils.getRowCount();
    Object[][] data = new Object[rowCount - 1][2];

    for (int i = 1; i < rowCount; i++) {
      data[i - 1][0] = ExcelUtils.getCellData(i, 0); //username
      data[i - 1][1] = ExcelUtils.getCellData(i, 1); //passsword
    }

    ExcelUtils.closeExcel();
    
    return data;
  }

  @Test(dataProvider="LoginData")
  public void testValidLogin(String username, String password) throws InterruptedException {
    Log.info("Starting login test");
    test = ExtentReportManager.createTest("Login Test");

    test.info("navigating to URL");
    LoginPage loginPage = new LoginPage(driver);

    Log.info("adding credential");
    test.info("adding credential");
    loginPage.enterUsername(username);
    loginPage.enterPassword(password);

    test.info("Clicking on login button");
    loginPage.clickLogin();
    System.out.println("Title of the page is : " + driver.getTitle());

    Log.info("Verifying page title from log info");
    test.info("Verifying page title from test info");
    Assert.assertEquals(driver.getTitle(), "Bir dakika lütfen...");
    Log.info("Login test completed");
    test.pass("Login Successful");
  }
  
//   @Test
//   public void testLoginWithInvalidCredentials() throws InterruptedException {
//     Log.info("Starting login test");
//     test = ExtentReportManager.createTest("Login Test with invalid credentials");
// 
//     test.info("navigating to URL");
//     LoginPage loginPage = new LoginPage(driver);
//     
//     Log.info("adding credential");
//     test.info("adding credential");
//     loginPage.enterUsername("admin1234@yourstore.com");
//     loginPage.enterPassword("admin");
// 
//     test.info("Clicking on login button");
//     loginPage.clickLogin();
//     System.out.println("Title of the page is : " + driver.getTitle());
//     
//     Log.info("Verifying page title from log info");
//     test.info("Verifying page title from test info");
//     Assert.assertEquals(driver.getTitle(), "Bir dakika lütfen...");
//     Log.info("Login test completed");
//     test.pass("Login Successful");
//   }
}
