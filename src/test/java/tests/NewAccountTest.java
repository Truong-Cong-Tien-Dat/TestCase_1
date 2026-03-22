package tests;

import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NewAccountPage;

public class NewAccountTest extends BaseTest {
    @Test
    public void testAddNewAccount() {
        bypassLoginToDashboard();
        LoginPage loginPage = new LoginPage(driver);

        driver.get("https://www.demo.guru99.com/V4/manager/addAccount.php");

        NewAccountPage accountPage = new NewAccountPage(driver);

        String customerId = "12345";
        accountPage.createNewAccount(customerId, "Savings", "500");

    }
}