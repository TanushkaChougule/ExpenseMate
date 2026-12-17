
package com.expensemate.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DashboardTest extends BaseTest {

    // Reusable login method
    public void login() {

        driver.findElement(By.id("email"))
              .sendKeys("test@example.com");

        driver.findElement(By.id("password"))
              .sendKeys("Test@123");

        driver.findElement(By.id("loginButton")).click();

        wait.until(ExpectedConditions.urlContains("dashboard.html"));
    }

    // Test Case 1: Verify Dashboard
    @Test
    public void dashboardAccessTest() {

        login();

        Assert.assertTrue(
            driver.findElement(By.id("totalIncome")).isDisplayed(),
            "Total Income is not displayed!"
        );

        Assert.assertTrue(
            driver.findElement(By.id("totalExpenses")).isDisplayed(),
            "Total Expenses is not displayed!"
        );

        Assert.assertTrue(
            driver.findElement(By.id("remainingBalance")).isDisplayed(),
            "Remaining Balance is not displayed!"
        );

        System.out.println("PASS: Dashboard Access");
    }

    // Test Case 2: Verify Logout
    @Test
    public void logoutTest() {

        login();

        driver.findElement(By.id("logoutButton")).click();

        wait.until(ExpectedConditions.urlContains("index.html"));

        Assert.assertTrue(
            driver.getCurrentUrl().contains("index.html"),
            "Logout failed!"
        );

        System.out.println("PASS: Logout");
    }
}
