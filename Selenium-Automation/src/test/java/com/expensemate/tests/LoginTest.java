
package com.expensemate.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // Test Case 1: Valid Login
    @Test
    public void validLoginTest() {

        driver.findElement(By.id("email"))
              .sendKeys("test@example.com");

        driver.findElement(By.id("password"))
              .sendKeys("Test@123");

        driver.findElement(By.id("loginButton")).click();

        wait.until(ExpectedConditions.urlContains("dashboard.html"));

        Assert.assertTrue(
            driver.getCurrentUrl().contains("dashboard.html"),
            "Valid login failed!"
        );

        System.out.println("PASS: Valid Login");
    }

    // Test Case 2: Invalid Login
    @Test
    public void invalidLoginTest() {

        driver.findElement(By.id("email"))
              .sendKeys("wrong@example.com");

        driver.findElement(By.id("password"))
              .sendKeys("Wrong123");

        driver.findElement(By.id("loginButton")).click();

        boolean errorDisplayed = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("loginError")
            )
        ).isDisplayed();

        Assert.assertTrue(
            errorDisplayed,
            "Invalid login error message was not displayed!"
        );

        System.out.println("PASS: Invalid Login");
    }
}
