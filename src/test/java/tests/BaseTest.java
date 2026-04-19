package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.lang.reflect.Method;

public class BaseTest {
    protected WebDriver driver;
    protected static final String PAYER_ID = "181709";
    protected static final String PAYEE_ID = "181710";

    @BeforeMethod
    public void setUp(Method method) {

        Test testMeta = method.getAnnotation(Test.class);
        String description = testMeta != null ? testMeta.description() : "";
        System.out.println("\n===== START TEST: " + method.getName() + (description.isEmpty() ? "" : " - " + description) + " =====");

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
        System.out.println("Da dung cua sau vao Dashboard thanh cong!");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        String status;
        switch (result.getStatus()) {
            case ITestResult.SUCCESS:
                status = "PASS";
                break;
            case ITestResult.FAILURE:
                status = "FAIL";
                break;
            case ITestResult.SKIP:
                status = "SKIP";
                break;
            default:
                status = "UNKNOWN";
        }
        System.out.println("===== END TEST: " + result.getMethod().getMethodName() + " -> " + status + " =====");

        if (driver != null) {
            driver.quit();
        }
    }
}