package TestCase;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.testng.annotations.*;
import org.openqa.selenium.support.PageFactory;
import common.BrowseFactory;
import elements.Login;
public class LoginTest {

    WebDriver driver;
    Login login;
    BrowseFactory b;

    @Parameters("browser")
    @BeforeClass
    public void setup(String browser) {
        b = new BrowseFactory();
        b.setup(browser);
        driver = b.driver;
        driver.get("https://www.saucedemo.com");
        login = new Login();
        PageFactory.initElements(driver, login);
    }

    @Test
    public void testLogin() throws Exception{
    	String excelFilePath ="C:\\Users\\guntupallirit.sivas\\Downloads\\Book 6.xlsx";
        FileInputStream fis = new FileInputStream(excelFilePath);
        try (Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);
            for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                if (row == null) continue;
                String username = row.getCell(0).toString();
                String password = row.getCell(1).toString();
                login.sendUserName(username);
                login.sendPassword(password);
                login.clickLoginButton(); 
                System.out.println("Login test executed.");
                }
            }
    }
}