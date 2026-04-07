package tests.ddt;
import base.BaseTest;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.AddEmployeePage;
import pages.DashboardPage;
import pages.ViewEmployeeListPage;
import pages.ViewPersonalDetails;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class AddEmployeesTest extends BaseTest {

    @DataProvider(name = "employeeData")
    public Object[][] getEmployeeData() throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        List<Map<String, String>> dataList = mapper.readValue(
                new File("src/test/resources/employeeData.json"),
                new TypeReference<List<Map<String, String>>>() {}
        );

        Object [][] data = new Object[dataList.size()][1];
        for (int i = 0; i < dataList.size(); i++) {
            data[i][0] = dataList.get(i);
        }
        return data;
    }

    @Test(dataProvider = "employeeData")
    public void addOneEmployeeTest(Map<String, String> employee) {

        // 1. Login to the System
        DashboardPage dashboardPage = loginPage.logIntoApplication("Admin", "admin123");
        Assert.assertTrue(dashboardPage.isPimMenuItemDisplayed(), "PIM menu item is not displayed.");

        // 2. Navigate to the PIM Module
        ViewEmployeeListPage viewEmployeeListPage = dashboardPage.clickPimMenuItem();
        Assert.assertTrue(viewEmployeeListPage.isAddButtonDisplayed(), "Add button is not displayed.");

        // 3. Add a new Employee using data from Map
        AddEmployeePage addEmployeePage = viewEmployeeListPage.clickAddButton();

        // Use .get("key") to pull values from the JSON map
        addEmployeePage.setFirstName(employee.get("firstName"));
        addEmployeePage.setLastName(employee.get("lastName"));
        addEmployeePage.setEmployeeId("");

        ViewPersonalDetails viewPersonalDetails = addEmployeePage.clickSaveButton();

        // 4. Verify using the same keys
        String expectedFullName = employee.get("firstName") + " " + employee.get("lastName");
        Assert.assertTrue(viewPersonalDetails.isEmployeeNameCorrect(expectedFullName),
                "Employee name is not displayed correctly for: " + expectedFullName);

        // 5. Logout
        loginPage = dashboardPage.logout();
    }

}
