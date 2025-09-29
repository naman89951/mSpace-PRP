package com.mspace.prp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    private final WebDriver driver;

    // TODO: replace these placeholders with actual locators from your application
    private final By calendarSection = By.id("dashboard-calendar");
    private final By calendarButton  = By.id("calendar-btn");
    private final By prpProgressElem = By.id("prp-progress");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isCalendarVisible() {
        return !driver.findElements(calendarSection).isEmpty();
    }

    public void clickCalendarButton() {
        driver.findElement(calendarButton).click();
    }

    public String getPRPProgressText() {
        return driver.findElement(prpProgressElem).getText();
    }

    // Add more methods specific to dashboard features in the Application
}