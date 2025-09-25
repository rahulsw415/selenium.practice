package sample_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;
import org.apache.log4j.Logger;

public class FindLinksWithLog4j {
	private static final Logger logger = Logger.getLogger(FindLinksWithLog4j.class);

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		logger.info("Browser launched");

		driver.get("https://the-internet.herokuapp.com/");
		logger.info("Opened homepage");

		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		logger.info("Total links found: " + allLinks.size());

		WebElement geoLink = driver.findElement(By.linkText("Geolocation"));
		logger.info("Geolocation link found: " + geoLink.getAttribute("href"));

		driver.quit();
		logger.info("Browser closed");
	}
}
