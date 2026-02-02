package introduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver drivers = new ChromeDriver();
		drivers.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		drivers.get("https://rahulshettyacademy.com/locatorspractice/");
		drivers.findElement(By.id("inputUsername")).sendKeys("Mukesh");
		drivers.findElement(By.name("inputPassword")).sendKeys("Password");
		drivers.findElement(By.className("submit")).click();
		System.out.println(drivers.findElement(By.cssSelector("p.error")).getText());
		drivers.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(2000);
		drivers.findElement(By.cssSelector("input[placeholder='Name']")).sendKeys("Mukesh");
		drivers.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("mukesh@gmail.com");
		drivers.findElement(By.xpath("//form/input[3]")).sendKeys("7384673645");
		drivers.findElement(By.cssSelector("button.reset-pwd-btn")).click();
		System.out.println(drivers.findElement(By.className("infoMsg")).getText());
		String inputpass = drivers.findElement(By.className("infoMsg")).getText().split("'")[1];
		System.out.println("Extracted Password: " + inputpass);
		drivers.findElement(By.cssSelector("button[class='go-to-login-btn']")).click();
		Thread.sleep(2000);
		
		drivers.findElement(By.id("inputUsername")).sendKeys("Mukesh");
		drivers.findElement(By.name("inputPassword")).sendKeys(inputpass);
		drivers.findElement(By.cssSelector("input[id='chkboxOne']")).click();
		drivers.findElement(By.cssSelector("input[id='chkboxTwo']")).click();
		Thread.sleep(2000);
		drivers.findElement(By.className("submit")).click();
		Thread.sleep(2000);
		Assert.assertEquals(drivers.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
		Assert.assertEquals(drivers.findElement(By.cssSelector("div[class='login-container'] h2")).getText(), "Hello Mukesh,");
		drivers.findElement(By.cssSelector("button[class='logout-btn']")).click();
		drivers.close();
	}

}
