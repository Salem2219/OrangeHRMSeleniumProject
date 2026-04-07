package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ViewPersonalDetails extends DashboardPage{

    private By employeeNameText = By.cssSelector(".oxd-text.oxd-text--h6.--strong");

    public String getEmployeeName() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

        // 1. Return the result of the wait
        return wait.until(driver -> {
            String name = find(employeeNameText).getText();
            // The lambda returns the string to 'until', and 'until' returns it to you
            return (name != null && !name.trim().isEmpty()) ? name : null;
        });
    }

    public boolean isEmployeeNameCorrect(String expectedName) {
        String actualName = getEmployeeName();
        return actualName.equals(expectedName);
    }
}
