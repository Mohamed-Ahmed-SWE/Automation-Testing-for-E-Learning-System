package elearning.site;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import elearning.User;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/**
 * A small e-learning site for trying the tests without the real one. It has the same fields, buttons and links,
 * keeps its users in memory, and only this computer can open it.
 */
public class DemoSite {
    private static final String EMAIL_FORMAT = "[^@\\s]+@[^@\\s]+\\.[^@\\s]+";

    private final User admin;
    private final Map<String, User> users = new LinkedHashMap<>();
    private final Map<String, User> visits = new LinkedHashMap<>();
    private HttpServer server;

    public DemoSite(User admin) {
        this.admin = admin;
        users.put(admin.email(), admin);
    }

    /** Starts on any free port, and returns the address. */
    public String start() throws IOException {
        server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
        server.createContext("/", this::answer);
        server.start();
        return "http://127.0.0.1:" + server.getAddress().getPort();
    }

    public void stop() {
        server.stop(0);
    }

    private void answer(HttpExchange exchange) throws IOException {
        Map<String, String> form = readForm(exchange);
        boolean sent = exchange.getRequestMethod().equals("POST");
        User visitor = visits.get(visitOf(exchange));
        switch (exchange.getRequestURI().getPath()) {
            case "/" -> show(exchange, Pages.home());
            case "/login" -> {
                if (sent) {
                    logIn(exchange, form);
                } else {
                    show(exchange, Pages.login("", ""));
                }
            }
            case "/register" -> {
                if (sent) {
                    register(exchange, form);
                } else {
                    show(exchange, Pages.register(""));
                }
            }
            case "/dashboard" -> {
                if (visitor == null) {
                    goTo(exchange, "/login");
                } else {
                    show(exchange, Pages.dashboard(visitor));
                }
            }
            case "/user" -> {
                if (visitor == null) {
                    show(exchange, Pages.login("", "/user"));
                } else if (visitor != admin) {
                    goTo(exchange, "/dashboard");
                } else {
                    show(exchange, Pages.users(users.values(), sent ? add(form) : ""));
                }
            }
            default -> send(exchange, 404, Pages.notFound());
        }
    }

    private void logIn(HttpExchange exchange, Map<String, String> form) throws IOException {
        User user = users.get(form.get("email"));
        boolean toUsers = "/user".equals(form.get("next"));
        if (user == null || !user.password().equals(form.get("password"))) {
            show(exchange, Pages.login("Wrong email or password", toUsers ? "/user" : ""));
            return;
        }
        startVisit(exchange, user);
        goTo(exchange, toUsers ? "/user" : "/dashboard");
    }

    private void register(HttpExchange exchange, Map<String, String> form) throws IOException {
        String error = form.getOrDefault("password", "").equals(form.get("confpass"))
                ? add(form) : "The passwords are not the same";
        if (!error.isEmpty()) {
            show(exchange, Pages.register(error));
            return;
        }
        startVisit(exchange, users.get(form.get("email")));
        goTo(exchange, "/dashboard");
    }

    /** Adds the user in the form, and returns the error or an empty text. */
    private String add(Map<String, String> form) {
        User user = new User(form.getOrDefault("name", ""), form.getOrDefault("email", ""),
                form.getOrDefault("password", ""));
        if (user.name().isBlank() || !user.email().matches(EMAIL_FORMAT)) {
            return "Enter a name and a correct email";
        }
        if (user.password().length() < 8) {
            return "The password needs at least 8 characters";
        }
        return users.putIfAbsent(user.email(), user) == null ? "" : "This email is already registered";
    }

    private void startVisit(HttpExchange exchange, User user) {
        String visit = UUID.randomUUID().toString();
        visits.put(visit, user);
        exchange.getResponseHeaders().add("Set-Cookie", "visit=" + visit + "; HttpOnly; SameSite=Strict; Path=/");
    }

    private static String visitOf(HttpExchange exchange) {
        String cookie = exchange.getRequestHeaders().getFirst("Cookie");
        return cookie == null ? "" : cookie.replaceFirst("^visit=", "");
    }

    private static Map<String, String> readForm(HttpExchange exchange) throws IOException {
        Map<String, String> form = new LinkedHashMap<>();
        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        for (String field : body.split("&")) {
            String[] parts = field.split("=", 2);
            if (parts.length == 2) {
                form.put(parts[0], URLDecoder.decode(parts[1], StandardCharsets.UTF_8));
            }
        }
        return form;
    }

    private static void goTo(HttpExchange exchange, String path) throws IOException {
        exchange.getResponseHeaders().add("Location", path);
        exchange.sendResponseHeaders(303, -1);
        exchange.close();
    }

    private static void show(HttpExchange exchange, String page) throws IOException {
        send(exchange, 200, page);
    }

    private static void send(HttpExchange exchange, int status, String page) throws IOException {
        byte[] bytes = page.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add("Content-Type", "text/html; charset=utf-8");
        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }
}
