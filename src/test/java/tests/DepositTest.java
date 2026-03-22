package tests;

import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DepositPage;

public class DepositTest extends BaseTest {
    @Test
    public void testDepositMoney() {
        bypassLoginToDashboard();
        LoginPage loginPage = new LoginPage(driver);

        driver.get("https://www.demo.guru99.com/V4/manager/DepositInput.php");

        DepositPage depositPage = new DepositPage(driver);

        /* LƯU Ý: accountNo lấy từ kết quả của NewAccountTest.
         */
        String accountNo = "139555";
        depositPage.depositMoney(accountNo, "200", "Nạp tiền học phí VKU");
    }
}