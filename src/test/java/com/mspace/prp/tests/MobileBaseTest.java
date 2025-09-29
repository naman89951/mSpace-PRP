package com.mspace.prp.tests;

import utils.ConfigReader;
import utils.MobileDriverFactory;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class MobileBaseTest {

    protected AppiumDriver driver;

    @BeforeClass
    public void setUp() {
        String platform = ConfigReader.get("mobile.platform");  // Android / iOS
        driver = MobileDriverFactory.getDriver(platform);
    }

    @AfterClass
    public void tearDown() {
        MobileDriverFactory.quitDriver();
    }
}
