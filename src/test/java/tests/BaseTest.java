package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.util.concurrent.TimeUnit;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {

        ChromeOptions options = new ChromeOptions();
        options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");

        // Khởi tạo driver (Selenium Manager sẽ tự động tải ChromeDriver tương ứng ẩn dưới nền)
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, java.util.concurrent.TimeUnit.SECONDS);

        driver.get("http://www.demo.guru99.com/V4/");
    }

    // Dung chung
    public void bypassLoginToDashboard() {
        driver.findElement(By.name("uid")).sendKeys("mngr658860");
        driver.findElement(By.name("password")).sendKeys("uparEvy");
        driver.findElement(By.name("btnLogin")).click();
        System.out.println("Đã dùng cửa sau vào Dashboard thành công!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}