
package com.tartsaigon.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CrudPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Constructor
    public CrudPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );
    }

    // Mở trang CRUD
    public CrudPage open(String url) {
        driver.get(url);
        return this;
    }

    // Nhấn nút hoặc phần tử
    public CrudPage click(By locator) {
        wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        ).click();

        return this;
    }

    // Nhập dữ liệu
    public CrudPage type(By locator, String value) {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );

        element.clear();
        element.sendKeys(value);

        return this;
    }

    // Lấy nội dung văn bản
    public String readText(By locator) {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }

    // Kiểm tra phần tử có hiển thị hay không
    public boolean isDisplayed(By locator) {
        try {
            return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
            ).isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    // Lấy giá trị trong ô nhập liệu
    public String getValue(By locator) {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).getAttribute("value");
    }

    // Kiểm tra URL hiện tại
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // Chờ phần tử biến mất
    public boolean isInvisible(By locator) {
        return wait.until(
            ExpectedConditions.invisibilityOfElementLocated(locator)
        );
    }
}
