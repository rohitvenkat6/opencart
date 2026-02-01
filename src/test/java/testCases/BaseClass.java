package testCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import java.net.URL;


public class BaseClass {

    public static WebDriver driver;
    public static Logger logger;
    public Properties p;

    @BeforeClass(groups= {"Sanity","Regression","Master"})
    @Parameters({"os","browser"})
    public void setup(String os, String br) throws IOException {
    	
    	//Loding cinfig.properties file
    	FileReader file= new FileReader("./src//test//resources//config.properties");
    	p=new Properties();
    	p.load(file);

        logger = LogManager.getLogger(this.getClass());

        logger.info("===== Test Execution Started =====");
        if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
        	DesiredCapabilities capabilities= new DesiredCapabilities();
        	//os
        	if(os.equalsIgnoreCase("windows")) {
        		capabilities.setPlatform(Platform.WIN11);
        	}
        	else if (os.equalsIgnoreCase("mac")) {
        		capabilities.setPlatform(Platform.MAC);
        		
        	}
        	else if (os.equalsIgnoreCase("linux")) {
        		capabilities.setPlatform(Platform.LINUX);
        	}
        	else {
        		System.out.println("no matching os");
        		return;
        	}
        	//browser
        	switch(br.toLowerCase()) {
        	case "chrome" : capabilities.setBrowserName("chrome"); break;
        	case "edge" : capabilities.setBrowserName("MicrosoftEdge"); break;
        	case "firefox" : capabilities.setBrowserName("firefox"); break;
        	default: System.out.println("no matching browser"); return;
        
        	}
        	driver=new RemoteWebDriver (new URL("http://localhost:4444/wd/hub"), capabilities);
        }

       if(p.getProperty("execution_env").equalsIgnoreCase("local")) {

        switch (br.toLowerCase()) {

            case "chrome":
                driver = new ChromeDriver();
                logger.info("Chrome browser launched");
                break;

            case "edge":
                driver = new EdgeDriver();
                logger.info("Edge browser launched");
                break;

            case "firefox":
                driver = new FirefoxDriver();
                logger.info("Firefox browser launched");
                break;

            default:
                System.out.println("Invalid browser name"); return;
        }
       }
        //we can use switch instead if-else
//        
//        @BeforeClass
//        @Parameters({"os","browser"})
//        public void setup(String os, String br) {
//
//            logger = LogManager.getLogger(this.getClass());
//            logger.info("===== Test Execution Started =====");
//
//            if (br.equalsIgnoreCase("chrome")) {
//
//                driver = new ChromeDriver();
//                logger.info("Chrome browser launched");
//
//            } else if (br.equalsIgnoreCase("edge")) {
//
//                driver = new EdgeDriver();
//                logger.info("Edge browser launched");
//
//            } else if (br.equalsIgnoreCase("firefox")) {
//
//                driver = new FirefoxDriver();
//                logger.info("Firefox browser launched");
//
//            } else {
//
//                logger.error("Invalid browser name provided: " + br);
//                throw new IllegalArgumentException("Browser not supported: " + br);
//            }

        driver.manage().deleteAllCookies();
        logger.info("Deleted all browser cookies");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        logger.info("Implicit wait set to 10 seconds");

        //driver.get("https://tutorialsninja.com/demo/");
        driver.get(p.getProperty("appURL1")); //reading URL from properties file
        logger.info("Application URL opened");

        driver.manage().window().maximize();
        logger.info("Browser window maximized");
    }
@AfterClass(groups= {"Sanity","Regression","Master"})
public void tearDown(){
driver.quit();	
}
    public String randomString() {
        logger.debug("Generating random alphabetic string");
        return RandomStringUtils.randomAlphabetic(5);
    }

    public String randomNumber() {
        logger.debug("Generating random numeric string");
        return RandomStringUtils.randomNumeric(10);
    }

    public String randomAlphaNumeric() {
        logger.debug("Generating random alphanumeric password");
        return RandomStringUtils.randomAlphabetic(3) + "@" + RandomStringUtils.randomNumeric(3);
    }
	
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}
	
	
}
