package Listener;

import com.microsoft.playwright.Page;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PlaywrightListener implements ITestListener{
     public static Page page;

     @Override
     public  void  onTestStart(ITestResult result) {
         // not implemented
         try {
             page = (Page) result.getTestClass().getRealClass().getDeclaredField("page").get(result.getInstance());
         }
         catch(IllegalAccessException | NoSuchFieldException e)
         {
             e.printStackTrace();
         }
     }
    @Override
    public void onTestFailure(ITestResult result) {
            if (page !=null)
            {
                DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
                String timestamp= LocalDateTime.now().format(formatter);

                String fileName= result.getName()+ "_"+timestamp+ ".png";
                String filepath= "src/main/ScreenShot/Screenshot  " + fileName;

                try
                {
                    page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(filepath)).setFullPage(true));
                }
                catch (Exception e)

                {
                    e.printStackTrace();
                }

            }

    }

}
