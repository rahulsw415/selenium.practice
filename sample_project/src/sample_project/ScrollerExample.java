package sample_project;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollerExample {

	public static void main(String[] args) {
		// Set path to chromedriver.exe
		System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("http://localhost:3000");

		// Locate the Experience (years) slider/input
        WebElement experienceSlider = driver.findElement(By.id("experience")); // adjust locator

        // Capture value BEFORE scroll
        String beforeScrollValue = experienceSlider.getAttribute("value");
        System.out.println("Experience BEFORE scroll: " + beforeScrollValue);

        // Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", experienceSlider);
        
        // Capture value AFTER scroll
        String afterScrollValue = experienceSlider.getAttribute("value");
        System.out.println("Experience AFTER scroll: " + afterScrollValue);

		// Scroll to "Favorite Color" element
		//WebElement colorLabel = driver.findElement(By.xpath("//*[contains(text(),'Favorite Color')]"));
		//((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", colorLabel);

		//driver.quit();
	}

}
