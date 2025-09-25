package sample_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.concurrent.TimeUnit;

public class ImplicitWaitExample {
	public static void main(String[] args) {
		// Setup ChromeDriver
		System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Open Facebook
		driver.get("https://www.facebook.com/");

		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

		// Set Implicit Wait (applies globally)
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		// Example: Find Email Field (WebDriver will wait max 10 sec before failing)
		WebElement email = driver.findElement(By.id("email"));
		email.sendKeys("testuser@gmail.com");

		driver.quit();
	}
}
