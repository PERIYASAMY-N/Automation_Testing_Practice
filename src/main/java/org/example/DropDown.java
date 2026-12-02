package org.example;
import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class DropDown
{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("http://www.google.com");
        Thread.sleep(2000);
        driver.navigate().to("https://testautomationpractice.blogspot.com/");

        WebElement dropdown=driver.findElement(By.xpath("//*[@id=\"country\"]"));
        Select drop=new Select(dropdown);

        //selectByVisibleText();
        //selectByVisibleValues();
        //selectbyIndex();

        drop.selectByVisibleText("India");

        drop.selectByValue("uk");
        drop.selectByIndex(5);


        List<WebElement> option=drop.getOptions();
        System.out.println("option");
        System.out.println(option.get(5).getText());


    }

}
