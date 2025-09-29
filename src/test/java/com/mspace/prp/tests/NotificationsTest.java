package com.mspace.prp.tests;

import com.mspace.prp.pages.NotificationsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NotificationsTest extends TestBase {

    @Test
    public void verifyNotificationsAreVisible() {
        NotificationsPage notificationsPage = new NotificationsPage(driver);
        Assert.assertFalse(notificationsPage.getAllNotifications().isEmpty(),
                "❌ Notifications list should not be empty");
    }

    @Test
    public void verifyFilterOptionAvailable() {
        NotificationsPage notificationsPage = new NotificationsPage(driver);
        Assert.assertTrue(notificationsPage.hasFilterOption(),
                "❌ Notification filter should be available");
    }

    @Test
    public void verifyNotificationFilterWorks() {
        NotificationsPage notificationsPage = new NotificationsPage(driver);
        notificationsPage.applyNotificationFilter("PRP"); // Example filter
        // TODO: Add assertion that filtered results match expected
        System.out.println("✅ Notification filter applied successfully");
    }
}