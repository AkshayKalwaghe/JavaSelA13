package AdminModule;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;

import BaseClass.HomePageBase;
import FileUtility.ReadFromExcel;
import JavaUtility.GenerateDynamicData;
import Pom.AdminPom;
import Pom.HomePagePom;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;

public class Admin extends HomePageBase {

	@Test
	public void tc_0020() throws Exception {
		HomePagePom home = new HomePagePom(driver);
		home.admin().click();

		AdminPom admin = new AdminPom(driver);
		admin.addPlus().click();

		Actions act = new Actions(driver);

		// Select User Role
		admin.userRole().click();
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();

		// Select Status
		admin.status().click();
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();

		// Employee Name Selection (Critical fix)
		String empName = ReadFromExcel.single("Sheet1", 1, 3);
		admin.employeeName().sendKeys(empName);
		Thread.sleep(3000); // Wait for the suggestion list to filter
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();

		// Enter Username and Passwords
		String password = ReadFromExcel.single("Sheet1", 1, 2);
		String username = GenerateDynamicData.dynamicName(ReadFromExcel.single("Sheet1", 1, 4));

		admin.username().sendKeys(username);
		admin.password().sendKeys(password);
		admin.confirmPassword().sendKeys(password);

		admin.save().click();
		Thread.sleep(5000); // Wait for save and redirection

		// Validation - check if username exists in the table
		List<WebElement> adminUser = driver.findElements(By.xpath("//div[text()='" + username + "']"));
		AssertJUnit.assertTrue(adminUser.size() > 0);
		Reporter.log("Admin created successfully: " + username, true);
	}
}