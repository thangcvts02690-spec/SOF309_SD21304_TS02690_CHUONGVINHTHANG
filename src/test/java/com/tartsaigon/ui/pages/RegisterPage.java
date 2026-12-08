
package com.tartsaigon.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Constructor
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );
    }

    // Mở trang đăng ký
    public RegisterPage open(String url) {
        driver.get(url);
        return this;
    }

    // Kiểm tra phần tử hiển thị
    public boolean isVisible(By locator) {
        try {
            return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
            ).isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    // Nhập dữ liệu vào ô input
    public RegisterPage type(By locator, String value) {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );

        element.clear();
        element.sendKeys(value);

        return this;
    }

    // Nhấn nút
    public RegisterPage click(By locator) {
        wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        ).click();

        return this;
    }

    // Lấy nội dung văn bản
    public String readText(By locator) {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }

    // Lấy giá trị trong ô input
    public String getValue(By locator) {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).getAttribute("value");
    }

    // Lấy URL hiện tại
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
