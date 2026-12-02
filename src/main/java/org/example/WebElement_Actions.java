package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Keys;
public class WebElement_Actions
{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("http://www.google.com");
        Thread.sleep(2000);
        driver.navigate().to("https://demoqa.com/text-box");


        WebElement name= driver.findElement(By.id("userName"));
        name.sendKeys("Navi",Keys.ENTER);

        WebElement email=driver.findElement(By.id("userEmail"));
        email.sendKeys("navi@gmail.com");

        // sendkeys to select all the text and to change the new text
        email.sendKeys(Keys.CONTROL +"a");
        Thread.sleep(5000);
        email.sendKeys(Keys.BACK_SPACE);
        Thread.sleep(2000);
        email.sendKeys("Navi@gmail.com");


        //getText()

        System.out.println(name.getText());
        System.out.println("get the attribute  :  "+name.getAttribute("id"));
        System.out.println("get the attribute  :  "+name.getAttribute("value"));//get the value
    }
}
