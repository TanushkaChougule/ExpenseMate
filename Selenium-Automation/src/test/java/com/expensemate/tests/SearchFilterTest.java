
package com.expensemate.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchFilterTest extends BaseTest {

    public void login() {

        driver.findElement(By.id("email"))
              .sendKeys("test@example.com");

        driver.findElement(By.id("password"))
              .sendKeys("Test@123");

        driver.findElement(By.id("loginButton")).click();

        wait.until(ExpectedConditions.urlContains("dashboard.html"));
    }

    public void addTransaction(String title, String type,
                               String category, String amount) {

        driver.findElement(By.id("title")).sendKeys(title);

        new Select(driver.findElement(By.id("type")))
            .selectByVisibleText(type);

        new Select(driver.findElement(By.id("category")))
            .selectByVisibleText(category);

        driver.findElement(By.id("amount")).sendKeys(amount);

        driver.findElement(By.id("date"))
              .sendKeys(java.time.LocalDate.now().toString());

        driver.findElement(By.id("addTransactionButton")).click();
    }

    // Test Case 1: Search Transaction
    @Test
    public void searchTransactionTest() {

        login();

        addTransaction("Selenium Search Test",
                       "Income", "Salary", "5000");

        driver.findElement(By.id("searchTransaction"))
              .sendKeys("Selenium Search Test");

        String results = driver.findElement(By.id("transactionList"))
                                .getText();

        Assert.assertTrue(
            results.contains("Selenium Search Test"),
            "Search did not find the transaction!"
        );

        System.out.println("PASS: Search Transaction");
    }

    // Test Case 2: Filter by Transaction Type
    @Test
    public void filterTransactionTest() {

        login();

        addTransaction("Filter Income Test",
                       "Income", "Salary", "8000");

        addTransaction("Filter Expense Test",
                       "Expense", "Food", "1000");

        new Select(driver.findElement(By.id("filterType")))
            .selectByVisibleText("Expense");

        String results = driver.findElement(By.id("transactionList"))
                                .getText();

        Assert.assertTrue(
            results.contains("Filter Expense Test"),
            "Expense transaction was not displayed!"
        );

        Assert.assertFalse(
            results.contains("Filter Income Test"),
            "Income transaction appeared in Expense filter!"
        );

        System.out.println("PASS: Filter Transaction");
    }
}
