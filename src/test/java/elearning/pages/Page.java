package elearning.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

/** What every page with a form can do. The tests never look for buttons or fields themselves. */
public abstract class Page {
    protected static final By NAME = By.id("name");
    protected static final By EMAIL = By.id("email");
    protected static final By PASSWORD = By.id("password");
    protected static final By SUBMIT = By.cssSelector("button.btn.bu");
    private static final By ERROR = By.cssSelector(".alert-danger, .invalid-feedback, .text-danger");

    private static final Duration LONGEST_WAIT = Duration.ofSeconds(10);

    protected final WebDriver driver;
    private final String formAddress;

    protected Page(WebDriver driver) {
        this.driver = driver;
        waitFor("The page has no form").until(ExpectedConditions.presenceOfElementLocated(EMAIL));
        this.formAddress = driver.getCurrentUrl();
    }

    /** A correct form takes the user to another page. */
    public void waitUntilLeft() {
        waitFor("The site did not accept the form")
                .until(ExpectedConditions.not(ExpectedConditions.urlToBe(formAddress)));
    }

    /**
     * The error of the site or, when the browser itself refused the email, the error of the browser. The users
     * page of the real site closes its form and hides the error inside it, so a hidden error counts too.
     */
    public String waitForError() {
        return waitFor("The site did not show an error").until(page -> {
            for (WebElement error : driver.findElements(ERROR)) {
                String text = error.getDomProperty("textContent");
                if (text != null && !text.isBlank()) {
                    return text.strip();
                }
            }
            Object refused = ((JavascriptExecutor) driver).executeScript(
                    "const email = document.getElementById('email');"
                            + "return email && email.value ? email.validationMessage : '';");
            return refused == null || refused.toString().isBlank() ? null : refused.toString();
        });
    }

    /** The message explains what went wrong when the wait ends without a result. */
    protected Wait<WebDriver> waitFor(String message) {
        return new WebDriverWait(driver, LONGEST_WAIT).withMessage(message);
    }

    protected void type(By field, String text) {
        WebElement input = waitFor("There is no field " + field)
                .until(ExpectedConditions.elementToBeClickable(field));
        input.clear();
        input.sendKeys(text);
    }

    protected void click(By button) {
        waitFor("There is no button " + button).until(ExpectedConditions.elementToBeClickable(button)).click();
    }
}
