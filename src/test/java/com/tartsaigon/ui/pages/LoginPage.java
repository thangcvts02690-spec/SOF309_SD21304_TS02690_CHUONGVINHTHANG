package com.tartsaigon.ui.pages;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
public class LoginPage {
 private final WebDriver driver; private final WebDriverWait wait;
 private final By username=By.id("username"), password=By.id("password"), submit=By.cssSelector("#admin-login-form button[type='submit']");
 public LoginPage(WebDriver driver){this.driver=driver;this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));}
 public LoginPage open(String url){driver.get(url);wait.until(ExpectedConditions.visibilityOfElementLocated(username));return this;}
 public LoginPage enterUsername(String value){WebElement e=wait.until(ExpectedConditions.elementToBeClickable(username));e.clear();e.sendKeys(value);return this;}
 public LoginPage enterPassword(String value){WebElement e=wait.until(ExpectedConditions.elementToBeClickable(password));e.clear();e.sendKeys(value);return this;}
 public void submit(){wait.until(ExpectedConditions.elementToBeClickable(submit)).click();}
 public boolean isLoginFormDisplayed(){return wait.until(ExpectedConditions.visibilityOfElementLocated(username)).isDisplayed()&&driver.findElement(password).isDisplayed()&&driver.findElement(submit).isDisplayed();}
}