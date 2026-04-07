package tests.negative;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AddEmployeePage;
import pages.DashboardPage;
import pages.ViewEmployeeListPage;

public class NegativeAddEmployeeTests extends BaseTest {
    DashboardPage dashboardPage;
    ViewEmployeeListPage viewEmployeeListPage;
    AddEmployeePage addEmployeePage;

    @BeforeClass
    public void loginOnce() {
        super.loadApplication(); // Manually trigger the first initialization
        dashboardPage = loginPage.logIntoApplication("Admin", "admin123");
        viewEmployeeListPage = dashboardPage.clickPimMenuItem();
        addEmployeePage = viewEmployeeListPage.clickAddButton();
        addEmployeePage.toggleCreateLoginDetails();
    }

    @Override
    @BeforeMethod
    public void loadApplication() {
        // Do nothing! This prevents the BaseTest from resetting your URL
    }

    @Test
    public void addEmployeeWithEmptyFirstName() {
        addEmployeePage.setFirstName("");
        addEmployeePage.setLastName("Wayne");
        addEmployeePage.clickSaveButton();
        String expectedErrorMessage = "Required";
        String actualErrorMessage = addEmployeePage.getRequiredFirstNameMessage();
        Assert.assertTrue(actualErrorMessage.equals(expectedErrorMessage), "Expected error message: " + expectedErrorMessage + ", but) got: " + actualErrorMessage);
    }

    @Test
    public void addEmployeeWithEmptyLastName() {
        addEmployeePage.setFirstName("Bruce");
        addEmployeePage.setLastName("");
        addEmployeePage.clickSaveButton();
        String expectedErrorMessage = "Required";
        String actualErrorMessage = addEmployeePage.getRequiredLastNameMessage();
        Assert.assertTrue(actualErrorMessage.equals(expectedErrorMessage), "Expected error message: " + expectedErrorMessage + ", but got: " + actualErrorMessage);
    }

    @Test
    public void addEmployeeWithEmptyUsername() {
        addEmployeePage.setFirstName("Bruce");
        addEmployeePage.setLastName("Wayne");
        addEmployeePage.setUsername("");
        addEmployeePage.setPassword("Password123!");
        addEmployeePage.setConfirmPassword("Password123!");
        addEmployeePage.clickSaveButton();
        String expectedErrorMessage = "Required";
        String actualErrorMessage = addEmployeePage.getRequiredUsernameMessage();
        Assert.assertTrue(actualErrorMessage.equals(expectedErrorMessage), "Expected error message: " + expectedErrorMessage + ", but got: " + actualErrorMessage);
    }

    @Test
    public void addEmployeeWithMismatchedPasswords() {
        addEmployeePage.setFirstName("Bruce");
        addEmployeePage.setLastName("Wayne");
        addEmployeePage.setUsername("bwayne12");
        addEmployeePage.setPassword("Password123!");
        addEmployeePage.setConfirmPassword("Password1234!"); // Mismatched password
        addEmployeePage.clickSaveButton();
        // Assuming there is a method to get the password mismatch error message
        String expectedErrorMessage = "Passwords do not match";
        String actualErrorMessage = addEmployeePage.getPasswordMismatchMessage();
        Assert.assertTrue(actualErrorMessage.equals(expectedErrorMessage), "Expected error message: " + expectedErrorMessage + ", but got: " + actualErrorMessage);
    }

//    @Test
//    public void addEmployeeWithEmptyPassword() {
//        addEmployeePage.setFirstName("Bruce");
//        addEmployeePage.setLastName("Wayne");
//        addEmployeePage.setUsername("bwayne12345");
//        addEmployeePage.setPassword("");
//        addEmployeePage.setConfirmPassword("");
////        addEmployeePage.clickSaveButton();
//        // Assuming there is a method to get the required password message
//        String expectedErrorMessage = "Required";
//        String actualErrorMessage = addEmployeePage.getRequiredPasswordMessage();
//        Assert.assertTrue(actualErrorMessage.equals(expectedErrorMessage), "Expected error message: " + expectedErrorMessage + ", but got: " + actualErrorMessage);
//    }

    @Test
    public void testPasswordTooShort() {
        addEmployeePage.setFirstName("Bruce");
        addEmployeePage.setLastName("Wayne");
        addEmployeePage.setUsername("bwayne12");
        addEmployeePage.setPassword("123456"); // Too short
        addEmployeePage.setConfirmPassword("123456");
        addEmployeePage.clickSaveButton();
        // Assuming there is a method to get the password length error message
        String expectedErrorMessage = "Should have at least 7 characters";
        String actualErrorMessage = addEmployeePage.getShortPasswordMessage();
        Assert.assertTrue(actualErrorMessage.equals(expectedErrorMessage), "Expected error message: " + expectedErrorMessage + ", but got: " + actualErrorMessage);
    }

    @Test
    public void testPasswordWithoutLowercase() {
        addEmployeePage.setFirstName("Bruce");
        addEmployeePage.setLastName("Wayne");
        addEmployeePage.setUsername("bwayne12");
        addEmployeePage.setPassword("PASSWORD123!"); // No lowercase letters
        addEmployeePage.setConfirmPassword("PASSWORD123!");
        addEmployeePage.clickSaveButton();
        // Assuming there is a method to get the password complexity error message
        String expectedErrorMessage = "Your password must contain minimum 1 lower-case letter";
        String actualErrorMessage = addEmployeePage.getPasswordComplexityMessage();
        Assert.assertTrue(actualErrorMessage.equals(expectedErrorMessage), "Expected error message: " + expectedErrorMessage + ", but got: " + actualErrorMessage);
    }
}
