package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class NewAccountPage {
    WebDriver driver;

    @FindBy(name = "cusid") WebElement txtCustomerId;
    @FindBy(name = "selaccount") WebElement ddAccountType;
    @FindBy(name = "inideposit") WebElement txtInitialDeposit;
    @FindBy(name = "button2") WebElement btnSubmit;

    public NewAccountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void createNewAccount(String customerId, String type, String deposit) {
        txtCustomerId.sendKeys(customerId);
        new Select(ddAccountType).selectByVisibleText(type);
        txtInitialDeposit.sendKeys(deposit);
        btnSubmit.click();
    }
}