package sample_project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RetrieveValues {

	public static void main(String[] args) {
		  // Set path to chromedriver.exe
        System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        // Open Facebook
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();

        // 1. Retrieve Text (visible text from a link)
        WebElement createAccountLink = driver.findElement(By.linkText("Create new account"));
        String linkText = createAccountLink.getText();
        System.out.println("Link Text: " + linkText);

        // 2. Retrieve Attribute (placeholder of Email field)
        WebElement emailField = driver.findElement(By.id("email"));
        String placeholder = emailField.getAttribute("placeholder");
        System.out.println("Email Placeholder: " + placeholder);

        // 3. Retrieve Input Value (what user typed in email field)
        emailField.sendKeys("testuser@gmail.com");
        String enteredEmail = emailField.getAttribute("value");
        System.out.println("Entered Email: " + enteredEmail);

        // 4. Retrieve Tag Name (for password field)
        WebElement passwordField = driver.findElement(By.id("pass"));
        String tagName = passwordField.getTagName();
        System.out.println("Password Field Tag: " + tagName);

        // 5. Retrieve CSS Value (color of Login button)
        WebElement loginButton = driver.findElement(By.name("login"));
        String bgColor = loginButton.getCssValue("background-color");
        System.out.println("Login Button Background: " + bgColor);

        // 6. Retrieve Attribute from Button
        String buttonType = loginButton.getAttribute("type");
        System.out.println("Login Button Type: " + buttonType);

        // Close browser
        driver.quit();

	}

}
