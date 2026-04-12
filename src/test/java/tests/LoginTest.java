package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void TC_LOGIN_001_LoginSuccessfully() throws InterruptedException { {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserId("mngr658860");
        loginPage.enterPassword("uparEvy");
        loginPage.clickLogin();
        Thread.sleep(3000);
        // Kiểm tra xem trang chủ đã hiện ra chưa
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, "Guru99 Bank Manager HomePage", "Lỗi: Đăng nhập thất bại!");
    }
}}