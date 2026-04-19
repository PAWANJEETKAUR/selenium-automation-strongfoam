package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTest {

    @Test
    public void verifyNavigation() {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://strongfoam.com/");

        String homeTitle = driver.getTitle();

        // Basic validation
        Assert.assertTrue(homeTitle.length() > 0, "Home page not loaded properly");

        driver.quit();
    }
}