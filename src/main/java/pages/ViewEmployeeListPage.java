package pages;

import org.openqa.selenium.By;

public class ViewEmployeeListPage extends DashboardPage{
    private By addButton = By.cssSelector("button[class='oxd-button oxd-button--medium oxd-button--secondary']");

    public AddEmployeePage clickAddButton() {
        click(addButton);
        return new AddEmployeePage();
    }

    public boolean isAddButtonDisplayed() {
        return isElementPresent(addButton);
    }
}
