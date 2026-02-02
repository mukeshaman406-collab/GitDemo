package introduction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Staticdropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		WebElement staticDN = driver.findElement(By.name("ctl00$mainContent$DropDownListCurrency"));
		
		Select SDN = new Select(staticDN);
		
		SDN.selectByIndex(3);
		
		SDN.selectByVisibleText("AED");
		
		SDN.selectByValue("INR");
		
		
		
		driver.findElement(By.id("divpaxinfo")).click();
		
		Thread.sleep(2000);
		
		int i = 1;
		while(i<5) {
			driver.findElement(By.id("hrefIncAdt")).click();
			i++;
		}
		
		
		
		for(int j = 1;j<3;j++) {
			driver.findElement(By.id("hrefIncChd")).click();
		}
		
		
		
		int k=1;
		do {
			driver.findElement(By.id("hrefIncInf")).click();
			k++;
		}
		while(k<4);
		
		
		
		driver.findElement(By.id("btnclosepaxoption")).click();
		
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value='ATQ']")).click();

		// ✅ Wait for the destination list to load
		Thread.sleep(2000);

		// ✅ Select the destination city (use [2] to choose from destination section)
		//driver.findElement(By.xpath("(//a[@value='AMD'])[2]")).click();
		
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[@class='ui-state-default ui-state-active']")).click();
		
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
		//System.out.println(driver.findElement(By.id("ctl00_mainContent_view_date2")).isEnabled());// this will not work as many website grey out their field but they are not actually disabled.
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click(); // clicks on Round trip radio button.
		//System.out.println(driver.findElement(By.id("ctl00_mainContent_view_date2")).isEnabled());
		System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
		
		if(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1")) {
			System.out.println("It's Enabled");
			Assert.assertTrue(true);
		}
		else {
			Assert.assertFalse(true);
		}

	}

}
