package com.portfolio.qa.tests.mobile;

import com.portfolio.qa.utils.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseMobileTest {
    protected AndroidDriver driver;

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(ConfigReader.get("android.platform.name"))
                .setDeviceName(ConfigReader.get("android.device.name"))
                .setAutomationName(ConfigReader.get("android.automation.name"))
                .setAppPackage(ConfigReader.get("wiki.app.package"))
                .setAppActivity(ConfigReader.get("wiki.app.activity"))
                .setNoReset(false);

        driver = new AndroidDriver(new URL(ConfigReader.get("appium.server.url")), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
