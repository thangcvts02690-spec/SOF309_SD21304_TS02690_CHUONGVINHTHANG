package com.tartsaigon.ui.pages;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
/** Khung POM; chưa có màn hình đăng ký tương ứng trong giao diện hiện tại. */
public class RegisterPage {
 private final WebDriver driver; private final WebDriverWait wait;
 public RegisterPage(WebDriver driver){this.driver=driver;this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));}
 public boolean isVisible(By locator){return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();}
}