package sample_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookScroll {
	public static void main(String[] args) throws InterruptedException {

		// Set ChromeDriver path if not set in environment
		System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");

		// Launch browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Open Facebook
		driver.get("https://www.facebook.com/");

		// Create JS Executor
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// 1️⃣ Scroll down by pixels
		js.executeScript("window.scrollBy(0, 500);");
		Thread.sleep(2000);

		// 2️⃣ Scroll up by pixels
		js.executeScript("window.scrollBy(0, -300);");
		Thread.sleep(2000);

		// 3️⃣ Scroll down to bottom of page
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);

		// 4️⃣ Scroll back to top
		js.executeScript("window.scrollTo(0, 0);");
		Thread.sleep(2000);

		// 5️⃣ Scroll to a specific element (Example: "Create new account" button)
		WebElement createAccountBtn = driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']"));
		js.executeScript("arguments[0].scrollIntoView(true);", createAccountBtn);
		Thread.sleep(2000);

		// Close browser
		driver.quit();
	}
}
