package com.swaglabs.base;

import org.openqa.selenium.WebDriver;
import com.swaglabs.factory.DriverFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;
    private DriverFactory driverFactory;
    @BeforeMethod
    public void setUp()
    {
        driverFactory = new DriverFactory();
        driver = driverFactory.initializeDriver();
        driver.get("https://www.saucedemo.com/");

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown()
    {
        if (driverFactory != null)
        {driverFactory.quitDriver();}
    }
}

