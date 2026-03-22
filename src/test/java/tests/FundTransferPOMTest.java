package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FundTransferPage;

public class FundTransferPOMTest extends BaseTest {

    @Test
    public void TC_FUND_001_OpenFundTransferPageSuccessfully() {
        bypassLoginToDashboard();
        FundTransferPage page = new FundTransferPage(driver);

        page.open();

        Assert.assertTrue(driver.getCurrentUrl().contains("FundTransInput.php"),
                "Khong mo duoc trang Fund Transfer.");
    }

    @Test
    public void TC_FUND_002_ValidatePayersAccountRejectsAlphaNumeric() {
        bypassLoginToDashboard();
        FundTransferPage page = new FundTransferPage(driver);

        page.open();
        page.enterPayersAccount("abc123");

        String validation = page.waitAndGetPayersAccountValidation();
        Assert.assertFalse(validation.isEmpty(), "Khong hien validation cho Payers account.");
    }

    @Test
    public void TC_FUND_003_ValidatePayeesAccountRejectsAlphaNumeric() {
        bypassLoginToDashboard();
        FundTransferPage page = new FundTransferPage(driver);

        page.open();
        page.enterPayeesAccount("abc123");

        String validation = page.waitAndGetPayeesAccountValidation();
        Assert.assertFalse(validation.isEmpty(), "Khong hien validation cho Payees account.");
    }

    @Test
    public void TC_FUND_004_ValidateAmountRejectsAlphabetic() {
        bypassLoginToDashboard();
        FundTransferPage page = new FundTransferPage(driver);

        page.open();
        page.enterAmount("abc");

        String validation = page.waitAndGetAmountValidation();
        Assert.assertFalse(validation.isEmpty(), "Khong hien validation cho Amount.");
    }

    @Test
    public void TC_FUND_005_ValidateDescriptionRejectsSpecialChars() {
        bypassLoginToDashboard();
        FundTransferPage page = new FundTransferPage(driver);

        page.open();
        page.enterDescription("@#$");

        String validation = page.waitAndGetDescriptionValidation();
        Assert.assertFalse(validation.isEmpty(), "Khong hien validation cho Description.");
    }

    @Test
    public void TC_FUND_006_ResetClearsAllFields() {
        bypassLoginToDashboard();
        FundTransferPage page = new FundTransferPage(driver);

        page.open();
        page.enterPayersAccount("123456");
        page.enterPayeesAccount("654321");
        page.enterAmount("400");
        page.enterDescription("chuyen tien");
        page.reset();

        Assert.assertEquals(page.getPayersAccountValue(), "", "Payers account chua duoc clear.");
        Assert.assertEquals(page.getPayeesAccountValue(), "", "Payees account chua duoc clear.");
        Assert.assertEquals(page.getAmountValue(), "", "Amount chua duoc clear.");
        Assert.assertEquals(page.getDescriptionValue(), "", "Description chua duoc clear.");
    }
}

