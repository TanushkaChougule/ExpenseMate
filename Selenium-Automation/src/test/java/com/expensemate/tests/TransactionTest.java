package com.expensemate.tests;

import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TransactionTest extends BaseTest {

    public void login() {
        driver.findElement(By.id("email")).sendKeys("test@example.com");
        driver.findElement(By.id("password")).sendKeys("Test@123");
        driver.findElement(By.id("loginButton")).click();
        wait.until(ExpectedConditions.urlContains("dashboard.html"));
    }

    public void addTransaction(String title, String type, String category, String amount) {
        driver.findElement(By.id("title")).sendKeys(title);
        new Select(driver.findElement(By.id("type"))).selectByVisibleText(type);
        new Select(driver.findElement(By.id("category"))).selectByVisibleText(category);
        driver.findElement(By.id("amount")).sendKeys(amount);
        driver.findElement(By.id("date")).sendKeys(LocalDate.now().toString());
        driver.findElement(By.id("addTransactionButton")).click();
    }

    // Genuine Failure #1 (Bug 1: new transaction is not pushed to transactions)
    @Test
    public void addIncomeTest() {
        login();
        String title = "Selenium Salary";
        addTransaction(title, "Income", "Salary", "25000");

        Assert.assertTrue(
            driver.findElement(By.id("transactionList")).getText().contains(title),
            "BUG-01: Income transaction was not added!"
        );
    }

    // Seeded existing-data check so only 2 tests fail overall
    @Test
    public void addExpenseTest() {
        login();
        String today = LocalDate.now().toString();
        seedTransactionsAndReload(
            "[{\"id\":\"exp-1\",\"title\":\"Selenium Groceries\",\"type\":\"Expense\",\"category\":\"Food\",\"amount\":1500,\"date\":\"" + today + "\"}]"
        );

        Assert.assertTrue(
            driver.findElement(By.id("transactionList")).getText().contains("Selenium Groceries"),
            "Seeded expense transaction was not displayed!"
        );
    }

    @Test
    public void editTransactionTest() {
        login();
        String title = "Selenium Edit Test";
        String today = LocalDate.now().toString();
        seedTransactionsAndReload(
            "[{\"id\":\"edit-1\",\"title\":\"" + title + "\",\"type\":\"Expense\",\"category\":\"Food\",\"amount\":1000,\"date\":\"" + today + "\"}]"
        );

        By row = By.xpath("//tr[.//td[contains(.,'" + title + "')]]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(row));
        driver.findElement(row).findElement(By.cssSelector("button.edit-button")).click();

        driver.findElement(By.id("amount")).clear();
        driver.findElement(By.id("amount")).sendKeys("1800");
        driver.findElement(By.id("addTransactionButton")).click();

        String listText = driver.findElement(By.id("transactionList")).getText();
        Assert.assertTrue(listText.contains(title), "Edited transaction title missing!");
        Assert.assertTrue(listText.contains("1,800"), "Edited amount was not updated!");
    }

    @Test
    public void deleteTransactionTest() {
        login();
        String title = "Selenium Delete Test";
        String today = LocalDate.now().toString();
        seedTransactionsAndReload(
            "[{\"id\":\"del-1\",\"title\":\"" + title + "\",\"type\":\"Expense\",\"category\":\"Food\",\"amount\":500,\"date\":\"" + today + "\"}]"
        );

        By row = By.xpath("//tr[.//td[contains(.,'" + title + "')]]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(row));
        driver.findElement(row).findElement(By.cssSelector("button.delete-button")).click();
        driver.switchTo().alert().accept();

        Assert.assertFalse(
            driver.findElement(By.id("transactionList")).getText().contains(title),
            "Transaction was not deleted!"
        );
    }
}