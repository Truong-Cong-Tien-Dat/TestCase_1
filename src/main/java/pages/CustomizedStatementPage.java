package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CustomizedStatementPage {
    private WebDriver driver;

    // Locators
    private By linkCustomizedStatement = By.linkText("Customised Statement");
    private By txtAccountNo = By.name("accountno");
    private By txtFromDate = By.name("fdate");
    private By txtToDate = By.name("tdate");
    private By txtMinTransaction = By.name("amountlowerlimit");
    private By txtNumTransaction = By.name("numtransaction");
    private By btnSubmit = By.name("AccSubmit");

    public CustomizedStatementPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void clickCustomizedStatementMenu() {
        driver.findElement(linkCustomizedStatement).click();
    }

    public void enterDetails(String accNo, String fromDate, String toDate, String minVal, String numTrans) {
        driver.findElement(txtAccountNo).sendKeys(accNo);
        driver.findElement(txtFromDate).sendKeys(fromDate);
        driver.findElement(txtToDate).sendKeys(toDate);
        driver.findElement(txtMinTransaction).sendKeys(minVal);
        driver.findElement(txtNumTransaction).sendKeys(numTrans);
    }

    public void clickSubmit() {
        driver.findElement(btnSubmit).click();
    }
}