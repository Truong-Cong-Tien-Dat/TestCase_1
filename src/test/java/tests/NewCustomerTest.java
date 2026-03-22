package tests;

import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NewCustomerPage;

public class NewCustomerTest extends BaseTest {
    @Test
    public void testAddNewCustomer() {
        bypassLoginToDashboard();
        LoginPage loginPage = new LoginPage(driver);

        driver.get("https://www.demo.guru99.com/V4/manager/addcustomerpage.php");
        NewCustomerPage customerPage = new NewCustomerPage(driver);

        // Tạo email ngẫu nhiên để không bị trùng khi chạy lại test
        String email = "lam" + System.currentTimeMillis() + "@gmail.com";
        customerPage.createNewCustomer("Thanh Lam", "15052000", "VKU Da Nang", "Da Nang", "Quang Nam", "550000", "0987654321", email);

    }
}