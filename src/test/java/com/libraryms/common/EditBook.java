package com.libraryms.common;

import com.libraryms.config.DriverFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EditBook {
    public void editBook()
    {
        WebDriver driver = DriverFactory.getDriver();
        //Edit book in books page
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement editBooksElement = wait.until(ExpectedConditions.elementToBeClickable((By.xpath("//*[@id=\"books-tbody\"]/tr[3]/td[7]/div/button[1]"))));
        editBooksElement.click();
        System.out.println("Edit book page is enabled successfully");

        //To choose Dropdown Values
        WebElement genreDropdownElement = driver.findElement(By.id("book-genre"));
        Select selectDropdown = new Select(genreDropdownElement);
        selectDropdown.selectByValue("Non-Fiction");
        System.out.println("Genre Dropdown Value selected successfully");

        //To choose multiple option in the tag
        WebElement tagsElement = driver.findElement(By.id("book-tags"));
        Select selectTags = new Select(tagsElement);
        selectTags.selectByIndex(5);
        selectTags.selectByValue("Classic");
        System.out.println("Multiple tag values selected successfully");

        //To choose published Date
        WebElement dateElement = driver.findElement(By.id("book-published"));
        dateElement.sendKeys("07-07-2026");
        System.out.println("Date Entered Successfully");

        //Update book button
        WebElement updateBookButtonElement = driver.findElement(By.id("book-submit-btn"));
        updateBookButtonElement.click();
        Alert alert;
        alert = driver.switchTo().alert();
        String deleteAlertText= alert.getText();
        alert.accept();
        System.out.println("Book details updated successfully");
    }
}
