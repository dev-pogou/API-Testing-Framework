package com.orangehrm.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {

    protected static Properties prop;
    protected static WebDriver driver;

    @BeforeSuite
    public void loadConfig() throws IOException {
        //Load the config file
        prop = new Properties();
        FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
        prop.load(fis);
    }

    private void launchBrowser(){
        //Initialize webdriver based on browser defined in config.properties
        String browser = prop.getProperty("browser");

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else if (browser.equalsIgnoreCase("internetexplorer")) {
            driver = new InternetExplorerDriver();
        } else {
            throw new IllegalArgumentException("browser not supported"+browser);
        }
    }

    private void configureBrowser(){
        //Implicit Wait
        int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

        driver.manage().window().maximize();

        try {
            driver.get(prop.getProperty("url"));
        }catch(Exception e){
            System.out.println("Failed to navigate to URL :"+e.getMessage());
        }
    }

    @BeforeMethod
    public void setUp() throws IOException {
        System.out.println("setting up webdriver for: "+this.getClass().getSimpleName());
        launchBrowser();
        configureBrowser();
    }

    @AfterMethod
    public void tearDown(){
        if(driver!=null){
            try {
                driver.quit();
            }catch(Exception e){
                System.out.println("Failed to quit the driver :"+e.getMessage());
            }
        }
    }

}
