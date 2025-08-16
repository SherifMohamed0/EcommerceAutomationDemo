package com.demo.tests;

import config.ConfigReader;
import factory.DriverFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTests {
    String browserName = ConfigReader.getProperty("browser");
    String baseURL = ConfigReader.getProperty("baseUrl");
    @BeforeMethod
    public void setUp(){
        DriverFactory.initDriver(browserName);
        DriverFactory.getDriver().get(baseURL);
    }

//    @AfterMethod
//    public void tearDown(){
//        DriverFactory.quitDriver();
//    }
}
