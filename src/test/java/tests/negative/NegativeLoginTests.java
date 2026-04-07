package tests.negative;

import base.BaseTest;
import org.testng.annotations.Test;

public class NegativeLoginTests extends BaseTest {

    @Test
    public void loginWithInvalidUsername() {
        loginPage.setUsername("invalidUser");
        loginPage.setPassword("admin123");
        loginPage.clickLoginButton();
        String expectedErrorMessage = "Invalid credentials";
        String actualErrorMessage = loginPage.getErrorMessage();
        assert actualErrorMessage.equals(expectedErrorMessage) : "Expected error message: " + expectedErrorMessage + ", but got: " + actualErrorMessage;
    }

    @Test
    public void loginWithInvalidPassword() {
        loginPage.setUsername("Admin");
        loginPage.setPassword("invalidPass");
        loginPage.clickLoginButton();
        String expectedErrorMessage = "Invalid credentials";
        String actualErrorMessage = loginPage.getErrorMessage();
        assert actualErrorMessage.equals(expectedErrorMessage) : "Expected error message: " + expectedErrorMessage + ", but got: " + actualErrorMessage;
    }

    @Test
    public void loginWithEmptyUserNameField() {
        loginPage.clickLoginButton();
        loginPage.setUsername(""); // Clear the username field to ensure it's empty
        String expectedErrorMessage = "Required";
        String actualErrorMessage = loginPage.getRequiredUsernameMessage();
        assert actualErrorMessage.equals(expectedErrorMessage) : "Expected error message: " + expectedErrorMessage + ", but got: " + actualErrorMessage;
    }

    @Test
    public void loginWithEmptyPasswordField() {
        loginPage.setUsername("Admin");
        loginPage.setPassword(""); // Clear the password field to ensure it's empty
        loginPage.clickLoginButton();
        String expectedErrorMessage = "Required";
        String actualErrorMessage = loginPage.getRequiredPasswordMessage();
        assert actualErrorMessage.equals(expectedErrorMessage) : "Expected error message: " + expectedErrorMessage + ", but got: " + actualErrorMessage;
    }
}
