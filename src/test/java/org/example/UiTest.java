package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;
import java.util.Map;

import static java.sql.DriverManager.getDriver;

public class UiTest {


        private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();
    String URL = "http://jenkins:8081";

    private WebDriver getDriver() {
        return driverThread.get();
    }

    private void initDriver(String browser) throws MalformedURLException {
        MutableCapabilities options;
        if ("edge".equalsIgnoreCase(browser)) {
            EdgeOptions edgeOptions = new EdgeOptions();
            edgeOptions.setCapability("browserVersion", "123.0"); // версия Edge из browsers.json
            options = edgeOptions;
        } else {
            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.setCapability("browserVersion", "128.0"); // версия Chrome из browsers.json
            options = chromeOptions;
        }

        options.setCapability("selenoid:options", Map.of(
                "enableVNC", true,
                "enableVideo", false
        ));

        driverThread.set(new RemoteWebDriver(URI.create("http://selenoid:4444/wd/hub").toURL(), options));
    }

   ;
    WebDriverWait wait;
    @BeforeEach
    public void setUp() throws MalformedURLException {
        String browser = System.getProperty("browser", "chrome");
        initDriver(browser);
        wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
    }
@Test
    public void test1(){
    getDriver().get(URL);
    WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='num1']")));
element.clear();
element.sendKeys("5");
    WebElement element1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='num2']")));
    element1.clear();
    element1.sendKeys("4");

    getDriver().findElement(By.id("btn-add")).click();
    wait.until(ExpectedConditions.textToBe(By.id("result"), "9"));

    String result = getDriver().findElement(By.id("result")).getText();
    Assertions.assertEquals("9", result);
}
    @AfterEach
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
        }
    }
}
