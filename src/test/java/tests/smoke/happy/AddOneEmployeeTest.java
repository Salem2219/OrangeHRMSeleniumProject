package tests.smoke.happy;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AddEmployeePage;
import pages.DashboardPage;
import pages.ViewEmployeeListPage;
import pages.ViewPersonalDetails;

public class AddOneEmployeeTest extends BaseTest {

        final String firstName = "Tony";
        final String lastName = "Stark";

        /*
        1. Login to the application
        2. Click on PIM option from the left side menu
        3. Click on Add Employee option
        4. Fill in the details of the employee and click on Save button
        5. Verify that employee is added successfully by checking the employee name on the top of the page
        */

    @Test
    public void addOneEmployeeTest() {

        // 1. Login to the System
        DashboardPage dashboardPage = loginPage.logIntoApplication("Admin", "admin123");
        Assert.assertTrue(dashboardPage.isPimMenuItemDisplayed(), "PIM menu item is not displayed on the dashboard page.");

        // 2. Navigate to the PIM Module.
        ViewEmployeeListPage viewEmployeeListPage = dashboardPage.clickPimMenuItem();
        Assert.assertTrue(viewEmployeeListPage.isAddButtonDisplayed(), "Add button is not displayed on the Employee List page.");

        // 3. Add a new Employee.
        AddEmployeePage addEmployeePage = viewEmployeeListPage.clickAddButton();
        Assert.assertTrue(addEmployeePage.isFirstNameFieldDisplayed(), "First Name field is not displayed on the Add Employee page.");
        Assert.assertTrue(addEmployeePage.isLastNameFieldDisplayed(), "Last Name field is not displayed on the Add Employee page.");
        Assert.assertTrue(addEmployeePage.isSaveButtonDisplayed(), "Save button is not displayed on the Add Employee page.");
        addEmployeePage.setFirstName(firstName);
        addEmployeePage.setLastName(lastName);
        addEmployeePage.setEmployeeId(""); // Clear the auto-generated Employee ID to let the system generate a new one
        ViewPersonalDetails viewPersonalDetails = addEmployeePage.clickSaveButton();

        // 4. Verify that employee is successfully added.
        Assert.assertTrue(viewPersonalDetails.isEmployeeNameCorrect(firstName + " " + lastName), "Employee name is not displayed correctly on the Personal Details page.");

        // 5. Logout from the application
        loginPage = dashboardPage.logout();



    }

}
