package tests.smoke.bvt;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.ViewEmployeeListPage;

public class ViewEmployeeListPageTests extends BaseTest {
    DashboardPage dashboardPage;
    ViewEmployeeListPage viewEmployeeListPage;

    @BeforeMethod
    public void navigateToEmployeeListPage() {
        dashboardPage = loginPage.logIntoApplication("Admin", "admin123");
        viewEmployeeListPage = dashboardPage.clickPimMenuItem();
    }

    @Test
    public void testAddButtonIsDisplayed() {
        Assert.assertTrue(viewEmployeeListPage.isAddButtonDisplayed(), "Add button should be displayed on the Employee List page");
    }
}
