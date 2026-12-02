package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedCondition;
import java.time.Duration;
public class WaitMechanism
{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("http://www.google.com");
        Thread.sleep(2000);
        driver.navigate().to("https://qa.randomly.online/practice/dynamic?utm_source=chatgpt.com");

        //implicit wait
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));

        //explicit wait
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));

        WebElement load=wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-load-delayed")) );
        System.out.println(load.getText());
            load.click();

            System.out.println("load button is enable and click it  " );


        WebElement ntg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[normalize-space()='I am Here now !']")));
        ntg.click();


        //Fluentwait
        FluentWait<WebDriver> wait1=new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class);

        WebElement ele=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='navin']")));//sample

    }

}
