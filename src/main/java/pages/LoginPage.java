package pages;

import org.openqa.selenium.By;
import utils.DriverManager;
import utils.WaitUtils;

import java.nio.ByteOrder;

public class LoginPage {

    private By username = By.id("username");
    private By password = By.id("password");
    private By loginBtn = By.cssSelector("button[type='submit']");

    public void login(String user, String pass) {
        WaitUtils.waitForElement(username);
        DriverManager.getDriver().findElement(username).sendKeys(user);
        DriverManager.getDriver().findElement(password).sendKeys(pass);
        DriverManager.getDriver().findElement(loginBtn).click();
    }

}
