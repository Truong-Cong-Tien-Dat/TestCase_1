package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FundTransferPage {
    private final WebDriver driver;

    private static final String FUND_TRANSFER_URL = "https://www.demo.guru99.com/V4/manager/FundTransInput.php";
    private final By fundTransferMenu = By.linkText("Fund Transfer");
    private final By payersAccountInput = By.name("payersaccount");
    private final By payeesAccountInput = By.name("payeeaccount");
    private final By amountInput = By.name("ammount");
    private final By descriptionInput = By.name("desc");
    private final By submitButton = By.name("AccSubmit");
    private final By resetButton = By.name("res");

    private final By payersAccountMessage = By.id("message10");
    private final By payeesAccountMessage = By.id("message11");
    private final By amountMessage = By.id("message1");
    private final By descriptionMessage = By.id("message17");

    public FundTransferPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(FUND_TRANSFER_URL);
        if (isFormDisplayed()) {
            return;
        }

        // Guru99 occasionally redirects to Manager Home; click the menu once to recover.
        try {
            driver.findElement(fundTransferMenu).click();
        } catch (Exception ignored) {
            // If menu is not available, keep the final form check error for diagnosis.
        }

        if (!isFormDisplayed()) {
            String message = String.format(
                    "Fund Transfer form is not loaded. url=%s, title=%s",
                    driver.getCurrentUrl(),
                    driver.getTitle()
            );
            throw new NoSuchElementException(message);
        }
    }

    public void enterPayersAccount(String payersAccount) {
        WebElement input = findInput(payersAccountInput, "payersaccount");
        input.clear();
        input.sendKeys(payersAccount);
    }

    public void enterPayeesAccount(String payeesAccount) {
        WebElement input = findInput(payeesAccountInput, "payeeaccount");
        input.clear();
        input.sendKeys(payeesAccount);
    }

    public void enterAmount(String amount) {
        WebElement input = findInput(amountInput, "ammount");
        input.clear();
        input.sendKeys(amount);
    }

    public void enterDescription(String description) {
        WebElement input = findInput(descriptionInput, "desc");
        input.clear();
        input.sendKeys(description);
    }

    public void submit() {
        driver.findElement(submitButton).click();
    }

    public void reset() {
        driver.findElement(resetButton).click();
    }

    public String getPayersAccountValue() {
        return driver.findElement(payersAccountInput).getAttribute("value");
    }

    public String getPayeesAccountValue() {
        return driver.findElement(payeesAccountInput).getAttribute("value");
    }

    public String getAmountValue() {
        return driver.findElement(amountInput).getAttribute("value");
    }

    public String getDescriptionValue() {
        return driver.findElement(descriptionInput).getAttribute("value");
    }

    public String waitAndGetPayersAccountValidation() {
        return waitForNonEmptyLabel(payersAccountMessage);
    }

    public String waitAndGetPayeesAccountValidation() {
        return waitForNonEmptyLabel(payeesAccountMessage);
    }

    public String waitAndGetAmountValidation() {
        return waitForNonEmptyLabel(amountMessage);
    }

    public String waitAndGetDescriptionValidation() {
        return waitForNonEmptyLabel(descriptionMessage);
    }

    private String waitForNonEmptyLabel(By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until((ExpectedCondition<Boolean>) wd -> {
            String text = wd.findElement(locator).getText();
            return text != null && !text.trim().isEmpty();
        });
        return driver.findElement(locator).getText().trim();
    }

    private WebElement findInput(By locator, String logicalName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (TimeoutException ex) {
            String html = driver.getPageSource();
            boolean hasPayers = html.contains("name=\"payersaccount\"");
            boolean hasPayees = html.contains("name=\"payeeaccount\"");
            boolean hasAmount = html.contains("name=\"ammount\"");
            boolean hasDesc = html.contains("name=\"desc\"");
            boolean looksLikeLoginPage = html.contains("name=\"uid\"") && html.contains("name=\"password\"");
            String message = String.format(
                    "Cannot find input '%s'. url=%s, title=%s, markers[payers=%s, payees=%s, ammount=%s, desc=%s, loginPage=%s]",
                    logicalName,
                    driver.getCurrentUrl(),
                    driver.getTitle(),
                    hasPayers,
                    hasPayees,
                    hasAmount,
                    hasDesc,
                    looksLikeLoginPage
            );
            throw new NoSuchElementException(message, ex);
        }
    }

    private boolean isFormDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
            wait.until(ExpectedConditions.presenceOfElementLocated(payersAccountInput));
            return true;
        } catch (TimeoutException ex) {
            return false;
        }
    }
}




