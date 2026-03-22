package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LogoutPage;
import org.openqa.selenium.Alert;

public class LogoutTest extends BaseTest {

    @Test
    public void TC_LOGOUT_001_LogoutSuccessfully() {
        // 1. Dùng cửa sau để đăng nhập vào trong trước
        bypassLoginToDashboard();

        // 2. Thực hiện đăng xuất
        LogoutPage logoutPage = new LogoutPage(driver);
        logoutPage.clickLogout();

        // 3. Xử lý Popup Alert của Javascript (Bấm OK)
        Alert alert = driver.switchTo().alert();
        String alertMessage = alert.getText();
        alert.accept();

        // 4. Kiểm tra
        Assert.assertEquals(alertMessage, "You Have Succesfully Logged Out!!", "Lỗi: Thông báo log out sai!");
    }
}