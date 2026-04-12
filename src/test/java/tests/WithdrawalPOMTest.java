package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WithdrawalPage;

public class WithdrawalPOMTest extends BaseTest {

    @Test
    public void TC_WITHDRAW_001_OpenWithdrawalPageSuccessfully() {
        bypassLoginToDashboard();
        WithdrawalPage page = new WithdrawalPage(driver);

        page.open();

        Assert.assertTrue(driver.getCurrentUrl().contains("WithdrawalInput.php"),
                "Khong mo duoc trang Withdrawal.");
    }

    @Test
    public void TC_WITHDRAW_002_ValidateAccountNoRejectsAlphaNumeric() {
        bypassLoginToDashboard();
        WithdrawalPage page = new WithdrawalPage(driver);

        page.open();
        page.enterAccountNo("abc123");

        String validation = page.waitAndGetAccountNoValidation();
        Assert.assertFalse(validation.isEmpty(), "Khong hien validation cho Account No.");
    }

    @Test
    public void TC_WITHDRAW_003_ValidateAmountRejectsAlphabetic() {
        bypassLoginToDashboard();
        WithdrawalPage page = new WithdrawalPage(driver);

        page.open();
        page.enterAmount("abc");

        String validation = page.waitAndGetAmountValidation();
        Assert.assertFalse(validation.isEmpty(), "Khong hien validation cho Amount.");
    }

    @Test
    public void TC_WITHDRAW_004_ValidateDescriptionRejectsSpecialChars() {
        bypassLoginToDashboard();
        WithdrawalPage page = new WithdrawalPage(driver);

        page.open();
        page.enterDescription("@#$");

        String validation = page.waitAndGetDescriptionValidation();
        Assert.assertFalse(validation.isEmpty(), "Khong hien validation cho Description.");
    }

    @Test
    public void TC_WITHDRAW_005_ResetClearsAllFields() {
        bypassLoginToDashboard();
        WithdrawalPage page = new WithdrawalPage(driver);

        page.open();
        page.enterAccountNo("181340");
        page.enterAmount("500");
        page.enterDescription("rut tien");
        page.reset();

        Assert.assertEquals(page.getAccountNoValue(), "", "Account No chua duoc clear.");
        Assert.assertEquals(page.getAmountValue(), "", "Amount chua duoc clear.");
        Assert.assertEquals(page.getDescriptionValue(), "", "Description chua duoc clear.");
    }
}

