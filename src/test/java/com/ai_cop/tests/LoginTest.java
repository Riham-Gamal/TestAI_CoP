package com.ai_cop.tests;

import com.ai_cop.base.BaseTest;
import com.ai_cop.pages.LoginPageActions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    private LoginPageActions loginPage;

    @BeforeMethod
    public void setUpTest() {
        setUp();
        loginPage = new LoginPageActions(driver);
    }

    @Test
    public void validLoginTest() {
        loginPage.enterUsername(config.getProperty("username"));
        loginPage.enterPassword(config.getProperty("password"));
        loginPage.clickLogin();
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"), "Login failed or dashboard not loaded.");
    }

    @Test
    public void invalidLoginTest() {
        loginPage.enterUsername(config.getProperty("username"));
        loginPage.enterPassword("abc987");
        loginPage.clickLogin();
        String errorMsg = loginPage.getInvalidLoginMessage();
        Assert.assertTrue(errorMsg.contains("Invalid Login credentials"), "Error message not displayed for invalid login.");
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown();
    }
}
