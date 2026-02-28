package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Page.ChemiseetblousePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ChemiseetblouseStepDef {

	@Given("utilisateur est sur la page chemise et blouse")
	public void utilisateur_est_sur_la_page_chemise_et_blouse() throws Exception {
		Config.driver=new ChromeDriver();
	    Config.maximizeWindow();
	    Config.driver.get(Utils.getProprty("Chemiseetblouse_link"));
	}
	@When("utilisateur clique sur {string}")
	public void utilisateur_clique_sur(String articlename)  {
		ChemiseetblousePage page = new ChemiseetblousePage();
page.clickOnMenu(articlename);
}
	@Then("utilisateur est dirigé vers la page {string}")
	public void utilisateur_est_dirigé_vers_la_page(String articlename) throws InterruptedException  {
		ChemiseetblousePage page = new ChemiseetblousePage ();
		page.verifarticle(articlename);
	}

}
