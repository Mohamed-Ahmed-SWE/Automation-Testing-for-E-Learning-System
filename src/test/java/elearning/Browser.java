package elearning;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

/** Opens the browser that was chosen in the settings. */
final class Browser {
    private Browser() {
    }

    static WebDriver open() {
        return switch (Settings.BROWSER) {
            case "chrome" -> new ChromeDriver(prepare(new ChromeOptions()));
            case "edge" -> new EdgeDriver(prepare(new EdgeOptions()));
            default -> throw new IllegalArgumentException("The browser must be chrome or edge");
        };
    }

    private static <T extends ChromiumOptions<T>> T prepare(T options) {
        options.addArguments("--window-size=1280,800");
        if (!Settings.SHOW_BROWSER) {
            options.addArguments("--headless=new");
        }
        return options;
    }
}
