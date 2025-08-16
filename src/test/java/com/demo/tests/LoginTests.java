package com.demo.tests;

import config.ConfigReader;
import factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTests extends BaseTests {

    private String username = ConfigReader.getProperty("username");
    private String password = ConfigReader.getProperty("password");

    @Test
    public void testValidLogin(){
        WebDriver driver = DriverFactory.getDriver();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(username).enterPassword(password)
                .clickLoginButton();

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        System.out.println(driver.getCurrentUrl());
    }
}
