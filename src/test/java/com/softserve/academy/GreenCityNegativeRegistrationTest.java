package com.softserve.academy;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.*;

class GreenCityNegativeRegistrationTest {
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
    void shouldNotRegisterWithInvalidEmail() throws InterruptedException {
        driver.findElement(By.cssSelector(".header_sign-up-btn > span")).click();

        Thread.sleep(1000);
        driver.findElement(By.id("email")).click();
        driver.findElement(By.id("email")).sendKeys("testData");
        driver.findElement(By.id("firstName")).click();
        //or click TAB
       // driver.findElement(By.id("email")).sendKeys(Keys.TAB);

        WebElement btnSubmit = driver.findElement(By.cssSelector(".greenStyle"));
        boolean isDisabled = !btnSubmit.isEnabled();

        Thread.sleep(1000);
        String msgEmailError = driver.findElement(By.id("email-err-msg")).getText();
        String expectedMsg = "Please check that your e-mail address is indicated correctly";

        assertTrue(isDisabled);
        assertTrue(msgEmailError.contains("Please check"));
        assertEquals(expectedMsg, msgEmailError);
    }

    @AfterAll
    static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
