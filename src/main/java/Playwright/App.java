package Playwright;

/**
 * Author : Gautham Sankar
 **/
import com.microsoft.playwright.*;
        import java.nio.file.Paths;

public class App {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            Page page = browser.newPage();
            page.navigate("https://www.google.com");
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("src/main/java/playwright/example.png")));
        }
    }
}
