
package com.tartsaigon.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators của trang đăng nhập
    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By submit = By.cssSelector(
        "#admin-login-form button[type='submit']"
    );

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );
    }

    // Mở trang đăng nhập
    public LoginPage open(String url) {
        driver.get(url);

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(username)
        );

        return this;
    }

    // Nhập tên đăng nhập
    public LoginPage enterUsername(String value) {
        WebElement element = wait.until(
            ExpectedConditions.elementToBeClickable(username)
        );

        element.clear();
        element.sendKeys(value);

        return this;
    }

    // Nhập mật khẩu
    public LoginPage enterPassword(String value) {
        WebElement element = wait.until(
            ExpectedConditions.elementToBeClickable(password)
        );

        element.clear();
        element.sendKeys(value);

        return this;
    }

    // Lấy giá trị username đã nhập
    public String getUsernameValue() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(username)
        ).getAttribute("value");
    }

    // Nhấn nút đăng nhập
    public void submit() {
        wait.until(
            ExpectedConditions.elementToBeClickable(submit)
        ).click();
    }

    // Kiểm tra form đăng nhập hiển thị
    public boolean isLoginFormDisplayed() {

        boolean usernameDisplayed = wait.until(
            ExpectedConditions.visibilityOfElementLocated(username)
        ).isDisplayed();

        boolean passwordDisplayed = wait.until(
            ExpectedConditions.visibilityOfElementLocated(password)
        ).isDisplayed();

        boolean submitDisplayed = wait.until(
            ExpectedConditions.visibilityOfElementLocated(submit)
        ).isDisplayed();

        return usernameDisplayed
            && passwordDisplayed
            && submitDisplayed;
    }
}
