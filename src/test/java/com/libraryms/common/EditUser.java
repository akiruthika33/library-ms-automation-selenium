package com.libraryms.common;

import com.libraryms.config.DriverFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EditUser {
    public void editUser()
    {
        WebDriver driver = DriverFactory.getDriver();
        //Edit User
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        WebElement editButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"users-tbody\"]/tr[2]/td[4]/div/button[2]")));
        editButton.click();
        System.out.println("Edit Admin user frame opened successfully");
        //To choose file
        WebElement hiddenInput = driver.findElement(By.cssSelector("input[type='file']"));
       ((JavascriptExecutor) driver).executeScript("arguments[0].style.display='block';", hiddenInput);
        hiddenInput.sendKeys("C:\\Users\\manikandan\\kiruthika_image.jpeg");
        System.out.println("Profile photo uploaded successfully");

        // Click Update User
        WebElement updateUser = wait.until(ExpectedConditions.elementToBeClickable(By.id("user-submit-btn")));
        updateUser.click();
        Alert alert ;
        alert = driver.switchTo().alert();
        String deleteAlertText= alert.getText();
        alert.accept();
        System.out.println("User updated successfully");

    }
}

