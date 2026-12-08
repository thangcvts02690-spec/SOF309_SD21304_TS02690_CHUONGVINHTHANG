
package com.tartsaigon.ui.testng;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import com.tartsaigon.ui.pages.LoginPage;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ScreenshotOnFailureListener.class)
public class CrudTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private final String loginUrl =
        "http://127.0.0.1:8080/giaodien/login.html";

    private final String listUrl =
        "http://127.0.0.1:8080/giaodien/sanpham/list.html";

    private String productName;
    private boolean crudPassed = false;

    @DataProvider(name = "productData")
    public Object[][] productData() {
        return new Object[][] {
            {
                "35000",
                "San pham kiem thu Selenium",
                "Banh Tart Trung.jpg",
                1
            }
        };
    }

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        productName = "Selenium Test " + System.currentTimeMillis();
    }

    @Test(dataProvider = "productData")
    public void testProductCRUD(
            String price,
            String description,
            String image,
            int categoryIndex) {

        // 1. Dang nhap he thong
        LoginPage loginPage = new LoginPage(driver);

        loginPage.open(loginUrl)
                 .enterUsername("admin")
                 .enterPassword("123456");

        Assert.assertTrue(
            loginPage.isLoginFormDisplayed(),
            "Form dang nhap khong hien thi day du"
        );

        loginPage.submit();

        // 2. Mo trang quan ly san pham
        driver.get(listUrl);

        wait.until(d ->
            "complete".equals(
                ((org.openqa.selenium.JavascriptExecutor) d)
                    .executeScript("return document.readyState")
            )
        );

        // 3. Them san pham
        driver.findElement(
            By.cssSelector("a[href='form.html']")
        ).click();

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("tenSanPham")
            )
        );

        driver.findElement(By.id("tenSanPham"))
            .sendKeys(productName);

        driver.findElement(By.id("gia"))
            .sendKeys(price);

        Select category = new Select(
            driver.findElement(By.id("maDanhMuc"))
        );

        wait.until(d -> category.getOptions().size() > 1);
        category.selectByIndex(categoryIndex);

        driver.findElement(By.id("moTa"))
            .sendKeys(description);

        driver.findElement(By.id("hinhAnh"))
            .sendKeys(image);

        driver.findElement(
            By.cssSelector("#product-form button[type='submit']")
        ).click();

        wait.until(ExpectedConditions.urlContains("list.html"));

        By productRow = By.xpath(
            "//tr[.//div[contains(@class,'cell-name') " +
            "and normalize-space()='" + productName + "']]"
        );

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(productRow)
        );

        Assert.assertTrue(
            driver.findElement(productRow).isDisplayed(),
            "Them san pham that bai"
        );

        System.out.println("PASS: Them san pham");

        // 4. Tim kiem
        WebElement search = driver.findElement(
            By.id("product-search")
        );

        search.sendKeys(productName);

        wait.until(
            ExpectedConditions.textToBePresentInElementLocated(
                By.id("products-tbody"), productName
            )
        );

        Assert.assertTrue(
            driver.findElement(productRow).isDisplayed(),
            "Tim kiem san pham that bai"
        );

        System.out.println("PASS: Tim kiem san pham");

        search.clear();

        // 5. Chinh sua
        driver.findElement(
            By.xpath(
                "//tr[.//div[contains(@class,'cell-name') " +
                "and normalize-space()='" + productName +
                "']]//a[contains(@class,'edit')]"
            )
        ).click();

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("tenSanPham")
            )
        );

        String updatedName = productName + " Updated";

        WebElement nameInput = driver.findElement(
            By.id("tenSanPham")
        );

        nameInput.clear();
        nameInput.sendKeys(updatedName);

        driver.findElement(
            By.cssSelector("#product-form button[type='submit']")
        ).click();

        wait.until(ExpectedConditions.urlContains("list.html"));

        By updatedRow = By.xpath(
            "//tr[.//div[contains(@class,'cell-name') " +
            "and normalize-space()='" + updatedName + "']]"
        );

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(updatedRow)
        );

        System.out.println("PASS: Chinh sua san pham");

        // 6. Xoa san pham
        driver.findElement(
            By.xpath(
                "//tr[.//div[contains(@class,'cell-name') " +
                "and normalize-space()='" + updatedName +
                "']]//button[contains(@class,'delete')]"
            )
        ).click();

        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.id("delete-modal-confirm")
            )
        ).click();

        wait.until(
            ExpectedConditions.invisibilityOfElementLocated(updatedRow)
        );

        Assert.assertTrue(
            driver.findElements(updatedRow).isEmpty(),
            "Xoa san pham that bai"
        );

        System.out.println("PASS: Xoa san pham");
        System.out.println("========== CRUD TEST PASSED ==========");

        crudPassed = true;
    }

    @Test(dependsOnMethods = {"testProductCRUD"})
    public void testCrudCompletion() {
        Assert.assertTrue(
            crudPassed,
            "Quy trinh CRUD chua hoan thanh!"
        );

        System.out.println("PASS: CRUD dependency test");
    }

    // Ham cung cap WebDriver cho Screenshot Listener
    public WebDriver getDriverForListener() {
        return driver;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {

            try {
                if (driver instanceof TakesScreenshot) {
                    File screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

                    Path folder = Paths.get("screenshots");
                    Files.createDirectories(folder);

                    Files.copy(
                        screenshot.toPath(),
                        folder.resolve("crud-debug.png"),
                        StandardCopyOption.REPLACE_EXISTING
                    );
                }
            } catch (Exception e) {
                System.out.println(
                    "Khong chup duoc screenshot: " + e.getMessage()
                );
            }

            driver.quit();
            driver = null;
        }
    }
}
