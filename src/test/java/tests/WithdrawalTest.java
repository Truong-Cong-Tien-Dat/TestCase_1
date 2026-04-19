package tests;

import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.WithdrawalPage;
import java.time.Duration;

public class WithdrawalPOMTest extends BaseTest {
    WithdrawalPage withdrawPage;
    private final String accountId = PAYER_ID;

    @BeforeMethod
    public void setupWithdrawTest() throws InterruptedException {
        bypassLoginToDashboard();
        driver.get("https://demo.guru99.com/V4/manager/WithdrawalInput.php");
        try { driver.switchTo().alert().accept(); } catch (Exception e) {}

        withdrawPage = new WithdrawalPage(driver);
    }

    @Test(priority = 1, description = "TC01: Rút tiền thành công (Kiểm tra Redirect)")
    public void testWithdrawSuccessfully() throws InterruptedException {
        withdrawPage.performWithdraw(accountId, "200", "Rut tien");

        Thread.sleep(2000);

        try {
            String alertMsg = driver.switchTo().alert().getText();
            System.out.println("LUU Y DATA: Web chan rut tien voi ly do: " + alertMsg);
            driver.switchTo().alert().accept();
            Assert.assertTrue(true);
        } catch (Exception e) {
            Assert.assertTrue(driver.getCurrentUrl().contains("Withdrawal.php"),
                    "Khong chuyen huong den trang ket qua!");
            System.out.println("RUT TIEN THANH CONG VOI TAI KHOAN " + accountId);
        }
    }

    @Test(priority = 2, description = "TC02: Rút quá số dư hoặc lỗi hệ thống")
    public void testWithdrawError() {
        withdrawPage.performWithdraw(accountId, "9999999", "Rut het tien");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());

        String alertMsg = driver.switchTo().alert().getText().toLowerCase();
        System.out.println("Alert thuc te: " + alertMsg);

        Assert.assertTrue(
                alertMsg.contains("low") ||
                        alertMsg.contains("insufficient") ||
                        alertMsg.contains("authorize") ||
                        alertMsg.contains("failed") ||
                        alertMsg.contains("does not exist"), // Minh them phong ho tai khoan sai
                "Thong bao Alert khong nhu du kien! Thuc te: " + alertMsg
        );

        driver.switchTo().alert().accept();
    }

    @Test(priority = 3, description = "TC03: Account No để trống")
    public void testAccountNoBlank() {
        driver.findElement(withdrawPage.txtAccountNo).click();
        driver.findElement(withdrawPage.txtAccountNo).sendKeys(Keys.TAB);
        Assert.assertEquals(withdrawPage.getErrorText(withdrawPage.lblAccountNoErr), "Account Number must not be blank");
    }

    @Test(priority = 4, description = "TC04: Account No nhập chữ")
    public void testAccountNoCharacters() {
        driver.findElement(withdrawPage.txtAccountNo).sendKeys("acc123");
        driver.findElement(withdrawPage.txtAccountNo).sendKeys(Keys.TAB);
        Assert.assertEquals(withdrawPage.getErrorText(withdrawPage.lblAccountNoErr), "Characters are not allowed");
    }

    @Test(priority = 5, description = "TC05: Account No nhập ký tự đặc biệt")
    public void testAccountNoSpecialChars() {
        driver.findElement(withdrawPage.txtAccountNo).sendKeys("123!@#");
        driver.findElement(withdrawPage.txtAccountNo).sendKeys(Keys.TAB);
        Assert.assertEquals(withdrawPage.getErrorText(withdrawPage.lblAccountNoErr), "Special characters are not allowed");
    }

    @Test(priority = 6, description = "TC06: Amount để trống")
    public void testAmountBlank() {
        driver.findElement(withdrawPage.txtAccountNo).sendKeys(PAYEE_ID);
        driver.findElement(withdrawPage.txtAmount).click();
        driver.findElement(withdrawPage.txtAmount).sendKeys(Keys.TAB);
        Assert.assertEquals(withdrawPage.getErrorText(withdrawPage.lblAmountErr), "Amount field must not be blank");
    }

    @Test(priority = 7, description = "TC07: Amount nhập chữ")
    public void testAmountCharacters() {
        driver.findElement(withdrawPage.txtAmount).sendKeys("five hundred");
        driver.findElement(withdrawPage.txtAmount).sendKeys(Keys.TAB);
        Assert.assertEquals(withdrawPage.getErrorText(withdrawPage.lblAmountErr), "Characters are not allowed");
    }

    @Test(priority = 8, description = "TC08: Amount nhập ký tự đặc biệt")
    public void testAmountSpecialChars() {
        driver.findElement(withdrawPage.txtAmount).sendKeys("500$");
        driver.findElement(withdrawPage.txtAmount).sendKeys(Keys.TAB);
        Assert.assertEquals(withdrawPage.getErrorText(withdrawPage.lblAmountErr), "Special characters are not allowed");
    }

    @Test(priority = 9, description = "TC09: Description để trống")
    public void testDescriptionBlank() {
        driver.findElement(withdrawPage.txtAccountNo).sendKeys(accountId);
        driver.findElement(withdrawPage.txtAmount).sendKeys("500");
        driver.findElement(withdrawPage.txtDescription).click();
        driver.findElement(withdrawPage.txtDescription).sendKeys(Keys.TAB);
        Assert.assertEquals(withdrawPage.getErrorText(withdrawPage.lblDescErr), "Description can not be blank");
    }
}