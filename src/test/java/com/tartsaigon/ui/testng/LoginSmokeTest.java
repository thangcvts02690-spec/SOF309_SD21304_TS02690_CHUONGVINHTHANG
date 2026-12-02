package com.tartsaigon.ui.testng;
import com.tartsaigon.ui.pages.LoginPage;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.testng.Assert;
import org.testng.annotations.*;
@Listeners(ScreenshotOnFailureListener.class)
public class LoginSmokeTest {
 private WebDriver driver;
 private final String baseUrl=System.getProperty("ui.baseUrl","http://127.0.0.1:8080/giaodien/login.html");
 public WebDriver getDriverForListener(){return driver;}
 @BeforeMethod public void setUp(){
  ChromeOptions options=new ChromeOptions();
  if(Boolean.parseBoolean(System.getenv("CI"))) options.addArguments("--headless=new","--no-sandbox","--disable-dev-shm-usage");
  driver=new ChromeDriver(options); driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
 }
 @Test(groups="smoke")
 public void loginPageResponds(){driver.get(baseUrl);Assert.assertTrue(driver.getTitle().contains("Tart Saigon"),"Trang đăng nhập phải trả về đúng tiêu đề");}
 @DataProvider(name="loginFormData") public Object[][] data(){return new Object[][]{{"admin"},{"staff"},{"cashier"}};}
 @Test(groups="smoke",dependsOnMethods="loginPageResponds",dataProvider="loginFormData")
 public void loginFormLoadsForAccountData(String username){LoginPage page=new LoginPage(driver).open(baseUrl);Assert.assertTrue(page.isLoginFormDisplayed(),"Login form must be visible for data row "+username);}
 @AfterMethod(alwaysRun=true) public void tearDown(){if(driver!=null)driver.quit();}
}