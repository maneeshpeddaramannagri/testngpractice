

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class miniprojectdemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            driver.manage().window().maximize();
            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

//login
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("Admin");
            driver.findElement(By.name("password")).sendKeys("admin123");
            driver.findElement(By.xpath("//button[@type='submit']")).click();

//pim navigation
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Add Employee']"))).click();

//register
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName"))).sendKeys("mani");
            driver.findElement(By.name("lastName")).sendKeys("p");


            WebElement loginToggle = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[2]/div/label/span")));
            loginToggle.click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Username']")));
            String uniqueUser = "mani_" + System.currentTimeMillis();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//label[text()='Username']/parent::div/following-sibling::div/input"))).sendKeys(uniqueUser);
            driver.findElement(By.xpath("//label[text()='Password']/parent::div/following-sibling::div/input")).sendKeys("Password123!");
            driver.findElement(By.xpath("//label[text()='Confirm Password']/parent::div/following-sibling::div/input")).sendKeys("Password123!");
            driver.findElement(By.xpath("//button[@type='submit']")).click();
           //edit details
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Personal Details']")));
            WebElement nationalityDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div/div[2]/div[1]/form/div[3]/div[1]/div[1]/div/div[2]/div/div/div[1]")));
            nationalityDropdown.click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='listbox']//span[text()='Indian']"))).click();
            WebElement maritalDropdown = driver.findElement(By.xpath("//label[text()='Marital Status']/parent::div/following-sibling::div//div[@class='oxd-select-text-input']"));
            maritalDropdown.click();
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@role='listbox']//span[text()='Single']"))).click();
            driver.findElement(By.xpath("//label[text()='Male']")).click();
            driver.findElement(By.xpath("(//button[@type='submit'])[1]")).click();
            //click logout
            wait.until(ExpectedConditions.elementToBeClickable(By.className("oxd-userdropdown-tab"))).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Logout']"))).click();
//close browser
            driver.quit();
            System.out.println("Success! Employee created and moved to Edit page.");

        } catch (Exception e) {
            System.out.println("Test Failed: " + e.getMessage());
        } finally {
                        driver.quit();
        }
    }
}