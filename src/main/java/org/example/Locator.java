package org.example;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class Locator
{
    public static void main(String[] args) throws InterruptedException
    {

        WebDriver driver=new ChromeDriver();
        driver.get("http://www.google.com");
        Thread.sleep(2000);


        driver.navigate().to("https://demoqa.com/text-box");

        //ID Locator
        WebElement name= driver.findElement(By.id("userName"));
        name.sendKeys("Navi");

        //Name Locator
//        WebElement email=driver.findElement(By.name(""))


        //class locator
//        WebElement email=driver.findElement(By.className("mr-sm-2"));
        WebElement email=driver.findElement(By.id("userEmail"));
        email.sendKeys("navi@gmail.com");

        //tag Locator
        WebElement currentAddress=driver.findElement(By.tagName("textarea"));
        currentAddress.sendKeys("Perumal kovil valasu,poosaripatti(g),Thirumalaigoundan valasu (po)");

        //cssSelecotr

        WebElement paddress=driver.findElement(By.cssSelector("#permanentAddress"));
        paddress.sendKeys("Oddanchatram ,Dindigul");

        Thread.sleep(3000);
        //IDSelector
        WebElement submit=driver.findElement(By.id("submit"));
        submit.click();

        //dynamic xpath
//        WebElement name1=driver.findElement(By.xpath("//input[@id='username' and @class='mr-sm-2'"));



    }
}
