package sample_project;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindLinksExampleName {
	public static void main(String[] args) {
		// Set ChromeDriver path
		System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// Navigate to the site
		driver.get("https://the-internet.herokuapp.com/");

		// Find all links on the page
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		System.out.println("Total links found: " + allLinks.size());

		System.out.println("\nList of all links with text and URL:");
		for (WebElement link : allLinks) {
			String text = link.getText().trim();
			String href = link.getAttribute("href");
			if (!text.isEmpty()) { // print only links with text
				System.out.println("Link Text: \"" + text + "\"  |  URL: " + href);
			}
		}

		// Find the specific "Geolocation" link
		WebElement geoLink = driver.findElement(By.linkText("Geolocation"));
		System.out.println("\nSpecific link found:");
		System.out.println("Link Text: \"" + geoLink.getText() + "\"  |  URL: " + geoLink.getAttribute("href"));

		// Click the Geolocation link (optional)
		geoLink.click();

		// Close browser
		driver.quit();
	}
}
