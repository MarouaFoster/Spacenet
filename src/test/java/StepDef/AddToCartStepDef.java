package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.AddToCart;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddToCartStepDef {
	
	@Given("la page du produit est affichée")
	public void la_page_du_produit_est_affichée() throws Exception {
	    Config.driver = new ChromeDriver();
	    Config.maximizeWindow();
	    Config.driver.get(Utils.getProperty("pageProductURL"));
	}
	
	@When("cliquer sur {string}")
	public void cliquer_sur(String btnAjouterP) {
		AddToCart p = new AddToCart();
		p.clickOnAddToCart(btnAjouterP);
	}
	
	@When("acceder a la page de la caisse cliquer sur {string}")
	public void acceder_a_la_page_de_la_caisse_cliquer_sur(String btnPageC) {
		AddToCart p = new AddToCart();
        p.clickOnPasserAlaCaisse(btnPageC);
	}
	
	@Then("Vérifier le produit {string} est ajouter a la liste {string}")
	public void vérifier_le_produit_est_ajouter_a_la_liste(String productTitle, String panierTitle) {
		AddToCart p = new AddToCart();
        p.verifPanier(productTitle, panierTitle);
        Config.driver.quit();
	}

}
