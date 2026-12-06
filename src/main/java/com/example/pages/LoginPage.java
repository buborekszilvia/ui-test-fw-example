package com.example.pages;

// Page Factory & Chain of Responsibility
public class LoginPage {
    private WebDriver driver;

    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Chainable step methods
    public LoginPage enterUsername(String username) {
        usernameField.sendKeys(username);
        return this; // Returns current page instance for chaining
    }

    public LoginPage enterPassword(String password) {
        passwordField.sendKeys(password);
        return this; // Returns current page instance for chaining
    }

    public DashboardPage clickLogin() {
        loginButton.click();
        return new DashboardPage(driver); // Transitions to next page object
    }

    // DTO and Fluent chaining
    public DashboardPage login(UserCredentialsDTO credentials) {
        return this.enterUsername(credentials.getUsername())
                .enterPassword(credentials.getPassword())
                .clickLogin();
    }
}
