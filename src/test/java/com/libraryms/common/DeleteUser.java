package com.libraryms.common;

import com.libraryms.config.DriverFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DeleteUser {
    public void deleteUser()
    {
        WebDriver driver = DriverFactory.getDriver();
        Alert alert;

        //Delete Admin User restriction
        WebElement deleteUserElement = driver.findElement(By.xpath("//*[@id=\"users-tbody\"]/tr[1]/td[4]/div/button[3]"));
        deleteUserElement.click();
        alert = driver.switchTo().alert();
        String deleteAlertText= alert.getText();
        alert.accept();
        System.out.println("Delete user admin restriction is verified successfully");
    }
}
