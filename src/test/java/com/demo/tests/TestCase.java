package com.demo.tests;

import config.ConfigReader;
import factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public  class TestCase extends BaseTests {
    String baseURL = ConfigReader.getProperty("baseUrl");
    private WebDriver driver;
    @Test
    public void firstTest()
    {
      //  driver.get(baseURL);


        System.out.println(baseURL);
    }
}
