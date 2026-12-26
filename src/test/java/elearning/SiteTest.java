package elearning;

import elearning.pages.LoginPage;
import elearning.pages.RegisterPage;
import elearning.site.DemoSite;
import java.io.IOException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

/** Every test gets a new browser, and it is always closed, even when the test fails. */
abstract class SiteTest {
    protected WebDriver driver;
    protected String address;
    protected User admin;
    private DemoSite demoSite;

    @BeforeEach
    void open() throws IOException {
        if (Settings.SITE.isEmpty()) {
            admin = User.random();
            demoSite = new DemoSite(admin);
            address = demoSite.start();
        } else {
            admin = Settings.admin();
            address = Settings.SITE.replaceAll("/+$", "");
        }
        driver = Browser.open();
    }

    @AfterEach
    void close() {
        if (driver != null) {
            driver.quit();
        }
        if (demoSite != null) {
            demoSite.stop();
        }
    }

    protected LoginPage openLogin() {
        return LoginPage.open(driver, address);
    }

    protected RegisterPage openRegister() {
        return RegisterPage.open(driver, address);
    }

    /** Registers a new user, then forgets the visit so the next page starts logged out. */
    protected User registeredUser() {
        User user = User.random();
        RegisterPage page = openRegister();
        page.register(user);
        page.waitUntilLeft();
        driver.manage().deleteAllCookies();
        return user;
    }
}
