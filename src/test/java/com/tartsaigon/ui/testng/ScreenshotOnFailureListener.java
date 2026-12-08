
package com.tartsaigon.ui.testng;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class ScreenshotOnFailureListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        Object instance = result.getInstance();
        WebDriver driver = null;

        if (instance instanceof LoginSmokeTest) {
            driver = ((LoginSmokeTest) instance)
                .getDriverForListener();
        } else if (instance instanceof CrudTest) {
            driver = ((CrudTest) instance)
                .getDriverForListener();
        }

        if (driver == null) {
            System.err.println(
                "Khong the chup anh: WebDriver khong ton tai."
            );
            return;
        }

        if (!(driver instanceof TakesScreenshot)) {
            System.err.println(
                "Trinh duyet khong ho tro chup anh."
            );
            return;
        }

        try {
            Path directory = Paths.get("screenshots");
            Files.createDirectories(directory);

            String timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );

            String testName = result.getName();

            Path filePath = directory.resolve(
                testName + "_" + timestamp + ".png"
            );

            File source = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

            Files.copy(source.toPath(), filePath);

            System.out.println(
                "Da luu screenshot: " + filePath.toAbsolutePath()
            );

        } catch (IOException | RuntimeException ex) {
            System.err.println(
                "Khong the chup hoac luu anh: " + ex.getMessage()
            );
        }
    }
}
