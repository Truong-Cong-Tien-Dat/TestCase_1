package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewCustomerPage {
    private WebDriver driver;

    private By txtName = By.name("name");
    private By rdoMale = By.xpath("//input[@value='m']");
    private By txtDob = By.name("dob");
    private By txtAddress = By.name("addr");
    private By txtCity = By.name("city");
    private By txtState = By.name("state");
    private By txtPin = By.name("pinno");
    private By txtMobile = By.name("telephoneno");
    private By txtEmail = By.name("emailid");
    private By txtPassword = By.name("password");
    private By btnSubmit = By.name("sub");

    public NewCustomerPage(WebDriver driver) {
        this.driver = driver;
    }

    public void createNewCustomer(String name, String dob, String address, String city, String state, String pin, String mobile, String email, String password) {

        driver.findElement(txtName).sendKeys(name);

        driver.findElement(rdoMale).click();

        driver.findElement(txtDob).sendKeys(dob);

        driver.findElement(txtAddress).sendKeys(address);
        driver.findElement(txtCity).sendKeys(city);
        driver.findElement(txtState).sendKeys(state);

        driver.findElement(txtPin).sendKeys(pin);
        driver.findElement(txtMobile).sendKeys(mobile);

        driver.findElement(txtEmail).sendKeys(email);
        driver.findElement(txtPassword).sendKeys(password);

        driver.findElement(btnSubmit).click();
    }
}