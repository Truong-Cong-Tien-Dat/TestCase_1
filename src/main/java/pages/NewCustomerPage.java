package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewCustomerPage {
    WebDriver driver;

    @FindBy(name = "name") WebElement txtCustomerName;
    @FindBy(xpath = "//input[@value='f']") WebElement rdGenderFemale;
    @FindBy(name = "dob") WebElement txtDob;
    @FindBy(name = "addr") WebElement txtAddress;
    @FindBy(name = "city") WebElement txtCity;
    @FindBy(name = "state") WebElement txtState;
    @FindBy(name = "pinno") WebElement txtPin;
    @FindBy(name = "telephoneno") WebElement txtMobile;
    @FindBy(name = "emailid") WebElement txtEmail;
    @FindBy(name = "sub") WebElement btnSubmit;

    public NewCustomerPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void createNewCustomer(String name, String dob, String addr, String city, String state, String pin, String mobile, String email) {
        txtCustomerName.sendKeys(name);
        txtDob.sendKeys(dob);
        txtAddress.sendKeys(addr);
        txtCity.sendKeys(city);
        txtState.sendKeys(state);
        txtPin.sendKeys(pin);
        txtMobile.sendKeys(mobile);
        txtEmail.sendKeys(email);
        btnSubmit.click();
    }
}