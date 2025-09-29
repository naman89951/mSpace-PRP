package com.mspace.prp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;
import org.openqa.selenium.WebElement;

public class NotificationsPage {
    private final WebDriver driver;

    // TODO: replace these placeholders with actual locators from your application
    private final By notificationsList = By.id("notifications-list");
    private final By notificationFilter = By.id("notification-filter");

    public NotificationsPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getAllNotifications() {
        return driver.findElements(notificationsList);
    }

    public void applyNotificationFilter(String filter) {
        driver.findElement(notificationFilter).sendKeys(filter);
        // add click/enter if needed
    }

    public boolean hasFilterOption() {
        return !driver.findElements(notificationFilter).isEmpty();
    }

    // Add more methods: openNotification, markAsRead, etc.
}