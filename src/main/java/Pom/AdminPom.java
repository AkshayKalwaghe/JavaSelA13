package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPom {

	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement adminTab;

	@FindBy(xpath = "//button[normalize-space()='Add']")
	private WebElement addButton;

	@FindBy(xpath = "(//div[@class='oxd-select-text-input'])[1]")
	private WebElement userRoleDropdown;

	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	private WebElement employeeNameInput;

	@FindBy(xpath = "(//div[@class='oxd-select-text-input'])[2]")
	private WebElement statusDropdown;

	// FIX: Removed the error class and fixed index (usually index 2 for username)
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement usernameInput;

	// FIX: Password is usually index 1 of the password-type inputs
	@FindBy(xpath = "(//input[@type='password'])[1]")
	private WebElement passwordInput;

	// FIX: Confirm Password is index 2
	@FindBy(xpath = "(//input[@type='password'])[2]")
	private WebElement confirmPasswordInput;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement saveButton;

	public AdminPom(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// Make sure these names match what you call in the Test Class
	public WebElement adminTab() {
		return adminTab;
	}

	public WebElement addPlus() {
		return addButton;
	}

	public WebElement userRole() {
		return userRoleDropdown;
	}

	public WebElement employeeName() {
		return employeeNameInput;
	}

	public WebElement status() {
		return statusDropdown;
	}

	public WebElement username() {
		return usernameInput;
	}

	public WebElement password() {
		return passwordInput;
	}

	public WebElement confirmPassword() {
		return confirmPasswordInput;
	}

	public WebElement save() {
		return saveButton;
	}
}