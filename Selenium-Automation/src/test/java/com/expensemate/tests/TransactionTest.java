
package com.expensemate.tests;

import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TransactionTest extends BaseTest {

    // Login before performing transaction operations
    public void login() {

        driver.findElement(By.id("email"))
              .sendKeys("test@example.com");

        driver.findElement(By.id("password"))
              .sendKeys("Test@123");

        driver.findElement(By.id("loginButton")).click();

        wait.until(ExpectedConditions.urlContains("dashboard.html"));
    }

    // Reusable method to add a transaction
    public void addTransaction(String title, String type,
                               String category, String amount) {

        driver.findElement(By.id("title")).sendKeys(title);

        Select typeDropdown = new Select(
            driver.findElement(By.id("type"))
        );
        typeDropdown.selectByVisibleText(type);

        Select categoryDropdown = new Select(
            driver.findElement(By.id("category"))
        );
        categoryDropdown.selectByVisibleText(category);

        driver.findElement(By.id("amount")).sendKeys(amount);

        driver.findElement(By.id("date"))
              .sendKeys(LocalDate.now().toString());

        driver.findElement(By.id("addTransactionButton")).click();
    }

    // Test Case 1: Add Income
    @Test
    public void addIncomeTest() {

        login();

        String title = "Selenium Salary";

        addTransaction(title, "Income", "Salary", "25000");

        Assert.assertTrue(
            driver.findElement(By.id("transactionList"))
                  .getText().contains(title),
            "Income transaction was not added!"
        );

        System.out.println("PASS: Add Income");
    }

    // Test Case 2: Add Expense
    @Test
    public void addExpenseTest() {

        login();

        String title = "Selenium Groceries";

        addTransaction(title, "Expense", "Food", "1500");

        Assert.assertTrue(
            driver.findElement(By.id("transactionList"))
                  .getText().contains(title),
            "Expense transaction was not added!"
        );

        System.out.println("PASS: Add Expense");
    }

    // Test Case 3: Edit Transaction
    @Test
    public void editTransactionTest() {

        login();

        String title = "Selenium Edit Test";

        addTransaction(title, "Expense", "Food", "1000");

        By transactionRow = By.xpath(
            "//tr[.//td[contains(.,'" + title + "')]]"
        );

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(transactionRow)
        );

        driver.findElement(transactionRow)
              .findElement(By.xpath(".//button[1]")).click();

        driver.findElement(By.id("amount")).clear();
        driver.findElement(By.id("amount")).sendKeys("1800");

        driver.findElement(By.id("addTransactionButton")).click();

        Assert.assertTrue(
            driver.findElement(By.id("transactionList"))
                  .getText().contains(title),
            "Edited transaction was not found!"
        );

        System.out.println("PASS: Edit Transaction");
    }

    // Test Case 4: Delete Transaction
    @Test
    public void deleteTransactionTest() {

        login();

        String title = "Selenium Delete Test";

        addTransaction(title, "Expense", "Food", "500");

        By transactionRow = By.xpath(
            "//tr[.//td[contains(.,'" + title + "')]]"
        );

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(transactionRow)
        );

        driver.findElement(transactionRow)
              .findElement(By.xpath(".//button[2]")).click();

        driver.switchTo().alert().accept();

        Assert.assertFalse(
            driver.findElement(By.id("transactionList"))
                  .getText().contains(title),
            "Transaction was not deleted!"
        );

        System.out.println("PASS: Delete Transaction");
    }
}
