package com.example.pages;

// Page Factory: Dashboard Page
public class DashboardPage {
    private WebDriver driver;

    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardHeader;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isDashboardHeaderDisplayed() {
        return dashboardHeader.isDisplayed();
    }
}
