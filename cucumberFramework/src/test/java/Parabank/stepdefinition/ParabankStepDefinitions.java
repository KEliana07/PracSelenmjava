package Parabank.stepdefinition;


import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class ParabankStepDefinitions {

	

	public WebDriver driver;
	
	  @Given ("launch the application")
	  public void launch_the_application() {
	      // Write code here that turns the phrase above into concrete actions
		   driver = new ChromeDriver();
		  driver.get("https://parabank.parasoft.com/");
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.manage().window().maximize();
		  System.out.println("Application is launched");
		 }

	  @When ("enter the username and password")
	  public void enter_the_username_and_password() {
	      // Write code here that turns the phrase above into concrete actions
		  driver.findElement(By.name("username")).sendKeys("teste7");
		  driver.findElement(By.name("password")).sendKeys("teste7");
	  }

	  @When("click on login button")
	  public void click_on_login_button() {
	      // Write code here that turns the phrase above into concrete actions
		  driver.findElement(By.xpath("//input[@value='Log In']")).click();
		  System.out.println("Login button is clicked");
	  }

	  @Then("display account overview page")
	  public void display_account_overview_page() throws InterruptedException  {
	      // Write code here that turns the phrase above into concrete actions
		  String accountsOverviewPageTitle = driver.getTitle();
		  Thread.sleep(5000);
		  System.out.println("Page title is " + accountsOverviewPageTitle);
	  }

	  @Then("logout the application")
	  public void logout_the_application() {
	 driver.findElement(By.xpath("//a[normalize-space()='Log Out']")).click();
	  }

	  @Then("close the application")
	  public void close_the_application() {
	      // Write code here that turns the phrase above into concrete actions
		 System.out.println("Logout of the application");
	  }
	
	  @And ("close the applications")
	  public void the_applications() {
	      // Write code here that turns the phrase above into concrete actions
		  if (driver != null) {
		  driver.quit();
		  System.out.println("Application is closed");
		  }
	  }

	  @When("click on open account option")
	  public void click_on_open_account_option() {
	      // Write code here that turns the phrase above into concrete actions
	    driver.findElement(By.xpath("//a[normalize-space()='Open New Account']")).click();
	    System.out.println("Page navigated to Open new account");
	  }
	 
	  @When("click on open new account button")
	  public void click_on_open_new_account_button() {
	      // Write code here that turns the phrase above into concrete actions
	     driver.findElement(By.xpath("//a[normalize-space()='Open New Account']")).click();
	     System.out.println("New account button is clicked");
	  }
	  
	  
	//VALIDAR USUARIO CON CONTRASEÑAS INVALIDA
	  @Then("new account is created")
	  public void new_account_is_created() {
	      // Write code here that turns the phrase above into concrete actions
	        String accountDetails= driver.findElement(By.xpath("//p[normalize-space()='Congratulations, your account is now open.']")).getText();
		     System.out.println("New account is created - " + accountDetails );
	  }
	  
	  
	  @When("enter the username as {string} and password as {string}")
	  public void enter_the_username_as_and_password_as(String username, String password) {
	      // Write code here that turns the phrase above into concrete actions
		  driver.findElement(By.name("username")).sendKeys("username");
		  driver.findElement(By.name("password")).sendKeys("password");
	  }

	  @Then("validate error message")
	  public void validate_error_message() {
	      // Write code here that turns the phrase above into concrete actions
		    String errorMsg= driver.findElement(By.xpath("//p[@class='error']")).getText();
		     System.out.println("Error Message is : " + errorMsg );
	  }
	  
	  //REGISTRO DE NUEVO USUAIO SINGUPPARABANK.FEATURE
	  @Given("user is naavigating to signup page")
	  public void user_is_naavigating_to_signup_page() {
	      // Write code here that turns the phrase above into concrete actions
		  driver.navigate().to("https://parabank.parasoft.com/parabank/register.htm");
		     driver.findElement(By.xpath("//a[normalize-space()='Register']")).click();
		     System.out.println("New register button is clicked");
	  }

	  @When("user entered signup details")
	  public void user_entered_signup_details(io.cucumber.datatable.DataTable dataTable) {
	      // Write code here that turns the phrase above into concrete actions
	      // For automatic transformation, change DataTable to one of
	      // E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
	      // Map<K, List<V>>. E,K,V must be a String, Integer, Float,
	      // Double, Byte, Short, Long, BigInteger or BigDecimal.
	      //
	      // For other transformations you can register a DataTableType.
	      List<List<String>> obj = dataTable.asLists();
	      //row,colum
	      driver.findElement(By.id("customer.firstName")).sendKeys(obj.get(0).get(0));
	      driver.findElement(By.id("customer.lastName")).sendKeys(obj.get(0).get(1));
	      driver.findElement(By.id("customer.address.street")).sendKeys(obj.get(0).get(2));
	      driver.findElement(By.id("customer.address.city")).sendKeys(obj.get(0).get(3));
	      driver.findElement(By.id("customer.address.state")).sendKeys(obj.get(0).get(4));
	      driver.findElement(By.id("customer.address.zipCode")).sendKeys(obj.get(0).get(5));
	      driver.findElement(By.id("customer.phoneNumber")).sendKeys(obj.get(0).get(6));
	      driver.findElement(By.id("customer.ssn")).sendKeys(obj.get(0).get(7));
	      driver.findElement(By.id("customer.username")).sendKeys(obj.get(0).get(8));
	      driver.findElement(By.id("customer.password")).sendKeys(obj.get(0).get(9));
	      driver.findElement(By.id("repeatedPassword")).sendKeys(obj.get(0).get(10));
      	  }

	  @Then("click on register button")
	  public void click_on_register_button() {
	      // Write code here that turns the phrase above into concrete actions
		  driver.findElement(By.xpath("//input[@value='Register']")).click();
	  }

	  @Then("Validate successful registration message")
	  public void validate_successful_registration_message() {
	      // Write code here that turns the phrase above into concrete actions
	      String notificationMsg = driver.findElement(By.xpath("//p[contains(text(),'Your account was created successfully. You are now')]")).getText();
	      System.out.println("Successful Message is:"+ notificationMsg);
	  }
	  
	  
	  
	  
	//MARCO DE TRABAJO BASADO EN DATOS 
	  @When("enter first name as {string} and last name {string}")
	  public void enter_first_name_as_and_last_name(String FirstName, String LastName) {
	      // Write code here that turns the phrase above into concrete actions
		    driver.findElement(By.id("customer.firstName")).sendKeys(FirstName);
		      driver.findElement(By.id("customer.lastName")).sendKeys(FirstName);
	  }

	  @When("enter addres as {string}, city as {string}, state as {string} and zip code as {string}")
	  public void enter_addres_as_city_as_state_as_and_zip_code_as(String Address, String City, String State, String ZipCode) {
	      // Write code here that turns the phrase above into concrete actions
		  driver.findElement(By.id("customer.address.street")).sendKeys(Address);
	      driver.findElement(By.id("customer.address.city")).sendKeys(City);
	      driver.findElement(By.id("customer.address.state")).sendKeys(State);
	      driver.findElement(By.id("customer.address.zipCode")).sendKeys(ZipCode);
	  }

	  @When("enter phone number as {string}")
	  public void enter_phone_number_as(String Phonenumber) {
	      // Write code here that turns the phrase above into concrete actions
	      driver.findElement(By.id("customer.phoneNumber")).sendKeys(Phonenumber);
	  }

	  @When("enter SSN as {string}")
	  public void enter_ssn_as(String SSN) {
	      // Write code here that turns the phrase above into concrete actions
		  driver.findElement(By.id("customer.ssn")).sendKeys(SSN);
	  }

	  @When("username as {string}, password as {string} and confirmpassword as {string}")
	  public void username_as_password_as_and_confirmpassword_as(String Username, String Password, String ConfirmPassword) {
	      // Write code here that turns the phrase above into concrete actions
	      driver.findElement(By.id("customer.username")).sendKeys(Username);
	      driver.findElement(By.id("customer.password")).sendKeys(Password);
	      driver.findElement(By.id("repeatedPassword")).sendKeys(ConfirmPassword);
	  }
	  
	  
	  //Banking step definitions

		@Given("enter first name as \\{String} and last name \\{String}")
		public void enter_first_name_as_and_last_name() {
		    // Write code here that turns the phrase above into concrete actions
		    System.out.println("Passed");
		    }
		
		@Given("navigate to fund transfer page")
		public void navigate_to_fund_transfer_page() {
		    // Write code here that turns the phrase above into concrete actions
			System.out.println("Passed");
		}
		
		@When("select transfer using within bank option")
		public void select_transfer_using_within_bank_option() {
		    // Write code here that turns the phrase above into concrete actions
			System.out.println("Passed");
		}
		
		@When("select from account")
		public void select_from_account() {
		    // Write code here that turns the phrase above into concrete actions
			System.out.println("Passed");
		}
		
		@When("Select to account")
		public void select_to_account() {
		    // Write code here that turns the phrase above into concrete actions
			System.out.println("Passed");
		}
		
		@When("click on transfer button")
		public void click_on_transfer_button() {
		    // Write code here that turns the phrase above into concrete actions
			System.out.println("Passed");
		}
		
		@Then("money transfered successfull")
		public void money_transfered_successfull() {
		    // Write code here that turns the phrase above into concrete actions
			System.out.println("Passed");
		}

		@When("select transfer using neft option")
		public void select_transfer_using_neft_option() {
		    // Write code here that turns the phrase above into concrete actions
			System.out.println("Passed");
		}
		
		@When("select transfer using rtgs option")
		public void select_transfer_using_rtgs_option() {
		    // Write code here that turns the phrase above into concrete actions
			System.out.println("Passed");
		}
		
		@Given("que ingreso a la página de registro")
		public void que_ingreso_a_la_página_de_registro() {
		    // Write code here that turns the phrase above into concrete actions
		    throw new io.cucumber.java.PendingException();
		}

		@When("completo el formulario con datos válidos")
		public void completo_el_formulario_con_datos_válidos() {
		    // Write code here that turns the phrase above into concrete actions
		    throw new io.cucumber.java.PendingException();
		}

		@When("hacer click en el botón Register")
		public void hacer_click_en_el_botón_register() {
		    // Write code here that turns the phrase above into concrete actions
		    throw new io.cucumber.java.PendingException();
		}

		@Then("debería visualizar un mensaje de registro exitoso")
		public void debería_visualizar_un_mensaje_de_registro_exitoso() {
		    // Write code here that turns the phrase above into concrete actions
		    throw new io.cucumber.java.PendingException();
		}

		
		
}
