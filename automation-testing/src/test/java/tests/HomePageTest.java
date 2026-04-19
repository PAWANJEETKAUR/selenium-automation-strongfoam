package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest {

    @Test
    public void verifyHomePage() {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://strongfoam.com/");

        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

        // REAL QA CHECK (important)
        Assert.assertTrue(title.contains("Strong"), "Title mismatch!");

        driver.quit();
    }
}