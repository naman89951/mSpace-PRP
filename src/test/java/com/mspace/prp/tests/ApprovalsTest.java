package com.mspace.prp.tests;

import com.mspace.prp.pages.ApprovalsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ApprovalsTest extends TestBase {

    @Test
    public void verifyApprovalNotificationsExist() {
        ApprovalsPage approvalsPage = new ApprovalsPage(driver);
        Assert.assertFalse(approvalsPage.getApprovalNotifications().isEmpty(),
                "❌ Approval notifications list should not be empty");
    }

    @Test
    public void verifyFilterTabIsClickable() {
        ApprovalsPage approvalsPage = new ApprovalsPage(driver);
        approvalsPage.openFilterTab();
        // TODO: Add assertion that filter options are shown
        System.out.println("✅ Approval filter tab opened successfully");
    }
}