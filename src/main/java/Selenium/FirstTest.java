package Selenium;

/**
 * Author : Gautham Sankar
 **/
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class FirstTest {
    public static void main(String[] args) {
        // 1. Initialize the Chrome Driver
        WebDriver driver = new ChromeDriver();

        try {
            // 2. Navigate to a website
            driver.get("https://www.google.com");

            // 3. Find the search box (Manual QA skill: identifying the element)
            WebElement searchBox = driver.findElement(By.name("q"));
            List<WebElement> elements = driver.findElements(By.name("q"));

            // 4. Perform action (Coding skill: sending keys)
            searchBox.sendKeys("Selenium Automation");
            searchBox.submit();

            // 5. Verification
            System.out.println("Page title is: " + driver.getTitle());
            System.out.println("elements = " + elements);
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            // 6. Always close the browser
            driver.quit();
        }
    }
}
