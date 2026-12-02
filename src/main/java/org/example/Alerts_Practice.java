package org.example;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class Alerts_Practice
{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("http://www.google.com");
        Thread.sleep(2000);
        driver.navigate().to("https://demoqa.com/alerts");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //simple alert
        WebElement simpleok = driver.findElement(By.xpath("//*[@id=\"alertButton\"]"));

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        simpleok.click();
        Thread.sleep(2000);
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert should be clciked");
        alert.accept();


        // alert with wait
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

        WebElement confom=driver.findElement(By.id("timerAlertButton"));
        confom.click();
        Thread.sleep(2000);
        Alert alert1=wait.until(ExpectedConditions.alertIsPresent());
        alert1.accept();

        // conformation alert
        WebElement conform=driver.findElement(By.cssSelector("#confirmButton"));
        conform.click();
        Thread.sleep(2000);

        Alert alert2=driver.switchTo().alert();
        System.out.println(alert2.getText());
        alert2.dismiss();

        //prompt alert

        WebElement prompt=driver.findElement(By.cssSelector("#promtButton"));
        prompt.click();
        Thread.sleep(2000);
        Alert alert3=driver.switchTo().alert();
        alert3.sendKeys("Navin");
        alert3.accept();



    }
}
