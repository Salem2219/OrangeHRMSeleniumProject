package pages;

import org.openqa.selenium.By;


public class LoginPage extends BasePage{

    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.tagName("button");
    private By errorMessage = By.cssSelector(".oxd-text.oxd-text--p.oxd-alert-content-text");
    private By requiredUsernameMessage = By.cssSelector("body > div:nth-child(3) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(3) > form:nth-child(2) > div:nth-child(2) > div:nth-child(1) > span:nth-child(3)");
    private By requiredPasswordMessage = By.cssSelector("body > div:nth-child(3) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(3) > form:nth-child(2) > div:nth-child(3) > div:nth-child(1) > span:nth-child(3)");

    public void setUsername(String username) {
        set(usernameField, username);
    }

    public void setPassword(String password) {
        set(passwordField, password);
    }

    public DashboardPage clickLoginButton() {
        click(loginButton);
        return new DashboardPage();
    }

    public DashboardPage logIntoApplication(String username, String password) {
        setUsername(username);
        setPassword(password);
        return clickLoginButton();
    }

    public String getErrorMessage() {
        return find(errorMessage).getText();
    }

    public boolean isUsernameFieldDisplayed() {
        return isElementPresent(usernameField);
    }

    public boolean isPasswordFieldDisplayed() {
        return isElementPresent(passwordField);
    }

    public boolean isLoginButtonDisplayed() {
        return isElementPresent(loginButton);
    }

    public String getRequiredUsernameMessage() {
        return find(requiredUsernameMessage).getText();
    }

    public String getRequiredPasswordMessage() {
        return find(requiredPasswordMessage).getText();
    }



}
