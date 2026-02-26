package com.softserve.academy;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreenCityValidRegistrationTest {

    private static WebDriver driver;

    @BeforeAll
    static void setUp() {
        driver = WebDriverManager.chromedriver().create();
        driver.manage().window().maximize();
    }

    @BeforeEach
    void openUrl() {
        driver.navigate().to("https://www.greencity.cx.ua/#/greenCity");
    }

    @Test
    void shouldRegisterWithValidData() throws InterruptedException {
        driver.findElement(By.cssSelector(".header_sign-up-btn > span")).click();

        Thread.sleep(1000);
        driver.findElement(By.id("email")).click();
        driver.findElement(By.id("email")).sendKeys("testData" + System.currentTimeMillis() + "@gmail.com");
        driver.findElement(By.id("firstName")).click();
        driver.findElement(By.id("firstName")).sendKeys("Anna User");
        driver.findElement(By.id("password")).click();
        driver.findElement(By.id("password")).sendKeys("TestPass12345!");
        driver.findElement(By.id("repeatPassword")).click();
        driver.findElement(By.id("repeatPassword")).sendKeys("TestPass12345!");

        WebElement btnSubmit = driver.findElement(By.cssSelector(".greenStyle"));
        if (btnSubmit.isEnabled()) {
            btnSubmit.click();
        }
        driver.findElement(By.cssSelector(".greenStyle")).click();

        Thread.sleep(1000);
        String msg = driver.findElement(By.cssSelector(".mdc-snackbar__label")).getText();
        String expectedMsg = "Congratulations! You have successfully registered on the site. Please confirm your email address in the email box.";

        assertEquals(expectedMsg, msg.trim());
    }


    @AfterAll
    static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
