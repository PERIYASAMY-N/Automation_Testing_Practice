package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Frame
{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("http://www.google.com");
        Thread.sleep(2000);
        driver.navigate().to("https://ui.vision/demo/webtest/frames/");
        WebElement frame1=driver.findElement(By.xpath("/html/frameset/frame[1]"));
        driver.switchTo().frame(frame1);
        WebElement  f1text=driver.findElement(By.xpath("//*[@id=\"id1\"]/div/input"));
        f1text.sendKeys("Navin");
        driver.switchTo().defaultContent();

        driver.switchTo().frame(1);
        WebElement f2=driver.findElement(By.cssSelector("#id2 > div > input[type=text]"));
        f2.sendKeys("Periyasamy");
        driver.switchTo().defaultContent();


        WebElement frame3= driver.findElement(By.xpath("/html/frameset/frameset/frame[2]"));;
        driver.switchTo().frame(frame3);

        WebElement f3= driver.findElement(By.xpath("//*[@id=\"id3\"]/div/input"));
        f3.sendKeys("Madam");


        //innerFrame
        WebElement inner = driver.findElement(By.xpath("/html/body/center/iframe"));
        driver.switchTo().frame(inner);

//        driver.switchTo().frame(0);
        WebElement form = driver.findElement(
                By.xpath("//div[@id='i9' and @role='radio']")
        );

        form.click();
        driver.switchTo().parentFrame();
        f3.sendKeys(Keys.CONTROL+"a");




    }
}
