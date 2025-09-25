package sample_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class FindLinksExample {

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

        for (WebElement link : allLinks) {
            System.out.println(link.getText() + " --> " + link.getAttribute("href"));
        }

        // Find the specific "Geolocation" link
        WebElement geoLink = driver.findElement(By.linkText("Geolocation"));
        System.out.println("\nSpecific link found: " + geoLink.getText() + " --> " + geoLink.getAttribute("href"));

        // Click the Geolocation link (optional)
        geoLink.click();

        // Close browser
        driver.quit();
    }
}
