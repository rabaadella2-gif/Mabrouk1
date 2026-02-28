package Page;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class HomePage {

	@FindBy(xpath="/html/body/div[2]/div/span[2]")
	WebElement barre;
	
	@FindBy(xpath="/html/body/div[6]/header/div/div/div[2]/nav/div/div[2]/div[1]/ul/li/a/span")
	List<WebElement> menus;
	
	@FindBy(xpath="/html/body/div[6]/header/div/div/div[2]/nav/div/div[2]/div[1]/ul/li[3]/div/ul/li/a/span")
	List<WebElement> submenus;
	
	@FindBy(xpath="/html/body/div[6]/div[3]/div[2]/div[2]/div/h1")
	WebElement verifsubmenu;
	
	public HomePage() {
		PageFactory.initElements(Config.driver, this);
		
}
	public void mousehover(String menutiltle,String menusubtitle) {
		Config.attente(10);
		barre.click();
		Actions action = new Actions(Config.driver);
		action.moveToElement(barre, 10, 10);
		try {
		for (WebElement menu:menus) {
		if(menu.getText().contains(menutiltle)) {
		action.moveToElement(menu).perform();
		
		for (WebElement submenu:submenus) {
			if(submenu.getText().contains(menusubtitle)) {
			submenu.click();
			}
			
			}
		}
		}
		}catch (Exception e) {
			// TODO: handle exception
		}
		}

	public void verifmenu(String submenutitle) {
		String actualText=verifsubmenu.getText();
		Assert.assertEquals(actualText, submenutitle);
	}
	}
	
