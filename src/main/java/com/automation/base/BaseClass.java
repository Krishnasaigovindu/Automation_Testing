package com.automation.base;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.automation.utilities.ReadConfig;

public class BaseClass {

    protected ReadConfig readconfig = new ReadConfig();

    public String baseURL = readconfig.getApplicationURL();
    public static WebDriver driver;

    @Parameters("browser")
    @BeforeClass
    public void setup(String br) {

        if (br.equals("chrome")) {
            driver = new ChromeDriver();
        } else if (br.equals("firefox")) {
            driver = new FirefoxDriver();
        } else if (br.equals("edge")) {
            driver = new EdgeDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(baseURL);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public String captureScreen(String tname) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        String target = System.getProperty("user.dir") + "/Screenshots/" + tname + "_" + timeStamp + ".png";
        File targetFile = new File(target);
        
        FileUtils.copyFile(source, targetFile);
        System.out.println("Screenshot taken");
        return target;
    }
}
