package com.expensemate.tests;

import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchFilterTest extends BaseTest {

    public void login() {
        driver.findElement(By.id("email")).sendKeys("test@example.com");
        driver.findElement(By.id("password")).sendKeys("Test@123");
        driver.findElement(By.id("loginButton")).click();
        wait.until(ExpectedConditions.urlContains("dashboard.html"));
    }

    // Genuine Failure #2 (Bug 2: search checks category instead of title)
    @Test
    public void searchTransactionTest() {
        login();
        String today = LocalDate.now().toString();
        seedTransactionsAndReload(
            "[{\"id\":\"s-1\",\"title\":\"Selenium Search Test\",\"type\":\"Income\",\"category\":\"Salary\",\"amount\":5000,\"date\":\"" + today + "\"}]"
        );

        driver.findElement(By.id("searchTransaction")).sendKeys("Selenium Search Test");
        String results = driver.findElement(By.id("transactionList")).getText();

        Assert.assertTrue(
            results.contains("Selenium Search Test"),
            "BUG-02: Search did not find transaction by title!"
        );
    }

    @Test
    public void filterTransactionTest() {
        login();
        String today = LocalDate.now().toString();
        seedTransactionsAndReload(
            "["
            + "{\"id\":\"f-1\",\"title\":\"Filter Income Test\",\"type\":\"Income\",\"category\":\"Salary\",\"amount\":8000,\"date\":\"" + today + "\"},"
            + "{\"id\":\"f-2\",\"title\":\"Filter Expense Test\",\"type\":\"Expense\",\"category\":\"Food\",\"amount\":1000,\"date\":\"" + today + "\"}"
            + "]"
        );

        new Select(driver.findElement(By.id("filterType"))).selectByVisibleText("Expense");
        String results = driver.findElement(By.id("transactionList")).getText();

        Assert.assertTrue(results.contains("Filter Expense Test"), "Expense transaction was not displayed!");
        Assert.assertFalse(results.contains("Filter Income Test"), "Income transaction appeared in Expense filter!");
    }
}