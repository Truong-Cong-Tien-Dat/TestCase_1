package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void TC_LOGIN_001_LoginSuccessfully() {
        LoginPage loginPage = new LoginPage(driver);

        // Thay ID và Pass bằng tài khoản mới nhất bạn lấy trên web
        loginPage.enterUserId("mngr657066");
        loginPage.enterPassword("EqyrAhU");
        loginPage.clickLogin();

        // Kiểm tra xem trang chủ đã hiện ra chưa
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, "Guru99 Bank Manager HomePage", "Lỗi: Đăng nhập thất bại!");
    }
}