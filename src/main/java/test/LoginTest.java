package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
	
public class LoginTest extends BaseTest {

    @Test
    public void testBlankLoginShowsError() {
        LoginPage login = new LoginPage(driver);
        boolean errorShown = login.testLoginButtonDisabledWhenFieldAreEmpty();
        Assert.assertTrue(errorShown, "Error should be shown for blank fields");
    }

    @Test
    public void testInvalidLoginShowsErrorMessage() {
        LoginPage login = new LoginPage(driver);
        String msg = login.testInvalidLoginShowErrorMsg();
        System.out.println("DEBUG: Error Message = " + msg);
        Assert.assertTrue(msg.toLowerCase().contains("please allow"), "Error message should be shown");
    }


    @Test
    public void testPasswordVisibilityToggle() {
        LoginPage login = new LoginPage(driver);
        boolean toggled = login.testPasswordMaskedbutton();
        Assert.assertTrue(toggled, "Password should toggle visibility");
    }

    @Test
    public void testPageElementsArePresent() {
        LoginPage login = new LoginPage(driver);
        Assert.assertTrue(login.areElementsPresent(), "All elements should be visible");
    }
}
