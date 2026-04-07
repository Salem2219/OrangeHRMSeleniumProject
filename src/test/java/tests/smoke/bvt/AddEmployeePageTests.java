package tests.smoke.bvt;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AddEmployeePage;
import pages.DashboardPage;
import pages.ViewEmployeeListPage;

public class AddEmployeePageTests extends BaseTest {

    DashboardPage dashboardPage;
    ViewEmployeeListPage viewEmployeeListPage;
    AddEmployeePage addEmployeePage;

    @BeforeMethod
    public void navigateToAddEmployeePage() {
        dashboardPage = loginPage.logIntoApplication("Admin", "admin123");
        viewEmployeeListPage = dashboardPage.clickPimMenuItem();
        addEmployeePage = viewEmployeeListPage.clickAddButton();
    }

    @Test
    public void testAddEmployeePageElements() {
        Assert.assertTrue(addEmployeePage.isFirstNameFieldDisplayed(), "First Name field should be displayed on the Add Employee page");
        Assert.assertTrue(addEmployeePage.isLastNameFieldDisplayed(), "Last Name field should be displayed on the Add Employee page");
        Assert.assertTrue(addEmployeePage.isMiddleNameFieldDisplayed(), "Middle Name should be displayed on the Add Employee page");
        Assert.assertTrue(addEmployeePage.isEmployeeIdFieldDisplayed(), "Employee ID field should be displayed on the Add Employee page");
        Assert.assertTrue(addEmployeePage.isEmployeeImageUploadFieldDisplayed(), "Employee Image Upload field should be displayed on the Add Employee page");
        Assert.assertTrue(addEmployeePage.isCreateLoginDetailsToggleDisplayed());
        addEmployeePage.toggleCreateLoginDetails();
        Assert.assertTrue(addEmployeePage.isUsernameFieldDisplayed(), "Username field should be displayed when Create Login Details toggle is enabled");
        Assert.assertTrue(addEmployeePage.isPasswordFieldDisplayed(), "Password field should be displayed when Create Login Details toggle is enabled");
        Assert.assertTrue(addEmployeePage.isConfirmPasswordFieldDisplayed(), "Confirm Password field should be displayed when Create Login Details toggle is enabled");
        Assert.assertTrue(addEmployeePage.isSaveButtonDisplayed(), "Save button should be displayed on the Add Employee page");
        Assert.assertTrue(addEmployeePage.isCancelButtonDisplayed(), "Cancel button should be displayed on the Add Employee page");
    }

}
