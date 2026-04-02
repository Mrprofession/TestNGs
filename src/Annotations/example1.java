package Annotations;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class example1 {

    public String baseUrl = "http://demo.guru99.com/test/newtours/";
    String driverPath = "C:\\chromedriver.exe";
    public WebDriver driver;

    @BeforeTest
    public void launchBrowser() {
        System.out.println("launching chrome browser");
        System.setProperty("webdriver.chrome.driver", driverPath);
        driver = new ChromeDriver();
        driver.get(baseUrl);
    }

    @Test
    public void verifyHomepageTitle() {
        String expectedTitle = "Welcome: Mercury Tours";
        String actualTitle = driver.getTitle();
        Assert.assertEquals(actualTitle, expectedTitle);
    }

    @Test
    public void verifyRegisterTitle() throws InterruptedException {
        driver.findElement(By.xpath("//a[text()='REGISTER']")).click();
        Thread.sleep(5000);

        String expTitle = "Register: Mercury Tours";
        String actTitle = driver.getTitle();

        Assert.assertEquals(actTitle, expTitle);
    }

    @AfterTest
    public void terminateBrowser() {
        driver.close();
    }
}