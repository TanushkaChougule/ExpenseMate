
package com.expensemate.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SortingSummaryTest extends BaseTest {

    public void login() {

        driver.findElement(By.id("email"))
              .sendKeys("test@example.com");

        driver.findElement(By.id("password"))
              .sendKeys("Test@123");

        driver.findElement(By.id("loginButton")).click();

        wait.until(ExpectedConditions.urlContains("dashboard.html"));
    }

    public void addTransaction(String title, String type,
                               String category, String amount,
                               String date) {

        driver.findElement(By.id("title")).sendKeys(title);

        new Select(driver.findElement(By.id("type")))
            .selectByVisibleText(type);

        new Select(driver.findElement(By.id("category")))
            .selectByVisibleText(category);

        driver.findElement(By.id("amount")).sendKeys(amount);
        driver.findElement(By.id("date")).sendKeys(date);

        driver.findElement(By.id("addTransactionButton")).click();
    }

    // Test Case 1: Sort by Highest Amount
    @Test
    public void sortTransactionTest() {

        login();

        addTransaction("Sort Small", "Expense",
                       "Food", "1000", "2026-12-15");

        addTransaction("Sort Large", "Expense",
                       "Shopping", "5000", "2026-12-16");

        Select sortDropdown = new Select(
            driver.findElement(By.id("sortOrder"))
        );

        sortDropdown.selectByVisibleText("Highest Amount");

        String results = driver.findElement(By.id("transactionList"))
                               .getText();

        Assert.assertTrue(
            results.indexOf("Sort Large") < results.indexOf("Sort Small"),
            "Highest amount sorting failed!"
        );

        System.out.println("PASS: Sort Transactions");
    }

    // Test Case 2: Verify Summary Calculations
    @Test
    public void summaryCalculationTest() {

        login();

        addTransaction("Summary Salary", "Income",
                       "Salary", "25000", "2026-12-15");

        addTransaction("Summary Food", "Expense",
                       "Food", "1800", "2026-12-16");

        String income = driver.findElement(By.id("totalIncome"))
                              .getText();

        String expenses = driver.findElement(By.id("totalExpenses"))
                                .getText();

        String balance = driver.findElement(By.id("remainingBalance"))
                               .getText();

        Assert.assertTrue(
            income.contains("25,000"),
            "Income calculation is incorrect!"
        );

        Assert.assertTrue(
            expenses.contains("1,800"),
            "Expense calculation is incorrect!"
        );

        Assert.assertTrue(
            balance.contains("23,200"),
            "Remaining balance calculation is incorrect!"
        );

        System.out.println("PASS: Summary Calculations");
    }
}
