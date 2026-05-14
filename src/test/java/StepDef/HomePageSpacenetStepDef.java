package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.HomePageSpacenet;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageSpacenetStepDef {
	
	@Given("accéder a la page d'accueil")
	public void accéder_a_la_page_d_accueil() throws Exception {
	    Config.driver = new ChromeDriver();
	    Config.maximizeWindow();
	    Config.driver.get(Utils.getProperty("homePageSpacenetURL"));
	}
	
	@When("survoler la souris sur categories puis survoler la souris sur le menu {string} et Cliquer sur le submenu {string}")
	public void survoler_la_souris_sur_categories_puis_survoler_la_souris_sur_le_menu_et_cliquer_sur_le_submenu(String menutitle, String submenuTitle) {
	    HomePageSpacenet p = new HomePageSpacenet();
	    p.mouseHoverOnMenu(menutitle, submenuTitle);
	}
	
	@Then("utilisateur est dirigé vers la page de submenu {string}")
	public void utilisateur_est_dirigé_vers_la_page_de_submenu(String submenuTitle) {
	    HomePageSpacenet p = new HomePageSpacenet();
        p.verifTitlePage(submenuTitle);
        Config.driver.quit();
	}

}
