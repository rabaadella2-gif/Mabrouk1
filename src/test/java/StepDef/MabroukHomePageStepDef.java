package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Page.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MabroukHomePageStepDef {
	
	@Given("utilisateur est sur la page d accueil")
	public void utilisateur_est_sur_la_page_d_accueil() {
		Config.driver= new ChromeDriver();
		   Config.maximizeWindow();
		   String url = "https://mabrouk.tn/";
		   Config.driver.get(url);
	}
	@When("utilisateur houvre le souris sur le menu {string} et clique sur le sous menu {string}")
	public void utilisateur_houvre_le_souris_sur_le_menu_et_clique_sur_le_sous_menu(String menuTitle, String submenuTitle) {
		HomePage home = new HomePage();
		home.mousehover (menuTitle, submenuTitle);
		
		
	}
	@Then("utilisateur est sur la page de {string}")
	public void utilisateur_est_sur_la_page_de(String submenuTitle) {
		HomePage page = new HomePage ();
		page.verifmenu(submenuTitle);
		
	}


}
