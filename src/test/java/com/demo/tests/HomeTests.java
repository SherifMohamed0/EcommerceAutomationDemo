package com.demo.tests;

import config.ConfigReader;
import factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import pages.LoginPage;

public class HomeTests extends BaseTests{

    String username = ConfigReader.getProperty("username");
    String password = ConfigReader.getProperty("password");
    @Test
    private void testAddToCart(){
        WebDriver driver = DriverFactory.getDriver();
        LoginPage loginPage = new LoginPage(driver);
        String fisrProductName = "Sauce Labs Backpack";
        String secondProductName = "Sauce Labs Bolt T-Shirt";

        loginPage.enterUsername(username)
                .enterPassword(password)
                .clickLoginButton()
                .addProductToCart(fisrProductName)
                .addProductToCart(secondProductName)
                .removeProductFromCart(fisrProductName)
                .goToCartPage();
    }

    @Test
    public void testLogout(){
        WebDriver driver = DriverFactory.getDriver();
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername(username)
                .enterPassword(password)
                .clickLoginButton()
                .clickLogout();
    }
}
