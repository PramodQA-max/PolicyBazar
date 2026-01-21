package Base;

import Utils.Constant;
import com.microsoft.playwright.*;

public class PlaywrightFactory {

    private static ThreadLocal<Playwright> playwright= new ThreadLocal<>();
    private static ThreadLocal<Browser> browser= new ThreadLocal<>();
    private static ThreadLocal<BrowserContext> context= new ThreadLocal<>();
    private static ThreadLocal<Page> page1 = new ThreadLocal<>();


    public static Playwright getPlaywright() { return playwright.get(); }
    public static Browser getBrowser() { return browser.get(); }
    public static BrowserContext getContext() { return context.get(); }
    public static Page getPage() { return page1.get(); }

    private String browsername= Constant.ConfigConstants.BROWSERNAME;

    private String url=Constant.ConfigConstants.BASEURL;
    public Page initBrowser()
    {
        playwright.set(Playwright.create());
        switch (browsername.toLowerCase())
        {
            case "chromium":
                browser.set(playwright.get().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(2000)));
                break;
            case "firefox":
               browser.set(playwright.get().firefox().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(2000)));
                break;

            default:
                browser.set(playwright.get().chromium().launch());
        }
        context.set(browser.get().newContext());
        Page page= getContext().newPage();
        page.navigate(url);
        page1.set(page);
        return getPage();
    }

    public static void tearDown() {
        context.get().close();
        browser.get().close();
        playwright.get().close();

        context.remove();
        browser.remove();
        playwright.remove();
        page1.remove();
    }
}
