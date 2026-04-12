package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DepositPage;

public class DepositTest extends BaseTest {

    @Test
    public void testDepositMoney() throws InterruptedException {
        bypassLoginToDashboard();
        Thread.sleep(2000);

        driver.get("https://www.demo.guru99.com/V4/manager/DepositInput.php");
        Thread.sleep(2000);

        DepositPage depositPage = new DepositPage(driver);

        String accountNo = "181340";

        depositPage.depositMoney(accountNo, "200", "Tuition");
        Thread.sleep(3000);

        String pageText = driver.findElement(By.tagName("body")).getText();


        boolean isSuccess = pageText.contains("Deposit") && pageText.contains(accountNo);

        Assert.assertTrue(isSuccess, "Lỗi: Không thấy dấu hiệu nạp tiền thành công!");

        System.out.println(" NẠP THÀNH CÔNG VÀO TÀI KHOẢN " + accountNo);
    }
}