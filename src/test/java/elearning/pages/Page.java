package elearning.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** What every page with a form can do. The tests never look for buttons or fields themselves. */
public abstract class Page {
    protected static final By NAME = By.id("name");
    protected static final By EMAIL = By.id("email");
    protected static final By PASSWORD = By.id("password");
    protected static final By SUBMIT = By.cssSelector("button.btn.bu");
    private static final By ERROR = By.cssSelector(".alert-danger, .invalid-feedback, .text-danger");

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    private final String formAddress;

    protected Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(EMAIL));
        this.formAddress = driver.getCurrentUrl();
    }

    /** A correct form takes the user to another page. */
    public void waitUntilLeft() {
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(formAddress)));
    }

    /** The error of the site or, when the browser itself refused the email, the error of the browser. */
    public String waitForError() {
        return wait.until(page -> {
            for (WebElement error : driver.findElements(ERROR)) {
                if (error.isDisplayed() && !error.getText().isBlank()) {
                    return error.getText();
                }
            }
            Object refused = ((JavascriptExecutor) driver).executeScript(
                    "const email = document.getElementById('email');"
                            + "return email && email.value ? email.validationMessage : '';");
            return refused == null || refused.toString().isBlank() ? null : refused.toString();
        });
    }

    protected void type(By field, String text) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(field));
        input.clear();
        input.sendKeys(text);
    }

    protected void click(By button) {
        wait.until(ExpectedConditions.elementToBeClickable(button)).click();
    }
}
