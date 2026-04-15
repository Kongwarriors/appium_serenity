package controllers;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;


public class MobileDriverController {
    private AppiumDriver driver;
    private final EnvironmentVariables env = SystemEnvironmentVariables.createEnvironmentVariables();

    public AppiumDriver getDriver() throws MalformedURLException {
        String platformName = EnvironmentSpecificConfiguration.from(env).getProperty("appium.platformName");
        String hubURL = EnvironmentSpecificConfiguration.from(env).getProperty("appium.hub");
//        String platformName = "Android";
//        String hubURL = "127.0.0.1/4723";

        if (platformName.equalsIgnoreCase("Android")) {
            String deviceName = EnvironmentSpecificConfiguration.from(env).getProperty("appium.deviceName");
            System.out.println(deviceName);
            String platformVersion = EnvironmentSpecificConfiguration.from(env).getProperty("appium.platformVersion");
            String automationName = EnvironmentSpecificConfiguration.from(env).getProperty("appium.automationName");
            String udid = EnvironmentSpecificConfiguration.from(env).getProperty("appium.udid");
            String appPackage = EnvironmentSpecificConfiguration.from(env).getProperty("appium.appPackage");
            String appActivity = EnvironmentSpecificConfiguration.from(env).getProperty("appium.appActivity");
            //Cấu hình các giá trị cho UiAutomator2
            UiAutomator2Options options = new UiAutomator2Options();
            options.setPlatformName(platformName);
            options.setDeviceName(deviceName);
            options.setPlatformVersion(platformVersion);
            options.setAutomationName(automationName);
            options.setUdid(udid);
            options.setAppPackage(appPackage);
            options.setAppActivity(appActivity);
            //Tạo driver
            driver = new AndroidDriver(new URL(hubURL), options);
        } else if (platformName.equalsIgnoreCase("iOS")) {
            XCUITestOptions options = new XCUITestOptions();
            driver = new IOSDriver(new URL(hubURL), options);
        }
        //Wait khởi tạo 10s
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        return driver;
    }
}
