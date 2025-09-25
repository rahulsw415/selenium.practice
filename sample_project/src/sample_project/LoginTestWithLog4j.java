package sample_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginTestWithLog4j {

    // Initialize Logger
    private static final Logger logger = LogManager.getLogger(LoginTestWithLog4j.class);

    public static void main(String[] args) {
        logger.info("Starting Selenium Login Test");

        // Set ChromeDriver path
        System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        driver.get("https://the-internet.herokuapp.com/login");
        logger.info("Navigated to login page");

        // Example login actions
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.xpath("//i[text()=' Login']"));

        username.sendKeys("admin");
        password.sendKeys("password");
        loginButton.click();

        logger.info("Login action performed");

        driver.quit();
        logger.info("Browser closed");
    }
}
