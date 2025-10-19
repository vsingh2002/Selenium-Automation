package SeleniumAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("Vishal");
		driver.findElement(By.name("inputPassword")).sendKeys("Singh123");
		driver.findElement(By.className("submit")).click();
		String errorMsg = driver.findElement(By.cssSelector("p[class='error']")).getText();
		System.out.println("Message :" + errorMsg);
		driver.findElement(By.linkText("Forgot your password?")).click();
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("VishalSingh");
		driver.findElement(By.xpath("//input[@type='text'][2]")).sendKeys("abc@d.com");
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("7894561478");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();// CSS selector with ClassName
		String msg = driver
				.findElement(By.xpath("//p[text()=\"Please use temporary password 'rahulshettyacademy' to Login.\"]"))
				.getText();
		System.out.println("Message after reset :" + msg);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
		driver.findElement(By.id("inputUsername")).sendKeys("Vishal");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("rahulshettyacademy");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//*[text()='Log Out']")).click();
	}

}
