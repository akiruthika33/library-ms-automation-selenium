package com.libraryms;
import junit.framework.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AdminModule {
    public static void main(String[] args) {

        String url = "https://nmkyuppie.github.io/library-management-demo/";
        System.setProperty("webdriver.chrome.driver", ".\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get(url);
        System.out.println("The Application is launched successfully");
        driver.manage().window().maximize();
        System.out.println("The browser window is maximized");

        WebElement emailAddress = driver.findElement(By.id("email"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.xpath("//*[@id=\"login-form\"]/button"));


        emailAddress.sendKeys("admin@library.com");
        password.sendKeys("password");
        loginButton.click();
        System.out.println("Login to admin user module");
        WebElement viewButton = driver.findElement(By.xpath("//*[@id=\"users-tbody\"]/tr[1]/td[4]/div/button[1]"));
        viewButton.click();
        System.out.println("View the user details is displayed successfully");
        WebElement editButton = driver.findElement(By.xpath("//*[@id=\"users-tbody\"]/tr[1]/td[4]/div/button[2]"));
        System.out.println("Edit Admin user frame is enabled successfully");
        //Add User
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
    //Delete Admin User restriction


    }
}

