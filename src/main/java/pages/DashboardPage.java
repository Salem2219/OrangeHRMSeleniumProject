package pages;

import org.openqa.selenium.By;

public class DashboardPage extends BasePage {

    private By dashboardHeader = By.cssSelector(".oxd-text.oxd-text--h6.oxd-topbar-header-breadcrumb-module");
    private By pimMenuItem = By.xpath("//span[text()='PIM']");
    private By userNameDropDown = By.cssSelector(".oxd-userdropdown-name");
    private By logoutButton = By.xpath("//a[text()='Logout']");

    public boolean isDashboardHeaderDisplayed() {
        return find(dashboardHeader).isDisplayed();
    }

    public ViewEmployeeListPage clickPimMenuItem() {
        click(pimMenuItem);
        return new ViewEmployeeListPage();
    }

    public boolean isPimMenuItemDisplayed() {
        return isElementPresent(pimMenuItem);
    }

    public LoginPage logout() {
        click(userNameDropDown);
        click(logoutButton);
        return new LoginPage();
    }
}
