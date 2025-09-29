package com.mspace.prp.tests;

import utils.ConfigReader;
import utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class TestBase {
    protected WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = DriverFactory.getDriver();  // <-- this is where we use it
        driver.get(ConfigReader.get("base.url"));
    }

    @AfterClass
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}