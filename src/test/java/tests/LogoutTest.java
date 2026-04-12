package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LogoutPage;
import org.openqa.selenium.Alert;

public class LogoutTest extends BaseTest {

    @Test
    public void TC_LOGOUT_001_LogoutSuccessfully() {
        // Dùng BaseTest đăng nhập vào trong trước
        bypassLoginToDashboard();

        // Thực hiện đăng xuất
        LogoutPage logoutPage = new LogoutPage(driver);
        logoutPage.clickLogout();

        // Xử lý Popup Alert của Javascript
        Alert alert = driver.switchTo().alert();
        String alertMessage = alert.getText();
        alert.accept();

        // Kiểm tra
        Assert.assertEquals(alertMessage, "You Have Succesfully Logged Out!!", "Lỗi: Thông báo log out sai!");
    }
}