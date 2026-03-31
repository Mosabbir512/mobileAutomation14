//package com.simple.calculator;
//
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//
//public class BaseTest {
//
//    @BeforeClass
//    public void setUpMobileApp(){
//        System.out.println("Setting up mobile app for testing   : ");
//    }
//
//    @AfterClass
//    public void tearDownMobileApp(){
//        System.out.println("Tearing down mobile app tesing enviroment.");
//    }
//}
//

package com.simple.calculator;

import io.appium.java_client.android.AndroidDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

public class BaseTest {
    AndroidDriver driver;
    //  appium --use-plugins=execute-driver --base-path /wd/hub

    @BeforeClass
    public void setUpMobileApp() {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("appium:udid", "1A18092310AA012B");
        caps.setCapability("appium:platformVersion", "11");
        caps.setCapability("appium:appPackage", "com.google.android.calculator");
        caps.setCapability("appium:appActivity", "com.android.calculator2.Calculator");
        caps.setCapability("platformName", "Android");
        caps.setCapability("appium:automationName", "UiAutomator2");

        try {
            driver = new AndroidDriver(new URL("http://localhost:4723/wd/hub"), caps);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterClass
    public void tearDownMobileApp() {
        System.out.println("Tearing down mobile app testing environment...");
        // Code to clean up mobile app testing environment goes here
        driver.quit();
    }

    public void takeScreenshot() {
        try {
            File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String currentDir = System.getProperty("user.dir") + "/build/screenshots/";
            FileUtils.copyFile(scrFile, new File(currentDir + System.currentTimeMillis() + ".png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}