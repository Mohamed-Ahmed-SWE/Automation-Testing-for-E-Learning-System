package elearning;

import java.util.UUID;

/** The details of one user of the site. */
public record User(String name, String email, String password) {

    /** A user with a new email every time, so the tests can run again and again. */
    static User random() {
        String id = UUID.randomUUID().toString().substring(0, 8);
        return new User("user_" + id, "user_" + id + "@example.com", "password_" + id);
    }

    User withEmail(String other) {
        return new User(name, other, password);
    }

    User withPassword(String other) {
        return new User(name, email, other);
    }
}
