import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class ExtentReport {

    static WebDriver driver = new ChromeDriver();
    static ExtentReports extent;
    static ExtentTest test;

    // ============================================
    //  SETUP EXTENT REPORT
    // ============================================

    @BeforeSuite
    public void setupExtent() {

        String reportPath = System.getProperty("user.dir") + "/OrangeHRM_ExtentReport.html";

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        spark.config().setDocumentTitle("Automation Report");
        spark.config().setReportName("OrangeHRM Execution Report");

        extent = new ExtentReports();
        extent.attachReporter(spark);

        extent.setSystemInfo("Tester", "Maneesh P");
        extent.setSystemInfo("Browser", "Chrome");
    }

    // ============================================
    //  Screenshot Method (USED IN FAIL)
    // ============================================

    public String captureScreenshot(String name) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);

        String path = System.getProperty("user.dir") + "/screenshots/" + name + ".png";
        File dest = new File(path);
        FileHandler.copy(src, dest);

        return path;
    }

    // ============================================
    //  AUTOMATIC REPORT LOGGING AFTER EACH @Test
    // ============================================

    @AfterMethod
    public void updateReport(ITestResult result) throws IOException {

        if (result.getStatus() == ITestResult.FAILURE) {
            String screenshotPath = captureScreenshot(result.getName());
            test.fail("Test Failed: " + result.getThrowable());
            test.addScreenCaptureFromPath(screenshotPath);

        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed Successfully");

        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Test Skipped");
        }
    }

    // ============================================
    //  YOUR TEST CASES (SAME AS YOU PROVIDED)
    // ============================================

    @Test(priority = 1)
    public void Drive() {
        test = extent.createTest("Launch Application");
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test(priority = 2, enabled = false)
    void logo() throws InterruptedException {
        test = extent.createTest("Check Logo");
        Thread.sleep(2000);
        boolean exist = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[1]/img")).isDisplayed();
        test.info("Logo Display Status: " + exist);
    }

    @Test(priority = 3)
    void loginTest() throws IOException {
        test = extent.createTest("Login Test");

        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();


    }

    @Test(priority = 4)
    void navigatetopim() throws IOException {
        test = extent.createTest("Navigate to PIM");

        WebElement pim = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a/span"));
        pim.click();


    }

    @Test(priority = 5)
    void addemployee() throws InterruptedException, IOException {
        test = extent.createTest("Add Employee");

        WebElement adduser = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[3]"));
        adduser.click();

        driver.findElement(By.name("firstName")).sendKeys("mani");
        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("p");
        Thread.sleep(2000);

        WebElement createlogindetails = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[2]/div/label/span"));
        createlogindetails.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String uniqueUser = "mani_" + System.currentTimeMillis();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Username']/parent::div/following-sibling::div/input")))
                .sendKeys(uniqueUser);

        WebElement password = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[1]/div/div[2]/input"));
        password.sendKeys("manI@123");

        WebElement conpassword = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[2]/div/div[2]/input"));
        conpassword.sendKeys("manI@123");

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Personal Details']")));


    }

    @Test(priority = 6, dependsOnMethods = {"addemployee"})
    void logout() {
        test = extent.createTest("Logout");

        WebElement drop = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/i"));
        drop.click();

        WebElement logout = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/ul/li[4]/a"));
        logout.click();
    }

    @AfterSuite
    public void closebrowser() {
        driver.quit();
        extent.flush();   // Final report generation
    }

}