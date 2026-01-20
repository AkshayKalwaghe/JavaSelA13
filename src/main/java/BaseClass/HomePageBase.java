package BaseClass;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import FileUtility.ReadFromProperty;
import Pom.HomePagePom;
import Pom.Login;

public class HomePageBase {

// Inferred imports based on usage in the code

	public static WebDriver driver;

	@BeforeClass
	public void precondition() throws IOException {
		try {

			String browser = ReadFromProperty.readProperty("browser");
			String url = ReadFromProperty.readProperty("url");

			if (browser.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			} else if (browser.equalsIgnoreCase("Edge")) {
				driver = new EdgeDriver();
			} else if (browser.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			} else if (browser.equalsIgnoreCase("safari")) {
				driver = new SafariDriver();
			}

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get(url);

		} catch (Exception e) {
			System.out.println("FAILED AT PRECONDITION:");
			e.printStackTrace(); // This prints the exact error to your console
		}
	}

	@BeforeMethod
	public void login() throws IOException {
		String username = ReadFromProperty.readProperty("username");
		String password = ReadFromProperty.readProperty("password");

		Login log = new Login(driver);
		log.getUsernameTextField().sendKeys(username);
		log.getPasswordTextField().sendKeys(password);
		log.getLoginButton().click();
	}

	@AfterMethod
	public void logout() {
		HomePagePom home = new HomePagePom(driver);
		home.profileIcon().click();
		home.logout().click();
	}

	@AfterClass
	public void postCondition() {
		driver.quit();
	}
}
