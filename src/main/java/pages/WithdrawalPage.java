package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WithdrawalPage {
    private WebDriver driver;

    // Chuyển từ @FindBy sang By Locators để đồng nhất với dự án của bạn
    public By txtAccountNo = By.name("accountno");
    public By txtAmount = By.name("ammount");
    public By txtDescription = By.name("desc");
    public By btnSubmit = By.name("AccSubmit");
    public By btnReset = By.name("res");

    // Các thông báo lỗi đỏ
    public By lblAccountNoErr = By.id("message2");
    public By lblAmountErr = By.id("message1");
    public By lblDescErr = By.id("message17");

    public WithdrawalPage(WebDriver driver) {
        this.driver = driver;
    }

    // Hàm gộp thao tác rút tiền
    public void performWithdraw(String accountNo, String amount, String description) {
        driver.findElement(txtAccountNo).sendKeys(accountNo);
        driver.findElement(txtAmount).sendKeys(amount);
        driver.findElement(txtDescription).sendKeys(description);
        driver.findElement(btnSubmit).click();
    }

    // Hàm hỗ trợ getText cho gọn code Test
    public String getErrorText(By locator) {
        return driver.findElement(locator).getText();
    }
}