
package com.expensemate.tests;

import java.nio.file.Paths;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ExpenseMateLaunchTest {

    @Test
    public void launchExpenseMateTest() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            String websitePath = Paths.get(
                System.getProperty("user.home"),
                "Desktop",
                "ExpenseMate-Project",
                "Website",
                "index.html"
            ).toUri().toString();

            driver.get(websitePath);

            String actualTitle = driver.getTitle();

            System.out.println("Website Title: " + actualTitle);

            Assert.assertTrue(
                actualTitle.contains("ExpenseMate"),
                "ExpenseMate website did not open!"
            );

            System.out.println("PASS: ExpenseMate Launch Test");

        } finally {
            driver.quit();
        }
    }
}
