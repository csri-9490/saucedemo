package com.sauce.factory;


import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    public static void initializeDriver() {

        String browser = System.getProperty("browser", "chrome");

boolean isCI = "true".equalsIgnoreCase(
        System.getenv("GITHUB_ACTIONS"));

boolean headless = Boolean.parseBoolean(
        System.getProperty("headless", String.valueOf(isCI)));

System.out.println("Browser: " + browser);
System.out.println("Headless: " + headless);
System.out.println("GitHub Actions: " + isCI);

        switch (browser.toLowerCase()) {

            case "chrome":

                ChromeOptions chromeOptions = new ChromeOptions();

                if (headless) {
                    chromeOptions.addArguments("--headless=new");
                    chromeOptions.addArguments("--disable-dev-shm-usage");
                    chromeOptions.addArguments("--window-size=1920,1080");
                }

                driver.set(new ChromeDriver(chromeOptions));
                break;

            case "firefox":

                FirefoxOptions firefoxOptions = new FirefoxOptions();

                if (headless) {
                    firefoxOptions.addArguments("-headless");
                }

                driver.set(new FirefoxDriver(firefoxOptions));
                break;

            case "edge":

                EdgeOptions edgeOptions = new EdgeOptions();

                if (headless) {
                    edgeOptions.addArguments("--headless=new");
                    edgeOptions.addArguments("--disable-dev-shm-usage");
                    edgeOptions.addArguments("--window-size=1920,1080");
                }

                driver.set(new EdgeDriver(edgeOptions));
                break;

            default:

                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser);
        }
    }

    public static WebDriver getDriver() {

        return driver.get();
    }

    public static void quitDriver() {

        try {
            if (driver.get() != null) {
                driver.get().quit();
            }
        } finally {
            driver.remove();
        }
    }
}

