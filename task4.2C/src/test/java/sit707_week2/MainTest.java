package sit707_week2;

import java.time.Duration;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
* @author Ahsan Habib
*/
public class MainTest {
	
	public MainTest() {
		System.out.println("MainTest");
	}
	
	@Before
	public void setup() {
		System.out.println("Before...");
	}
	
	@Test
	public void testStudentIdentity() {
		String studentId = null;
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = null;
		Assert.assertNotNull("Student name is null", studentName);
	}
	
	@Test
	public void testAssertTrue() {
		System.out.println("testAssertTrue...");
		Assert.assertTrue(true);
	}
	
	
	@Test
	public void testAssertFalse() {
		System.out.println("testAssertFalse...");
		Assert.assertFalse(!true);
	}
	@Test
	public void testInvalidLogin() throws Exception {
		System.setProperty("webdriver.chrome.driver",
				"D:\\eclipse installaion files\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		try {
			driver.get("https://www.bunnings.com.au/login");
			driver.manage().window().maximize();
			Thread.sleep(5000);

			JavascriptExecutor js = (JavascriptExecutor) driver;

			WebElement email = driver.findElement(By.id("username"));
			WebElement password = driver.findElement(By.id("password"));

			js.executeScript("arguments[0].scrollIntoView(true);", email);
			Thread.sleep(1000);

			js.executeScript("arguments[0].value='wrong@email.com';", email);
			js.executeScript("arguments[0].value='wrongpassword';", password);

			WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
			js.executeScript("arguments[0].click();", loginBtn);

			Thread.sleep(4000);

			String currentUrl = driver.getCurrentUrl();
			Assert.assertTrue("Expected login page to remain open for invalid login",
					currentUrl.contains("login"));
		} finally {
			driver.quit();
		}
	}
}

