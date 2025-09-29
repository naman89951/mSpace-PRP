package com.mspace.prp.tests;

import org.testng.annotations.Test;
import com.mspace.prp.pages.LoginPage;

public class LoginTest extends TestBase {

    @Test
    public void testLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("");
        loginPage.enterPassword("");
        loginPage.clickLogin();

        // later we will add assertion
        System.out.println("Login test executed successfully!");
    }
}