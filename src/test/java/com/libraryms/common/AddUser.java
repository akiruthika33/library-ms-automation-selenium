package com.libraryms.common;

import com.libraryms.config.DriverFactory;
import junit.framework.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddUser {
    public void addNewUser()
    {
        //Add User
        WebDriver driver = DriverFactory.getDriver();
        WebElement addFullName = driver.findElement(By.id("user-name"));
        WebElement addEmail = driver.findElement(By.id("user-email"));
        WebElement addPassword = driver.findElement(By.id("user-password"));

        addFullName.sendKeys("Asin");
        String adminEmailData = "admin@library.com";
        String emailData = "admins@library.com";
        addEmail.sendKeys(emailData);
        addPassword.sendKeys("password");
        WebElement addUserButton = driver.findElement(By.id("user-submit-btn"));
        addUserButton.click();
        Alert alert;
        if (adminEmailData == emailData) {
            System.out.println("Alert message validation-Already in Use");
            alert = driver.switchTo().alert();
            String alertText = alert.getText();
            alert.accept();
        } else {
            System.out.println("Successful Message alert message validation");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            Alert alert1 = wait.until(ExpectedConditions.alertIsPresent());
            String actual = alert1.getText();
            System.out.println("Alert text: [" + actual + "]");
            String expected = "New admin user successfully added!";
            Assert.assertEquals(expected, actual);
            alert1.accept();

        }
    }

}
