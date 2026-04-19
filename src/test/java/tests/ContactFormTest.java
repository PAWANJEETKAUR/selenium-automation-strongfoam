package tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactFormTest {

    @Test
    public void contactPageBasicValidation() {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Open page
            driver.get("https://strongfoam.com/contact/");

            // Wait for page load
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

            // Print debug info
            System.out.println("URL: " + driver.getCurrentUrl());
            System.out.println("TITLE: " + driver.getTitle());

            // Check ALL input fields exist (IMPORTANT DEBUG STEP)
            List<WebElement> inputs = driver.findElements(By.tagName("input"));
            System.out.println("Total input fields found: " + inputs.size());

            for (int i = 0; i < inputs.size(); i++) {
                System.out.println("Input " + i + ": " + inputs.get(i).getAttribute("outerHTML"));
            }

            // Check textarea fields
            List<WebElement> textareas = driver.findElements(By.tagName("textarea"));
            System.out.println("Total textareas found: " + textareas.size());

            // BASIC ASSERTION (page is alive)
            Assert.assertTrue(driver.getTitle().length() > 0, "Page did not load properly");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}