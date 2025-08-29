package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.CommonMethods;

public class QCellsPageElements extends CommonMethods {

	@FindBy(xpath = "//*[@id=\"main-header\"]/div/div[2]/div[2]/div/div/a")
	public WebElement getStartedbtn;

	@FindBy(xpath = "//a[normalize-space()='I am a Homeowner']")
	public WebElement imAHomeownerbtn;

	@FindBy(id = "form-field-first_name")
	public WebElement firstName;

	@FindBy(xpath = "//input[@id='form-field-last_name']")
    public WebElement lastName;

	@FindBy(id = "form-field-email")
	public WebElement email;
	
	@FindBy(id = "form-field-phone_number")
	public WebElement phoneNum;
	
	@FindBy(id = "form-field-average_utility_bill")
	public WebElement averageUtilityBill;
	
	@FindBy(id = "form-field-address_autocomplete_full")
	public WebElement homeAddressSearch;
	
	@FindBy(xpath = "//label[@for='form-field-field_f645a4e-0']")
	public WebElement iAgreebtn;
	
	@FindBy(xpath = "//span[contains(text(),'Submit')]")
	public WebElement submitBtn;

	@FindBy(xpath = "//span[text()='This field is required.']")
	public WebElement fieldRequiredEmailError;

	@FindBy(xpath = "//span[text()='Address must be selected from dropdown to proceed.']")
	public WebElement addressDropdownError;
	
	public QCellsPageElements() {
		PageFactory.initElements(driver, this);
	}

}