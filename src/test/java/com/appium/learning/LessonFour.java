package com.appium.learning;
import java.net.URI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class LessonFour {
     
    @Test
    public void myTask() throws Exception {
        URI appiumServerURI = URI.create("http://127.0.0.1:4723");
        UiAutomator2Options options = new UiAutomator2Options();
         options.setPlatformName("Android");
        options.setDeviceName("My Android Phone");
        options.setUdid("fcb44016");
        options.setAutomationName("UiAutomator2");

        options.setAppPackage("com.android.settings");
        options.setAppActivity("com.android.settings.Settings");

        options.setNoReset(true);
        
        AndroidDriver driver = new AndroidDriver(appiumServerURI.toURL(),options);
        driver.activateApp("com.android.settings");

          try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        By settingTitle = By.id("com.android.settings:id/toolbar_title");
        System.out.println(driver.findElement(settingTitle).getText());
       By findElementofWIFI = By.xpath(
    "//android.widget.TextView[@text='Wi-Fi']"
);
        WebElement wifi = driver.findElement(findElementofWIFI);

        System.out.println("Text: " + wifi.getText());

        System.out.println("Displayed: " + wifi.isDisplayed());

        System.out.println("Enabled: " + wifi.isEnabled());
        Thread.sleep(3000);
        wifi.click();
        System.out.println("Wi-Fi clicked successfully!");
        Thread.sleep(3000);
        System.out.println(driver.findElement(findElementofWIFI).getSize());
        driver.navigate().back();
         Thread.sleep(2000);
        By bluetooth = By.xpath(
    "//android.widget.TextView[@text='Bluetooth']"
);
        WebElement bt = driver.findElement(bluetooth);
       
        System.out.println(bt.isDisplayed());
        System.out.println(bt.isDisplayed());
         bt.click();
        driver.navigate().back();

        By settingSearch = By.id("com.android.settings:id/search_src_text");
        WebElement settingSer = driver.findElement(settingSearch);
        settingSer.click();
        settingSer.sendKeys("devloper mode");

        Thread.sleep(3000);
        settingSer.clear();
        Thread.sleep(3000);
        driver.terminateApp("com.android.settings");
        driver.navigate().back();


    }
}

