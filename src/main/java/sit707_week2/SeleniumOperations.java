package sit707_week2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.File;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

public class SeleniumOperations {

    public static void officeworks_registration_page() throws Exception {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.officeworks.com.au/app/identity/create-account");

        // Wait for JS to render all form fields
        Thread.sleep(3000);

        // Fill in your actual details
        driver.findElement(By.id("firstname")).sendKeys("Vijul");
        driver.findElement(By.id("lastname")).sendKeys("Kapoor");
        driver.findElement(By.id("phoneNumber")).sendKeys("+61 0414834738");
        driver.findElement(By.id("email")).sendKeys("vijulkapoor@gmail.com");

        // Confirm email field is not needed (skip)
        // Enter password
        driver.findElement(By.id("password")).sendKeys("Vijul1895!");
        driver.findElement(By.id("confirmPassword")).sendKeys("Vijul1895!");

        // Wait before clicking submit
        Thread.sleep(1000);

        // Click on the 'Create account' button
        WebElement createAccountButton = driver.findElement(By.cssSelector("button[type='submit']"));
        createAccountButton.click();

        // Take screenshot after attempt
        Thread.sleep(3000);
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(screenshot, new File("officeworks_screenshot.png"));

        driver.quit();
    }

    public static void alt_registration_page() throws Exception {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(screenshot, new File("alt_registration_screenshot.png"));

        Thread.sleep(2000);
        driver.quit();
    }
}
