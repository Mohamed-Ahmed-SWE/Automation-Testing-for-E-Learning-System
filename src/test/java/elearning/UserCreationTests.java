package elearning;

import static org.junit.jupiter.api.Assertions.assertFalse;

import elearning.pages.UsersPage;
import org.junit.jupiter.api.Test;

class UserCreationTests extends SiteTest {

    @Test
    void test1_SuccessfulUserCreation() {
        User user = User.random();
        UsersPage page = UsersPage.open(driver, address, admin);
        page.create(user);
        page.waitForUser(user);
    }

    @Test
    void test2_InvalidEmailFormat() {
        UsersPage page = UsersPage.open(driver, address, admin);
        page.create(User.random().withEmail("test_gmail.com"));
        assertFalse(page.waitForError().isBlank());
    }

    @Test
    void test3_EmailAlreadyExists() {
        User user = registeredUser();
        UsersPage page = UsersPage.open(driver, address, admin);
        page.create(user);
        assertFalse(page.waitForError().isBlank());
    }
}
