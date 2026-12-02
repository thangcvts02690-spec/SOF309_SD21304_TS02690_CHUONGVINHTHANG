package com.tartsaigon.ui.pages;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
/** POM dùng chung; locator được truyền theo màn hình CRUD cần kiểm thử. */
public class CrudPage {
 private final WebDriver driver; private final WebDriverWait wait;
 public CrudPage(WebDriver driver){this.driver=driver;this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));}
 public void open(String url){driver.get(url);}
 public void click(By locator){wait.until(ExpectedConditions.elementToBeClickable(locator)).click();}
 public void type(By locator,String value){WebElement e=wait.until(ExpectedConditions.visibilityOfElementLocated(locator));e.clear();e.sendKeys(value);}
 public String readText(By locator){return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();}
}