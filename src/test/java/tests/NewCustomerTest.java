package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.NewCustomerPage;

public class NewCustomerTest extends BaseTest {

    @Test
    public void testAddNewCustomer() throws InterruptedException {
        bypassLoginToDashboard();
        Thread.sleep(2000);

        driver.get("https://www.demo.guru99.com/V4/manager/addcustomerpage.php");
        Thread.sleep(2000);

        NewCustomerPage customerPage = new NewCustomerPage(driver);

        String email = "lam" + System.currentTimeMillis() + "@gmail.com";

        customerPage.createNewCustomer("Thanh Lam", "05152000", "VKU Da Nang", "Da Nang", "Quang Nam", "550000", "8987654321", email, "123456Aa");

        Thread.sleep(3000);
        boolean isSuccess = driver.getPageSource().contains("Customer Registered Successfully!!!");
        Assert.assertTrue(isSuccess, "Lỗi: Không tạo được khách hàng mới!");

        try {
            String newCustomerId = driver.findElement(By.xpath("//table[@id='customer']//tr[4]/td[2]")).getText();
        } catch (Exception e) {
            System.out.println("Đã tạo thành công nhưng không cào được ID!");
        }

        Thread.sleep(3000);
    }
}