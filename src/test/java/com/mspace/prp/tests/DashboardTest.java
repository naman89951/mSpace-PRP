package com.mspace.prp.tests;

import com.mspace.prp.pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DashboardTest extends TestBase {

    @Test
    public void verifyCalendarVisibility() {
        DashboardPage dashboard = new DashboardPage(driver);
        Assert.assertTrue(dashboard.isCalendarVisible(),
                "❌ Calendar should be visible on dashboard");
    }

    @Test
    public void verifyCalendarButtonWorks() {
        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.clickCalendarButton();
        // TODO: Add assertion for expected behavior after click
        System.out.println("✅ Calendar button clicked successfully");
    }

    @Test
    public void verifyPRPProgressDisplayed() {
        DashboardPage dashboard = new DashboardPage(driver);
        String prpProgress = dashboard.getPRPProgressText();
        Assert.assertNotNull(prpProgress, "❌ PRP progress text should not be null");
    }
}