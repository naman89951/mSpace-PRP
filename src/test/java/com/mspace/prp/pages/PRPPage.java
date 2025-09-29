package com.mspace.prp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;
import org.openqa.selenium.WebElement;

public class PRPPage {
    private final WebDriver driver;

    // TODO: replace these placeholders with actual locators from your application
    private final By pendingList = By.id("prp-pending-list");
    private final By filterRole = By.id("prp-filter-role");
    private final By expectedPrp = By.id("expected-prp");

    public PRPPage(WebDriver driver) {
        this.driver = driver;
    }

    public List<WebElement> getPendingPRPItems() {
        return driver.findElements(pendingList);
    }

    public void applyRoleFilter(String role) {
        driver.findElement(filterRole).sendKeys(role);
        // add click or enter if needed
    }

    public String getExpectedPRPValue() {
        return driver.findElement(expectedPrp).getText();
    }

    // More methods can be added based on Functionality (approve PRP, open PRP details, etc.)
}