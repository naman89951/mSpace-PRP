package utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class MobileDriverFactory {

    private static AppiumDriver driver;

    public static AppiumDriver getDriver(String platform) {
        if (driver == null) {
            try {
                DesiredCapabilities caps = new DesiredCapabilities();

                if (platform.equalsIgnoreCase("Android")) {
                    // Local Android setup
                    caps.setCapability("platformName", ConfigReader.get("platformName"));
                    caps.setCapability("deviceName", ConfigReader.get("deviceName"));
                    caps.setCapability("app", ConfigReader.get("app.path"));

                    driver = new AndroidDriver(
                            new URL(ConfigReader.get("appium.server.url")),
                            caps
                    );

                } else if (platform.equalsIgnoreCase("iOS")) {
                    // LambdaTest iOS setup
                    caps.setCapability("platformName", ConfigReader.get("lt.platformName"));
                    caps.setCapability("deviceName", ConfigReader.get("lt.deviceName"));
                    caps.setCapability("platformVersion", ConfigReader.get("lt.platformVersion"));
                    caps.setCapability("isRealMobile", true);
                    caps.setCapability("app", ConfigReader.get("lt.app"));

                    String username = ConfigReader.get("lt.username");
                    String accessKey = ConfigReader.get("lt.accessKey");
                    String hubUrl = String.format(ConfigReader.get("lt.remote.url"), username, accessKey);

                    driver = new IOSDriver(new URL(hubUrl), caps);
                }

            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}