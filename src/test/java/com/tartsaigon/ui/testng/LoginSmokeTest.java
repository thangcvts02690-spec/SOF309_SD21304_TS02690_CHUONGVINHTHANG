
package com.tartsaigon.ui.testng;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.*;

@Listeners(ScreenshotOnFailureListener.class)
public class LoginSmokeTest {

    private WebDriver driver;

    private final String baseUrl = System.getProperty(
        "ui.baseUrl",
        "http://127.0.0.1:8080/giaodien/login.html"
    );

    public WebDriver getDriverForListener() {
        return driver;
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1366,768");

        if (Boolean.parseBoolean(System.getenv("CI"))) {
            options.addArguments(
                "--headless=new",
                "--no-sandbox",
                "--disable-dev-shm-usage"
            );
        }

        driver = new ChromeDriver(options);
    }

    @Test(groups = "smoke")
    public void loginPageResponds() {
        Assert.assertNotNull(
            driver,
            "ChromeDriver chưa được khởi tạo"
        );

        driver.get(baseUrl);

        WebDriverWait wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );

        boolean titleCorrect = wait.until(
            ExpectedConditions.titleContains("Tart Saigon")
        );

        Assert.assertTrue(
            titleCorrect,
            "Trang đăng nhập phải trả về đúng tiêu đề"
        );
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
