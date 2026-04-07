package tests.smoke.bvt;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DashboardPage;

public class DashboardPageTests extends BaseTest {

    DashboardPage dashboardPage;

    @BeforeMethod
    public void logInToDashboard() {
        dashboardPage = loginPage.logIntoApplication("Admin", "admin123");
    }

    @Test
    public void testDashboardElementsAreDisplayed() {
        Assert.assertTrue(dashboardPage.isDashboardHeaderDisplayed(), "Dashboard header should be displayed after successful login");
        Assert.assertTrue(dashboardPage.isPimMenuItemDisplayed(), "PIM menu item should be displayed on the dashboard");
    }


}
