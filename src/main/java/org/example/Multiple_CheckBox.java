package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;
public class Multiple_CheckBox
{
    public static void main(String[] args)throws InterruptedException
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.qa-practice.com/elements/checkbox/mult_checkbox");

        List<WebElement> multipleCheckbox = driver.findElements(By.xpath("//input[@class='form-check-input' and  @type='checkbox']"));
        for(int i=0;i<multipleCheckbox.size()-1;i++)
        {
            multipleCheckbox.get(i).click();
            Thread.sleep(2000);

        }
        for(int i=0;i<multipleCheckbox.size();i++)
        {
            if(multipleCheckbox.get(i).isSelected())
            {
                multipleCheckbox.get(i).click();
                Thread.sleep(2000)  ;
            }

        }
    }


}
