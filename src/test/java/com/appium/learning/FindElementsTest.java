package com.appium.learning;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URI;
import java.util.List;

public class FindElementsTest {

    @Test
    public void inspectSettingsScreen() throws Exception {

        // Appium server address
        URI appiumServerURI = URI.create("http://127.0.0.1:4723");

        // Set Android device capabilities
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setDeviceName("My Android Phone");
        options.setUdid("fcb44016");
        options.setAutomationName("UiAutomator2");

        // Open Android Settings
        options.setAppPackage("com.android.settings");
        options.setAppActivity("com.android.settings.Settings");

        // Prevent Appium from resetting app data
        options.setNoReset(true);

        // Create Appium session
        AndroidDriver driver = new AndroidDriver(
                appiumServerURI.toURL(), options);

        try {

            // Open Settings app
            driver.activateApp("com.android.settings");

            // Wait for Settings screen to load
            Thread.sleep(5000);

            // Print the currently active package
            System.out.println("===== CURRENT PACKAGE =====");
            System.out.println("Current package: " + driver.getCurrentPackage());

            // Get the complete UI hierarchy
            String pageSource = driver.getPageSource();

            System.out.println("===== PAGE SOURCE =====");
            System.out.println(pageSource);

            // Search for Wi-Fi using text or content description
            By wifiLocator = By.xpath(
                    "//*[contains(@text,'Wi-Fi') or contains(@content-desc,'Wi-Fi')]"
            );

            // Find all matching elements
            List<WebElement> wifiElements = driver.findElements(wifiLocator);

            System.out.println("===== WIFI SEARCH RESULTS =====");
            System.out.println("Number of Wi-Fi elements found: " + wifiElements.size());

            // Print details of all matching elements
            for (WebElement element : wifiElements) {

                System.out.println("------------------------------");
                System.out.println("Text: " + element.getText());
                System.out.println("Content Description: "
                        + element.getAttribute("contentDescription"));
                System.out.println("Resource ID: "
                        + element.getAttribute("resource-id"));
                System.out.println("Class Name: "
                        + element.getAttribute("className"));
            }

        } finally {

            // Always close the Appium session
            driver.quit();
        }
    }
}