package com.libraryms.common;

import com.libraryms.config.DriverFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class ResetData {
    public void resetData()
    {
        WebDriver driver = DriverFactory.getDriver();
        //Reset data
        Alert alert;
        WebElement resetDataElement = driver.findElement(By.xpath("//*[@id=\"reset-container\"]/button"));
        resetDataElement.click();

        alert = driver.switchTo().alert();
        String alertText = alert.getText();
        alert.accept();
        System.out.println("Data reset done successfully");
    }

}
