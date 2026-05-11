package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

/**
 * Author : Gautham Sankar
 **/
public class SampleSelenium {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        try{
            driver.get("https://www.selenium.dev/selenium/web/web-form.html");
            driver.getTitle();
            driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(1));

            WebElement textBox = driver.findElement(By.name("my-text"));
            WebElement submitButton = driver.findElement(By.cssSelector("button"));

            textBox.sendKeys("Selenium");
            submitButton.click();

            WebElement message = driver.findElement(By.id("message"));
            System.out.println(message.getText());

//            driver.get("https://www.google.com");
//            WebElement searchBox = driver.findElement(By.name("q"));
//            searchBox.sendKeys("Selenium Automation");
//            searchBox.submit();
//            System.out.println("Page URL is : "+driver.getTitle());
        }catch(Exception e){
            System.out.println(e);
        }finally{
            driver.quit();
        }
    }
}
