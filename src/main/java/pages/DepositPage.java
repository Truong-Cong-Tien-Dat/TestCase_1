package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DepositPage {
    WebDriver driver;

    @FindBy(name = "accountno") WebElement txtAccountNo;
    @FindBy(name = "ammount") WebElement txtAmount;
    @FindBy(name = "desc") WebElement txtDescription;
    @FindBy(name = "AccSubmit") WebElement btnSubmit;

    public DepositPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void depositMoney(String accountNo, String amount, String desc) {
        txtAccountNo.sendKeys(accountNo);
        txtAmount.sendKeys(amount);
        txtDescription.sendKeys(desc);
        btnSubmit.click();
    }
}