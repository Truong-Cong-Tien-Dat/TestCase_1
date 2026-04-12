package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor; // Thêm thư viện này
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement; // Thêm thư viện này

public class LogoutPage {
    private WebDriver driver;

    private By linkLogout = By.linkText("Log out");

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickLogout() {
        WebElement btnLogout = driver.findElement(linkLogout);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", btnLogout);
    }
}