import org.junit.AfterClass;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.time.Duration;


public class DemoTest{

    static WebDriver driver=new ChromeDriver();
    @Test(priority = 1)
    public void Drive()
    {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }


    @Test(priority = 2,enabled = false)
    void logo() throws InterruptedException {
        Thread.sleep(2000);
        boolean exist=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[1]/img")).isDisplayed();
        System.out.println("logo: "+exist);
    }


    @Test(priority = 3)
    void loginTest() throws IOException, InterruptedException {
        driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
        Thread.sleep(2000);
        TakesScreenshot ts=(TakesScreenshot) driver;
        File src=ts.getScreenshotAs(OutputType.FILE);
        File destination=new File("C:\\tekstac courses\\testNG\\miniproject\\screenshots\\login.png");
        FileHandler.copy(src,destination);
    }


    @Test(priority = 4,dependsOnMethods = {"loginTest"})
    void navigatetopim() throws IOException {
        WebElement pim=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a/span"));
        pim.click();

        }

    @Test(priority = 5)
    void addemployee() throws InterruptedException, IOException {

        WebElement adduser=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[3]"));
        adduser.click();
        WebElement firstname= driver.findElement(By.name("firstName"));
        firstname.sendKeys("mani");

        WebElement lastname= driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
        lastname.sendKeys("p");

        /*WebElement id=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input"));
        id.clear();
        id.sendKeys("093111");*/

        WebElement createlogindetails= driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[2]/div/label/span"));
        createlogindetails.click();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        String uniqueUsername = "mani_" + System.currentTimeMillis();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Username']/parent::div/following-sibling::div/input"))).sendKeys(uniqueUsername);
        WebElement password=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[1]/div/div[2]/input"));
        password.sendKeys("manI@123");
        WebElement conpassword=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[4]/div/div[2]/div/div[2]/input"));
        conpassword.sendKeys("manI@123");
        WebElement save= driver.findElement(By.xpath("//button[@type='submit']"));
        save.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Personal Details']")));
        WebElement nationality = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[3]/div[1]/div[1]/div/div[2]/div/div/div[1]")));
        nationality.click();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']//span[text()='Indian']"))).click();
        WebElement maritalstatus = driver.findElement(By.xpath("//label[text()='Marital Status']/parent::div/following-sibling::div//div[@class='oxd-select-text-input']"));
        maritalstatus.click();


        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@role='listbox']//span[text()='Single']"))).click();
        driver.findElement(By.xpath("//label[text()='Male']")).click();
        driver.findElement(By.xpath("(//button[@type='submit'])[1]")).click();

    }

  @Test(priority = 6,dependsOnMethods = {"addemployee"})

    void logout(){
        WebElement drop= driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/i"));
        drop.click();
        WebElement logout= driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/ul/li[4]/a"));
        logout.click();
    }
    @Test(priority = 7, alwaysRun = true)
    public static void closebrowser(){
        driver.quit();
    }





}
 