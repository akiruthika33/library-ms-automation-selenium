package com.libraryms;
import com.libraryms.common.AddUser;
import com.libraryms.common.DeleteUser;
import com.libraryms.common.EditUser;
import com.libraryms.common.LoginPage;
import com.libraryms.common.ResetData;
import com.libraryms.config.DriverFactory;
import com.libraryms.constants.AppConstants;

import junit.framework.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Application {
    public static void main(String[] args) {

        WebDriver driver = DriverFactory.getDriver();
        driver.get(AppConstants.URL);
        System.out.println("The Application is launched successfully");
        driver.manage().window().maximize();
        System.out.println("The browser window is maximized");

        //Login Page
        LoginPage loginPage = new LoginPage();
        loginPage.adminLogin();

        WebElement viewButton = driver.findElement(By.xpath("//*[@id=\"users-tbody\"]/tr[1]/td[4]/div/button[1]"));
        viewButton.click();
        System.out.println("View the user details is displayed successfully");

        //Add new User
        AddUser addUser = new AddUser();
        addUser.addNewUser();

        //Reset Data
        ResetData resetDataObj = new ResetData();
        resetDataObj.resetData();

        //Delete admin user
        DeleteUser deleteUserObj = new DeleteUser();
        deleteUserObj.deleteUser();

        //Edit User
        EditUser editUserObj = new EditUser();
        editUserObj.editUser();

        //Books Page
        WebElement booksHeaderElement = driver.findElement(By.xpath("/html/body/header/nav/a[2]"));
        booksHeaderElement.click();
        System.out.println("User Moved to books page");










    }
}

