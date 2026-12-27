package elearning.pages;

import elearning.User;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends Page {

    LoginPage(WebDriver driver) {
        super(driver);
    }

    public static LoginPage open(WebDriver driver, String address) {
        driver.get(address + "/");
        driver.findElement(By.linkText("Log in")).click();
        return new LoginPage(driver);
    }

    public void logIn(User user) {
        type(EMAIL, user.email());
        type(PASSWORD, user.password());
        click(SUBMIT);
    }
}
