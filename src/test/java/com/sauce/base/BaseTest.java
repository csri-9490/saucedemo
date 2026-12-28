package com.sauce.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.annotations.BeforeMethod;

import com.sauce.factory.DriverFactory;

import org.testng.annotations.AfterMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {

           DriverFactory.initializeDriver();

        getDriver().get("https://www.saucedemo.com/");
    }
    public WebDriver getDriver() {

        return DriverFactory.getDriver();
    }

   @AfterMethod(alwaysRun = true)
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}