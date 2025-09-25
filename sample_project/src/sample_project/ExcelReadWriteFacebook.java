package sample_project;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ExcelReadWriteFacebook {

    public static void main(String[] args) throws Exception {
        
        // Load Excel file
        File file = new File("TestData.xlsx"); 
        FileInputStream fis = new FileInputStream(file);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);  // First sheet
        
        // Setup Selenium WebDriver
        System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe"); 

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        
        for (int i = 1; i <= sheet.getLastRowNum(); i++) { // loop through rows
            Row row = sheet.getRow(i);
            
            DataFormatter formatter = new DataFormatter();

            String firstName = formatter.formatCellValue(row.getCell(0));
            String lastName  = formatter.formatCellValue(row.getCell(1));
            String mobile    = formatter.formatCellValue(row.getCell(2));
            String password  = formatter.formatCellValue(row.getCell(3));
            String day       = formatter.formatCellValue(row.getCell(4));
            String month     = formatter.formatCellValue(row.getCell(5));
            String year      = formatter.formatCellValue(row.getCell(6));
            String gender    = formatter.formatCellValue(row.getCell(7));

            // Open Facebook signup page
            driver.get("https://www.facebook.com/r.php?entry_point=login");
            Thread.sleep(2000);

            // Fill form
            driver.findElement(By.name("firstname")).sendKeys(firstName);
            driver.findElement(By.name("lastname")).sendKeys(lastName);
            driver.findElement(By.name("reg_email__")).sendKeys(mobile);
            driver.findElement(By.name("reg_passwd__")).sendKeys(password);

            // Select dropdowns
            new Select(driver.findElement(By.id("day"))).selectByVisibleText(day);
            new Select(driver.findElement(By.id("month"))).selectByVisibleText(month);
            new Select(driver.findElement(By.id("year"))).selectByVisibleText(year);

            // Select gender
            if (gender.equalsIgnoreCase("Male")) {
                driver.findElement(By.xpath("//label[text()='Male']")).click();
            } else if (gender.equalsIgnoreCase("Female")) {
                driver.findElement(By.xpath("//label[text()='Female']")).click();
            } else {
                driver.findElement(By.xpath("//label[text()='Custom']")).click();
            }

            Thread.sleep(2000);

            // Write Pass result back in Excel
            Cell resultCell = row.createCell(8); // Column I
            resultCell.setCellValue("Pass");
        }

        // Save Excel
        fis.close();
        FileOutputStream fos = new FileOutputStream(file);
        workbook.write(fos);
        fos.close();
        workbook.close();

        System.out.println("Test Completed and Results written to Excel.");
        driver.quit();
    }
}
