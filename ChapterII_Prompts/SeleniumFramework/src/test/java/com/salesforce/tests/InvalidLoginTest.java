package com.salesforce.tests;

import com.salesforce.base.BaseTest;
import com.salesforce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void initPage() {
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void verifyLoginWithBlankUsernameAndBlankPassword() {
        loginPage.doLogin("", "");
        Assert.assertTrue(loginPage.isErrorDisplayed());
    }

    @Test(priority = 2)
    public void verifyLoginWithValidUsernameAndBlankPassword() {
        loginPage.doLogin("testuser@salesforce.com", "");
        Assert.assertTrue(loginPage.isErrorDisplayed());
    }

    @Test(priority = 3)
    public void verifyLoginWithBlankUsernameAndValidPassword() {
        loginPage.doLogin("", "TestPassword123");
        Assert.assertTrue(loginPage.isErrorDisplayed());
    }

    @Test(priority = 4)
    public void verifyLoginWithInvalidUsernameAndInvalidPassword() {
        loginPage.doLogin("invaliduser@invalid.com", "InvalidPass!@#");
        Assert.assertTrue(loginPage.isErrorDisplayed());
        String errorText = loginPage.getErrorMessage();
        Assert.assertFalse(errorText.isEmpty());
    }

    @Test(priority = 5)
    public void verifyLoginWithValidUsernameAndWrongPassword() {
        loginPage.doLogin("testuser@salesforce.com", "WrongPassword!@#456");
        Assert.assertTrue(loginPage.isErrorDisplayed());
    }

    @Test(priority = 6)
    public void verifyLoginWithSqlInjectionInUsername() {
        loginPage.doLogin("' OR '1'='1", "' OR '1'='1");
        Assert.assertTrue(loginPage.isErrorDisplayed());
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("login.salesforce.com"),
                "User should remain on the login page after SQL injection attempt");
    }

    @Test(priority = 7)
    public void verifyLoginWithSpecialCharactersOnly() {
        loginPage.doLogin("!@#$%^&*()", "!@#$%^&*()");
        Assert.assertTrue(loginPage.isErrorDisplayed());
    }

    @Test(priority = 8)
    public void verifyErrorMessageDisappearsOnPageRefresh() {
        loginPage.doLogin("invaliduser@test.com", "wrongpass");
        Assert.assertTrue(loginPage.isErrorDisplayed());
        driver.navigate().refresh();
        loginPage = new LoginPage(driver);
        Assert.assertFalse(loginPage.isErrorDisplayed());
    }

    @Test(priority = 9)
    public void verifyUserRemainsOnLoginPageAfterInvalidLogin() {
        loginPage.doLogin("fakeuser@nowhere.com", "fakepassword");
        Assert.assertTrue(loginPage.isErrorDisplayed());
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("login.salesforce.com"));
    }
}
