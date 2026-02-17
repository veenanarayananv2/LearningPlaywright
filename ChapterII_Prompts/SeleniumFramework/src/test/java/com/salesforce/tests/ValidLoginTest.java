package com.salesforce.tests;

import com.salesforce.base.BaseTest;
import com.salesforce.pages.LoginPage;
import com.salesforce.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ValidLoginTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void initPage() {
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void verifyLoginPageTitle() {
        String expectedTitle = "Login | Salesforce";
        String actualTitle = loginPage.getPageTitle();
        Assert.assertEquals(actualTitle, expectedTitle);
    }

    @Test(priority = 2)
    public void verifyUsernameFieldIsDisplayed() {
        Assert.assertTrue(loginPage.isUsernameFieldDisplayed());
    }

    @Test(priority = 3)
    public void verifyPasswordFieldIsDisplayed() {
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed());
    }

    @Test(priority = 4)
    public void verifyLoginButtonIsDisplayed() {
        Assert.assertTrue(loginPage.isLoginButtonDisplayed());
    }

    @Test(priority = 5)
    public void verifyForgotPasswordLinkIsDisplayed() {
        Assert.assertTrue(loginPage.isForgotPasswordLinkDisplayed());
    }

    @Test(priority = 6)
    public void verifyRememberMeCheckboxIsDeselectedByDefault() {
        Assert.assertFalse(loginPage.isRememberMeSelected());
    }

    @Test(priority = 7)
    public void verifyRememberMeCheckboxCanBeToggled() {
        loginPage.clickRememberMe();
        Assert.assertTrue(loginPage.isRememberMeSelected());
        loginPage.clickRememberMe();
        Assert.assertFalse(loginPage.isRememberMeSelected());
    }

    @Test(priority = 8)
    public void verifyLoginPageUrl() {
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("login.salesforce.com"));
    }

    @Test(priority = 9)
    public void verifyValidLogin() {
        String validUsername = ConfigReader.getProperty("valid.username");
        String validPassword = ConfigReader.getProperty("valid.password");
        loginPage.doLogin(validUsername, validPassword);
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("login.salesforce.com"),
                "User should be redirected away from login page after successful login");
    }
}
