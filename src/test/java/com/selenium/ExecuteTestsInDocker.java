package com.selenium;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ExecuteTestsInDocker {

    @Test(dataProvider = "getData")
    public void localTest(String browser) throws Exception {

        WebDriver driver;

        if (browser.equalsIgnoreCase("chrome")) {

            ChromeOptions options = new ChromeOptions();

            driver = new RemoteWebDriver(
                    new URL("http://localhost:4444"),
                    options);

        } else {

            FirefoxOptions options = new FirefoxOptions();

            driver = new RemoteWebDriver(
                    new URL("http://localhost:4444"),
                    options);
        }

        driver.get("https://google.com");

        System.out.println("Title is : " + driver.getTitle());

        Thread.sleep(10000);

        driver.quit();
    }

    @DataProvider(parallel = true)
    public Object[][] getData() {

        return new Object[][] {
                {"chrome"},
                {"firefox"}
        };
    }
}