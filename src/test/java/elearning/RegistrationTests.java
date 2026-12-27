package elearning;

import static org.junit.jupiter.api.Assertions.assertFalse;

import elearning.pages.RegisterPage;
import org.junit.jupiter.api.Test;

class RegistrationTests extends SiteTest {

    @Test
    void test1_SuccessfulRegistration() {
        RegisterPage page = openRegister();
        page.register(User.random());
        page.waitUntilLeft();
    }

    @Test
    void test2_InvalidEmail() {
        RegisterPage page = openRegister();
        page.register(User.random().withEmail("invalid-email"));
        assertFalse(page.waitForError().isBlank());
    }

    @Test
    void test3_ExistingUser() {
        User user = registeredUser();
        RegisterPage page = openRegister();
        page.register(user);
        assertFalse(page.waitForError().isBlank());
    }
}
