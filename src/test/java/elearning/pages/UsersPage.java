package elearning.pages;

import elearning.User;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** The admin's page: the list of the users, and a form that adds one. */
public class UsersPage extends Page {
    private static final By ADD_USER = By.xpath("/html/body/div[1]/header/div/div[1]/button");
    private static final By SAVE = By.xpath("/html/body/div[1]/header/div/div[2]/div[2]/form/div[2]/button");
    private static final By BODY = By.tagName("body");

    private UsersPage(WebDriver driver) {
        super(driver);
    }

    /** The site asks for a login first, then shows the users. */
    public static UsersPage open(WebDriver driver, String address, User admin) {
        driver.get(address + "/user");
        LoginPage login = new LoginPage(driver);
        login.logIn(admin);
        login.wait.until(ExpectedConditions.presenceOfElementLocated(ADD_USER));
        return new UsersPage(driver);
    }

    public void create(User user) {
        click(ADD_USER);
        type(NAME, user.name());
        type(EMAIL, user.email());
        type(PASSWORD, user.password());
        click(SAVE);
    }

    public void waitForUser(User user) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(BODY, user.email()));
    }
}
