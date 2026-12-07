package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Mouse_Action
{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        Thread.sleep(2000);


        driver.get("https://vinothqaacademy.com/mouse-event/");

       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //mouse hower
        Actions act=new Actions(driver);

        WebElement about=driver.findElement(By.xpath("//*[@id=\"header\"]/div[2]/div/div/div[3]/div[2]/div[2]/ul/li[4]/a"));
        WebElement online= driver.findElement(By.xpath("//*[@id=\"header\"]/div[2]/div/div/div[3]/div[2]/div[2]/ul/li[4]/ul/li[3]/a"));

        act.moveToElement(about).moveToElement(online).click().build().perform();
        Thread.sleep(2000);


        // right clcik
        WebElement right= driver.findElement(By.xpath("//*[@id=\"rightBtn\"]"));
        act.contextClick(right).perform();


        //double click

        WebElement doubleclick= driver.findElement(By.xpath("//*[@id=\"doubleBtn\"]"));
        act.doubleClick(doubleclick);



    }
}
