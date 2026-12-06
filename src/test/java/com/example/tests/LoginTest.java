package com.example.tests;

import com.example.base.BaseTest;

// Fluent / Chain test cases
public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void testValidLoginWithBuilderAndChaining() {
        // 1. Build test data using the Builder Pattern
        UserCredentialsDTO credentials = UserCredentialsDTO.builder()
                .username("Admin")
                .password("admin123")
                .build();

        LoginPage loginPage = new LoginPage(driver);

        // 2. Use Chain of Responsibility (fluent step chaining) & transition to Dashboard
        DashboardPage dashboardPage = loginPage
                .enterUsername(credentials.getUsername())
                .enterPassword(credentials.getPassword())
                .clickLogin();

        // 3. Assertion
        Assert.assertTrue(dashboardPage.isDashboardHeaderDisplayed(), "Login failed: Dashboard header not visible!");
    }
}
