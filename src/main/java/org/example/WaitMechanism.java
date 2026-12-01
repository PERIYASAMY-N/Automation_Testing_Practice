package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WaitMechanism
{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("http://www.google.com");
        Thread.sleep(2000);
        driver.navigate().to("https://qa.randomly.online/practice/dynamic?utm_source=chatgpt.com");

        WebElement load=driver.findElement(By.xpath("//*[@id=\"btn-load-delayed\"]"));
        if(load.isEnabled())
        {
            load.click();
            System.out.println("load button is enable and click it");
        }

        WebElement ntg= driver.findElement(By.xpath("//*[@id=\"root\"]/div/main/div[3]/div/div/section[1]/div/div[1]/div[1]/div[2]/div/span"));
        ntg.click();
    }

}
