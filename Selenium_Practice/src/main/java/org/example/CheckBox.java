package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox
{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("http://www.google.com");
        Thread.sleep(2000);
        driver.navigate().to("https://demoqa.com/checkbox");

        WebElement home=driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div/div[2]/div[1]/div/div[3]/div/div/div/div/span[2]"));
        home.click();
        Thread.sleep(2000);

        WebElement document=home.findElement(By.xpath("//*[@id=\"root\"]/div/div/div/div[2]/div[1]/div/div[3]/div/div/div/div[3]/span[2]"));
        document.click();
        Thread.sleep(2000);
        WebElement workoffic=document.findElement(By.xpath("//*[@id=\"root\"]/div/div/div/div[2]/div[1]/div/div[3]/div/div/div/div[4]/span[3]"));
        if(workoffic.isDisplayed() && workoffic.isEnabled())
        {
            workoffic.click();
        }

    }
}
