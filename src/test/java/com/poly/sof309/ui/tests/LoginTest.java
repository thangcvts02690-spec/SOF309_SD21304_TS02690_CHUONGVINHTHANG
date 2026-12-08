
package com.poly.sof309.ui.tests;

import com.tartsaigon.ui.pages.LoginPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    private final String BASE_URL =
            "http://localhost:8080/TartSaigon/login.jsp";

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        if (Boolean.parseBoolean(System.getenv("CI"))) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        driver = new ChromeDriver(options);
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(3));
        driver.manage().window().maximize();

        loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("TC01 - Đăng nhập thành công")
    public void testLoginSuccessUI() {
        loginPage.enterUsername("admin");
        loginPage.enterPassword("123456");
        loginPage.submit();

        Assertions.assertTrue(
                driver.getCurrentUrl().contains("index.html"),
                "Đăng nhập thành công phải chuyển đến index.html"
        );

        String activeUser = (String) ((org.openqa.selenium.JavascriptExecutor)
                driver).executeScript(
                "return sessionStorage.getItem('ts_active_user');"
        );

        assertNotNull(activeUser,
                "Thông tin người dùng phải được lưu trong sessionStorage");

        assertTrue(activeUser.contains("admin"),
                "Session phải chứa tài khoản admin");
    }

    @Test
    @DisplayName("TC02 - Đăng nhập sai mật khẩu")
    public void testLoginWrongPassword() {
        loginPage.enterUsername("admin");
        loginPage.enterPassword("wrongpassword");
        loginPage.submit();

        assertTrue(
                driver.findElement(
                        org.openqa.selenium.By.id("error-container")
                ).isDisplayed(),
                "Phải hiển thị thông báo lỗi"
        );

        assertTrue(driver.getCurrentUrl().contains("login.html"),
                "Khi đăng nhập sai phải ở lại trang đăng nhập");
    }

    @Test
    @DisplayName("TC03 - Tài khoản không tồn tại")
    public void testLoginInvalidUsername() {
        loginPage.enterUsername("user_not_exist");
        loginPage.enterPassword("123456");
        loginPage.submit();

        assertTrue(
                driver.findElement(
                        org.openqa.selenium.By.id("error-container")
                ).isDisplayed(),
                "Phải hiển thị thông báo tài khoản không tồn tại"
        );
    }
}
