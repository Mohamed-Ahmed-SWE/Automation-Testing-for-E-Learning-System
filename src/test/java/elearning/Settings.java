package elearning;

/** What can be changed when the tests start, such as -Dbrowser=edge. */
final class Settings {
    /** The address of a real site. When it is empty, the tests start the demo site. */
    static final String SITE = System.getProperty("site", "");
    static final String BROWSER = System.getProperty("browser", "chrome");
    static final boolean SHOW_BROWSER = Boolean.getBoolean("show");

    private Settings() {
    }

    /** The admin's password comes from the environment, so it is never written in the code or in a command. */
    static User admin() {
        return new User("admin", required("ADMIN_EMAIL"), required("ADMIN_PASSWORD"));
    }

    private static String required(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Set " + name + " before you test a real site");
        }
        return value;
    }
}
