package steps;

import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.CommonMethods;

public class QCellsGetstartedSteps extends CommonMethods {

	@Given("clicked get started button")
	public void clicked_get_started_button() {
		wait(2);
		jsClick(getStarted.getStartedbtn);
	}

	@Then("clicked I am a homeowner")
	public void clicked_i_am_a_homeowner() {
		wait(3);
		click(getStarted.imAHomeownerbtn);
	}

	@When("send {string} for firstName field")
	public void send_for_first_name_field(String firstName) {
		wait(2);
		scrollDown(600);
		wait(1);
		sendText(getStarted.firstName, firstName);
		wait(2);
	}

	@When("send {string} for lastName field")
	public void send_for_last_name_field(String lastName) {
		wait(2);
		getStarted.lastName.click();
		getStarted.lastName.sendKeys("Smith");
	}

	@When("send {string} for email field")
	public void send_email(String email) {
		sendText(getStarted.email, email);
	}

	@When("enter {string} for phone number")
	public void enter_phone_number(String phoneNum) {
		sendText(getStarted.phoneNum, phoneNum);
	}

	@When("enter {string} for average utility bill")
	public void enter_average_utility_bill(String averageUtilityBill) {
		sendText(getStarted.averageUtilityBill, averageUtilityBill);
	}

	@When("enter {string} for address field")
	public void enter_address_field(String homeAddressSearch) {
		sendText(getStarted.homeAddressSearch, homeAddressSearch);
	}

	@When("enter {string} and select address from dropdown")
	public void enter_address_and_select_dropdown(String address) {

		Actions action = new Actions(driver);

		sendText(getStarted.homeAddressSearch, address);
		wait(2);

		action.sendKeys(Keys.ARROW_DOWN).perform();
		action.sendKeys(Keys.ENTER).perform();
	}

	@When("select agree checkbox")
	public void select_agree_checkbox() {
		wait(2);
		click(getStarted.iAgreebtn);
	}

	@When("click submit button")
	public void click_submit_button() {
		wait(2);
		click(getStarted.submitBtn);
	}

	@Then("verify this field is required error")
	public void verify_required_field_error() {
		Assert.assertTrue("This field is required.", getStarted.fieldRequiredEmailError.isDisplayed());
		wait(4);
	}

	@Then("verify address not selected from dropdown error")
	public void verify_address_not_selected_error() {
		Assert.assertTrue("Address must be selected from dropdown to proceed.",
				getStarted.addressDropdownError.isDisplayed());
		wait(4);
	}

}