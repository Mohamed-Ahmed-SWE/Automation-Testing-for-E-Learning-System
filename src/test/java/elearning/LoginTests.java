package elearning;

import static org.junit.jupiter.api.Assertions.assertFalse;

import elearning.pages.LoginPage;
import org.junit.jupiter.api.Test;

class LoginTests extends SiteTest {

    @Test
    void test1_SuccessfulLogin() {
        User user = registeredUser();
        LoginPage page = openLogin();
        page.logIn(user);
        page.waitUntilLeft();
    }

    @Test
    void test2_InvalidEmail() {
        LoginPage page = openLogin();
        page.logIn(User.random().withEmail("invalid-email"));
        assertFalse(page.waitForError().isBlank());
    }

    @Test
    void test3_WrongPassword() {
        User user = registeredUser();
        LoginPage page = openLogin();
        page.logIn(user.withPassword("wrongpassword"));
        assertFalse(page.waitForError().isBlank());
    }
}
