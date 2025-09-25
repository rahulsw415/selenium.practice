package sample_project;

import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.TimeUnit;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumWriteExcel {
    public static void main(String[] args) throws Exception {
        
        // 1. Setup Selenium
    	System.setProperty("webdriver.chrome.driver", "E:\\Training\\chromedriver-win32\\chromedriver.exe"); 

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        
        // 2. Open Facebook Sign Up page
        driver.get("https://www.facebook.com/r.php?entry_point=login");
        String pageTitle = driver.getTitle();
        System.out.println("Page title: " + pageTitle);

        // 3. Create new Excel workbook and sheet
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Results");
        
        // 4. Write header
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Test Step");
        header.createCell(1).setCellValue("Result");
        
        // 5. Write data (page title in row 1)
        Row row = sheet.createRow(1);
        row.createCell(0).setCellValue("Open Facebook Signup");
        row.createCell(1).setCellValue(pageTitle);

        // 6. Save Excel file
        File file = new File("Output.xlsx");
        FileOutputStream fos = new FileOutputStream(file);
        workbook.write(fos);
        fos.close();
        workbook.close();
        
        System.out.println("Excel file created: " + file.getAbsolutePath());

        // 7. Close browser
        driver.quit();
    }
}
