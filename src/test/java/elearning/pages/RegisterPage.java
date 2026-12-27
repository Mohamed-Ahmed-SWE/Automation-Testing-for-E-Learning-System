package elearning.pages;

import elearning.User;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends Page {
    private static final By REPEAT_PASSWORD = By.id("confpass");

    private RegisterPage(WebDriver driver) {
        super(driver);
    }

    public static RegisterPage open(WebDriver driver, String address) {
        driver.get(address + "/");
        driver.findElement(By.linkText("Register")).click();
        return new RegisterPage(driver);
    }

    public void register(User user) {
        type(NAME, user.name());
        type(EMAIL, user.email());
        type(PASSWORD, user.password());
        type(REPEAT_PASSWORD, user.password());
        click(SUBMIT);
    }
}
