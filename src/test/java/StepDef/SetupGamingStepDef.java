package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.SetupGaming;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SetupGamingStepDef {
	
	@Given("accéder a la page du setup gaming")
	public void accéder_a_la_page_du_setup_gaming() throws Exception {
	    Config.driver = new ChromeDriver();
	    Config.maximizeWindow();
	    Config.driver.get(Utils.getProperty("pageSetupGamingURL"));
	}
	
	@When("clique sur le produit {string}")
	public void clique_sur_le_produit(String productTitle) {
		SetupGaming p = new SetupGaming();
		p.clickOnProduct(productTitle);
	}
	
	@Then("utilisateur est sur la page du produit {string}")
	public void utilisateur_est_sur_la_page_du_produit(String productTitle) {
		SetupGaming p = new SetupGaming();
        p.verifProductPage(productTitle);
        Config.driver.quit();
	}

}
