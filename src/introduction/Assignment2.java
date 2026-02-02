package introduction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment2 {

    public static void main(String[] args) throws InterruptedException {
        
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/angularpractice/");
        driver.manage().window().maximize();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Mukesh");
        driver.findElement(By.xpath("//input[@name='email']")).sendKeys("Mukesh@gmail.com");
        driver.findElement(By.xpath("//input[@id='exampleInputPassword1']")).sendKeys("gmail.com");
        driver.findElement(By.xpath("//input[@id='exampleCheck1']")).click();

        // ✅ Correct way to handle dropdown
        WebElement gender = driver.findElement(By.id("exampleFormControlSelect1"));
        Select gdrdropdown = new Select(gender);
        gdrdropdown.selectByVisibleText("Female");  // You can use "Male" or "Female"

        driver.findElement(By.id("inlineRadio2")).click();
        driver.findElement(By.name("bday")).sendKeys("01012000");
        driver.findElement(By.xpath("//input[@value='Submit']")).click();
        
        Thread.sleep(2000);
        System.out.println(driver.findElement(By.cssSelector(".alert-success")).getText());

        driver.quit();
    }
}
