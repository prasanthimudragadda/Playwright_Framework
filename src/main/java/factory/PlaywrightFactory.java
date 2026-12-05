package factory;

import com.microsoft.playwright.*;
import config.ConfigReader;

import java.nio.file.Paths;

public class PlaywrightFactory {

    Playwright playwright;
    Browser browser;
    BrowserContext context;
    Page page;

    public Page initDriver(){
        return initDriver(null);
    }
    public Page initDriver(String storageStatePath) {
        String browserName = ConfigReader.get("browser");
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));
        playwright = Playwright.create();
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(headless);
        System.out.println("Launching browser: " + browserName);
        if (browserName.equalsIgnoreCase("firefox")) {
            browser = playwright.firefox().launch(options);
        } else if (browserName.equalsIgnoreCase("webkit")) {
            browser = playwright.webkit().launch(options);
        } else if (browserName.equalsIgnoreCase("chromium")) {
            browser = playwright.chromium().launch(options);
        } else {
            throw new IllegalArgumentException("Unknown browser:" + browserName);
        }
        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions();
        if(storageStatePath!=null){
            contextOptions.setStorageStatePath(Paths.get(storageStatePath));
        }
        context = browser.newContext(contextOptions);
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true).setSnapshots(true).setSources(false));
        page = context.newPage();
        page.navigate(ConfigReader.get("baseUrl"));
        return page;
    }

    public void closeBrowser() {
        if (page != null) page.close();
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    public void stopTracing(String path) {
        if (context == null) return;
        if (path != null) {
            context.tracing().stop(new Tracing.StopOptions().setPath(Paths.get(path)));
        } else {
            context.tracing().stop();
        }
    }

    public void saveLoginState(String path){
        context.storageState(new BrowserContext.StorageStateOptions().setPath(Paths.get(path)));
    }
}

