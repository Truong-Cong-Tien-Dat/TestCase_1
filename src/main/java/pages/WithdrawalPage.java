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

public class WithdrawalPage {
    private final WebDriver driver;

    private static final String WITHDRAWAL_URL = "https://www.demo.guru99.com/V4/manager/WithdrawalInput.php";
    private final By withdrawalMenu = By.linkText("Withdrawal");
    private final By accountNoInput = By.name("accountno");
    private final By amountInput = By.name("ammount");
    private final By descriptionInput = By.name("desc");
    private final By submitButton = By.name("AccSubmit");
    private final By resetButton = By.name("res");

    private final By accountNoMessage = By.id("message2");
    private final By amountMessage = By.id("message1");
    private final By descriptionMessage = By.id("message17");

    public WithdrawalPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(WITHDRAWAL_URL);
        if (isFormDisplayed()) {
            return;
        }

        // Guru99 occasionally redirects to Manager Home; click the menu once to recover.
        try {
            driver.findElement(withdrawalMenu).click();
        } catch (Exception ignored) {
            // If menu is not available, keep the final form check error for diagnosis.
        }

        if (!isFormDisplayed()) {
            String message = String.format(
                    "Withdrawal form is not loaded. url=%s, title=%s",
                    driver.getCurrentUrl(),
                    driver.getTitle()
            );
            throw new NoSuchElementException(message);
        }
    }

    public void enterAccountNo(String accountNo) {
        WebElement input = findInput(accountNoInput, "accountno");
        input.clear();
        input.sendKeys(accountNo);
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

    public String getAccountNoValue() {
        return driver.findElement(accountNoInput).getAttribute("value");
    }

    public String getAmountValue() {
        return driver.findElement(amountInput).getAttribute("value");
    }

    public String getDescriptionValue() {
        return driver.findElement(descriptionInput).getAttribute("value");
    }

    public String waitAndGetAccountNoValidation() {
        return waitForNonEmptyLabel(accountNoMessage);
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
            boolean hasAccountNo = html.contains("name=\"accountno\"");
            boolean hasAmount = html.contains("name=\"ammount\"");
            boolean hasDesc = html.contains("name=\"desc\"");
            boolean looksLikeLoginPage = html.contains("name=\"uid\"") && html.contains("name=\"password\"");
            String message = String.format(
                    "Cannot find input '%s'. url=%s, title=%s, markers[accountno=%s, ammount=%s, desc=%s, loginPage=%s]",
                    logicalName,
                    driver.getCurrentUrl(),
                    driver.getTitle(),
                    hasAccountNo,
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
            wait.until(ExpectedConditions.presenceOfElementLocated(accountNoInput));
            return true;
        } catch (TimeoutException ex) {
            return false;
        }
    }
}




