package elearning.site;

import elearning.User;
import java.util.Collection;

/** The HTML of the demo site. */
final class Pages {
    private static final String STYLE = """
            * { box-sizing: border-box; margin: 0 }
            body { font: 16px/1.5 system-ui, "Segoe UI", sans-serif; background: #f3f5fa; color: #1d2540 }
            nav { background: #27348b; color: #fff; padding: 16px 32px; font-size: 20px; font-weight: 700 }
            main, .users { max-width: 420px; margin: 48px auto; background: #fff; padding: 32px;
                border-radius: 12px; border: 1px solid #dde2ef }
            .users { max-width: 760px }
            h1 { font-size: 26px; margin-bottom: 16px }
            label { display: block; margin: 14px 0 4px; font-weight: 600 }
            input { width: 100%; padding: 10px 12px; font: inherit; border: 1px solid #8b94b2; border-radius: 8px }
            .btn { display: inline-block; margin-top: 20px; padding: 10px 22px; font: inherit; font-weight: 600;
                color: #fff; background: #27348b; border: 0; border-radius: 8px; text-decoration: none; cursor: pointer }
            .alert-danger { padding: 10px 14px; margin-bottom: 12px; border-radius: 8px; color: #8a1220;
                background: #fde8ea }
            table { width: 100%; margin-top: 24px; border-collapse: collapse }
            th, td { text-align: left; padding: 10px; border-bottom: 1px solid #dde2ef }
            """;
    private static final String EMAIL_AND_PASSWORD = """
            <label for="email">Email</label><input id="email" name="email" type="email" required>
            <label for="password">Password</label><input id="password" name="password" type="password" required>
            """;
    private static final String NAME = """
            <label for="name">Name</label><input id="name" name="name" required>
            """;

    private Pages() {
    }

    static String home() {
        return page("Welcome", """
                <main><h1>Learn something new</h1><p>Log in to see your courses, or open a new account.</p>
                <a class="btn" href="/login">Log in</a> <a class="btn" href="/register">Register</a></main>
                """);
    }

    static String login(String error, String next) {
        return page("Log in", "<main><h1>Log in</h1>" + alert(error) + "<form method=\"post\" action=\"/login\">"
                + "<input type=\"hidden\" name=\"next\" value=\"" + next + "\">" + EMAIL_AND_PASSWORD
                + "<button class=\"btn bu\">Log in</button></form></main>");
    }

    static String register(String error) {
        return page("Register", "<main><h1>Register</h1>" + alert(error) + "<form method=\"post\">" + NAME
                + EMAIL_AND_PASSWORD + """
                <label for="confpass">Repeat the password</label>
                <input id="confpass" name="confpass" type="password" required>
                <button class="btn bu">Register</button></form></main>
                """);
    }

    static String dashboard(User user) {
        return page("Dashboard", "<main><h1>Hello, " + safe(user.name()) + "</h1><p>You are logged in.</p></main>");
    }

    /** The tests find these two buttons by their place in the page, as in the real site. */
    static String users(Collection<User> users, String error) {
        StringBuilder rows = new StringBuilder();
        for (User user : users) {
            rows.append("<tr><td>").append(safe(user.name())).append("</td><td>").append(safe(user.email()))
                    .append("</td></tr>");
        }
        return page("Users", """
                <header class="users"><div>
                <div><h1>Users</h1><button class="btn" onclick="popup.hidden = false">Add user</button></div>
                <div id="popup" hidden><div></div><div><form method="post"><div>
                """ + NAME + EMAIL_AND_PASSWORD + """
                </div><div><button class="btn">Save</button></div></form></div></div>
                </div>
                """ + alert(error) + "<table><tr><th>Name</th><th>Email</th></tr>" + rows + "</table></header>");
    }

    static String notFound() {
        return page("Not found", "<main><h1>This page does not exist</h1></main>");
    }

    private static String page(String title, String content) {
        return "<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"utf-8\"><title>" + title + "</title><style>"
                + STYLE + "</style></head><body><div><nav>E-Learning (demo)</nav>" + content + "</div></body></html>";
    }

    private static String alert(String error) {
        return error.isEmpty() ? "" : "<p class=\"alert-danger\" role=\"alert\">" + error + "</p>";
    }

    private static String safe(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}
