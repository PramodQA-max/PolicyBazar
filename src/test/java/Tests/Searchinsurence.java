package Tests;

import Base.PlaywrightFactory;
import com.microsoft.playwright.Page;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Searchinsurence {
    public Page page;
    PlaywrightFactory fact= new PlaywrightFactory();
    @BeforeClass
    public void init()
    {
      page= fact.initBrowser();
    }

    @Test
    public void test01()
    {
        page.locator(".log").click();
    }
}
