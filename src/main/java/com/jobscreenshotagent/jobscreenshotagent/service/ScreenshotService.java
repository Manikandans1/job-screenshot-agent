package com.jobscreenshotagent.jobscreenshotagent.service;

import org.openqa.selenium.*;
import org.openqa.selenium.remote.ScreenshotException;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.*;
import java.time.Duration;
import java.util.UUID;

@Service
public class ScreenshotService {

    private final WebDriver driver;

    public ScreenshotService(WebDriver driver) {
        this.driver = driver;
    }

    public String capture(String url) {

        try {
            driver.manage().timeouts()
                    .pageLoadTimeout(Duration.ofSeconds(10));

            driver.get(url);

            Thread.sleep(2000); // simple wait (can improve later)

            String fileName = "screenshots/" + UUID.randomUUID() + ".png";

            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Files.copy(src.toPath(), Paths.get(fileName));

            return fileName;

        } catch (Exception e) {

            String message = "Unknown error";

            if (e.getMessage() != null) {

                if (e.getMessage().contains("ERR_NAME_NOT_RESOLVED")) {
                    message = "Invalid URL or domain not reachable";
                } else if (e.getMessage().contains("timeout")) {
                    message = "Page load timeout";
                } else if (e.getMessage().contains("ERR_CONNECTION_REFUSED")) {
                    message = "Connection refused by server";
                }
            }

            throw new ScreenshotException(
                    "Failed for URL: " + url + " | Reason: " + message, e
            );
        }
    }
}


