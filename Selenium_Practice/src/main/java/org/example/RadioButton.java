package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("http://www.google.com");
        Thread.sleep(2000);
        driver.navigate().to("https://demoqa.com/radio-button");

        WebElement yes= driver.findElement(By.xpath("//*[@id=\"yesRadio\"]"));
        if(!yes.isSelected())
        {
            yes.click();
        }
        Thread.sleep(2000);
        if(yes.isSelected())
        {
            WebElement imp= driver.findElement(By.xpath("//*[@id=\"impressiveRadio\"]"));
           imp.click();
        }

        WebElement no=driver.findElement(By.xpath("//*[@id=\"noRadio\"]"));
        if(no.isEnabled())
        {
            System.out.println("No is enabled to click");
        }
        else {
            System.out.println("No is not enabled to click");
        }
    }
}
