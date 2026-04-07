package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddEmployeePage extends DashboardPage{
    private By firstNameField = By.name("firstName");
    private By middleNameField = By.name("middleName");
    private By lastNameField = By.name("lastName");
    private By employeeIdField = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input");
    private By employeeImageUploadField = By.cssSelector("input[type='file']");
    private By createLoginDetailsToggle = By.cssSelector(".oxd-switch-input");
    private By usernameField = By.xpath("//label[text()='Username']/parent::div/following-sibling::div/input");
    private By passworrdField = By.xpath("//label[text()='Password']/parent::div/following-sibling::div/input");
    private By confirmPasswordField = By.xpath("//label[text()='Confirm Password']/parent::div/following-sibling::div/input");
    private By enabledRadioButton = By.xpath("//input[@value='1']/following-sibling::span");
    private By disabledRadioButton = By.xpath("//input[@value='2']/following-sibling::span");
    private By cancelButton = By.xpath("//button[text() = ' Cancel ']");
    private By saveButton = By.cssSelector("button[type='submit']");
    private By requiredFirstNameMessage = By.xpath("//input[@name='firstName']/parent::div/following-sibling::span");
    private By requiredLastNameMessage = By.xpath("//input[@name='lastName']/parent::div/following-sibling::span");
    private By requiredUsernameMessage = By.xpath("//label[text()='Username']/parent::div/following-sibling::span");
    private By requiredPasswordMessage = By.xpath("//label[text()='Password']/parent::div/following-sibling::span");
    private By passwordDoNotMatchMessage = By.xpath("//label[text()='Confirm Password']/parent::div/following-sibling::span");

    public String getShortPasswordMessage() {
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
        boolean isPresent = wait.until(ExpectedConditions.textToBePresentInElementLocated(
                requiredPasswordMessage, "Should have at least 7 characters"
        ));

        return isPresent ? driver.findElement(requiredPasswordMessage).getText() : "";
    }

    public String getPasswordComplexityMessage() {
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
        boolean isPresent = wait.until(ExpectedConditions.textToBePresentInElementLocated(
                requiredPasswordMessage, "Your password must contain minimum 1 lower-case letter"
        ));

        return isPresent ? driver.findElement(requiredPasswordMessage).getText() : "";
    }

    public String getPasswordMismatchMessage() {
        return find(passwordDoNotMatchMessage).getText();
    }

    public String getRequiredPasswordMessage() {
        return find(requiredPasswordMessage).getText();
    }

     public String getRequiredUsernameMessage() {
        return find(requiredUsernameMessage).getText();
    }

    public String getRequiredLastNameMessage() {
        return find(requiredLastNameMessage).getText();
    }

     public String getRequiredFirstNameMessage() {
        return find(requiredFirstNameMessage).getText();
    }



    public void setFirstName(String firstName) {
        set(firstNameField, firstName);
    }

    public void setMiddleName(String middleName) {
        set(middleNameField, middleName);
    }

    public void setLastName(String lastName) {
        set(lastNameField, lastName);
    }

    public void setEmployeeId(String employeeId) {
        set(employeeIdField, employeeId);
    }

    public void uploadEmployeeImage(String imagePath) {
        uploadFile(employeeImageUploadField, imagePath);
    }

    public void toggleCreateLoginDetails() {
        click(createLoginDetailsToggle);
    }

    public void setUsername(String username) {
        set(usernameField, username);
    }

    public void setPassword(String password) {
        set(passworrdField, password);
    }

    public void setConfirmPassword(String confirmPassword) {
        set(confirmPasswordField, confirmPassword);
    }

    public void clickEnabledRadioButton() {
        click(enabledRadioButton);
    }

    public void clickDisabledRadioButton() {
        click(disabledRadioButton);
    }

    public ViewEmployeeListPage clickCancelButton() {
        click(cancelButton);
        return new ViewEmployeeListPage();
    }

    public ViewPersonalDetails clickSaveButton() {
        click(saveButton);
        return new ViewPersonalDetails();
    }

    public boolean isFirstNameFieldDisplayed() {
        return isElementPresent(firstNameField);
    }

    public boolean isLastNameFieldDisplayed() {
        return isElementPresent(lastNameField);
    }

    public boolean isMiddleNameFieldDisplayed() {
        return isElementPresent(middleNameField);
    }

    public boolean isEmployeeIdFieldDisplayed() {
        return isElementPresent(employeeIdField);
    }

    public boolean isEmployeeImageUploadFieldDisplayed() {
        return isElementPresent(employeeImageUploadField);
    }

    public boolean isCreateLoginDetailsToggleDisplayed() {
        return isElementPresent(createLoginDetailsToggle);
    }

    public boolean isUsernameFieldDisplayed() {
        return isElementPresent(usernameField);
    }

    public boolean isPasswordFieldDisplayed() {
        return isElementPresent(passworrdField);
    }

    public boolean isConfirmPasswordFieldDisplayed() {
        return isElementPresent(confirmPasswordField);
    }

    public boolean isSaveButtonDisplayed() {
        return isElementPresent(saveButton);
    }

     public boolean isCancelButtonDisplayed() {
        return isElementPresent(cancelButton);
    }


}
