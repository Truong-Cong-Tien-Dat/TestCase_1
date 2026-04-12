package tests;

import org.testng.annotations.Test;
import pages.NewAccountPage;

public class NewAccountTest extends BaseTest {

    @Test
    public void testAddNewAccount() throws InterruptedException {
        bypassLoginToDashboard();

        Thread.sleep(3000);

        driver.get("https://www.demo.guru99.com/V4/manager/addAccount.php");

        Thread.sleep(2000);

        NewAccountPage accountPage = new NewAccountPage(driver);
        String customerId = "22223";

        accountPage.createNewAccount(customerId, "Savings", "500");

        Thread.sleep(3000);
    }
}