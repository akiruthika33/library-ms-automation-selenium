package com.libraryms.common;

import com.libraryms.config.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {


    public void login(String emailAddress, String password) {
        WebDriver driver = DriverFactory.getDriver();
        WebElement emailAddressElement = driver.findElement(By.id("email"));
        WebElement passwordElement = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.xpath("//*[@id=\"login-form\"]/button"));

        emailAddressElement.sendKeys(emailAddress);
        passwordElement.sendKeys(password);
        loginButton.click();
    }

    public void adminLogin() {
        login("admin@library.com", "password");
        System.out.println("Login to admin user module");
    }

    public void viewerLogin() {
        login("viewer@library.com", "password");
        System.out.println("Login to viewer user module");
    }
}
