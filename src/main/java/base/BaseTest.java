package base;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import pages.JobRegistrationFromPage;
import utils.ConfigReader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {
    protected WebDriver driver;
    protected ConfigReader configReader;

    public WebDriver intlizeDriver() throws IOException {
        configReader = new ConfigReader();
        String browser = configReader.getProperty("browser");
        String implictWaitTimeStr = configReader.getProperty("implicitWait");
        int implictWaitTime = Integer.parseInt(implictWaitTimeStr);

        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-infobars");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--start-maximized");
            options.addArguments("--remote-allow-origins=*");
            driver = new ChromeDriver(options);

        } else if (browser.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("--headless");
            options.addArguments("--window-size=1920,1080");
            driver = new FirefoxDriver(options);
        } else if (browser.equalsIgnoreCase("edge")) {
            EdgeOptions options = new EdgeOptions();
            options.addArguments("--headless");
            options.addArguments("--window-size=1920,1080");
            driver = new EdgeDriver(options);
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implictWaitTime));
        return driver;

    }

    public String getScreenshot(String testCaseName,WebDriver driver) throws IOException {

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        // Save screenshot inside "reports" folder
        String destinationPath = System.getProperty("user.dir")
                + File.separator + "reports"
                + File.separator + testCaseName + ".png";
        File file = new File(destinationPath);

        FileUtils.copyFile(source, file);

        // Return relative path (so HTML can find it)
        return "." + File.separator + testCaseName + ".png";
    }

    @BeforeMethod(alwaysRun = true)
    public JobRegistrationFromPage launchApplicaton() throws IOException {
        configReader = new ConfigReader();
        String baseURL = configReader.getProperty("baseURL");
        driver = intlizeDriver();
        JobRegistrationFromPage jobRegistrationFromPage = new JobRegistrationFromPage(driver);
        jobRegistrationFromPage.goTo(baseURL);
        return jobRegistrationFromPage;
    }

   @AfterMethod(alwaysRun = true)
   public void tearDown() {
      driver.quit();
   }
}


