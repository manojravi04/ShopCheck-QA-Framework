package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {

    // Returned paths are relative to this folder because the HTML report links to them from there.
    private static final String REPORT_DIR = "test-output";

    public static String captureScreenshot(WebDriver driver, String testName) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
        String screenshotPath = "screenshots/" + testName + "_" + timestamp + ".png";

        try {
            Files.createDirectories(Paths.get(REPORT_DIR, "screenshots"));

            File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destinationFile = new File(REPORT_DIR, screenshotPath);

            Files.copy(sourceFile.toPath(), destinationFile.toPath());

            return screenshotPath;
        } catch (IOException e) {
            throw new RuntimeException("Failed to capture screenshot: " + e.getMessage());
        }
    }
}
