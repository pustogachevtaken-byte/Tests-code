package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


import java.time.Duration;

public class UiTest {
    WebDriver driver;
    String URL = "http://localhost:8081";
    WebDriverWait wait;

    @BeforeEach
    public void setUp(){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
@Test
    public void test1(){
    driver.get(URL);
    WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[placeholder='Первое число']")));
element.clear();
element.sendKeys("5");
    WebElement element1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[placeholder='Второе число']")));
    element1.clear();
    element1.sendKeys("4");

    driver.findElement(By.id("btn-add")).click();
    wait.until(ExpectedConditions.textToBe(By.id("result"), "9"));

    String result = driver.findElement(By.id("result")).getText();
    Assertions.assertEquals("9", result);
}
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
