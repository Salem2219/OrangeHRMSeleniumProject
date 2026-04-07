package tests.smoke.bvt;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTests extends BaseTest {

    @Test
    public void testUserNameFieldIsDisplayed() {
        Assert.assertTrue(loginPage.isUsernameFieldDisplayed(), "Username field is not displayed on the login page.");
    }

    @Test
    public void testPasswordFieldIsDisplayed() {
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), "Password field is not displayed on the login page.");
    }

    @Test
    public void testLoginButtonIsDisplayed() {
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login button is not displayed on the login page.");
    }
}
