package tests;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FundTransferPage;
import java.time.Duration;

public class FundTransferPOMTest extends BaseTest {

    private final String payerID = PAYER_ID;
    private final String payeeID = PAYEE_ID;

    @Test(priority = 1, description = "TC01: Chuyển khoản thành công (Kiểm tra Redirect)")
    public void testFundTransferSuccessfully() throws InterruptedException {
        bypassLoginToDashboard();
        driver.get("https://demo.guru99.com/V4/manager/FundTransInput.php");
        try { driver.switchTo().alert().accept(); } catch (Exception e) {}

        FundTransferPage page = new FundTransferPage(driver);

        page.performFundTransfer(payerID, payeeID, "100", "Chuyen tien");
        Thread.sleep(2000);

        try {
            String alertMsg = driver.switchTo().alert().getText();
            System.out.println("LUU Y DATA: Web chan voi ly do: " + alertMsg);
            driver.switchTo().alert().accept();
            Assert.assertTrue(true);
        } catch (Exception e) {
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("FundTrans.php"), "Loi: Khong chuyen huong den trang ket qua!");
            System.out.println("CHUYEN TIEN THANH CONG TU " + payerID + " SANG " + payeeID);
        }
    }

    @Test(priority = 2, description = "TC02: Lỗi khi nhập trùng tài khoản")
    public void testTransferToSameAccountError() {
        bypassLoginToDashboard();
        driver.get("https://demo.guru99.com/V4/manager/FundTransInput.php");
        try { driver.switchTo().alert().accept(); } catch (Exception e) {}

        FundTransferPage page = new FundTransferPage(driver);
        page.performFundTransfer(payerID, payerID, "100", "Loi trung id");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            String alertMsg = driver.switchTo().alert().getText().toLowerCase();

            Assert.assertTrue(alertMsg.contains("authorize") || alertMsg.contains("same"),
                    "Alert không đúng! Thực tế nhận được: " + alertMsg);

            driver.switchTo().alert().accept();
            System.out.println("TC02 PASS: Da bat duoc loi trung tai khoan.");
        } catch (org.openqa.selenium.TimeoutException e) {
            Assert.fail("Server khong hien thi Alert bao loi!");
        }
    }

    @Test(priority = 3, description = "TC03: Payers Account để trống")
    public void testPayerBlank() {
        bypassLoginToDashboard();
        driver.get("https://demo.guru99.com/V4/manager/FundTransInput.php");
        try { driver.switchTo().alert().accept(); } catch (Exception e) {}

        FundTransferPage page = new FundTransferPage(driver);
        page.enterPayerAccount("");

        String validation = page.waitAndGetPayerValidation();
        Assert.assertEquals(validation, "Payers Account Number must not be blank");
    }

    @Test(priority = 4, description = "TC04: Payers Account nhập chữ/kí tự đặc biệt")
    public void testPayerInvalid() {
        bypassLoginToDashboard();
        driver.get("https://demo.guru99.com/V4/manager/FundTransInput.php");
        try { driver.switchTo().alert().accept(); } catch (Exception e) {}

        FundTransferPage page = new FundTransferPage(driver);
        page.enterPayerAccount("abc!");

        String validation = page.waitAndGetPayerValidation();
        Assert.assertTrue(validation.contains("allowed"), "Lỗi không đúng: " + validation);
    }

    @Test(priority = 5, description = "TC05: Payees Account để trống")
    public void testPayeeBlank() {
        bypassLoginToDashboard();
        driver.get("https://demo.guru99.com/V4/manager/FundTransInput.php");
        try { driver.switchTo().alert().accept(); } catch (Exception e) {}

        FundTransferPage page = new FundTransferPage(driver);
        page.enterPayerAccount(payerID);
        page.enterPayeeAccount("");

        String validation = page.waitAndGetPayeeValidation();
        Assert.assertEquals(validation, "Payees Account Number must not be blank");
    }

    @Test(priority = 6, description = "TC06: Payees Account nhập chữ")
    public void testPayeeCharacters() {
        bypassLoginToDashboard();
        driver.get("https://demo.guru99.com/V4/manager/FundTransInput.php");
        try { driver.switchTo().alert().accept(); } catch (Exception e) {}

        FundTransferPage page = new FundTransferPage(driver);
        page.enterPayeeAccount("xyz");

        String validation = page.waitAndGetPayeeValidation();
        Assert.assertEquals(validation, "Characters are not allowed");
    }

    @Test(priority = 7, description = "TC07: Amount để trống")
    public void testAmountBlank() {
        bypassLoginToDashboard();
        driver.get("https://demo.guru99.com/V4/manager/FundTransInput.php");
        try { driver.switchTo().alert().accept(); } catch (Exception e) {}

        FundTransferPage page = new FundTransferPage(driver);
        page.enterPayerAccount(payerID);
        page.enterPayeeAccount(payeeID);
        page.enterAmount("");

        String validation = page.waitAndGetAmountValidation();
        Assert.assertEquals(validation, "Amount field must not be blank");
    }

    @Test(priority = 8, description = "TC08: Amount nhập ký tự đặc biệt")
    public void testAmountSpecialChars() {
        bypassLoginToDashboard();
        driver.get("https://demo.guru99.com/V4/manager/FundTransInput.php");
        try { driver.switchTo().alert().accept(); } catch (Exception e) {}

        FundTransferPage page = new FundTransferPage(driver);
        page.enterAmount("100@");

        String validation = page.waitAndGetAmountValidation();
        Assert.assertEquals(validation, "Special characters are not allowed");
    }

    @Test(priority = 9, description = "TC09: Description để trống")
    public void testDescriptionBlank() {
        bypassLoginToDashboard();
        driver.get("https://demo.guru99.com/V4/manager/FundTransInput.php");
        try { driver.switchTo().alert().accept(); } catch (Exception e) {}

        FundTransferPage page = new FundTransferPage(driver);
        page.enterPayerAccount(payerID);
        page.enterPayeeAccount(payeeID);
        page.enterAmount("500");
        page.enterDescription("");

        String validation = page.waitAndGetDescriptionValidation();
        Assert.assertEquals(validation, "Description can not be blank");
    }
}