package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class FundTransferPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By txtPayerAccount = By.name("payersaccount");
    private By txtPayeeAccount = By.name("payeeaccount");
    private By txtAmount = By.name("ammount");
    private By txtDescription = By.name("desc");
    private By btnSubmit = By.name("AccSubmit");
    private By btnReset = By.name("res");

    private By lblPayerErr = By.id("message10");
    private By lblPayeeErr = By.id("message11");
    private By lblAmountErr = By.id("message1");
    private By lblDescErr = By.id("message17");

    public FundTransferPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private WebElement findInput(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    private String waitForNonEmptyText(By locator) {
        wait.until((ExpectedCondition<Boolean>) wd -> {
            String text = wd.findElement(locator).getText();
            return text != null && !text.trim().isEmpty();
        });
        return driver.findElement(locator).getText().trim();
    }

    public void enterPayerAccount(String payer) {
        WebElement input = findInput(txtPayerAccount);
        input.clear();
        input.sendKeys(payer, Keys.TAB);
    }

    public void enterPayeeAccount(String payee) {
        WebElement input = findInput(txtPayeeAccount);
        input.clear();
        input.sendKeys(payee, Keys.TAB);
    }

    public void enterAmount(String amount) {
        WebElement input = findInput(txtAmount);
        input.clear();
        input.sendKeys(amount);
        driver.findElement(By.tagName("body")).click();
    }

    public void enterDescription(String description) {
        WebElement input = findInput(txtDescription);
        input.clear();
        input.sendKeys(description);
        driver.findElement(By.tagName("body")).click();
    }

    public void submit() {
        findInput(btnSubmit).click();
    }

    public void reset() {
        findInput(btnReset).click();
    }

    public String waitAndGetPayerValidation() {
        return waitForNonEmptyText(lblPayerErr);
    }

    public String waitAndGetPayeeValidation() {
        return waitForNonEmptyText(lblPayeeErr);
    }

    public String waitAndGetAmountValidation() {
        return waitForNonEmptyText(lblAmountErr);
    }

    public String waitAndGetDescriptionValidation() {
        return waitForNonEmptyText(lblDescErr);
    }

    public void performFundTransfer(String payer, String payee, String amount, String desc) {
        enterPayerAccount(payer);
        enterPayeeAccount(payee);
        enterAmount(amount);
        enterDescription(desc);
        submit();
    }
}