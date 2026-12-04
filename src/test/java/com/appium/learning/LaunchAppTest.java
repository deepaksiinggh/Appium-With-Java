package com.appium.learning;

import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URI;
import java.net.MalformedURLException;

public class LaunchAppTest {

    @Test
    public void launchSettingsApp() throws MalformedURLException {

        // Appium Server URI
        URI appiumServerURI = URI.create("http://127.0.0.1:4723");

        // Android device options
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setUdid("emulator-5554");
        options.setAutomationName("UiAutomator2");

        // Settings app details
        options.setAppPackage("com.android.settings");
        options.setAppActivity("com.android.settings.Settings");

        // Create Android Driver
        AndroidDriver driver = new AndroidDriver(appiumServerURI.toURL(), options);

        // Launch Settings app
        driver.activateApp("com.android.settings");

        // Wait for 3 seconds
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Close Settings app
        driver.terminateApp("com.android.settings");

        // End Appium session
        driver.quit();
    }
}