package com.expensemate.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SortingSummaryTest extends BaseTest {

    public void login() {
        driver.findElement(By.id("email")).sendKeys("test@example.com");
        driver.findElement(By.id("password")).sendKeys("Test@123");
        driver.findElement(By.id("loginButton")).click();
        wait.until(ExpectedConditions.urlContains("dashboard.html"));
    }

    @Test
    public void sortTransactionTest() {
        login();
        seedTransactionsAndReload(
            "["
            + "{\"id\":\"so-1\",\"title\":\"Sort Small\",\"type\":\"Expense\",\"category\":\"Food\",\"amount\":1000,\"date\":\"2026-12-15\"},"
            + "{\"id\":\"so-2\",\"title\":\"Sort Large\",\"type\":\"Expense\",\"category\":\"Shopping\",\"amount\":5000,\"date\":\"2026-12-16\"}"
            + "]"
        );

        new Select(driver.findElement(By.id("sortOrder"))).selectByVisibleText("Highest Amount");
        String results = driver.findElement(By.id("transactionList")).getText();

        Assert.assertTrue(
            results.indexOf("Sort Large") < results.indexOf("Sort Small"),
            "Highest amount sorting failed!"
        );
    }

    @Test
    public void summaryCalculationTest() {
        login();
        seedTransactionsAndReload(
            "["
            + "{\"id\":\"su-1\",\"title\":\"Summary Salary\",\"type\":\"Income\",\"category\":\"Salary\",\"amount\":25000,\"date\":\"2026-12-15\"},"
            + "{\"id\":\"su-2\",\"title\":\"Summary Food\",\"type\":\"Expense\",\"category\":\"Food\",\"amount\":1800,\"date\":\"2026-12-16\"}"
            + "]"
        );

        Assert.assertTrue(driver.findElement(By.id("totalIncome")).getText().contains("25,000"));
        Assert.assertTrue(driver.findElement(By.id("totalExpenses")).getText().contains("1,800"));
        Assert.assertTrue(driver.findElement(By.id("remainingBalance")).getText().contains("23,200"));
    }
}