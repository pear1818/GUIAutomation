package driver;

import com.microsoft.playwright.*;

public class PageManager {
    private static final ThreadLocal<Page> PAGE_THREAD_LOCAL = new ThreadLocal<>();
    private static Playwright playwright;
    private static Browser browser;

    public static void initBrowser() {
        if (playwright == null) {
            playwright = Playwright.create();
            browser = playwright.chromium().launch();
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                    .setHeadless(false)
                    .setChannel("chrome")); // 使用系统安装的 Google Chrome
            System.out.println("浏览器版本" + browser.version());
        }
    }

    public static void createPage() {
        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        page.setDefaultTimeout(10000);
        PAGE_THREAD_LOCAL.set(page);
    }

    public static Page getPage() {
        Page page = PAGE_THREAD_LOCAL.get();
        if (page == null) throw new IllegalStateException("Page 未初始化");
        return page;
    }

    public static void closePage() {
        Page page = PAGE_THREAD_LOCAL.get();
        if (page != null) {
            page.context().close();
            PAGE_THREAD_LOCAL.remove();
        }
    }

    public static void closeBrowser() {
        if (browser != null) {
            browser.close();
            playwright.close();
            browser = null;
            playwright = null;
        }
    }
}