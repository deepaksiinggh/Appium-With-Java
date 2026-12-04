package com.appium.learning;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.Test;

import java.net.URI;

public class AppiumLearningTest {

    @Test
    public void connectToAndroid() throws Exception {

        // Configure Android device capabilities
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setUdid("emulator-5554");
        options.setAutomationName("UiAutomator2");

        // Connect to Appium Server and Android Emulator
        AndroidDriver driver = new AndroidDriver(
                URI.create("http://127.0.0.1:4723").toURL(),
                options
        );

        // Print success message
        System.out.println("Successfully connected to Android Emulator!");
        System.out.println("Session ID: " + driver.getSessionId());
        System.out.println("Device Time: " + driver.getDeviceTime());

        // Close the Appium session
        driver.quit();
    }
}