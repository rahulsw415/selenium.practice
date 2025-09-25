package sample_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitExample {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Open Facebook
		driver.get("https://www.facebook.com/");

		// Explicit Wait (Selenium 3 syntax: timeout in seconds, no Duration.ofSeconds)
		WebDriverWait wait = new WebDriverWait(driver, 10);

		// Wait until Email field is visible
		WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
		email.sendKeys("testuser@gmail.com");

		// Wait until Login button is clickable
		WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.name("login")));
		loginBtn.click();

		driver.quit();
	}
}
