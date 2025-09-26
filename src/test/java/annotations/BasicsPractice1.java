package annotations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BasicsPractice1 {
	WebDriver driver;
	@Test(priority=1)
	void openApp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
	}
	@Test(priority=2)
	void login() {
		driver.findElement(By.xpath("//input[@class='wikipedia-search-input']")).sendKeys("selenium");
		driver.findElement(By.xpath("//input[@class='wikipedia-search-button']")).click();
	}
	@Test(priority=3)
	void closeApp() {
		driver.quit();
	}
}
