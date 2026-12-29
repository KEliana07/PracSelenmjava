package com.vinothqa.bankingfeaturefiles;

import Parabank.stepdefinition.ParabankStepDefinitions;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	@Before 
	public void setUp() {
		System.out.println("Setup  is executed");
		ParabankStepDefinitions obj = new ParabankStepDefinitions ();
		obj.launch_the_application();
		obj.enter_the_username_and_password();
		obj.navigate_to_fund_transfer_page();

	}
	@After
	public void tearDown () {
		System.out.println("Tear Down is executed");
		ParabankStepDefinitions obj = new ParabankStepDefinitions ();
		obj.logout_the_application();
		obj.close_the_application();
		
	
	
	}

}
